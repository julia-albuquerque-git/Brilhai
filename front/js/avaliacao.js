// ===============================
// VARIÁVEL DA NOTA
// ===============================


let notaSelecionada = 0;









// ===============================
// SELECIONAR ESTRELA
// ===============================


function selecionarNota(nota) {



    notaSelecionada = nota;





    let estrelas = document.querySelectorAll(

        ".star"

    );







    estrelas.forEach(function(estrela, index){



        if(index < nota){


            estrela.classList.add(

                "active"

            );


        }

        else {


            estrela.classList.remove(

                "active"

            );


        }



    });



}









// ===============================
// PEGAR ID PROFISSIONAL
// ===============================


function pegarIdProfissional(){



    let parametros = new URLSearchParams(

        window.location.search

    );



    return parametros.get(

        "idProfissional"

    );



}









// ===============================
// ENVIAR AVALIAÇÃO
// ===============================


async function enviarAvaliacao(){





    let profissionalId = pegarIdProfissional();





    let comentario = document.getElementById(

        "comentario"

    ).value;








    if(notaSelecionada === 0){



        alert(

            "Selecione uma nota"

        );



        return;



    }









    let dados = {



        nota: notaSelecionada,



        comentario: comentario,



        profissionalId: profissionalId



    };









    try {



        let resposta = await fetch(


            API + "/avaliacao/cadastrar-avaliacao",


            {



                method:"POST",



                headers:{



                    "Content-Type":"application/json"



                },



                body:JSON.stringify(dados)



            }



        );









        if(resposta.ok){



            alert(

                "Avaliação enviada!"

            );



            window.history.back();



        }

        else {



            alert(

                "Erro ao enviar avaliação"

            );



        }






    }

    catch(erro){



        console.error(

            erro

        );



        alert(

            "Erro de conexão"

        );



    }




}