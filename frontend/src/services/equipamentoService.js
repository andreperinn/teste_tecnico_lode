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

export async function alterarStatus(id, status) {
  const resposta = await fetch(`${URL_API}/${id}/status`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ status }),
  });

  if (!resposta.ok) {
    throw new Error("Erro ao alterar status");
  }

  return resposta.json();
}

export async function excluirEquipamento(id) {
  const resposta = await fetch(`${URL_API}/${id}`, { method: "DELETE" });

  if (!resposta.ok) {
    throw new Error("Erro ao excluir equipamento");
  }
}
