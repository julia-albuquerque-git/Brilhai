// ========================================
// PEGAR ID DO USUÁRIO
// ========================================

function pegarUsuarioId() {

    return Number(
        localStorage.getItem("usuarioId")
    );

}


// ========================================
// VOLTAR
// ========================================

function voltar() {

    window.history.back();

}


// ========================================
// IR PARA CADASTRO
// ========================================

function cadastrarServico() {

    window.location.href =
        "cadastrar-servico.html";

}


// ========================================
// FORMATAR PREÇO
// ========================================

function formatarPreco(preco) {

    return Number(preco || 0).toLocaleString(
        "pt-BR",
        {
            style: "currency",
            currency: "BRL"
        }
    );

}


// ========================================
// FORMATAR DATA
// ========================================

function formatarData(data) {

    if (!data) {
        return "";
    }

    const dataFormatada =
        new Date(data);

    if (isNaN(dataFormatada)) {
        return "";
    }

    return dataFormatada.toLocaleDateString(
        "pt-BR"
    );

}


// ========================================
// CARREGAR PROFISSIONAL DO USUÁRIO
// ========================================

async function carregarProfissional() {

    const usuarioId =
        pegarUsuarioId();

    if (!usuarioId) {

        throw new Error(
            "Usuário não identificado."
        );

    }


    const resposta =
        await fetch(
            API +
            "/usuario/buscar-usuario/" +
            usuarioId
        );


    if (!resposta.ok) {

        throw new Error(
            "Não foi possível buscar o usuário."
        );

    }


    const usuario =
        await resposta.json();


    if (!usuario.profissional) {

        throw new Error(
            "Este usuário não possui perfil profissional."
        );

    }


    return usuario.profissional;

}


// ========================================
// CARREGAR SERVIÇOS
// ========================================

async function carregarServicos() {

    const lista =
        document.getElementById(
            "listaServicos"
        );


    try {

        const profissional =
            await carregarProfissional();


        const resposta =
            await fetch(
                API +
                "/servico/listar-servico"
            );


        if (!resposta.ok) {

            throw new Error(
                "Não foi possível buscar os serviços."
            );

        }


        const servicos =
            await resposta.json();


        // Filtra somente os serviços
        // do profissional logado

        const meusServicos =
            servicos.filter(
                servico =>
                    servico.profissional?.id ===
                    profissional.id
            );


        lista.innerHTML = "";


        if (meusServicos.length === 0) {

            lista.innerHTML = `

                <div class="sem-servicos">

                    <p>
                        Você ainda não cadastrou nenhum serviço.
                    </p>

                </div>

            `;

            return;
        }


        meusServicos.forEach(
            servico => {

                const card =
                    document.createElement(
                        "article"
                    );


                card.className =
                    "servico-card";


                const statusClass =
                    servico.ativo
                        ? "status-ativo"
                        : "status-inativo";


                const statusTexto =
                    servico.ativo
                        ? "Ativo"
                        : "Inativo";


                card.innerHTML = `

                    <div class="servico-topo">

                        <h2 class="servico-titulo">
                            ${servico.titulo || "Sem título"}
                        </h2>

                        <span
                            class="servico-status ${statusClass}"
                        >
                            ${statusTexto}
                        </span>

                    </div>


                    <p class="servico-descricao">
                        ${
                            servico.descricao ||
                            "Sem descrição."
                        }
                    </p>


                    <p class="servico-preco">
                        ${formatarPreco(servico.preco)}
                    </p>


                    <p class="servico-data">
                        ${
                            servico.createdAt
                                ? "Criado em " +
                                  formatarData(
                                      servico.createdAt
                                  )
                                : ""
                        }
                    </p>


                    <div class="servico-acoes">

                        <button
                            class="botao-editar"
                            onclick="editarServico(${servico.id})"
                        >
                            Editar
                        </button>

                        <button
                            class="botao-excluir"
                            onclick="excluirServico(${servico.id})"
                        >
                            Excluir
                        </button>

                    </div>

                `;


                lista.appendChild(card);

            }
        );


    }
    catch (erro) {

        console.error(
            "Erro ao carregar serviços:",
            erro
        );


        lista.innerHTML = `

            <div class="erro">

                <p>
                    ${erro.message}
                </p>

            </div>

        `;

    }

}


// ========================================
// EDITAR SERVIÇO
// ========================================

function editarServico(id) {

    window.location.href =
        "cadastrar-servico.html?id=" +
        id;

}


// ========================================
// EXCLUIR SERVIÇO
// ========================================

async function excluirServico(id) {

    const confirmar =
        confirm(
            "Tem certeza que deseja excluir este serviço?"
        );


    if (!confirmar) {
        return;
    }


    try {

        const resposta =
            await fetch(
                API +
                "/servico/deletar-servico/" +
                id,
                {
                    method: "DELETE"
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
                "Não foi possível excluir o serviço."
            );

        }


        alert(
            "Serviço excluído com sucesso!"
        );


        carregarServicos();

    }
    catch (erro) {

        console.error(
            "Erro ao excluir:",
            erro
        );


        alert(
            erro.message
        );

    }

}


// ========================================
// INICIAR
// ========================================

document.addEventListener(
    "DOMContentLoaded",
    carregarServicos
);