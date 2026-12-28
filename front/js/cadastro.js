// ===============================
// CADASTRAR USUÁRIO
// ===============================



async function cadastrarUsuario() {



    let nome = document.getElementById(

        "nome"

    ).value;




    let email = document.getElementById(

        "email"

    ).value;





    let cpf = document.getElementById(

        "cpf"

    ).value;





    let telefone = document.getElementById(

        "telefone"

    ).value;





    let senha = document.getElementById(

        "senha"

    ).value;





    let confirmarSenha = document.getElementById(

        "confirmarSenha"

    ).value;









    if (senha !== confirmarSenha) {


        alert(

            "As senhas não coincidem"

        );


        return;


    }









    try {



        let resposta = await fetch(

            API + "/usuario/cadastrar-usuario",

            {


                method: "POST",


                headers: {


                    "Content-Type": "application/json"


                },



                body: JSON.stringify({


                    nome: nome,


                    email: email,


                    senha: senha,


                    telefone: telefone,


                    cpf: cpf,


                    ativo: true



                })



            }


        );







        if (resposta.ok) {



            alert(

                "Cadastro realizado com sucesso!"

            );



            window.location.href = "../index.html";



        }

        else {



            alert(

                "Erro ao cadastrar usuário"

            );


        }







    } catch (erro) {



        console.error(

            "Erro:",

            erro

        );



        alert(

            "Erro de conexão com servidor"

        );



    }



}