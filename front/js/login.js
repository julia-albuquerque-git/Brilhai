async function login(){


    let cpf = document.getElementById("cpf").value;


    let senha = document.getElementById("senha").value;




    try {



        let resposta = await fetch(


            API + "/auth/login",


            {


                method:"POST",


                headers:{


                    "Content-Type":"application/json"


                },



                body:JSON.stringify({


                    cpf: cpf,


                    senha: senha


                })



            }


        );






        let dados = await resposta.json();







        if (resposta.ok) {

            localStorage.setItem(
                "usuario",
                JSON.stringify(dados)
            );

            localStorage.setItem(
                "usuarioId",
                dados.id
            );

            alert("Login realizado!");

            window.location.href = "pages/home.html";
        }


        else {



            alert(

                "CPF ou senha incorretos"

            );



        }





    }


    catch(erro){



        console.error(

            erro

        );



        alert(

            "Erro ao conectar com servidor"

        );



    }



}