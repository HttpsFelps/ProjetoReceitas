document.addEventListener('DOMContentLoaded', () => {
  const addInputBtn = document.getElementById('addInput');
  const criarReceitaBtn = document.getElementById('criarReceita');

  // Adiciona inputs dinâmicos na página inicial
  if (addInputBtn) {
    addInputBtn.addEventListener('click', () => {
      const input = document.createElement('input');
      input.placeholder = "Adicione o ingrediente...";
      input.classList.add("ingrediente");
      document.querySelector('.inputs').insertBefore(input, addInputBtn);
    });
  }




  // lista as receitas
  if (document.getElementById('listaReceitas')) {
    const container = document.getElementById('listaReceitas');
    container.innerHTML = "";

    let receitas = JSON.parse(localStorage.getItem('minhasReceitas')) || [];

    receitas.forEach((receita, index) => {
      const card = document.createElement('div');
      card.className = 'card';

      card.innerHTML = `
        <h2>${receita.nome}</h2>
        <p>${receita.tempo}</p>
        <p>${receita.ingredientes} ingredientes </p>
        <button onclick="excluirReceita(${index})"><img src="./img/lixo.png" alt=""></button>
      `;

      container.appendChild(card);
    });
  }
});

// excluir receita nao funciona precisa linkar com o back
function excluirReceita(index) {
  const confirmar = confirm("Tem certeza que deseja excluir esta receita?");
  if (!confirmar) return;

}
//dados ficticio
(function gerarReceitasFicticiasParaTeste() {
  const receitasFalsas = [
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },
    {
      nome: "🥕 Bolo de Cenoura",
      tempo: "40 minutos",
      ingredientes: "3"
    },

  ];

  localStorage.setItem('minhasReceitas', JSON.stringify(receitasFalsas));
})();
