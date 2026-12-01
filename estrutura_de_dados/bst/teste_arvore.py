
class Nodo:
    def __init__(self, valor):
        self.valor = valor
        self.esquerda = None
        self.direita = None


class ArvoreBinaria:
    def __init__(self):
        self.raiz = None

    def inserir(self, valor, pai=None, lado=None):
        novo = Nodo(valor)

        # Caso a árvore esteja vazia
        if self.raiz is None:
            self.raiz = novo
            print("Nodo inserido como raiz.")
            return

        # Localiza o nodo que será o pai
        nodo_pai = self.buscar(self.raiz, pai)

        if nodo_pai is None:
            print("Nodo pai não encontrado.")
            return

        # Inserção à esquerda
        if lado == "E":
            if nodo_pai.esquerda is None:
                nodo_pai.esquerda = novo
            else:
                novo.esquerda = nodo_pai.esquerda
                nodo_pai.esquerda = novo

        # Inserção à direita
        elif lado == "D":
            if nodo_pai.direita is None:
                nodo_pai.direita = novo
            else:
                novo.esquerda = nodo_pai.direita
                nodo_pai.direita = novo

        print("Nodo inserido com sucesso.")

    def buscar(self, nodo, valor):
        if nodo is None:
            return None

        if nodo.valor == valor:
            return nodo

        resultado = self.buscar(nodo.esquerda, valor)

        if resultado is not None:
            return resultado

        return self.buscar(nodo.direita, valor)

    # Percurso Preorder: Raiz, Esquerda, Direita
    def preorder(self, nodo):
        if nodo is not None:
            print(nodo.valor, end=" ")
            self.preorder(nodo.esquerda)
            self.preorder(nodo.direita)

    # Percurso Inorder: Esquerda, Raiz, Direita
    def inorder(self, nodo):
        if nodo is not None:
            self.inorder(nodo.esquerda)
            print(nodo.valor, end=" ")
            self.inorder(nodo.direita)

    # Percurso Postorder: Esquerda, Direita, Raiz
    def postorder(self, nodo):
        if nodo is not None:
            self.postorder(nodo.esquerda)
            self.postorder(nodo.direita)
            print(nodo.valor, end=" ")


# Programa principal

arvore = ArvoreBinaria()

while True:
    print("\n===== ÁRVORE BINÁRIA =====")
    print("1 - Inserir nodo")
    print("2 - Percurso Preorder")
    print("3 - Percurso Inorder")
    print("4 - Percurso Postorder")
    print("0 - Sair")

    opcao = input("Escolha uma opção: ")

    if opcao == "1":

        valor = input("Informe a palavra/letra do novo nodo: ")

        if arvore.raiz is None:
            arvore.inserir(valor)

        else:
            pai = input("Informe o valor do nodo pai: ")

            lado = input(
                "Inserir à esquerda (E) ou à direita (D)? "
            ).upper()

            if lado in ["E", "D"]:
                arvore.inserir(valor, pai, lado)
            else:
                print("Lado inválido.")

    elif opcao == "2":
        print("\nPreorder:")
        arvore.preorder(arvore.raiz)
        print()

    elif opcao == "3":
        print("\nInorder:")
        arvore.inorder(arvore.raiz)
        print()

    elif opcao == "4":
        print("\nPostorder:")
        arvore.postorder(arvore.raiz)
        print()

    elif opcao == "0":
        print("Encerrando o programa.")
        break

    else:
        print("Opção inválida.")
