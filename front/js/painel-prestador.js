// ===============================
// CARREGAR PAINEL
// ===============================


async function carregarPainel() {



    let id = localStorage.getItem(

        "profissionalId"

    );





    if (!id) {



        alert(

            "Prestador não encontrado"

        );



        return;


    }







    try {



        let resposta = await fetch(


            API + "/profissional/buscar-profissional/" + id


        );





        let profissional = await resposta.json();







        document.getElementById(

            "nomePrestador"

        ).innerText = profissional.usuario.nome;







        document.getElementById(

            "nota"

        ).innerText = profissional.notaMedia || 0;







        document.getElementById(

            "avaliacoes"

        ).innerText = profissional.totalAvaliacoes || 0;







        carregarServicos();



    }


    catch(erro) {



        console.error(

            erro

        );



    }



}









// ===============================
// CARREGAR SERVIÇOS
// ===============================


async function carregarServicos() {



    try {



        let resposta = await fetch(

            API + "/servico/listar-servico"

        );





        let servicos = await resposta.json();





        let container = document.getElementById(

            "servicos"

        );





        container.innerHTML = "";







        servicos.forEach(function(servico){





            let card = document.createElement(

                "div"

            );





            card.className =

            "service-card";







            card.innerHTML = `



                <h3>

                    ${servico.titulo}

                </h3>



                <p>

                    ${servico.descricao}

                </p>



                <p>

                    R$ ${servico.preco}

                </p>


            `;






            container.appendChild(card);




        });





    }

    catch(erro){



        console.error(

            erro

        );



    }



}









// ===============================
// NOVO SERVIÇO
// ===============================


function novoServico(){



    window.location.href =

    "cadastrar-servico.html";



}








carregarPainel();