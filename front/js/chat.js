// ===============================
// PEGAR ID DA CONVERSA
// ===============================

function pegarIdConversa() {

    const parametros =
        new URLSearchParams(
            window.location.search
        );

    return parametros.get(
        "idConversa"
    );

}


// ===============================
// PEGAR ID DO USUÁRIO
// ===============================

function pegarUsuarioId() {

    return Number(
        localStorage.getItem("usuarioId")
    );

}


// ===============================
// VOLTAR
// ===============================

function voltar() {

    window.history.back();

}


// ===============================
// CARREGAR NOME DO OUTRO USUÁRIO
// ===============================

async function carregarNomeUsuario() {

    const idConversa =
        pegarIdConversa();

    const usuarioId =
        pegarUsuarioId();


    try {

        const resposta =
            await fetch(
                API +
                "/conversa/buscar-conversa/" +
                idConversa
            );


        if (!resposta.ok) {

            throw new Error(
                "Erro ao buscar conversa."
            );

        }


        const conversa =
            await resposta.json();


        let outroUsuario;


        if (
            conversa.usuario1?.id === usuarioId
        ) {

            outroUsuario =
                conversa.usuario2;

        }
        else {

            outroUsuario =
                conversa.usuario1;

        }


        if (outroUsuario) {

            document.getElementById(
                "nomeUsuario"
            ).innerText =
                outroUsuario.nome ||
                "Usuário";

        }

    }
    catch (erro) {

        console.error(
            "Erro ao carregar usuário:",
            erro
        );

    }

}


// ===============================
// CARREGAR MENSAGENS
// ===============================

async function carregarMensagens() {

    const idConversa =
        pegarIdConversa();


    const usuarioId =
        pegarUsuarioId();


    const container =
        document.getElementById(
            "mensagens"
        );


    if (!idConversa) {

        container.innerHTML = `
            <p>
                Conversa não encontrada.
            </p>
        `;

        return;
    }


    try {

        const resposta =
            await fetch(
                API +
                "/mensagem/listar-mensagem"
            );


        if (!resposta.ok) {

            throw new Error(
                "Erro ao buscar mensagens."
            );

        }


        const todasMensagens =
            await resposta.json();


        const mensagens =
            todasMensagens.filter(
                mensagem =>
                    mensagem.conversa?.id ===
                    Number(idConversa)
            );


        container.innerHTML = "";


        mensagens.sort(
            (a, b) =>
                new Date(a.createdAt) -
                new Date(b.createdAt)
        );


        mensagens.forEach(
            mensagem => {

                const div =
                    document.createElement(
                        "div"
                    );


                const souEu =
                    mensagem.remetente?.id ===
                    usuarioId;


                div.className =
                    souEu
                        ? "message sent"
                        : "message received";


                div.innerText =
                    mensagem.conteudo;


                container.appendChild(
                    div
                );

            }
        );


        container.scrollTop =
            container.scrollHeight;

    }
    catch (erro) {

        console.error(
            "Erro ao carregar mensagens:",
            erro
        );

        container.innerHTML = `
            <p>
                Erro ao carregar mensagens.
            </p>
        `;

    }

}


// ===============================
// ENVIAR MENSAGEM
// ===============================

async function enviarMensagem() {

    const input =
        document.getElementById(
            "textoMensagem"
        );


    const texto =
        input.value.trim();


    if (!texto) {
        return;
    }


    const idConversa =
        pegarIdConversa();


    const usuarioId =
        pegarUsuarioId();


    if (!idConversa || !usuarioId) {

        alert(
            "Não foi possível identificar a conversa ou o usuário."
        );

        return;
    }


    const mensagem = {

        conteudo: texto,

        lida: false,

        conversa: {
            id: Number(idConversa)
        },

        remetente: {
            id: usuarioId
        }

    };


    try {

        const resposta =
            await fetch(
                API +
                "/mensagem/cadastrar-mensagem",
                {

                    method: "POST",

                    headers: {
                        "Content-Type":
                            "application/json"
                    },

                    body:
                        JSON.stringify(
                            mensagem
                        )

                }
            );


        if (!resposta.ok) {

            const erro =
                await resposta.text();

            console.error(
                "Erro da API:",
                erro
            );

            throw new Error(
                "Não foi possível enviar a mensagem."
            );

        }


        input.value = "";


        await carregarMensagens();

    }
    catch (erro) {

        console.error(
            "Erro ao enviar mensagem:",
            erro
        );

        alert(
            "Não foi possível enviar a mensagem."
        );

    }

}


// ===============================
// ENTER ENVIA A MENSAGEM
// ===============================

document
    .getElementById("textoMensagem")
    .addEventListener(
        "keydown",
        function(event) {

            if (
                event.key === "Enter"
            ) {

                enviarMensagem();

            }

        }
    );


// ===============================
// INICIAR CHAT
// ===============================

document.addEventListener(
    "DOMContentLoaded",
    function() {

        carregarNomeUsuario();

        carregarMensagens();

    }
);