// ===============================
// BUSCAR PROFISSIONAIS
// ===============================


async function buscarProfissionais() {



    let texto = document.getElementById(

        "pesquisa"

    ).value.toLowerCase();





    try {



        let resposta = await fetch(

            API + "/profissional/listar-profissional"

        );





        let profissionais = await resposta.json();





        let container = document.getElementById(

            "resultados"

        );





        container.innerHTML = "";









        profissionais.forEach(function(profissional) {



            let nome = "Profissional";





            if (

                profissional.usuario &&

                profissional.usuario.nome

            ) {



                nome = profissional.usuario.nome;



            }






            let descricao =

            profissional.descricao ||

            "Serviço profissional";









            if (

                texto &&

                !descricao.toLowerCase().includes(texto)

                &&

                !nome.toLowerCase().includes(texto)

            ) {



                return;



            }







            let card = document.createElement(

                "div"

            );





            card.className =

            "result-card";








            card.innerHTML = `



                <div class="result-image">


                    👤


                </div>





                <div class="result-info">


                    <h3>

                        ${nome}

                    </h3>



                    <p>

                        ${descricao}

                    </p>




                    <button

                        class="result-button"

                        onclick="abrirPerfil(${profissional.id})"

                    >

                        Ver perfil

                    </button>


                </div>



            `;






            container.appendChild(card);



        });








    }

    catch (erro) {



        console.error(

            erro

        );



    }



}









// ===============================
// FILTRO POR CATEGORIA
// ===============================


function buscarPorCategoria(categoria) {



    document.getElementById(

        "pesquisa"

    ).value = categoria;



    buscarProfissionais();



}








// ===============================
// ABRIR PERFIL
// ===============================


function abrirPerfil(id) {


    window.location.href =

    "profissional.html?id=" + id;



}









document.getElementById(

    "pesquisa"

).addEventListener(

    "keyup",

    buscarProfissionais

);

function irHome(){


    window.location.href =

        "home.html";


}







function irBusca(){


    window.location.href =

        "buscar.html";


}







function irChat(){


    window.location.href =

        "chat.html";


}







function irPerfil(){


    window.location.href =

        "perfil.html";


}





buscarProfissionais();