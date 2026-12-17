const URL_API = "http://localhost:8080/equipamentos";

export async function listarEquipamentos() {
  const resposta = await fetch(URL_API);

  if (!resposta.ok) {
    throw new Error("Erro ao listar equipamentos");
  }

  return resposta.json();
}

export async function cadastrarEquipamento(dados) {
  const resposta = await fetch(URL_API, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(dados),
  });

  if (!resposta.ok) {
    throw new Error("Erro ao cadastrar equipamento");
  }

  return resposta.json();
}
