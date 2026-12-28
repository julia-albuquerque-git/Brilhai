// ===============================
// PEGAR ID DA URL
// ===============================


function pegarIdProfissional() {


    let parametros = new URLSearchParams(

        window.location.search

    );



    return parametros.get("id");


}









// ===============================
// VOLTAR PARA HOME
// ===============================


function voltar() {


    window.location.href = "home.html";


}









// ===============================
// CARREGAR PROFISSIONAL
// ===============================


async function carregarProfissional() {



    let id = pegarIdProfissional();




    if (!id) {


        alert(

            "Profissional não encontrado"

        );


        voltar();


        return;


    }








    try {



        let resposta = await fetch(

            API + "/profissional/buscar-profissional/" + id

        );





        if (!resposta.ok) {



            throw new Error(

                "Erro ao buscar profissional"

            );



        }







        let profissional = await resposta.json();








        // ===============================
        // NOME
        // ===============================



        let nome = "Profissional";



        if (

            profissional.usuario &&

            profissional.usuario.nome

        ) {



            nome = profissional.usuario.nome;



        }









        document.getElementById(

            "nome-profissional"

        ).innerText = nome;










        // ===============================
        // DESCRIÇÃO
        // ===============================



        document.getElementById(

            "descricao-profissional"

        ).innerText =

            profissional.descricao ||

            "Serviço profissional";









        // ===============================
        // EXPERIÊNCIA
        // ===============================



        document.getElementById(

            "experiencia-profissional"

        ).innerText =



            profissional.experiencia ||

            "Experiência não informada";









        // ===============================
        // FORMAÇÃO
        // ===============================



        document.getElementById(

            "formacao-profissional"

        ).innerText =



            profissional.formacao ||

            "Formação não informada";









        // ===============================
        // NOTA
        // ===============================



        document.getElementById(

            "nota-profissional"

        ).innerText =



            profissional.notaMedia ||

            0;







    } catch (erro) {



        console.error(

            "Erro:",

            erro

        );



        alert(

            "Não foi possível carregar o profissional"

        );



    }


}









// ===============================
// INICIAR PÁGINA
// ===============================


carregarProfissional();