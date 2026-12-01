from nodo import Nodo

# classe da BST. Contém referência para o nodo raiz
class BinarySearchTree:
    # cria nova árvore, sem raiz
    def __init__(self):
        self.raiz = None

    # Inserção de um novo nodo na BST
    def inserir(self, valor):
        novo = Nodo(valor)
        # Caso a árvore esteja vazia
        if self.raiz is None:
            self.raiz = novo
            print("Nodo inserido como raiz.")
            return
        atual = self.raiz
        while True:
            # Novo valor é menor: segue para a esquerda
            if valor.casefold() < atual.valor.casefold():
                if atual.esquerda is None:
                    atual.esquerda = novo
                    print("Nodo inserido com sucesso.")
                    return
                else:
                    atual = atual.esquerda
            # Novo valor é maior: segue para a direita
            elif valor.casefold() > atual.valor.casefold():
                if atual.direita is None:
                    atual.direita = novo
                    print("Nodo inserido com sucesso.")
                    return
                else:
                    atual = atual.direita
            # Valor já existe na árvore
            else:
                print("Este valor já existe na árvore.")
                return

    # Busca de um valor na BST
    def buscar(self, valor):
        atual = self.raiz
        while atual is not None:
            if valor.casefold() == atual.valor.casefold():
                return True
            elif valor.casefold() < atual.valor.casefold():
                atual = atual.esquerda
            else:
                atual = atual.direita
        return False

    # Percurso Preorder: Raiz, Esquerda Pre, Direita Pre
    def preorder(self, nodo):
        if nodo is not None:
            print(nodo.valor, end=" ")
            self.preorder(nodo.esquerda)
            self.preorder(nodo.direita)

    # Percurso Inorder: Esquerda In, Raiz, Direita In
    def inorder(self, nodo):
        if nodo is not None:
            self.inorder(nodo.esquerda)
            print(nodo.valor, end=" ")
            self.inorder(nodo.direita)

    # Percurso Postorder: Esquerda Post, Direita Post, Raiz
    def postorder(self, nodo):
        if nodo is not None:
            self.postorder(nodo.esquerda)
            self.postorder(nodo.direita)
            print(nodo.valor, end=" ")
