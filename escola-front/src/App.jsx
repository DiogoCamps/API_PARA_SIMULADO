// src/App.jsx
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css'; 

const API_URL = '/api/professores';

function App() {
  const [professores, setProfessores] = useState([]);
  const [nome, setNome] = useState('');
  const [cpf, setCpf] = useState('');
  const [areaFormacao, setAreaFormacao] = useState('');
  const [editando, setEditando] = useState(null); 

  const fetchProfessores = async () => {
    try {
      const response = await axios.get(API_URL);
      setProfessores(response.data);
    } catch (error) {
      console.error("Erro ao buscar professores:", error);
    }
  };

  useEffect(() => {
    fetchProfessores();
  }, []); 

  const handleSubmit = async (e) => {
    e.preventDefault();
    const dados = { nome, cpf, areaFormacao };

    try {
      if (editando) {
        await axios.put(`${API_URL}/${editando}`, dados);
        alert('Professor atualizado com sucesso!');
        setEditando(null); 
      } else {
        await axios.post(API_URL, dados);
        alert('Professor cadastrado com sucesso!');
      }

      setNome('');
      setCpf('');
      setAreaFormacao('');
      fetchProfessores();

    } catch (error) {
      alert('Erro na operação: ' + (error.response?.data?.message || 'Verifique o console.'));
      console.error("Erro na requisição:", error);
    }
  };

  const iniciarEdicao = (professor) => {
    setNome(professor.nome);
    setCpf(professor.cpf);
    setAreaFormacao(professor.areaFormacao);
    setEditando(professor.id); 
  };


  const handleDelete = async (id) => {
    if (window.confirm(`Tem certeza que deseja deletar o Professor ID ${id}?`)) {
      try {
        await axios.delete(`${API_URL}/${id}`);
        alert('Professor deletado com sucesso!');
        fetchProfessores();
      } catch (error) {
        alert('Erro ao deletar: ' + (error.response?.data?.message || 'Verifique o console.'));
      }
    }
  };


  return (
    <div className="App">
      <h1>Sistema Escola - Professores</h1>
      
      {}
      <form onSubmit={handleSubmit} className="form-cadastro">
        <h2>{editando ? 'Editar Professor' : 'Novo Cadastro'}</h2>
        
        <input 
          type="text" 
          placeholder="Nome" 
          value={nome} 
          onChange={(e) => setNome(e.target.value)} 
          required 
        />
        <input 
          type="text" 
          placeholder="CPF (apenas números)" 
          value={cpf} 
          onChange={(e) => setCpf(e.target.value)} 
          required 
        />
        <input 
          type="text" 
          placeholder="Área de Formação" 
          value={areaFormacao} 
          onChange={(e) => setAreaFormacao(e.target.value)} 
          required 
        />
        <button type="submit">{editando ? 'Salvar Edição' : 'Cadastrar'}</button>
        {editando && <button type="button" onClick={() => setEditando(null)}>Cancelar</button>}
      </form>

      <hr />

      {}
      <h2>Professores Cadastrados</h2>
      {professores.length === 0 ? (
        <p>Nenhum professor cadastrado.</p>
      ) : (
        <ul className="lista-professores">
          {professores.map((prof) => (
            <li key={prof.id}>
              ID: {prof.id} | Nome: **{prof.nome}** | CPF: {prof.cpf} | Área: {prof.areaFormacao}
              <div className="acoes">
                <button onClick={() => iniciarEdicao(prof)}>Editar</button>
                <button onClick={() => handleDelete(prof.id)} className="delete-btn">Deletar</button>
              </div>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default App;