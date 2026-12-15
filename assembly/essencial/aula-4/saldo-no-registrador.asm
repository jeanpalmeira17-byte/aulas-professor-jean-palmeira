; Monte: nasm -f elf64 saldo-no-registrador.asm -o saldo.o
; Ligue e execute: ld saldo.o -o saldo && ./saldo
; Veja o resultado com: echo $?
global _start
section .text
_start:
    mov edi, 8       ; guarda o valor inicial
    sub edi, 3       ; altera o registrador para 5
    mov eax, 60      ; chamada de sistema exit no Linux x86-64
    syscall
; Aula 4 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 15/12/2026
