; Monte: nasm -f elf64 desafio-saldo-de-bilhetes.asm -o saldo.o
; Ligue e execute: ld saldo.o -o saldo && ./saldo
; Veja o resultado com: echo $?
; Desafio: calcule quantos bilhetes restam após entregar 6 de 15.
; A solução usa sub e o status de saída deve ser 9.
global _start
section .text
_start:
    mov edi, 15       ; guarda o valor inicial
    sub edi, 6       ; altera o registrador para 9
    mov eax, 60      ; chamada de sistema exit no Linux x86-64
    syscall
; Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
