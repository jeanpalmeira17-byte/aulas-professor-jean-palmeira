; Monte: nasm -f elf64 saldo-de-cartoes.asm -o saldo.o
; Ligue e execute: ld saldo.o -o saldo && ./saldo
; Veja o resultado com: echo $?
global _start
section .text
_start:
    mov edi, 12       ; guarda o valor inicial
    sub edi, 4       ; altera o registrador para 8
    mov eax, 60      ; chamada de sistema exit no Linux x86-64
    syscall
; Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
