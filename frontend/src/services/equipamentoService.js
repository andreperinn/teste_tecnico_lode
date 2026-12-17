const URL_API = "http://localhost:8080/equipamentos";

export async function listarEquipamentos() {
  const resposta = await fetch(URL_API);

  if (!resposta.ok) {
    throw new Error("Erro ao listar equipamentos");
  }

  return resposta.json();
}
