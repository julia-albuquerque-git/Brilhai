// ===============================
// BUSCAR USUÁRIO
// ===============================


async function carregarPerfil() {



    let id = localStorage.getItem(

        "usuarioId"

    );





    if (!id) {



        alert(

            "Usuário não encontrado"

        );



        return;



    }







    try {



        let resposta = await fetch(

            API + "/usuario/buscar-usuario/" + id

        );





        let usuario = await resposta.json();







        document.getElementById(

            "nome"

        ).value = usuario.nome;






        document.getElementById(

            "nome-titulo"

        ).innerText = usuario.nome;






        document.getElementById(

            "email"

        ).value = usuario.email;






        document.getElementById(

            "cpf"

        ).value = usuario.cpf;






        document.getElementById(

            "telefone"

        ).value = usuario.telefone;







    }

    catch (erro) {



        console.error(

            erro

        );



    }



}









// ===============================
// ATUALIZAR USUÁRIO
// ===============================


async function atualizarPerfil() {



    let id = localStorage.getItem(

        "usuarioId"

    );





    let dados = {



        nome:

        document.getElementById("nome").value,



        email:

        document.getElementById("email").value,



        telefone:

        document.getElementById("telefone").value



    };







    let resposta = await fetch(

        API + "/usuario/atualizar-usuario/" + id,

        {


            method: "PUT",



            headers: {


                "Content-Type": "application/json"


            },



            body: JSON.stringify(dados)



        }

    );







    if (resposta.ok) {



        alert(

            "Perfil atualizado!"

        );



    }

    else {



        alert(

            "Erro ao atualizar perfil"

        );



    }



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

        "chat.html";


}







function irPerfil(){


    window.location.href =

        "perfil.html";


}




carregarPerfil();