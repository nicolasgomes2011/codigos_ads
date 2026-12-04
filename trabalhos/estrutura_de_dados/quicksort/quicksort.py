import random
import os
#array = [1,25,3, 5,2,9,10,12,15,-1,-15, 5]

PASTA = os.path.dirname(os.path.abspath(__file__))


def quicksort(array):
    
    if len(array) <= 1:
        return array
    
    pivot = array[random.randint(0, len(array) - 1)]
    menor_que_pivot = [x for x in array if x < pivot]
    igual_ao_pivot = [x for x in array if x == pivot]
    maior_que_o_pivot = [x for x in array if x > pivot]
    
    return quicksort(menor_que_pivot) + igual_ao_pivot + quicksort(maior_que_o_pivot)



with open(os.path.join(PASTA, "palavras_desordenadas.txt")) as arquivo:
    array = [linha.strip() for linha in arquivo if linha.strip()]

ordenadas = quicksort(array)

with open(os.path.join(PASTA, "palavras_ordenadas.txt"), "w", ) as arquivo:
    arquivo.write("\n".join(ordenadas) + "\n")

print(len(ordenadas), "palavras ordenadas em palavras_ordenadas.txt")
