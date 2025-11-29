package com.example.demaciaapp.data

object DatosCampeones {

    fun obtenerTodos(): List<Campeon> {
        return listOf(
            // GAREN - Ejemplo completo
            Campeon(
                id = "garen",
                nombre = "Garen",
                titulo = "El Poder de Demacia",
                rol = "Luchador",
                imagenRes = ImagenCampeones.obtenerImagen("garen"),
                historia = """
                    Garen es un guerrero noble y orgulloso miembro de la Vanguardia Atrevida. 
                    
                    Criado entre los principios de justicia, honor y deber, Garen está convencido de que la fuerza debe usarse solo para combatir la maldad y proteger a los débiles.
                    
                    Como líder de las fuerzas de élite de Demacia, ha luchado en innumerables batallas para defender su reino contra cualquier amenaza.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Perseverancia (Pasiva)",
                        descripcion = "Garen regenera un porcentaje de su vida máxima por segundo si no recibe daño de campeones enemigos o torretas durante varios segundos."
                    ),
                    Habilidad(
                        nombre = "Golpe Decisivo (Q)",
                        descripcion = "Garen obtiene un breve aumento de velocidad de movimiento y su próximo ataque inflige daño adicional y silencia al objetivo."
                    ),
                    Habilidad(
                        nombre = "Coraje (W)",
                        descripcion = "Garen gana resistencias de forma pasiva al matar unidades. Puede activar esta habilidad para obtener un escudo y reducción de daño."
                    ),
                    Habilidad(
                        nombre = "Juicio (E)",
                        descripcion = "Garen gira rápidamente con su espada durante varios segundos, infligiendo daño múltiple a los enemigos cercanos."
                    ),
                    Habilidad(
                        nombre = "Justicia Demaciana (R)",
                        descripcion = "Garen invoca el poder de Demacia para infligir una gran cantidad de daño mágico a un campeón enemigo objetivo."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "lux",
                        nombreCampeon = "Lux",
                        descripcion = "Lux es su hermana menor. Garen desconoce los poderes mágicos de Lux y haría cualquier cosa para protegerla.",
                        imagenRes = ImagenCampeones.obtenerImagen("lux")
                    ),
                    Relacion(
                        campeonId = "jarvan",
                        nombreCampeon = "Jarvan IV",
                        descripcion = "Jarvan IV es el príncipe heredero de Demacia y amigo cercano de Garen. Luchan juntos por la gloria de su nación.",
                        imagenRes = ImagenCampeones.obtenerImagen("jarvan")
                    )
                )
            ),

            // LUX
            Campeon(
                id = "lux",
                nombre = "Lux",
                titulo = "La Dama de la Luminosidad",
                rol = "Maga",
                imagenRes = ImagenCampeones.obtenerImagen("lux"),
                historia = """
                    Luxanna Guardia de la Corona proviene de Demacia, un reino aislado en el que la gente observa con terror y sospecha a las habilidades mágicas. Con el talento de manipular la luz a su voluntad, 
                    Lux creció temiendo que la descubrieran y exiliaran, lo que la obligó a mantener su poder en secreto para conservar el estado de nobleza de su familia.
                    Sin embargo, su optimismo y resistencia la llevaron a aceptar sus talentos únicos y ahora los utiliza en secreto para servir a su tierra.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Iluminación (Pasiva)",
                        descripcion = "Los hechizos dañinos de Lux cargan de energía al objetivo durante algunos segundos. Su siguiente ataque desata la energía e inflige daño mágico adicional al objetivo"
                    ),
                    Habilidad(
                        nombre = "Prisión de Luz (Q)",
                        descripcion = "Lux desata una esfera de luz que atrapa e inflige daño hasta a dos unidades enemigas"
                    ),
                    Habilidad(
                        nombre = "Escudo Prismático (W)",
                        descripcion = "Lux lanza su vara y deforma la luz alrededor de cualquier objetivo aliado que alcanza, lo que los protege del daño enemigo"
                    ),
                    Habilidad(
                        nombre = "Singularidad Lucente (E)",
                        descripcion = "Dispara una anomalía de luz retorcida en una zona que ralentiza a los enemigos cercanos. Lux puede detonarla para infligir daño a los enemigos en el área de efecto."
                    ),
                    Habilidad(
                        nombre = "Chispa Final (R)",
                        descripcion = "Tras reunir la energía necesaria, Lux lanza un rayo de luz que inflige daño a todos los objetivos en el área. Además, activa la habilidad pasiva de Lux y restablece la duración de Iluminación."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "garen",
                        nombreCampeon = "Garen",
                        descripcion = "Lux y Garen son hermanos de la familia Crownguard, una de las casas más importantes de Demacia. Garen protege el reino desde la primera línea como soldado ejemplar, mientras que Lux, nacida con poderes mágicos prohibidos en su tierra, lucha por equilibrar su identidad y su deber. A pesar de sus diferencias, ambos se apoyan profundamente y comparten un fuerte compromiso con Demacia.",
                        imagenRes = ImagenCampeones.obtenerImagen("garen")
                    ),
                    Relacion(
                        campeonId = "sylas",
                        nombreCampeon = "Sylas",
                        descripcion = "Ella conoció a Sylas en su celda, le ofreció compasión y un poco de luz en medio de su oscuridad. Le enseñó magia en secreto, creyendo que hacía lo correcto, hasta que él usó ese poder para escapar y desatar el caos. Para Lux, Sylas quedó como una herida abierta: alguien que entendió su magia, pero también alguien cuya caída siente parcialmente como su culpa.",
                        imagenRes = ImagenCampeones.obtenerImagen("sylas")
                    )
                )
            ),

