const chat = document.getElementById("chat");

function adicionarMensagem(texto, classe) {
    const div = document.createElement("div");
    div.className = classe;
    div.innerText = texto;
    chat.appendChild(div);
    chat.scrollTop = chat.scrollHeight;
}

function enviarAcao() {
    const input = document.getElementById("acaoInput");
    const acao = input.value;

    if (!acao) return;

    adicionarMensagem(acao, "msg-player");
    input.value = "";

    fetch("http://localhost:8081/mestre/acao", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            mesaId: 1,
            personagemId: 1,
            acao: acao
        })
    })
    .then(response => response.text())
    .then(resposta => {
        adicionarMensagem(resposta, "msg-mestre");
    });
}
