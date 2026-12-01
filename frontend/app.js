// VIEW (MVC): mostra os dados na tela e chama as APIs (back-end).

function mostrarMensagem(texto, cor) {
  const div = document.getElementById("mensagem");
  div.style.color = cor;
  div.textContent = texto;
}

// ---------- VARINHAS (varinha-service) ----------
async function carregarVarinhas() {
  const resposta = await fetch(VARINHA_API);
  const varinhas = await resposta.json();

  let linhas = "";
  let opcoes = "";
  for (const v of varinhas) {
    linhas += "<tr><td>" + v.id + "</td><td>" + v.nome + "</td><td>" + v.madeira + "</td><td>" + v.nucleo +
              "</td><td>" + v.preco.toFixed(2) + "</td><td>" + v.estoque +
              "</td><td><button onclick='excluirVarinha(" + v.id + ")'>Excluir</button></td></tr>";
    opcoes += "<option value='" + v.id + "'>" + v.nome + " (" + v.madeira + ")</option>";
  }
  document.getElementById("tabelaVarinhas").innerHTML = linhas;
  document.getElementById("varinhaPedido").innerHTML = opcoes;
}

async function cadastrarVarinha() {
  const varinha = {
    nome: document.getElementById("nome").value,
    madeira: document.getElementById("madeira").value,
    nucleo: document.getElementById("nucleo").value,
    preco: parseFloat(document.getElementById("preco").value),
    estoque: parseInt(document.getElementById("estoque").value)
  };
  await fetch(VARINHA_API, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(varinha)
  });
  mostrarMensagem("Varinha cadastrada!", "#7fdc7f");
  carregarVarinhas();
}

async function excluirVarinha(id) {
  await fetch(VARINHA_API + "/" + id, { method: "DELETE" });
  carregarVarinhas();
}

// ---------- PEDIDOS (pedido-service) ----------
async function carregarPedidos() {
  const resposta = await fetch(PEDIDO_API);
  const pedidos = await resposta.json();

  let linhas = "";
  for (const p of pedidos) {
    linhas += "<tr><td>" + p.id + "</td><td>" + p.nomeBruxo + "</td><td>" + p.varinhaNome + "</td><td>" +
              p.quantidade + "</td><td>" + p.valorTotal.toFixed(2) + "</td></tr>";
  }
  document.getElementById("tabelaPedidos").innerHTML = linhas;
}

async function fazerPedido() {
  const pedido = {
    nomeBruxo: document.getElementById("nomeBruxo").value,
    varinhaId: parseInt(document.getElementById("varinhaPedido").value),
    quantidade: parseInt(document.getElementById("quantidade").value)
  };
  const resposta = await fetch(PEDIDO_API, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(pedido)
  });

  if (resposta.ok) {
    mostrarMensagem("A varinha escolheu o bruxo! Compra realizada.", "#7fdc7f");
  } else {
    mostrarMensagem("Erro: " + await resposta.text(), "#ff8a8a");
  }
  carregarVarinhas();
  carregarPedidos();
}

// Ao abrir a pagina
carregarVarinhas();
carregarPedidos();
