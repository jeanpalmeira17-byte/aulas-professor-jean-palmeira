# Variação: com convite 0 e ingresso 1, a entrada é permitida? A solução usa OU. Basta uma credencial válida (1). Resultado: sim.
def pode_entrar(convite, ingresso):
    return convite == 1 or ingresso == 1

print(pode_entrar(0, 1))

# Aula 34 — Desenvolvido pelo professor Jean Palmeira — Publicado em: 01/01/2027
