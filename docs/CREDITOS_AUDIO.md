# Créditos dos 32 arquivos de áudio do DJ

Todos os arquivos abaixo vêm da coleção de amostras do Sonic Pi, cuja declaração CC0 e links originais foram consultados no repositório oficial. O commit foi fixado em `df6f17e4625b0451fa2af8accf2e1e641c7ad458`; nenhuma licença foi presumida somente pelo nome do arquivo.

Declaração da coleção: https://github.com/sonic-pi-net/sonic-pi/blob/df6f17e4625b0451fa2af8accf2e1e641c7ad458/etc/samples/README.md

Licença: **CC0 1.0**, https://creativecommons.org/publicdomain/zero/1.0/ . O manifesto JSON e a declaração original também são empacotados no APK em `assets/dj/credits.json` e `assets/dj/SOURCE_LICENSE.md`.

Adaptações: conversão de FLAC para PCM16 WAV mono 48 kHz; trecho de até 2,5 segundos; remoção de silêncio inicial; normalização de volume e entrada suave. Os sons eletrônicos continuam descritos como eletrônicos. Os 16 ritmos são arranjos originais deste aplicativo, não loops musicais copiados.

| Pad | Arquivo | Autor original | Página original |
|---|---|---|---|
| Bumbo | `drum_heavy_kick.wav` | Zajo | http://freesound.org/people/Zajo/sounds/4832/ |
| Caixa | `drum_snare_soft.wav` | menegass | http://www.freesound.org/people/menegass/sounds/100059/ |
| Chimbal fechado | `drum_cymbal_closed.wav` | menegass | http://www.freesound.org/people/menegass/sounds/100053/ |
| Chimbal aberto | `drum_cymbal_open.wav` | menegass | http://www.freesound.org/people/menegass/sounds/100055/ |
| Tom grave | `drum_tom_lo_soft.wav` | menegass | http://www.freesound.org/people/menegass/sounds/100065/ |
| Tom agudo | `drum_tom_hi_soft.wav` | menegass | http://www.freesound.org/people/menegass/sounds/100063/ |
| Sino de percussão | `drum_cowbell.wav` | Neotone | http://freesound.org/people/Neotone/sounds/75338/ |
| Rufar | `drum_roll.wav` | Heigh-hoo | http://freesound.org/people/Heigh-hoo/sounds/19433/ |
| Piano | `ambi_piano.wav` | RutgerMuller | http://freesound.org/people/RutgerMuller/sounds/51245/ |
| Guitarra suave | `guit_harmonics.wav` | BStateham | http://freesound.org/people/BStateham/sounds/141524/ |
| Guitarra em Mi | `guit_e_fifths.wav` | Sub-d | http://freesound.org/people/Sub-d/sounds/46990/ |
| Baixo | `bass_woodsy_c.wav` | ani_music | http://freesound.org/people/ani_music/sounds/165322/ |
| Sino | `perc_bell.wav` | AlaskaRobotics | http://freesound.org/people/AlaskaRobotics/sounds/221515/ |
| Sino eletrônico | `elec_bell.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13116/ |
| Estalo | `perc_snap.wav` | SoundCollectah | http://www.freesound.org/people/SoundCollectah/sounds/109400/ |
| Outro estalo | `perc_snap2.wav` | Peram | http://www.freesound.org/people/Peram/sounds/158615/ |
| Arroto | `misc_burp.wav` | anas76 | http://freesound.org/people/anas76/sounds/222022/ |
| Corvo | `misc_crow.wav` | davidworksonline | http://freesound.org/people/davidworksonline/sounds/54973/ |
| Porta | `perc_door.wav` | hullum | https://freesound.org/people/hullum/sounds/415579/ |
| Caixa registradora | `perc_till.wav` | Zott820 | http://freesound.org/people/Zott820/sounds/209578/ |
| Vidro friccionado | `ambi_glass_rub.wav` | ani_music | http://freesound.org/people/ani_music/sounds/198403/ |
| Vidro ressoando | `ambi_glass_hum.wav` | kaligari | http://freesound.org/people/kaligari/sounds/35391/ |
| Sauna | `ambi_sauna.wav` | hullum | https://freesound.org/people/hullum/sounds/415551/ |
| Scratch de vinil | `vinyl_scratch.wav` | hello_flowers | http://freesound.org/people/hello_flowers/sounds/28681/ |
| Carrilhão digital | `elec_chime.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13138/ |
| Bipe | `elec_beep.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13126/ |
| Blip | `elec_blip.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13121/ |
| Ping | `elec_ping.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13119/ |
| Pop eletrônico | `elec_pop.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13134/ |
| Twang | `elec_twang.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13136/ |
| Gota eletrônica | `elec_plip.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13093/ |
| Bolha eletrônica | `elec_blup.wav` | looppool | http://www.freesound.org/people/looppool/sounds/13092/ |

Os SHA-256 dos FLAC originais e dos WAV processados estão em `credits.json`. As transferências usaram HTTPS com verificação TLS; todos os arquivos foram decodificados por ffmpeg, convertidos e verificados antes de integrar a coleção. Nenhum arquivo de voz ou modelo externo foi incluído pelo módulo DJ.

**Ainda não incluídos:** os animais e objetos específicos solicitados que não constam da tabela. Não há latido/miado sintetizado sendo apresentado como gravação real. O Corvo é a gravação de animal disponível nesta coleção.

## Narração em português brasileiro (0.7.0)

As falas incorporadas foram **sintetizadas** com Piper 1.9.0 e a voz feminina pt-BR Faber (medium). O conjunto cobre as rotinas, os 24 cartões, o cumprimento do mascote, as letras, os números de 0 a 30, as palavras de Descobrir e a amostra de voz. Os arquivos MP3 são mono, 22.050 Hz, 48 kb/s. O aplicativo distribui somente as falas renderizadas, junto com o manifesto de textos e hashes e a ficha da voz em `assets/narration/`.

- Modelo, configuração e ficha Faber fixados no commit `7e394cbe8861b97c4b4bccbae60f2ce57dcd916f`. A ficha declara o corpus brasileiro sob CC0 e crédito pela voz base a **Cori Samuel**, leitora 92 do Hi-Fi TTS. [Ficha da voz Faber](https://huggingface.co/rhasspy/piper-voices/blob/7e394cbe8861b97c4b4bccbae60f2ce57dcd916f/pt/pt_BR/faber/medium/MODEL_CARD)
- O corpus da voz base é Hi-Fi Multi-Speaker English TTS Dataset, de Evelina Bakhturina, Vitaly Lavrukhin, Boris Ginsburg e Yang Zhang, licenciado sob CC BY 4.0. [OpenSLR 109](https://www.openslr.org/109/) · [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/)
- Corpus indicado pela ficha e dedicação CC0. [OHF Voice Datasets](https://github.com/OHF-Voice/voice-datasets/tree/master/pt_BR/faber) · [CC0 1.0](https://creativecommons.org/publicdomain/zero/1.0/)
- A voz foi renderizada com Piper e convertida com FFmpeg. Os executáveis, o modelo e os áudios de treinamento ficam fora do APK. [Piper](https://github.com/OHF-Voice/piper1-gpl) · [FFmpeg](https://ffmpeg.org/)

Falas variáveis e demais textos usam uma voz portuguesa instalada e disponível offline, dando preferência à variante brasileira. Vozes fornecidas pelo Android pertencem aos seus respectivos fornecedores. A naturalidade e a inteligibilidade no alto-falante do Galaxy A57 fazem parte do checklist físico.
