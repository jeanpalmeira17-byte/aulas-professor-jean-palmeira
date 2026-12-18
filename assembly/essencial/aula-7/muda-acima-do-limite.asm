; NASM x86-64 no Linux
; nasm -f elf64 muda-acima-do-limite.asm -o altura.o
; ld altura.o -o altura
; ./altura
; echo $?  # 0, porque 20 não é maior que 20

global _start
section .text
_start:
    mov ecx, 20       ; altura fictícia em cm
    xor edi, edi      ; resultado inicial igual a zero
    cmp ecx, 20       ; compare a altura com o limite
    setg dil         ; guarda 1 se a comparação for verdadeira
    mov eax, 60       ; saída do processo Linux
    syscall

; Aula 7 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 18/12/2026
