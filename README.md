# jotpgen

Gerador TOTP/HOTP simplificado em Java (base32).

## O que faz

Esta ferramenta de **segurança** contra alvos que voce possui ou tem autorizacao. Gerador TOTP/HOTP simplificado em Java (base32). O codigo e
testavel localmente (sem dependencias de rede para os testes unitarios).

> **Aviso etico:** uso exclusivo para fins educacionais e testes em ambientes
> que voce **possui** ou tem **autorizacao expressa** para auditar. Nunca a
> utilize contra sistemas de terceiros. O autor nao se responsabiliza por uso
> indevido.

## Instalacao

```bash
git clone https://github.com/Diogo-Damasceno/jotpgen.git
cd jotpgen
# Java 21
make build
```

## Uso

Estude 2FA em laboratório.

## Exemplos reais

```bash
$ java otptool.Main seed
# <codigo>
```

## Como funciona (resumo)

O modulo principal implementa a logica em funcoes puras e testaveis; a CLI e
apenas a casca de argumentos. Os testes em `tests/` (Python) ou `CoreTest.java`
(Java) cobrem os casos principais e rodam offline.

## O que NAO faz

- Nao executa ataques contra terceiros.
- Nao exfiltra dados.
- Nao substitui uma solucao comercial de seguranca.

## Licenca

MIT — ver `LICENSE`.
