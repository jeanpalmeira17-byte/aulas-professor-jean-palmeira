global _start

section .data
    texto db "Nome: Lia", 10, "Cidade: Belem", 10
    tamanho equ $ - texto

section .text
_start:
    ; O byte 10 é a quebra de linha. O cálculo do tamanho inclui esses bytes.
    mov eax, 1
    mov edi, 1
    lea rsi, [rel texto]
    mov edx, tamanho
    syscall

    ; Encerre com código 0.
    mov eax, 60
    xor edi, edi
    syscall

; Aula 1 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 12/12/2026
