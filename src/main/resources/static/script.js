// ===============================
// ELEMENTOS DA TELA
// ===============================
const chat = document.getElementById("chat");
const input = document.getElementById("acaoInput");

let stompClient = null;
const MESA_ID = 1;
const PERSONAGEM_ID = 1;

// ===============================
// FUNÇÕES DE UI
// ===============================
function adicionarMensagem(texto, classe) {
    const div = document.createElement("div");
    div.className = classe;
    div.innerText = texto;
    chat.appendChild(div);
    chat.scrollTop = chat.scrollHeight;
}

// ===============================
// WEBSOCKET
// ===============================
function conectarWebSocket() {
    const socket = new SockJS("http://localhost:8081/ws");
    stompClient = Stomp.over(socket);

    stompClient.connect({}, () => {
        console.log("✅ Conectado ao WebSocket");

        // Escuta mensagens da mesa
        stompClient.subscribe(`/topic/mesa/${MESA_ID}`, (mensagem) => {
            adicionarMensagem(mensagem.body, "msg-mestre");
        });
    }, (erro) => {
        console.error("❌ Erro no WebSocket", erro);
    });
}

// ===============================
// ENVIO DE AÇÃO (WEBSOCKET)
// ===============================
function enviarAcao() {
    const acao = input.value.trim();
    if (!acao) return;

    adicionarMensagem(acao, "msg-player");
    input.value = "";

    // Se WebSocket estiver conectado, usa ele
    if (stompClient && stompClient.connected) {
        stompClient.send(
            `/app/mesa/${MESA_ID}/acao`,
            {},
            JSON.stringify({
                personagemId: PERSONAGEM_ID,
                acao: acao
            })
        );
    } 
    // Fallback REST (segurança)
    else {
        enviarAcaoRest(acao);
    }
}

// ===============================
// FALLBACK REST (SEGURANÇA)
// ===============================
function enviarAcaoRest(acao) {
    fetch("http://localhost:8081/mestre/acao", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            mesaId: MESA_ID,
            personagemId: PERSONAGEM_ID,
            acao: acao
        })
    })
    .then(response => response.text())
    .then(resposta => {
        adicionarMensagem(resposta, "msg-mestre");
    })
    .catch(() => {
        adicionarMensagem("⚠️ Erro ao comunicar com o Mestre.", "msg-erro");
    });
}

// ===============================
// INICIALIZAÇÃO
// ===============================
document.addEventListener("DOMContentLoaded", () => {
    conectarWebSocket();
});
