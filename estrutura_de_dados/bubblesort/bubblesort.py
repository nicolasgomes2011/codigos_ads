import os
PASTA = os.path.dirname(os.path.abspath(__file__))


def bubble_sort(lista):
	n = len(lista)
	for i in range(n):
		trocou = False
		for j in range (0, n - i - 1):
			if lista[j] > lista[j + 1]:
				lista[j], lista[j + 1] = lista[j + 1], lista[j]
				trocou = True
		if not trocou:
			break
	return listaJ
with open("palavras_desordenadas.txt", "r") as arq:
	palavras = arq.readlines()
for i in range(len(palavras)):
	palavras[i] = palavras[i].rstrip()

resultado = bubble_sort(palavras)


with open(os.path.join(PASTA, "palavras_ordenadas.txt"), "w", ) as arquivo:
	arquivo.write("\n".join(resultado) + "\n")


