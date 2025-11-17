#!/bin/bash

# Script para executar o Sistema de Biblioteca Java usando Docker

echo "🚀 Construindo a imagem Docker do Sistema de Biblioteca..."
docker build -t biblioteca-sistema .

if [ $? -eq 0 ]; then
    echo "✅ Imagem construída com sucesso!"
    echo ""
    echo "📚 Executando o Sistema de Biblioteca..."
    echo "================================================"
    
    # Executar o container e capturar o nome para copiar os arquivos
    CONTAINER_ID=$(docker run -d biblioteca-sistema)
    
    # Aguardar o container terminar
    docker wait $CONTAINER_ID
    
    # Mostrar os logs
    docker logs $CONTAINER_ID
    
    echo ""
    echo "📄 Copiando arquivos de resultado..."
    
    # Copiar os arquivos gerados
    docker cp $CONTAINER_ID:/app/emprestimos_sucesso.txt .
    docker cp $CONTAINER_ID:/app/emprestimos_falha.txt .
    
    # Limpar o container
    docker rm $CONTAINER_ID
    
    echo ""
    echo "✅ Arquivos gerados:"
    echo "- emprestimos_sucesso.txt"
    echo "- emprestimos_falha.txt"
    echo ""
    echo "📊 Conteúdo dos arquivos:"
    echo ""
    echo "=== EMPRÉSTIMOS DE SUCESSO ==="
    cat emprestimos_sucesso.txt
    echo ""
    echo "=== EMPRÉSTIMOS COM FALHA ==="
    cat emprestimos_falha.txt
    
else
    echo "❌ Erro ao construir a imagem Docker!"
    exit 1
fi