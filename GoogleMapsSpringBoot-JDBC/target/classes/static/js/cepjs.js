let cep = document.querySelector('#cep');
let rua = document.querySelector('#rua');
let bairro = document.querySelector('#bairro');
let cidade = document.querySelector('#cidade');
let estado = document.querySelector('#estado');


cep.addEventListener('blur', function(e) {
	let cep = e.target.value;
	let script = document.createElement('script');
	script.src = 'https://viacep.com.br/ws/' + cep + '/json/?callback=popularForm';
	document.body.appendChild(script);
});

function popularForm(resposta) {

	if ("erro" in resposta) {
		alert('CEP Não Encontrado!!!');
		return;
	}

	console.log(resposta);
	rua.value = resposta.logradouro;
	bairro.value = resposta.bairro;
	cidade.value = resposta.localidade;
	estado.value = resposta.uf;

}





/*Método para Criar URL Google Maps */
function ricciOnblur() {

var vir = ",";	
var ruaInformadoHtml = document.getElementById("rua").value;
var numRuaInformadoHtml = document.getElementById("numEnd").value;
var bairroInformadoHtml = document.getElementById("bairro").value;
var cidadeInformadoHtml = document.getElementById("cidade").value;
var estadoInformadoHtml = document.getElementById("estado").value;
var url = 'https://www.google.com/maps/search/?api=1&query=';
var urlGoogleFinal = url+ruaInformadoHtml+vir+ numRuaInformadoHtml+vir+bairroInformadoHtml+vir+cidadeInformadoHtml+vir+estadoInformadoHtml;
console.log("Ricci JS: "+urlGoogleFinal);
document.getElementById("urlEnd").value = urlGoogleFinal;

}


function abrirGoogleMaps() {
            var url = document.getElementById("urlEnd").value;
            if (url) {
                // Adiciona http:// se não estiver presente
                if (!/^https?:\/\//i.test(url)) {
                    url = 'http://' + url;
                }
                window.open(url, '_blank');
            } else {
                alert("Por favor, insira um URL.");
            }
        }

function abrirGoogleMapsIndex(){
document.querySelectorAll('.abrir-url').forEach(button => {
    button.addEventListener('click', function() {
        // Seleciona a célula <td> que contém a URL
        const urlCell = this.parentNode.previousElementSibling;
        const url = urlCell.textContent; // Obtém o texto da célula

        // Abre a URL em uma nova guia
        window.open(url, '_blank');
    });
});
}

//Criado dia 04/08/2024 para validar a quantidade de caracteres digitado no campo CEP
function ricciOnBlurCaracteres(){
  //Pega o valor HTML campo "cep" e grava na constante cepHtmlOnblur
  var cepHtmlOnblur = document.getElementById("cep").value;
if (cepHtmlOnblur.length < 8) {
         alert("O Campo CEP é formado por 08 Caracteres, Favor Digitar novamente!!")
}

// Chame a função myAweSomeApi para executá-la
myAweSomeApi();

}


//API REST da awesomeapi para busca de CEP e Cotações de Moedas - Base de CEP IBGE
//https://cep.awesomeapi.com.br/json/05801050
async function myAweSomeApi() {
    async function getCepData(cep) {
        const url = `https://cep.awesomeapi.com.br/json/${cep}`;
        //console.log('Dados CEP:', cep);

        try {
            const response = await fetch(url);
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            const data = await response.json();
            
            // Gravando as tags do objeto JSON numa variável
            const cepData = {
                cep: data.cep,
                address_type: data.address_type,
                address_name: data.address_name,
                address: data.address,
                state: data.state,
                district: data.district,
                lat: data.lat,
                lng: data.lng,
                city: data.city,
                city_ibge: data.city_ibge,
                ddd: data.ddd
            };

            document.getElementById("latitudeAwesomeapi").value = data.lat;
            document.getElementById("longitudeAwesomeapi").value = data.lng;

            return cepData;
        } catch (error) {
            console.error('Erro ao buscar dados do CEP:', error);
            return null;
        }
    }

    // Use a variável cepRicci aqui para chamar a função getCepData
    //const cepRicci = '05801050'; // Substitua pelo valor adequado
    var cepRicci = document.getElementById("cep").value;
    const cepData = await getCepData(cepRicci);
    if (cepData) {
        console.log('Dados do CEP:', cepData);
    } else {
        console.log('Não foi possível obter os dados do CEP.');
    }
}
// Chame a função myAweSomeApi para executá-la
//myAweSomeApi();

