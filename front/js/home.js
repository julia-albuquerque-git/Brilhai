document.addEventListener(
    "DOMContentLoaded",
    function(){


        carregarUsuario();


        carregarProfissionais();


        carregarServicos();

        verificarProfissional();


    }
);






function carregarUsuario(){


    let usuario = 
        JSON.parse(
            localStorage.getItem("usuario")
        );



    if(usuario){


        document.getElementById(
            "nomeUsuario"
        ).innerText = usuario.nome;


    }


}









async function carregarProfissionais(){


    let lista = 
        document.getElementById(
            "profissionais"
        );



    lista.innerHTML =
        "Carregando profissionais...";



    try{


        let resposta = await fetch(

            API + "/profissional/listar-profissional"

        );



        let profissionais =
            await resposta.json();



        lista.innerHTML = "";




        profissionais.forEach(

            profissional => {



                lista.innerHTML += `


                    <div class="professional-card">


                        <h3>

                            ${profissional.usuario.nome}

                        </h3>



                        <p>

                            ${profissional.descricao}

                        </p>



                        <p>

                            ⭐ ${profissional.notaMedia}

                        </p>



                        <button

                            onclick="verPerfil(${profissional.id})"

                        >

                            Ver perfil

                        </button>


                    </div>


                `;


            }

        );


    }


    catch(error){


        console.log(error);


        lista.innerHTML =
            "Erro ao carregar profissionais";


    }


}









async function carregarServicos(){


    let lista = 
        document.getElementById(
            "servicos"
        );



    lista.innerHTML =
        "Carregando serviços...";



    try{


        let resposta = await fetch(

            API + "/servico/listar-servico"

        );



        let servicos =
            await resposta.json();




        lista.innerHTML = "";




        servicos.forEach(

            servico => {



                lista.innerHTML += `


                    <div class="service-card">


                        <h3>

                            ${servico.titulo}

                        </h3>


                    </div>


                `;


            }

        );


    }


    catch(error){


        console.log(error);



        lista.innerHTML =
            "Erro ao carregar serviços";


    }


}









function verPerfil(id){


    window.location.href =

        "profissional.html?id=" + id;


}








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

        "mensagens.html";


}






function irPerfil(){


    window.location.href =

        "perfil.html";


}

// ===============================
// VERIFICAR SE É PROFISSIONAL
// ===============================

async function verificarProfissional(){

    const usuarioId =
        localStorage.getItem("usuarioId");


    const area =
        document.getElementById(
            "areaProfissional"
        );


    if(
        !usuarioId ||
        !area
    ){

        return;

    }


    try{

        const resposta =
            await fetch(

                API +
                "/usuario/buscar-usuario/" +
                usuarioId

            );


        if(!resposta.ok){

            throw new Error(
                "Erro ao buscar usuário"
            );

        }


        const usuario =
            await resposta.json();


        // ===============================
        // É PROFISSIONAL
        // ===============================

        if(
            usuario.profissional
        ){

            area.style.display =
                "block";

        }


        // ===============================
        // É CLIENTE
        // ===============================

        else{

            area.style.display =
                "none";

        }

    }


    catch(error){

        console.error(
            "Erro ao verificar profissional:",
            error
        );


        area.style.display =
            "none";

    }

}


// ===============================
// IR PARA MEUS SERVIÇOS
// ===============================

function irMeusServicos(){

    window.location.href =
        "meus-servicos.html";

}


// ===============================
// IR PARA CADASTRAR SERVIÇO
// ===============================

function irCadastrarServico(){

    window.location.href =
        "cadastrar-servico.html";

}