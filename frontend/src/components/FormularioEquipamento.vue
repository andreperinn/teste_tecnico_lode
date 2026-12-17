<script setup>
import { ref } from 'vue'
import { cadastrarEquipamento } from '../services/equipamentoService'

const emit = defineEmits(['salvo'])

function formularioVazio() {
    return { nome: '', tipo: 'BOMBA', dataInstalacao: '', status: 'OPERACIONAL' }
}

const formulario = ref(formularioVazio())
const erro = ref('')
const salvando = ref(false)

async function salvar() {
    try {
        erro.value = ''
        salvando.value = true
        await cadastrarEquipamento(formulario.value)
        formulario.value = formularioVazio()
        emit('salvo')
    } catch {
        erro.value = 'Não foi possível salvar. Confira os campos e tente de novo.'
    } finally {
        salvando.value = false
    }
}
</script>

<template>
    <form @submit.prevent="salvar">
        <h2>Novo equipamento</h2>

        <label>
            Nome
            <input v-model="formulario.nome" required />
        </label>

        <label>
            Tipo
            <select v-model="formulario.tipo">
                <option value="BOMBA">Bomba</option>
                <option value="PAINEL">Painel</option>
                <option value="TUBULACAO">Tubulação</option>
            </select>
        </label>

        <label>
            Data de instalação
            <input v-model="formulario.dataInstalacao" type="date" required />
        </label>

        <label>
            Status
            <select v-model="formulario.status">
                <option value="OPERACIONAL">Operacional</option>
                <option value="MANUTENCAO_NECESSARIA">Manutenção Necessária</option>
                <option value="CRITICO">Crítico</option>
            </select>
        </label>

        <p v-if="erro" class="erro">{{ erro }}</p>

        <button type="submit" :disabled="salvando">Cadastrar</button>
    </form>
</template>