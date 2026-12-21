; NASM x86-64 no Linux
; nasm -f elf64 salto-com-etiquetas-iguais.asm -o salto.o
; ld salto.o -o salto
; ./salto
; echo $?  # 1 indica códigos iguais

global _start
section .text
_start:
    xor edi, edi      ; resultado inicial: diferente
    mov ecx, 103      ; código observado
    cmp ecx, 103      ; compare com o código procurado
    jne fim           ; salte se os códigos forem diferentes
    mov edi, 1        ; igualdade: resultado 1
fim:
    mov eax, 60       ; encerra o processo Linux
    syscall

; Aula 10 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 21/12/2026
