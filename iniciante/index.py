def processar_vendas(filename='vendas.txt', output_filename='relatorio_final.txt'):
    """
    Lê o arquivo vendas.txt, agrega os dados por produto e 
    gera o arquivo relatorio_final.txt com o relatório formatado.
    """
    
    produtos = {}
    
    try:
        with open(filename, 'r', encoding='utf-8') as arquivo:
            for linha in arquivo:
                linha = linha.strip()
                
                if linha:

                    partes = linha.split(',')
                    
                    if len(partes) == 3:
                        produto = partes[0].strip()
                        preco = float(partes[1].strip())
                        quantidade = int(partes[2].strip())
                        

                        total_venda = preco * quantidade
                        

                        if produto not in produtos:
                            produtos[produto] = {
                                'quantidade_total': 0,
                                'receita_total': 0.0
                            }
                        
                        produtos[produto]['quantidade_total'] += quantidade
                        produtos[produto]['receita_total'] += total_venda
        

        gerar_relatorio(produtos, output_filename)
        print("Relatório gerado com sucesso em 'relatorio_final.txt'")
        
    except FileNotFoundError:
        print(f"Erro: Arquivo {filename} não encontrado!")
    except Exception as e:
        print(f"Erro ao processar o arquivo: {e}")

def gerar_relatorio(produtos, output_filename='relatorio_final.txt'):
    """
    Gera o arquivo relatorio_final.txt com os dados agregados.
    
    Args:
        produtos (dict): Dicionário com os dados agregados por produto
    """
    
    with open(output_filename, 'w', encoding='utf-8') as arquivo:
        for produto, dados in produtos.items():
            arquivo.write(f"Produto: {produto}\n")
            arquivo.write(f"  Quantidade Vendida: {dados['quantidade_total']}\n")
            arquivo.write(f"  Receita Total: {dados['receita_total']:.2f}\n")
            arquivo.write("\n")

def main():
    """Função principal do programa"""
    print("=== Agregador de Vendas ===")
    print("Processando arquivo vendas.txt...")
    processar_vendas()

if __name__ == "__main__":
    main()