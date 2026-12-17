<script setup>
import { computed, onMounted, ref } from 'vue'
import { alterarStatus, excluirEquipamento, listarEquipamentos } from './services/equipamentoService'
import FormularioEquipamento from './components/FormularioEquipamento.vue'


const nomesStatus = {
  OPERACIONAL: 'Operacional',
  MANUTENCAO_NECESSARIA: 'Manutenção Necessária',
  CRITICO: 'Crítico',
}

const nomesTipo = {
  BOMBA: 'Bomba',
  PAINEL: 'Painel',
  TUBULACAO: 'Tubulação',
}

const equipamentos = ref([])
const busca = ref('')
const erro = ref('')

const equipamentosFiltrados = computed(() => {
  const termo = busca.value.trim().toLowerCase()
  return equipamentos.value.filter((equipamento) =>
    equipamento.nome.toLowerCase().includes(termo),
  )
})

function formatarData(data) {
  const [ano, mes, dia] = data.split('-')
  return `${dia}/${mes}/${ano}`
}

async function carregar() {
  try {
    erro.value = ''
    equipamentos.value = await listarEquipamentos()
  } catch {
    erro.value = 'Não foi possível carregar os equipamentos.'
  }
}
async function mudarStatus(id, status) {
  try {
    await alterarStatus(id, status)
    await carregar()
  } catch {
    erro.value = 'Não foi possível alterar o status.'
  }
}

async function excluir(equipamento) {
  if (!confirm(`Excluir "${equipamento.nome}"?`)) return

  try {
    await excluirEquipamento(equipamento.id)
    await carregar()
  } catch {
    erro.value = 'Não foi possível excluir o equipamento.'
  }
}
onMounted(carregar)
</script>

<template>
  <main>
    <h1>Lode Manutenções</h1>
    <FormularioEquipamento @salvo="carregar" />
    <p v-if="erro" class="erro">{{ erro }}</p>

    <input v-model="busca" type="search" placeholder="Buscar por nome..." aria-label="Buscar por nome" />

    <table>
      <thead>
        <tr>
          <th>Nome</th>
          <th>Tipo</th>
          <th>Instalação</th>
          <th>Status</th>
          <th>Ações</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="equipamento in equipamentosFiltrados" :key="equipamento.id">
          <td>{{ equipamento.nome }}</td>
          <td>{{ nomesTipo[equipamento.tipo] }}</td>
          <td>{{ formatarData(equipamento.dataInstalacao) }}</td>
          <td>
            <select class="status" :class="equipamento.status.toLowerCase()" :value="equipamento.status"
              :aria-label="`Status de ${equipamento.nome}`" @change="mudarStatus(equipamento.id, $event.target.value)">
              <option v-for="(nome, valor) in nomesStatus" :key="valor" :value="valor">
                {{ nome }}
              </option>
            </select>
          </td>
          <td>
            <button type="button" class="excluir" @click="excluir(equipamento)">Excluir</button>
          </td>
        </tr>
      </tbody>
    </table>

    <p v-if="!erro && equipamentosFiltrados.length === 0">Nenhum equipamento encontrado.</p>
  </main>
</template>