; NASM x86-64 no Linux
; nasm -f elf64 desafio-altura-minima.asm -o altura.o
; ld altura.o -o altura
; ./altura
; echo $?  # 1, porque 25 atinge o limite inclusivo

; Desafio: uma muda de 25 cm atinge o limite de 25 cm?
; A solução usa setge para incluir a igualdade.
global _start
section .text
_start:
    mov ecx, 25       ; altura fictícia em cm
    xor edi, edi      ; resultado inicial igual a zero
    cmp ecx, 25       ; compare a altura com o limite
    setge dil         ; guarda 1 se a comparação for verdadeira
    mov eax, 60       ; saída do processo Linux
    syscall

; Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
