from collections import deque
from typing import Deque, List

class Pilha:
    def __init__(self):
        self.elementos: List[int] = []

    def empilha(self, elemento: int) -> None:
        self.elementos.append(elemento)

    def desempilha(self) -> int:
        return self.elementos.pop()

    def vazio(self) -> bool:
        return len(self.elementos) == 0

    def __str__(self) -> str:
        s = "Pilha (Topo → Base)\n"
        for i, elem in enumerate(reversed(self.elementos)):
            s += f"{i} - {elem}\n"
        return s


class Fila:
    def __init__(self):
        self.filaElementos: Deque[int] = deque()

    def incluir_na_fila(self, elemento: int) -> None:
        self.filaElementos.append(elemento)

    def incluir_muitos_na_fila(self, varios: List[int]) -> None:
        for e in varios:
            self.filaElementos.append(e)

    def retirar_da_fila(self) -> int:
        return self.filaElementos.popleft()

    def vazio(self) -> bool:
        return len(self.filaElementos) == 0

    def __str__(self) -> str:
        s = "Fila (Frente → Trás)\n"
        for i, elem in enumerate(self.filaElementos):
            s += f"{i} - {elem}\n"
        return s
