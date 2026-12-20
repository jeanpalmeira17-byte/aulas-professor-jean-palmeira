; NASM x86-64 no Linux
; nasm -f elf64 etiquetas-diferentes.asm -o etiqueta.o
; ld etiqueta.o -o etiqueta
; ./etiqueta
; echo $?  # 0, porque os códigos são diferentes

global _start
section .text
_start:
    mov ecx, 103      ; código da etiqueta
    xor edi, edi      ; inicializa o resultado
    cmp ecx, 105      ; compara os códigos
    sete dil          ; escreve 1 se forem iguais
    mov eax, 60       ; encerra o processo Linux
    syscall

; Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
