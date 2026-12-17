<script setup>
import { onMounted, ref } from 'vue'
import { listarEquipamentos } from './services/equipamentoService'

const equipamentos = ref([])
const erro = ref('')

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

    <p v-if="erro">{{ erro }}</p>

    <ul>
      <li v-for="equipamento in equipamentos" :key="equipamento.id">
        {{ equipamento.nome }} - {{ equipamento.status }}
      </li>
    </ul>
  </main>
</template>