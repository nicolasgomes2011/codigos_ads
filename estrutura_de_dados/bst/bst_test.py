from bst import BinarySearchTree

# Programa principal
arvore = BinarySearchTree()
while True:
    print("\n===== ÁRVORE BINÁRIA DE PESQUISA =====")
    print("1 - Inserir nodo")
    print("2 - Buscar nodo")
    print("3 - Percurso Preorder")
    print("4 - Percurso Inorder")
    print("5 - Percurso Postorder")
    print("0 - Sair")
    opcao = input("Escolha uma opção: ")
    if opcao == "1":
        valor = input("Informe a palavra/letra a inserir: ")
        arvore.inserir(valor)
    elif opcao == "2":
        valor = input("Informe o valor a pesquisar: ")
        if arvore.buscar(valor):
            print("Valor encontrado na árvore!")
        else:
            print("Valor não encontrado na árvore.")
    elif opcao == "3":
        print("\nPreorder:")
        arvore.preorder(arvore.raiz)
        print()
    elif opcao == "4":
        print("\nInorder:")
        arvore.inorder(arvore.raiz)
        print()
    elif opcao == "5":
        print("\nPostorder:")
        arvore.postorder(arvore.raiz)
        print()
    elif opcao == "0":
        print("Encerrando o programa.")
        break
    else:
        print("Opção inválida.")
