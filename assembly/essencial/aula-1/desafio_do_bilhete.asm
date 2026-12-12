global _start

section .data
    bilhete db "Ate logo, Rui!", 10
    tamanho equ $ - bilhete

section .text
_start:
    ; Exercício: troque o texto do bilhete. A expressão $ - bilhete recalcula o tamanho.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel bilhete]
    mov edx, tamanho
    syscall

    ; Encerre o programa com código 0, que indica sucesso.
    mov eax, 60
    xor edi, edi
    syscall

; Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
