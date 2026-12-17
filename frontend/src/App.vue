<script setup>
import { computed, onMounted, ref } from 'vue'
import { listarEquipamentos } from './services/equipamentoService'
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
        </tr>
      </thead>
      <tbody>
        <tr v-for="equipamento in equipamentosFiltrados" :key="equipamento.id">
          <td>{{ equipamento.nome }}</td>
          <td>{{ nomesTipo[equipamento.tipo] }}</td>
          <td>{{ formatarData(equipamento.dataInstalacao) }}</td>
          <td>
            <span class="status" :class="equipamento.status.toLowerCase()">
              {{ nomesStatus[equipamento.status] }}
            </span>
          </td>
        </tr>
      </tbody>
    </table>

    <p v-if="!erro && equipamentosFiltrados.length === 0">Nenhum equipamento encontrado.</p>
  </main>
</template>