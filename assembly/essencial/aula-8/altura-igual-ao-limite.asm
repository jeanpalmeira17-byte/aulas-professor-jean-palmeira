; NASM x86-64 no Linux
; nasm -f elf64 altura-igual-ao-limite.asm -o limite.o
; ld limite.o -o limite
; ./limite
; echo $?  # 0, pois 20 é igual ao limite

global _start
section .text
_start:
    mov ecx, 20       ; altura fictícia
    xor edi, edi      ; inicializa o resultado em zero
    cmp ecx, 20       ; compara altura e limite
    setl dil          ; escreve 1 se a altura for menor (comparação com sinal)
    mov eax, 60       ; encerra o processo Linux
    syscall

; Aula 8 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 19/12/2026
