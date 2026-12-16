; NASM x86-64 no Linux
; nasm -f elf64 desafio-total-de-lotes.asm -o lotes.o
; ld lotes.o -o lotes
; ./lotes
; echo $?  # resultado esperado: 11

; Desafio: some lotes de 4 e 7 unidades. A solução usa add.
global _start
section .text
_start:
    mov edi, 4      ; coloca a quantidade do primeiro lote em edi
    add edi, 7      ; acrescenta o segundo lote ao mesmo registrador
    mov eax, 60     ; exit usa edi como status de saída
    syscall
; Aula 5 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 16/12/2026
