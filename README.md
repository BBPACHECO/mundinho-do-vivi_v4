# Mundinho do Vivi — 0.7.0 · teste em família

Aplicativo Android **nativo em Kotlin e Jetpack Compose**, com oito acessos na tela inicial. As atividades de criação e aprendizagem são locais; **Meus Vídeos** é uma seção opcional online do YouTube. Requer Android 10 ou superior (API 29); compilação e target SDK 35. A seção do YouTube usa WebView para a pesquisa dos responsáveis e o player oficial incorporado.

A versão 0.6 acrescenta o **Meu Miniestúdio**, dentro de **Caretas Divertidas**. O código atual também inclui **Meus Vídeos**, com uma lista escolhida pelos responsáveis. É uma edição de teste familiar; ainda há requisitos do projeto original e testes físicos pendentes. Consulte o [estado e as limitações](docs/ESTADO_DO_PROJETO.md) e os [resultados de validação](docs/VALIDACAO.md). Os links de releases abaixo correspondem às entregas publicadas e não comprovam que alterações locais já foram distribuídas.

## Atividades implementadas

- **Meu Ateliê:** 22 desenhos originais em oito categorias, 48 cores, cor RGB personalizada, preenchimento de regiões, pincel e borracha com espessuras, três carimbos, dez passos de desfazer/refazer, zoom, rascunho automático e exportação explícita à galeria. Importação adulta de PNG, JPG e primeira página de PDF.
- **Meu DJ:** dois decks, 16 ritmos originais, 32 pads CC0 locais, BPM, crossfader, volume, sequenciador de 16 passos e gravação WAV diretamente do mixer, sem microfone. Reprodução, exportação e gestão adulta das gravações. A biblioteca possui corvo real, mas ainda faltam latidos, miados e vários outros animais e objetos pedidos.
- **Descobrir:** 26 letras com dez entradas por letra, palavras, frases e ilustrações vetoriais procedurais; números de 0 a 30 e contagem por toque. O Modo Calminho divide objetos em grupos sem mudar a quantidade. Algumas imagens de categoria são explicitamente legendadas. Narração pt-BR incorporada para letras, números e palavras.
- **Meus Joguinhos:** voo por obstáculos, corrida de três pistas, construção em grade com salvamento, bolhas, memória, quebra-cabeça retangular, formas e contagem. Controles de toque, pausa, reinício e ajustes sensoriais.
- **Caretas Divertidas:** CameraX e ML Kit com modelo incluído, sete acessórios ou máscaras rastreados em 2D e cinco deformações reais de pixels. Troca de câmera, gesto para mudar filtro e fotografia filtrada salva somente após confirmação. O rastreamento não representa reconstrução 3D.
- **Meu Miniestúdio:** escolha de vídeo local, cinco opções de cor, seis emojis com posição, tamanho e intervalo, sons engraçados na linha do tempo e filtros de voz original, neném, grave e robô. Grava uma janelinha da câmera enquanto o vídeo passa, com voz opcional. Renderiza um novo MP4 antes de salvar. Veja [como usar e os limites](docs/VIDEO_EDITOR.md).
- **Meus Vídeos:** lista local de vídeos do YouTube aprovados pelos responsáveis, pesquisa por título nessa lista e reprodução pelo player oficial dentro do app. A área adulta permite pesquisar no site do YouTube e aprovar um vídeo, ou cadastrar seu link e título. Exige internet para pesquisa online e reprodução; não incorpora o YouTube Kids nem seus filtros. Veja [como configurar e os limites](docs/VIDEOS_YOUTUBE.md).
- **Minha Rotina:** 11 sequências com introdução, figuras, narração, controle de passos e opção de pular. Abra **Responsáveis → Organizar Minha Rotina** para mudar a ordem. **Hora do remédio** começa desativada e incentiva chamar um adulto.
- **Como estou hoje:** 24 cartões falados para comunicar sentimentos, necessidades e dor. As figuras de dor destacam as regiões do corpo. As escolhas da criança são usadas apenas para reproduzir a frase do cartão.
- **Responsáveis:** verificação adulta, nome, volumes, narração, animação, velocidade, dificuldade, redução de estímulos, vibração, limite de elementos, Modo Calminho, lembrete de pausa, bibliotecas e créditos. O acesso adulto é bloqueado novamente em segundo plano.

## Instalação e preservação das criações

A edição de teste usa o identificador **`com.mundodedescobertas.app.familia`** e aparece no celular como **Mundinho do Vivi • Família**. Ela instala ao lado da versão 0.5, preservando o aplicativo anterior e suas criações. Os dados das duas edições ficam separados; não há migração automática. Mantenha a versão antiga enquanto houver criações que queira guardar.

