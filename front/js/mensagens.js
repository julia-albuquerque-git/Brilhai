// ===============================
// VOLTAR
// ===============================

function voltar() {

    window.history.back();

}


// ===============================
// PEGAR USUÁRIO LOGADO
// ===============================

function pegarUsuarioId() {

    return Number(
        localStorage.getItem("usuarioId")
    );

}


// ===============================
// ABRIR CONVERSA
// ===============================

function abrirConversa(idConversa) {

    window.location.href =
        "chat.html?idConversa=" + idConversa;

}


// ===============================
// DESCOBRIR O OUTRO USUÁRIO
// ===============================

function pegarOutroUsuario(conversa, usuarioId) {

    if (
        conversa.usuario1 &&
        conversa.usuario1.id === usuarioId
    ) {

        return conversa.usuario2;

    }

    return conversa.usuario1;

}


// ===============================
// CARREGAR CONVERSAS
// ===============================

async function carregarConversas() {

    const usuarioId = pegarUsuarioId();

    const lista =
        document.getElementById(
            "listaConversas"
        );


    if (!usuarioId) {

        lista.innerHTML = `
            <p class="erro">
                Usuário não identificado.
            </p>
        `;

        return;
    }


    try {

        const resposta = await fetch(
            API + "/conversa/listar-conversa"
        );


        if (!resposta.ok) {

            throw new Error(
                "Erro ao buscar conversas."
            );

        }


        const conversas =
            await resposta.json();


        const minhasConversas =
            conversas.filter(
                conversa =>

                    conversa.usuario1?.id === usuarioId ||

                    conversa.usuario2?.id === usuarioId
            );


        lista.innerHTML = "";


        if (minhasConversas.length === 0) {

            lista.innerHTML = `
                <p class="sem-conversas">
                    Você ainda não possui conversas.
                </p>
            `;

            return;
        }


        minhasConversas.forEach(
            conversa => {

                const outroUsuario =
                    pegarOutroUsuario(
                        conversa,
                        usuarioId
                    );


                if (!outroUsuario) {
                    return;
                }


                const card =
                    document.createElement(
                        "div"
                    );


                card.className =
                    "conversa-card";


                card.onclick = function() {

                    abrirConversa(
                        conversa.id
                    );

                };


                card.innerHTML = `

                    <div class="conversa-avatar">
                        👤
                    </div>

                    <div class="conversa-info">

                        <div class="conversa-nome">
                            ${outroUsuario.nome || "Usuário"}
                        </div>

                        <div class="conversa-status">
                            Clique para abrir a conversa
                        </div>

                    </div>

                    <div class="conversa-arrow">
                        ›
                    </div>

                `;


                lista.appendChild(card);

            }
        );


    }
    catch (erro) {

        console.error(
            "Erro ao carregar conversas:",
            erro
        );


        lista.innerHTML = `
            <p class="erro">
                Não foi possível carregar suas conversas.
            </p>
        `;

    }

}


// ===============================
// INICIAR
// ===============================

document.addEventListener(
    "DOMContentLoaded",
    carregarConversas
);