            // JARVAN IV
            Campeon(
                id = "jarvan",
                nombre = "Jarvan IV",
                titulo = "El Ejemplo de Demacia",
                rol = "Luchador",
                imagenRes = ImagenCampeones.obtenerImagen("jarvan"),
                historia = """
                    El príncipe Jarvan, vástago de la dinastía Escudo de Luz, es heredero del trono de Demacia. 
                    Criado para ser un modelo de las virtudes más grandes de su nación, se ve forzado a balancear las grandes expectativas que se tienen de él y su propio deseo de pelear en el frente.
                    Jarvan inspira a sus tropas con su temible valentía y desinteresada determinación, levantando 
                    alto los colores de su familia y revelando su verdadera fuerza como un líder futuro de su gente.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Cadencia Marcial (Pasiva)",
                        descripcion = "El primer ataque básico de Jarvan a un enemigo inflige daño físico adicional según su vida actual." +
                                " Este efecto no puede aplicarse de nuevo al mismo objetivo durante unos segundos."
                    ),
                    Habilidad(
                        nombre = "Golpe Dragón (Q)",
                        descripcion = "Jarvan IV golpea con su lanza causando daño físico y reduciendo la armadura. Luego se impulsa hacia su estandarte, derribando a los enemigos en su camino"
                    ),
                    Habilidad(
                        nombre = "Égida Dorada (W)",
                        descripcion = "Jarvan IV invoca a los antiguos reyes de Demacia para que le protejan de todo posible daño y ralenticen a los enemigos que le rodeen."
                    ),
                    Habilidad(
                        nombre = "Estandarte Demaciano (E)",
                        descripcion = "Jarvan IV coloca un estandarte que inflige daño mágico al impactar y otorga velocidad de ataque a los aliados cercanos"
                    ),
                    Habilidad(
                        nombre = "Cataclismo (R)",
                        descripcion = "Jarvan IV salta heroicamente al combate y cae sobre un objetivo con tal fuerza que transforma el terreno a su alrededor para crear una arena. Los enemigos cercanos reciben daño al momento del impacto."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "garen",
                        nombreCampeon = "Garen",
                        descripcion = "Jarvan y Garen mantienen una amistad profunda y leal. Se criaron juntos como nobles de Demacia y crecieron entrenando lado a lado, convirtiéndose en pilares del reino: Jarvan como príncipe y Garen como su más fiel guardián. Su relación se basa en respeto, confianza y un compromiso compartido con proteger Demacia.",
                        imagenRes = ImagenCampeones.obtenerImagen("garen")
                    ),
                    Relacion(
                        campeonId = "shyvana",
                        nombreCampeon = "Shyvana",
                        descripcion = "Jarvan y Shyvana tienen una relación marcada por respeto y cercanía. Jarvan la rescató y confió en ella cuando otros la temían por ser mitad dragón, y Shyvana se convirtió en su protectora más leal. Con el tiempo desarrollaron un fuerte vínculo, construido en batallas compartidas y en la aceptación que Jarvan le dio cuando nadie más lo hizo.",
                        imagenRes = ImagenCampeones.obtenerImagen("shyvana")
                    )
                )
            ),

            // FIORA
            Campeon(
                id = "fiora",
                nombre = "Fiora",
                titulo = "La Gran Duelista",
                rol = "Luchadora",
                imagenRes = ImagenCampeones.obtenerImagen("fiora"),
                historia = """
                    Fiora, la duelista más temida de Valoran, se hizo famosa por sus modales bruscos 
                    y su astucia, además de la rapidez y destreza con la que maneja su florete. 
                    Nacida en el seno de la Casa Laurent de Demacia, tomó el control de la familia de su padre en medio de un escándalo 
                    que casi los destruye. La reputación de la Casa Laurent quedó desquebrajada, 
                    pero Fiora pone todo su empeño para restaurar el honor de su familia y devolverla al lugar donde corresponde: en lo más alto de Demacia.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Baile de Duelista (Pasiva)",
                        descripcion = "Fiora reveló un Punto vital de este campeón Si impacta el Punto vital, recupera vida y obtiene velocidad de movimiento."
                    ),
                    Habilidad(
                        nombre = "Embestida (Q)",
                        descripcion = "Fiora se abalanza hacia un punto y asesta una estocada a un enemigo cercano, infligiendo daño y aplica efectos de impacto."
                    ),
                    Habilidad(
                        nombre = "Estocada (W)",
                        descripcion = "Fiora bloquea todo el daño y los efectos de inhabilitación durante un breve periodo y luego golpea en una dirección. La estocada ralentiza al primer campeón enemigo alcanzado o lo aturde si Fiora bloqueó un efecto de inmovilización con la habilidad."
                    ),
                    Habilidad(
                        nombre = "Esgrima (E)",
                        descripcion = "Fiora cuenta con velocidad de ataque adicional durante dos ataques. El primero ralentiza al objetivo y el segundo asesta un golpe crítico."
                    ),
                    Habilidad(
                        nombre = "Gran Duelo (R)",
                        descripcion = "Fiora revela los cuatro Puntos vitales de un campeón enemigo y obtiene velocidad de movimiento al estar cerca de él. Si Fiora impacta los cuatro Puntos vitales o si el objetivo muere después de que haya impactado al menos uno, Fiora y sus aliados en el área se curan durante algunos segundos."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "garen",
                        nombreCampeon = "Garen",
                        descripcion = "Fiora y Garen mantienen una relación basada en respeto marcial. Ambos son guerreros de élite de Demacia, disciplinados y guiados por el honor. Aunque sus casas tienen visiones distintas, Fiora reconoce la fuerza y rectitud de Garen, y Garen valora la habilidad y determinación de Fiora. No son cercanos, pero comparten un respeto firme como duelistas y defensores de su nación.",
                        imagenRes = ImagenCampeones.obtenerImagen("garen")
                    )
                )
            ),

            // GALIO
            Campeon(
                id = "galio",
                nombre = "Galio",
                titulo = "El Coloso",
                rol = "Tanque",
                imagenRes = ImagenCampeones.obtenerImagen("galio"),
                historia = """
        En las afueras de la resplandeciente ciudad de Demacia, el coloso de piedra Galio permanece en guardia constante.
        
        Construido como un baluarte contra los magos enemigos, se mantiene inmóvil durante décadas hasta que la presencia de magia poderosa lo despierta. Una vez activado, Galio pasa la mayor parte del tiempo saboreando la emoción de la pelea y el excepcional honor de defender a sus compatriotas.
        
        Pero sus triunfos siempre son agridulces, pues la magia que destruye es también la fuente de su reanimación y de su vida.
    """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Golpe Colosal (Pasiva)",
                        descripcion = "Cada cierto tiempo, el siguiente ataque básico de Galio inflige daño mágico adicional en una zona."
                    ),
                    Habilidad(
                        nombre = "Vientos de Guerra (Q)",
                        descripcion = "Galio dispara dos ráfagas de viento que convergen en un gran tornado que inflige daño prolongado."
                    ),
                    Habilidad(
                        nombre = "Escudo de Durand (W)",
                        descripcion = "Galio adopta una postura defensiva, lo que hace que se mueva más lento. Al dejar la postura, Galio provocará e infligirá daño a los enemigos cercanos.."
                    ),
                    Habilidad(
                        nombre = "Golpe Justiciero (E)",
                        descripcion = "Galio retrocede un poco, luego se abalanza hacia adelante y levantará en el aire a cualquier campeón enemigo a su paso.."
                    ),
                    Habilidad(
                        nombre = "Entrada Heroica (R)",
                        descripcion = "Galio designa la posición de un aliado como su punto de aterrizaje, lo que otorga un escudo contra daño mágico a todos los aliados en el área. Después de un momento, Galio se lanza a la ubicación y arroja por el aire a los enemigos cercanos."
                    ),

                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "lux",
                        nombreCampeon = "Lux",
                        descripcion = "Lux y Galio comparten una relación especial: él cobra vida con la magia que ella intenta ocultar. Para Lux, Galio es un guardián gigante que la hace sentir segura, alguien que transforma su poder —temido por Demacia— en fuerza protectora. Para Galio, Lux es como una chispa que lo despierta y le recuerda su propósito: defender a los suyos de cualquier amenaza, incluso de la magia que lo anima.",
                        imagenRes = ImagenCampeones.obtenerImagen("lux")
                    )
                )
            ),

            // KAYLE
            Campeon(
                id = "kayle",
                nombre = "Kayle",
                titulo = "La Justa",
                rol = "Luchadora",
                imagenRes = ImagenCampeones.obtenerImagen("kayle"),
                historia = """
                    Nacida de un Aspecto targoniano durante el punto culminante de las Guerras Rúnicas, 
                    Kayle honra el legado de su madre al pelear por la justicia con sus alas de fuego divino.
                    Ella y su hermana gemela, Morgana, fueron las protectoras de Demacia durante años... 
                    hasta que las constantes fallas de los mortales decepcionaron a Kayle, y decidió abandonar este reino para siempre.
                    Hasta el día de hoy se cuentan leyendas sobre cómo castigó a los injustos con sus espadas ardientes, y muchos esperan que algún día regrese.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Ascenso Divino (Pasiva)",
                        descripcion = "Los ataques de Kayle se potencian con el poder de los cielos a medida que sube de nivel y gasta puntos de habilidad. Sus alas comienzan a arder a medida que obtiene velocidad de ataque, velocidad de movimiento, alcance de ataque y ondas de fuego con sus ataques."
                    ),
                    Habilidad(
                        nombre = "Explosion Radiante (Q)",
                        descripcion = "Kayle conjura un portal que invoca una espada celestial que atraviesa a sus enemigos, lo que ralentiza, daña y reduce las resistencias de todos los objetivos afectados."
                    ),
                    Habilidad(
                        nombre = "Bendición Celestial (W)",
                        descripcion = "Con la bendición de todo lo divino, Kayle se cura y se otorga velocidad de movimiento a sí misma y al aliado más cercano."
                    ),
                    Habilidad(
                        nombre = "EspadaFuego Celeste (E)",
                        descripcion = "Pasiva: la espada celestial de Kayle, Virtud, inflige daño mágico adicional a los enemigos que ataca. Activa: el siguiente ataque de Kayle castiga a su objetivo con fuego celestial, lo que inflige daño adicional proporcional a su vida faltante."
                    ),
                    Habilidad(
                        nombre = "Juicio Divino (R)",
                        descripcion = "Kayle vuelve a un aliado invulnerable e invoca a los antiguos Aspectos de la Justicia para que purifiquen el área alrededor de su objetivo con una lluvia divina de espadas."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "morgana",
                        nombreCampeon = "Morgana",
                        descripcion = "Kayle y Morgana son hermanas divididas por su visión de la justicia. Kayle representa la ley estricta y el castigo, mientras que Morgana defiende la comprensión y la libertad. Sus ideales opuestos las llevaron al conflicto, separándolas tanto en familia como en propósito. Aun así, ambas siguen unidas por un lazo profundo que ni el tiempo ni sus diferencias han podido romper del todo.",
                        imagenRes = ImagenCampeones.obtenerImagen("morgana")
                    )
                )
            ),

            // LUCIAN
            Campeon(
                id = "lucian",
                nombre = "Lucian",
                titulo = "El Purificador",
                rol = "Tirador",
                imagenRes = ImagenCampeones.obtenerImagen("lucian"),
                historia = """
                    Lucian es un lúgubre Centinela de la Luz. Armado con unas pistolas reliquia gemelas, se debe a su misión de cazar y aniquilar espectros y fantasmas.
                    Después de que el espectro Thresh asesinara a su esposa, Lucian se embarcó en el camino de la venganza. Pero incluso después de haberla traído de
                    regreso de la muerte, Lucian sigue sin conocer la paz. Enfocado y despiadado, Lucian no se detendrá ante nada para proteger a los vivos de los
                    horrores de la Niebla Negra.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Balas Luminosas (Pasiva)",
                        descripcion = "Cuando Lucian usa una habilidad, su siguiente ataque se vuelve un disparo doble. Cuando Lucian recibe una curación o un escudo de un aliado, o cuando un campeón enemigo cercano es inmovilizado, sus 2 siguientes ataques básicos infligen daño mágico adicional."
                    ),
                    Habilidad(
                        nombre = "Luz Lacerante (Q)",
                        descripcion = "Lucian dispara un rayo de luz lacerante a través de un objetivo."
                    ),
                    Habilidad(
                        nombre = "Resplandor Ardiente (W)",
                        descripcion = "Lucian dispara un misil que explota en forma de estrella, lo que marca y revela de forma breve a los enemigos. Lucian obtiene velocidad de movimiento al atacar a los enemigos marcados."
                    ),
                    Habilidad(
                        nombre = "Persecución Implacable (E)",
                        descripcion = "Lucian se desplaza una corta distancia. Los ataques de Balas Luminosas reducen el enfriamiento de Persecución Implacable."
                    ),
                    Habilidad(
                        nombre = "El Sacrificio(R)",
                        descripcion = "Lucian desata un torrente de disparos de sus armas."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "senna",
                        nombreCampeon = "Senna",
                        descripcion = "Lucian y Senna tienen una relación marcada por amor y lucha compartida. Fueron pareja y compañeros cazadores de las sombras hasta que Senna fue atrapada por la Niebla Negra. Lucian dedicó años a buscarla, y cuando finalmente lograron reunirse, volvieron a combatir lado a lado. Su vínculo es fuerte, construido en sacrificio, esperanza y una determinación inquebrantable por enfrentar la oscuridad juntos.",
                        imagenRes = ImagenCampeones.obtenerImagen("senna")
                    )
                )
            ),

            // MORGANA
            Campeon(
                id = "morgana",
                nombre = "Morgana",
                titulo = "La Caída",
                rol = "Maga",
                imagenRes = ImagenCampeones.obtenerImagen("morgana"),
                historia = """
                    Atribulada entre su naturaleza celestial y mortal, Morgana ató sus alas para aceptar su humanidad e 
                    inflige su dolor y amargura en los deshonestos y los corruptos. Rechaza las leyes y tradiciones que considera injustas
                    y pelea por la verdad desde las sombras de Demacia con escudos y cadenas de fuego oscuro, aun cuando otros tratan de reprimirla. 
                    Pero, ante todo, Morgana cree que incluso los parias y los desterrados serán capaces de elevarse de nuevo un día.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Sifón del Alma (Pasiva)",
                        descripcion = "Morgana drena el espíritu de sus enemigos y se cura mientras inflige daño a campeones, súbditos grandes y monstruos de la jungla grandes y medianos."
                    ),
                    Habilidad(
                        nombre = "Hechizo Oscuro (Q)",
                        descripcion = "Morgana inmoviliza a un enemigo con magia oscura y lo obliga a sentir el dolor que ha causado, lo que le inflige daño mágico."
                    ),
                    Habilidad(
                        nombre = "Sombra Maldita (W)",
                        descripcion = "Morgana proyecta una sombra maldita en un área que inflige daño a los enemigos que osen pisar su círculo oscuro. Reciben daño mágico prolongado que aumenta entre menos vida tenga el enemigo afectado."
                    ),
                    Habilidad(
                        nombre = "Escudo Negro (E)",
                        descripcion = "Morgana confiere a un aliado una barrera protectora de fuego estelar que absorbe daño mágico y anula efectos de control de masas hasta que se rompe."
                    ),
                    Habilidad(
                        nombre = "Grilletes del Alma (R)",
                        descripcion = "Morgana libera cadenas oscuras que ralentizan y dañan a los enemigos cercanos; si no escapan a tiempo, quedan aturdidos"
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "kayle",
                        nombreCampeon = "Kayle",
                        descripcion = "Morgana y Kayle son hermanas que crecieron unidas, pero sus caminos se separaron por sus ideas opuestas sobre la justicia. Kayle siguió la ley absoluta y el castigo, mientras Morgana defendió la empatía y la libertad. Ese choque las enfrentó y las distanció, convirtiendo su lazo familiar en un conflicto eterno entre deber y compasión.",
                        imagenRes = ImagenCampeones.obtenerImagen("kayle")
                    )
                )
            ),

            // POPPY
            Campeon(
                id = "poppy",
                nombre = "Poppy",
                titulo = "Guardiana del Martillo",
                rol = "Tanque",
                imagenRes = ImagenCampeones.obtenerImagen("poppy"),
                historia = """
                    A Runaterra no le hacen falta campeones valientes, pero pocos son tan tenaces como Poppy.
                    Como portadora del legendario martillo de Orlon, un arma que la supera al doble de tamaño, esta determinada yordle 
                    ha pasado años en búsqueda del aclamado ''Héroe de Demacia'', quien se dice es su legítimo dueño. 
                    Hasta entonces, ella se dirige con diligencia hacia la batalla y repele a los enemigos del reino con cada impacto giratorio.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Embajadora de Hierro (Pasiva)",
                        descripcion = "Poppy arroja su escudo, que rebota contra el objetivo. Lo puede recoger para obtener un escudo temporal."
                    ),
                    Habilidad(
                        nombre = "Impacto de Martillo (Q)",
                        descripcion = "Poppy agita su martillo, lo que inflige daño y crea un área que ralentiza a los enemigos y estalla luego de un rato."
                    ),
                    Habilidad(
                        nombre = "Presencia Inalterable(W)",
                        descripcion = "Poppy gana armadura y resistencia mágica pasivamente, aumentando cuando tiene poca vida. Al activar la habilidad obtiene velocidad de movimiento y bloquea desplazamientos enemigos, dejándolos ralentizados y anclados."
                    ),
                    Habilidad(
                        nombre = "Carga Heroica (E)",
                        descripcion = "Poppy se desplaza hacia el objetivo y lo empuja. Si el objetivo choca con un muro, queda aturdido."
                    ),
                    Habilidad(
                        nombre = "Veredicto de la Guardiana (R)",
                        descripcion = "Poppy canaliza un golpe con martillo lanzando muy lejos a los enemigos."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "galio",
                        nombreCampeon = "Galio",
                        descripcion = "Poppy y Galio comparten un respeto silencioso como defensores de Demacia. Poppy ve en Galio un símbolo imponente de protección, un gigante que encarna el deber que ella intenta cumplir con su martillo. Galio, por su parte, reconoce en Poppy una valentía pura y constante, muy distinta a su tamaño. No son cercanos en lo personal, pero ambos representan el espíritu de defensa inquebrantable del reino.",
                        imagenRes = ImagenCampeones.obtenerImagen("galio")
                    )
                )
            ),

            // QUINN
            Campeon(
                id = "quinn",
                nombre = "Quinn",
                titulo = "Las Alas de Demacia",
                rol = "Tirador",
                imagenRes = ImagenCampeones.obtenerImagen("quinn"),
                historia = """
                    Quinn es una caballero y exploradora de Demacia que se embarca en misiones que la llevan al mismo núcleo del territorio enemigo. 
                    Comparte un vínculo inquebrantable con su legendaria águila, Valor, y sus enemigos a menudo quedan derrotados antes de darse cuenta
                    de que peleaban contra no uno, sino dos de los más grandes héroes del reino. Con agilidad y acrobacias cuando la situación lo amerita, 
                    Quinn empuña su ballesta mientras que Valor marca a sus escurridizos objetivos desde los cielos, lo que los vuelve un dúo letal en el campo de batalla.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Hostigador (Pasiva)",
                        descripcion = "Valor, el águila de Quinn, marca como Vulnerables a los enemigos de forma periódica. El primer ataque básico de Quinn contra objetivos Vulnerables infligirá daño físico adicional."
                    ),
                    Habilidad(
                        nombre = "Ataque Cegador (Q)",
                        descripcion = "Quinn ordena a Valor que marque a un enemigo y dificulte su visión antes de dañar a todos los enemigos en el área cercana."
                    ),
                    Habilidad(
                        nombre = "Sentidos Aguzados (W)",
                        descripcion = "Otorga de forma pasiva Velocidad de Ataque y Velocidad de Movimiento a Quinn después de atacar a un objetivo Vulnerable. Al activarla, Valor revela una amplia zona cercana."
                    ),
                    Habilidad(
                        nombre = "Asalto (E)",
                        descripcion = "Quinn se lanza hacia un enemigo, le causa daño, lo ralentiza y salta sobre él,interrumpiéndolo brevemente."
                    ),
                    Habilidad(
                        nombre = "Detrás de las Líneas Enemigas (R)",
                        descripcion = "Quinn y Valor vuelan a una gran velocidad como equipo. Terminar la habilidad lanzará Impacto Celeste, lo que inflige daño a los enemigos cercanos y marca a los campeones para dejarlos Vulnerables."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "jarvan",
                        nombreCampeon = "Jarvan IV",
                        descripcion = "Quinn y Jarvan comparten una relación basada en deber y confianza. Quinn, como rastreadora élite, ha servido al príncipe en misiones clave, guiándolo y protegiéndolo desde las sombras con la ayuda de Valor. Jarvan respeta su precisión y valentía, mientras Quinn ve en él a un líder digno por el que vale la pena arriesgarse. Aunque no son cercanos, su vínculo nace del servicio y la lealtad a Demacia.",
                        imagenRes = ImagenCampeones.obtenerImagen("jarvan")
                    )
                )
            ),

            // SENNA
            Campeon(
                id = "senna",
                nombre = "Senna",
                titulo = "La Redentora",
                rol = "Tirador",
                imagenRes = ImagenCampeones.obtenerImagen("senna"),
                historia = """
                    Maldita desde la infancia a ser perseguida por la sobrenatural Niebla Negra, Senna se unió a una orden secreta conocida como los Centinelas 
                    de la Luz para intentar huir de tan terrible augurio. Aunque se defendió ferozmente, terminó siendo asesinada por Thresh, quien reclamó su alma
                    dentro de su cruel linterna. Pero la Centinela se negó a perder la esperanza. Durante su cautiverio, Senna aprendió a controlar la niebla para
                    eventualmente regresar de entre los muertos, aunque cambiada para siempre. Ahora que blande tanto la oscuridad como la luz, Senna busca acabar 
                    con la amenaza de la Niebla Negra de una vez por todas, un disparo a la vez, redimiendo a las almas que la Ruina reclamó.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Absolución (Pasiva)",
                        descripcion = "Senna recolecta almas para aumentar su daño, alcance y crítico. Sus ataques cargan más lento, pero golpean más fuerte y le otorgan velocidad de movimiento"
                    ),
                    Habilidad(
                        nombre = "Oscuridad Lacerante (Q)",
                        descripcion = "Desde los dos compartimentos de su cañón reliquia, Senna dispara un rayo combinado de luz y sombra contra un objetivo, lo que cura a aliados y daña a enemigos."
                    ),
                    Habilidad(
                        nombre = "Abrazo Final (W)",
                        descripcion = "Senna lanza una ola de Niebla Negra. Si impacta a un enemigo, la oleada hambrienta se abalanza sobre él para inmovilizarlo, junto con todas las unidades cercanas después de un momento."
                    ),
                    Habilidad(
                        nombre = "Maldición de la Niebla Negra (E)",
                        descripcion = "Senna libera una niebla que vuelve espectrales y camufla a los aliados dentro de ella, otorgándoles velocidad de movimiento y no seleccionabilidad."
                    ),
                    Habilidad(
                        nombre = "Cañón de Sombras (R)",
                        descripcion = "Senna invoca las piedras reliquia de los Centinelas caídos, partiendo su cañón reliquia en un despliegue de sombra y luz. Después dispara un rayo global que escuda a los aliados contra el daño, mientras los enemigos en el centro reciben daño."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "lucian",
                        nombreCampeon = "Lucian",
                        descripcion = "Senna y Lucian tienen una relación de amor que trasciende la muerte. Senna fue liberada de la Niebla Negra, y al reunirse con Lucian volvieron a luchar junto a él. Su vínculo está hecho de sacrificio, esperanza y una misión compartida de purgar la oscuridad.",
                        imagenRes = ImagenCampeones.obtenerImagen("lucian")
                    )
                )
            ),

            // SHYVANA
            Campeon(
                id = "shyvana",
                nombre = "Shyvana",
                titulo = "La Medio Dragón",
                rol = "Luchadora",
                imagenRes = ImagenCampeones.obtenerImagen("shyvana"),
                historia = """
                    Shyvana es una criatura que tiene la magia de un fragmento rúnico ardiendo dentro de su corazón. Aunque a menudo parece humanoide,
                    puede tomar su verdadera forma como un dragón mientras incinera a sus enemigos con su aliento en llamas. Después de salvarle la vida al príncipe
                    Jarvan IV, Shyvana ahora sirve en su guardia real mientras busca la aceptación de la desconfiada gente de Demacia.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Furia de la Hija del Dragón (Pasiva)",
                        descripcion = "Shyvana inflige daño adicional a dragones y obtiene armadura y resistencia mágica. Shyvana obtiene más armadura y resistencia mágica adicionales conforme ella y sus aliados maten más dragones."
                    ),
                    Habilidad(
                        nombre = "Mordida Gemela (Q)",
                        descripcion = "Shyvana realiza un ataque doble y gana velocidad de ataque; sus básicos reducen su enfriamiento. En forma de dragón, el ataque golpea en área frente a ella."
                    ),
                    Habilidad(
                        nombre = "Quemadura (W)",
                        descripcion = "Shyvana se envuelve en fuego, dañando por segundo a los enemigos cercanos y ganando velocidad. Sus ataques prolongan la quemadura y, en forma de dragón, el área del fuego aumenta."
                    ),
                    Habilidad(
                        nombre = "Aliento de Fuego (E)",
                        descripcion = "Shyvana lanza una bola de fuego que marca a los enemigos; atacarlos causa daño según su vida máxima. En forma de dragón, la explosión causa daño extra y quema el suelo."
                    ),
                    Habilidad(
                        nombre = "Descendiente del Dragón (R)",
                        descripcion = "Shyvana se transforma en un dragón y vuela hacia un lugar objetivo. Los enemigos con los que se encuentre en su camino reciben Daño y son lanzados hacia su lugar objetivo. Shyvana obtiene Furia de forma pasiva y 2 de Furia con cada ataque básico."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "jarvan",
                        nombreCampeon = "Jarvan IV",
                        descripcion = "Shyvana y Jarvan comparten un vínculo de confianza y lealtad. Jarvan la aceptó cuando otros la temían por su naturaleza mitad dragón, y ella respondió convirtiéndose en su protectora más fiel. Su relación nació del respeto mutuo y de haber enfrentado numerosas batallas juntos, creando una conexión fuerte marcada por gratitud y compromiso con Demacia.",
                        imagenRes = ImagenCampeones.obtenerImagen("jarvan")
                    )
                )
            ),

            // SONA
            Campeon(
                id = "sona",
                nombre = "Sona",
                titulo = "Virtuosa de las Cuerdas",
                rol = "Maga",
                imagenRes = ImagenCampeones.obtenerImagen("sona"),
                historia = """
                    Sona es la virtuosa demaciana más destacada del encordado etwahl. Habla solo a través de sus agraciados acordes y vibrantes arias. 
                    Estos elegantes modales la volvieron muy querida por la aristocracia, pero otros sospechan que sus hechizantes melodías en verdad emanan magia, 
                    un tabú en Demacia. Silenciosa con los extraños pero de algún modo comprendida por sus compañeros cercanos, Sona utiliza sus armonías no solo 
                    para curar a aliados heridos, sino también para acabar con enemigos desprevenidos.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Acorde Dominante (Pasiva)",
                        descripcion = "Sona gana aceleración de habilidad al usar sus hechizos; al llegar al límite, reduce el enfriamiento de su definitiva con usos exitosos. Además, tras lanzar varios hechizos, su siguiente ataque inflige daño extra y aplica un efecto según su última habilidad usada"
                    ),
                    Habilidad(
                        nombre = "Himno del Valor (Q)",
                        descripcion = "Sona lanza ondas que dañan a dos enemigos prioritarios y genera un aura que otorga daño adicional al siguiente ataque de los aliados cercanos"
                    ),
                    Habilidad(
                        nombre = "Aria de la Perseverancia (W)",
                        descripcion = "Sona toca el Aria de la Perseverancia y envía melodías protectoras, lo que cura a Sona y a un aliado cercano herido. Sona obtiene un aura temporal que le otorga a los aliados dentro de la zona un escudo temporal."
                    ),
                    Habilidad(
                        nombre = "Canción de la Celeridad (E)",
                        descripcion = "Sona toca la Canción de la Celeridad y les otorga velocidad de movimiento adicional a los aliados cercanos. Sona obtiene un aura temporal que le otorga velocidad de movimiento adicional a los campeones aliados que entren a la zona."
                    ),
                    Habilidad(
                        nombre = "Crescendo (R)",
                        descripcion = "Sona toca su acorde definitivo para aturdir a campeones enemigos y obligarlos a bailar, lo que les inflige daño mágico."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "lux",
                        nombreCampeon = "Lux",
                        descripcion = "Sona y Lux comparten una relación cálida y cercana dentro de Demacia. Lux admira la serenidad y la gracia de Sona, mientras que Sona aprecia la luz y alegría que Lux lleva a todos lados. Aunque Sona no habla, ambas se entienden profundamente: la magia luminosa de Lux y la música etérea de Sona crean una conexión tranquila, armoniosa y llena de respeto mutuo.",
                        imagenRes = ImagenCampeones.obtenerImagen("lux")
                    )
                )
            ),

            // SYLAS
            Campeon(
                id = "sylas",
                nombre = "Sylas",
                titulo = "El Liberado",
                rol = "Mago",
                imagenRes = ImagenCampeones.obtenerImagen("sylas"),
                historia = """
                    Criado en uno de los lugares más humildes de Demacia, Sylas de Dregbourne se ha convertido en un símbolo del lado más oscuro de la Gran Ciudad.
                    Cuando era niño, su habilidad para encontrar la hechicería oculta llamó la atención de notables cazadores de magos, quienes, al final, lo apresaron
                    por utilizar esos mismos poderes contra ellos. Ahora que es libre, Sylas vive como un revolucionario curtido: utiliza la magia de aquellos que lo rodean
                    para destruir el reino al que alguna vez sirvió, y su banda de seguidores magos y marginados parece crecer más cada día.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Ráfaga de Petricita (Pasiva)",
                        descripcion = "Sylas gana cargas al lanzar hechizos; sus ataques consumen una carga para girar sus cadenas y causar daño mágico extra, otorgándole además velocidad de ataque mientras tenga cargas."
                    ),
                    Habilidad(
                        nombre = "Azote de Cadenas(Q)",
                        descripcion = "Sylas azota sus cadenas, las cuales se cruzan en la ubicación deseada, infligen daño y ralentizan a los enemigos. Tras un momento, una energía mágica estallará desde el punto de intersección e infligirá daño."
                    ),
                    Habilidad(
                        nombre = "Matarreyes (W)",
                        descripcion = "Sylas se desplaza hacia un enemigo para atacarlo con fuerza mágica, lo que inflige daño y lo cura contra campeones enemigos."
                    ),
                    Habilidad(
                        nombre = "Fuga/Abducción (E)",
                        descripcion = "Sylas se desplaza hacia una ubicación. Sylas puede volver a lanzar la habilidad para extender sus cadenas e impulsarse hacia el enemigo alcanzado."
                    ),
                    Habilidad(
                        nombre = "Usurpación (R)",
                        descripcion = "Sylas roba la habilidad definitiva del enemigo y la puede lanzar libremente."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "lux",
                        nombreCampeon = "Lux",
                        descripcion = "La relación entre Sylas y Lux es compleja. Ella lo ayudó en secreto cuando estaba preso, enseñándole magia y mostrando compasión. Sylas aprovechó esa confianza para escapar, dejando a Lux con culpa y dudas sobre su propio poder. Para Lux, Sylas es tanto un reflejo de sus miedos como de su deseo de comprender la magia que ella misma posee.",
                        imagenRes = ImagenCampeones.obtenerImagen("lux")
                    ),
                    Relacion(
                        campeonId = "garen",
                        nombreCampeon = "Garen",
                        descripcion = "Sylas y Garen son enemigos directos. Para Garen, Sylas representa la amenaza que la magia descontrolada puede causar en Demacia y la traición que puso en peligro a su pueblo. Sylas, en cambio, ve en Garen el símbolo del poder que lo oprimió y la fuerza que desea derribar.",
                        imagenRes = ImagenCampeones.obtenerImagen("garen")
                    )
                )
            ),

            // VAYNE
            Campeon(
                id = "vayne",
                nombre = "Vayne",
                titulo = "La Cazadora Nocturna",
                rol = "Tirador",
                imagenRes = ImagenCampeones.obtenerImagen("vayne"),
                historia = """
                    Shauna Vayne es una mortal e implacable cazadora de monstruos demaciana que ha dedicado su vida a encontrar y 
                    destruir al demonio que asesinó a su familia. Armada con una ballesta que lleva montada en la muñeca y un corazón
                    lleno de venganza, solo es verdaderamente feliz cuando acaba con practicantes o creaciones de las artes oscuras mientras ataca 
                    desde las sombras con una lluvia de proyectiles de plata.
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Cazadora Nocturna (Pasiva)",
                        descripcion = "Vayne caza despiadadamente a los malhechores y obtiene de Velocidad de Movimiento al avanzar hacia campeones enemigos cercanos."
                    ),
                    Habilidad(
                        nombre = "Voltereta (Q)",
                        descripcion = "Vayne realiza una voltereta y se prepara para su próximo disparo. Su siguiente ataque inflige daño adicional."
                    ),
                    Habilidad(
                        nombre = "Proyectiles de Plata (W)",
                        descripcion = "La punta de los proyectiles de Vayne está hecha de un material único, tóxico para seres malignos. El tercer ataque o habilidad consecutivos contra el mismo objetivo inflige un porcentaje de la vida máxima del objetivo como daño verdadero adicional."
                    ),
                    Habilidad(
                        nombre = "Condena (E)",
                        descripcion = "Vayne usa la pesada ballesta que lleva en su espalda y dispara un enorme proyectil a su objetivo, lanzándolo hacia atrás e infligiéndole daño. Si el objetivo impacta contra terreno, queda empalado, lo que le inflige daño adicional y lo aturde."
                    ),
                    Habilidad(
                        nombre = "Hora Final (R)",
                        descripcion = "Vayne se prepara para una confrontación épica y obtiene un aumento en su daño de ataque, invisibilidad durante Voltereta, enfriamiento reducido de Voltereta y mayor velocidad de movimiento adicional de Cazadora Nocturna"
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "garen",
                        nombreCampeon = "Garen",
                        descripcion = "Vayne y Garen no tienen una relación cercana, pero sí un contraste marcado dentro de Demacia. Garen representa la disciplina militar y la protección del reino, mientras Vayne sigue su propio camino como cazadora obsesionada con erradicar la magia oscura. Sus metas pueden coincidir, pero Vayne opera fuera de las reglas que Garen defiende, creando una tensión natural entre su justicia personal y el deber formal de Garen.",
                        imagenRes = ImagenCampeones.obtenerImagen("garen")
                    )
                )
            ),

            // XIN ZHAO
            Campeon(
                id = "xinzhao",
                nombre = "Xin Zhao",
                titulo = "El Senescal de Demacia",
                rol = "Luchador",
                imagenRes = ImagenCampeones.obtenerImagen("xinzhao"),
                historia = """
                    Xin Zhao es un determinado guerrero y leal a la dinastía regente de los Escudo de Luz. Alguna vez condenado al coliseo de combate de Noxus,
                    sobrevivió a un sin fin de batallas de gladiadores, pero después de ser liberado por fuerzas demacianas, juró su vida y lealtad a sus valientes liberadores. 
                    Armado con su lanza favorita de tres filos, Xin Zhao ahora combate por su reino adoptado y reta con audacia a cualquier enemigo sin importar la situación..
                """.trimIndent(),
                habilidades = listOf(
                    Habilidad(
                        nombre = "Determinación (Pasiva)",
                        descripcion = "Cada tercer ataque inflige una bonificación de daño y cura a Xin Zhao."
                    ),
                    Habilidad(
                        nombre = "Golpe de Garra Triple (Q)",
                        descripcion = "Los siguientes tres ataques estándar de Xin Zhao infligirán daño aumentado y el tercero lanzará a un oponente por el aire."
                    ),
                    Habilidad(
                        nombre = "El Viento se Vuelve Tormenta (W)",
                        descripcion = "Xin Zhao corta frente a él con su lanza y luego hace una estocada hacia adelante que ralentiza a los enemigos afectados y los marca como desafiados."
                    ),
                    Habilidad(
                        nombre = "Carga Audaz (E)",
                        descripcion = "Xin Zhao carga contra un enemigo, con lo que obtiene velocidad de ataque aumentada e inflige daño a todos los enemigos en el área, además de ralentizarlos brevemente. Esta habilidad obtiene alcance aumentado contra objetivos desafiados."
                    ),
                    Habilidad(
                        nombre = "Guardia Creciente(R)",
                        descripcion = "Xin Zhao desafía a un enemigo, daña a los cercanos según su vida y empuja a los no desafiados, volviéndose inmune al daño de campeones fuera del área."
                    )
                ),
                relaciones = listOf(
                    Relacion(
                        campeonId = "jarvan",
                        nombreCampeon = "Jarvan IV",
                        descripcion = "Xin Zhao y Jarvan tienen una relación de lealtad absoluta. Xin Zhao juró servir al linaje de la familia real y se convirtió en el guardia y consejero más fiel del príncipe. Jarvan confía plenamente en él, no solo como guerrero, sino como alguien que estaría dispuesto a dar la vida por Demacia y por su rey. Su vínculo es respeto, honor y camaradería forjada en batalla.",
                        imagenRes = ImagenCampeones.obtenerImagen("jarvan")
                    )
                )
            )
        )
    }
}