A 0.7.0 usa o mesmo pacote da 0.6.1 Família, com código de versão 8. Para preservar as criações e preferências, instale a nova pré-release assinada sobre a Família existente. O certificado público é verificado antes de publicar. Consulte as [releases](https://github.com/BBPACHECO/mundinho-do-vivi_v4/releases) para ver as versões disponíveis.

A publicação da 0.7.0 está pendente de assinatura com a chave Família original. Veja os [resultados da compilação e da publicação](docs/VALIDACAO.md).

Downloads da edição Família 0.6.1: [APK para o Galaxy A57](https://github.com/BBPACHECO/mundinho-do-vivi_v4/releases/download/v0.6.1-familia/Mundinho-do-Vivi-0.6.1-Galaxy-A57.apk), [instalador compactado](https://github.com/BBPACHECO/mundinho-do-vivi_v4/releases/download/v0.6.1-familia/Mundinho-do-Vivi-0.6.1-instalar.zip) e [notas da pré-release](https://github.com/BBPACHECO/mundinho-do-vivi_v4/releases/tag/v0.6.1-familia). Os links ficam disponíveis quando o workflow de publicação termina com sucesso.

Abra **Meus Arquivos → Downloads** e toque no APK. Se baixou o ZIP, extraia primeiro. Autorize a instalação somente pela fonte usada para abrir o arquivo, se o Android solicitar. No aplicativo, entre em **Caretas Divertidas → Meu Miniestúdio**.

O [APK histórico 0.5](https://github.com/BBPACHECO/mundinho-do-vivi_v4/releases/tag/v0.5.0-familia) continua disponível e **não contém o mini editor**. Ele usa uma assinatura debug diferente da chave local antiga, o que pode impedir instalação por cima de outro APK com o mesmo identificador. Desinstalar apaga dados privados; exporte criações antes de uma troca desse tipo.

## Privacidade e permissões

O processamento das atividades, fotos, vídeos locais e voz ocorre no aparelho. O app inclui a permissão de internet para **Meus Vídeos**; não pede localização ou acesso amplo a arquivos. A câmera só é solicitada por ação explícita. O microfone é opcional e solicitado somente ao iniciar a gravação da janelinha com **Gravar minha voz** ativado; o DJ continua gravando a mistura digital sem microfone. A recusa do microfone permite gravar uma janelinha silenciosa.

O seletor do Android abre somente o arquivo escolhido. O original do vídeo é preservado; a edição usa cópias privadas temporárias. O vídeo final só vai à galeria após uma ação de salvar. A edição não possui rascunho persistente: salve o resultado antes de sair. O app não envia as fotos, pinturas, gravações ou vídeos locais ao YouTube.

Ao abrir a pesquisa online ou o player, o YouTube recebe as pesquisas e os dados necessários ao serviço e aplica suas próprias políticas. Pode haver anúncios, recomendações, links, cookies e restrições de reprodução. A aprovação de um vídeo organiza a lista inicial; não transforma o serviço em YouTube Kids nem garante uma experiência fechada. Não há download ou extração dos arquivos do YouTube pelo aplicativo.

A voz feminina pt-BR **sintética** incorporada toca em modo avião. Em **Responsáveis → Som e narração**, ouça amostras, selecione a voz e ajuste o volume. A voz instalada no Android cobre as falas ausentes, se estiver disponível offline. A interface continua disponível em silêncio quando nenhuma opção pode falar. Veja fontes, licenças e créditos em [Créditos de áudio](docs/CREDITOS_AUDIO.md).

## Android Studio e compilação

Requisitos fixados: JDK 17, Android SDK Platform 35, Build Tools 35.0.0, Gradle Wrapper 8.11.1, AGP 8.9.2, Kotlin 2.1.20 e Compose BOM 2025.04.01. O editor usa Media3 1.7.1 e CameraX 1.4.2.

Abra esta pasta no Android Studio e sincronize. Configure `ANDROID_HOME` ou um `local.properties` com `sdk.dir=/caminho/do/sdk`, ignorado pelo Git.

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest :app:lintDebug :app:assembleDebugAndroidTest --no-daemon --max-workers=4
```

Saída debug: `app/build/outputs/apk/debug/app-debug.apk`, pacote `com.mundodedescobertas.app.debug`. Para limitar o APK a arm64, apropriado ao Galaxy A57:

```sh
./gradlew -PgalaxyApk :app:assembleDebug --no-daemon --max-workers=4
```

Para compilar a edição Família, configure de forma privada `VIVI_FAMILY_KEYSTORE_PATH`, `VIVI_FAMILY_STORE_PASSWORD` e `VIVI_FAMILY_KEY_ALIAS`; a senha da chave deve ser a mesma do keystore. Depois:

```sh
./gradlew -PfamilyApk -PgalaxyApk :app:assembleRelease --no-daemon --max-workers=4
```

Saída: `app/build/outputs/apk/release/app-release.apk`. A chave de teste criada para esta edição fica fora do repositório. Somente sua impressão digital pública está em [FAMILIA_CERT_SHA256.txt](docs/FAMILIA_CERT_SHA256.txt). Não versione keystores, senhas ou metadados privados. Preserve uma cópia segura da mesma chave antes de depender de atualizações futuras. A chave de teste não é a chave de produção da Play.

O workflow `gerar-apk.yml` compila e valida debug. A publicação manual de 0.7.0 usa `publicar-familia-0.7.0.yml` na `main`, com os secrets `VIVI_FAMILY_KEYSTORE_BASE64`, `VIVI_FAMILY_STORE_PASSWORD` e `VIVI_FAMILY_KEY_ALIAS`. A entrega exige que o APK corresponda a `docs/FAMILIA_CERT_SHA256.txt`, esteja alinhado e tenha pacote, ABI e versão esperados. Os workflows anteriores documentam as entregas históricas.

A primeira compilação requer rede para ferramentas e bibliotecas. Áudios e modelo facial acompanham o app. Os testes Robolectric obtêm o Android instrumentado do Maven Central; após preencher os caches, o build pode usar `--offline`. As atividades locais funcionam offline; a pesquisa no YouTube e sua reprodução precisam de internet.

## Testes e limites da evidência

`testDebugUnitTest` inclui testes de dados, pintura, física, geometria facial, áudio, importação de vídeo e interações Compose em Robolectric. `assembleDebugAndroidTest` apenas compila os testes de dispositivo. Para executá-los com aparelho ou emulador configurado:

```sh
./gradlew :app:connectedDebugAndroidTest
```

Os testes de vídeo em dispositivo incluem composição de pixels, duração, áudio e mudança real de frequência. Sua existência ou compilação não comprova que foram executados. O resultado efetivamente obtido fica em [VALIDACAO](docs/VALIDACAO.md).

Robolectric não comprova codecs, sincronização da câmera com o vídeo, qualidade final dos filtros, microfone, latência, zoom, FPS ou temperatura no Galaxy. Os testes locais da seção YouTube verificam links, biblioteca e interface local; não comprovam a pesquisa ou a reprodução online no WebView de um aparelho. Execute o [checklist do Galaxy A57](docs/CHECKLIST_GALAXY_A57.md) e as [verificações do YouTube](docs/VIDEOS_YOUTUBE.md), registrando versão Android/One UI, versão do app e passos de qualquer falha.

## Organização e ambiente cloud

`data/` guarda preferências; `painting/`, pintura e rascunhos; `learning/`, catálogo e contagem; `dj/`, mixer e WAV; `games/`, física e apresentação; `camera/`, detecção e deformações; `video/`, importação, captura, efeitos e exportação; `videos/`, biblioteca aprovada e integração online com o YouTube; `audio/`, narração; `ui/`, tema, início e responsáveis. ViewModel, StateFlow e coroutines separam estado e operações de entrada e saída.

Consulte também [Ateliê](docs/ATELIE.md), [Descobrir](docs/DESCOBRIR.md), [DJ](docs/DJ.md), [Jogos](docs/JOGOS.md), [Câmera](docs/CAMERA.md) e [créditos dos sons](docs/CREDITOS_AUDIO.md).

No ambiente cloud, `source scripts/cloud-env.sh` ativa as ferramentas e `bash scripts/setup-cloud.sh` prepara pré-requisitos. Mantenha TLS e checksums ativos. Rode builds e renderizações sequencialmente no mesmo checkout. A disponibilidade do ambiente, do ADB e de um emulador precisa ser conferida; ela não equivale à validação em celular físico.

## Depois: Google Play

Primeiro faça o teste familiar e corrija os resultados. [PUBLICACAO_PLAY](docs/PUBLICACAO_PLAY.md) descreve assinatura de produção, AAB, target SDK vigente, política pública, público infantil e licenças. Conta, chave de produção e publicação em loja não estão configuradas. Nenhuma aprovação da Play é presumida nesta entrega.
