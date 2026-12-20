; NASM x86-64 no Linux
; nasm -f elf64 desafio-comparar-etiquetas.asm -o etiqueta.o
; ld etiqueta.o -o etiqueta
; ./etiqueta
; echo $?  # 1, porque os códigos são iguais

; Desafio: compare duas etiquetas com código 109. A solução usa sete.
global _start
section .text
_start:
    mov ecx, 109      ; código da etiqueta
    xor edi, edi      ; inicializa o resultado
    cmp ecx, 109      ; compara os códigos
    sete dil          ; escreve 1 se forem iguais
    mov eax, 60       ; encerra o processo Linux
    syscall

; Aula 9 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 20/12/2026
