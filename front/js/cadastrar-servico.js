// ===============================
// CADASTRAR SERVIÇO
// ===============================

async function cadastrarServico() {

    const titulo = document.getElementById("titulo").value.trim();

    const descricao = document.getElementById("descricao").value.trim();

    const preco = document.getElementById("preco").value;

    const categoria = document.getElementById("categoria").value;

    const usuarioId = Number(
        localStorage.getItem("usuarioId")
    );


    // ===============================
    // VALIDAÇÕES
    // ===============================

    if (!titulo) {

        alert("Digite o título do serviço.");

        return;
    }


    if (!descricao) {

        alert("Digite a descrição do serviço.");

        return;
    }


    if (!preco) {

        alert("Digite o preço do serviço.");

        return;
    }


    if (!categoria) {

        alert("Selecione uma categoria.");

        return;
    }


    if (!usuarioId) {

        alert("Usuário não identificado. Faça login novamente.");

        return;
    }


    try {

        // ===============================
        // BUSCAR USUÁRIO LOGADO
        // ===============================

        const respostaUsuario = await fetch(
            API + "/usuario/buscar-usuario/" + usuarioId
        );


        if (!respostaUsuario.ok) {

            throw new Error(
                "Não foi possível buscar o usuário."
            );

        }


        const usuario = await respostaUsuario.json();


        // ===============================
        // VERIFICAR PROFISSIONAL
        // ===============================

        if (!usuario.profissional) {

            alert(
                "Este usuário ainda não possui um perfil profissional."
            );

            return;
        }


        const profissionalId =
            usuario.profissional.id;


        // ===============================
        // MONTAR SERVIÇO
        // ===============================

        const dados = {

            titulo: titulo,

            descricao: descricao,

            preco: Number(preco),

            ativo: true,

            profissional: {

                id: profissionalId

            },

            categoria: {

                id: Number(categoria)

            }

        };


        console.log(
            "Dados enviados:",
            dados
        );


        // ===============================
        // ENVIAR PARA API
        // ===============================

        const resposta = await fetch(

            API + "/servico/cadastrar-servico",

            {

                method: "POST",

                headers: {

                    "Content-Type":
                        "application/json"

                },

                body: JSON.stringify(dados)

            }

        );


        // ===============================
        // SUCESSO
        // ===============================

        if (resposta.ok) {

            alert(
                "Serviço cadastrado com sucesso!"
            );


            window.location.href =
                "meus-servicos.html";


        }
        else {

            const erro =
                await resposta.text();


            console.error(
                "Erro retornado pela API:",
                erro
            );


            alert(
                "Erro ao cadastrar serviço."
            );

        }


    }
    catch (erro) {

        console.error(
            "Erro ao cadastrar serviço:",
            erro
        );


        alert(
            "Erro de conexão com servidor."
        );

    }

}