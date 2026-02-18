package com.example.reusear.data.database

import com.example.reusear.data.models.Badge
import com.example.reusear.data.models.DifficultyLevel
import com.example.reusear.data.models.UpcyclingProject

fun getSampleProjects(): List<UpcyclingProject> {
    return listOf(
        UpcyclingProject(
            title = "Macetero con Botellas de Plástico",
            description = "Transforma botellas de plástico en coloridos maceteros para tus plantas. Perfecto para crear un pequeño jardín vertical.",
            difficulty = DifficultyLevel.EASY,
            estimatedTime = 20,
            category = "Jardín",
            materials = listOf(
                "Botellas de plástico (1.5L o 2L)",
                "Tijeras o cúter",
                "Cuerda o alambre",
                "Tierra para plantas",
                "Pintura acrílica (opcional)"
            ),
            steps = listOf(
                "Lava bien las botellas y quita las etiquetas",
                "Corta la botella por la mitad o haz un corte lateral",
                "Haz pequeños agujeros en la base para drenaje",
                "Decora la botella con pintura si lo deseas",
                "Rellena con tierra y planta tus semillas o plantas",
                "Cuelga o coloca en un lugar con buena luz"
            ),
            imageUrl = "bottle_planter"
        ),
        UpcyclingProject(
            title = "Organizador de Escritorio con Latas",
            description = "Reutiliza latas de conserva para crear un práctico organizador de escritorio. Ideal para bolígrafos, tijeras y otros materiales.",
            difficulty = DifficultyLevel.EASY,
            estimatedTime = 30,
            category = "Oficina",
            materials = listOf(
                "Latas de conserva vacías (3-5 unidades)",
                "Papel decorativo o tela",
                "Pegamento fuerte",
                "Cartón grueso para la base",
                "Pintura en spray (opcional)"
            ),
            steps = listOf(
                "Limpia las latas y asegúrate de que no queden bordes afilados",
                "Lija los bordes con papel de lija si es necesario",
                "Pinta las latas o fórralas con papel/tela decorativa",
                "Corta una base de cartón del tamaño deseado",
                "Pega las latas sobre la base en la disposición que prefieras",
                "Deja secar completamente antes de usar"
            ),
            imageUrl = "can_organizer"
        ),
        UpcyclingProject(
            title = "Lámpara con Tarros de Cristal",
            description = "Crea una lámpara única y acogedora usando tarros de cristal. Perfecta para dar ambiente a cualquier habitación.",
            difficulty = DifficultyLevel.MEDIUM,
            estimatedTime = 45,
            category = "Decoración",
            materials = listOf(
                "Tarro de cristal grande",
                "Guirnalda de luces LED",
                "Pintura para cristal (opcional)",
                "Cuerda o yute",
                "Taladro con broca para cristal (si quieres colgarla)"
            ),
            steps = listOf(
                "Limpia bien el tarro de cristal",
                "Decora el exterior con pintura si lo deseas",
                "Introduce la guirnalda de luces LED en el tarro",
                "Asegúrate de que el cable salga por la boca del tarro",
                "Decora la boca con cuerda o yute",
                "Si quieres colgarla, haz un agujero en la tapa con cuidado",
                "Conecta y disfruta de tu nueva lámpara"
            ),
            imageUrl = "jar_lamp"
        ),
        UpcyclingProject(
            title = "Bolso con Vaqueros Viejos",
            description = "Dale una segunda vida a tus pantalones vaqueros viejos convirtiéndolos en un bolso moderno y resistente.",
            difficulty = DifficultyLevel.HARD,
            estimatedTime = 90,
            category = "Textil",
            materials = listOf(
                "Pantalones vaqueros viejos",
                "Máquina de coser o aguja e hilo resistente",
                "Tijeras de tela",
                "Cremallera o botones",
                "Tela para el forro interior (opcional)",
                "Asas de bolso o cinturón viejo"
            ),
            steps = listOf(
                "Corta las piernas del pantalón a la altura deseada",
                "Cose la parte inferior para cerrar el bolso",
                "Corta la zona de la entrepierna y cose para darle forma",
                "Añade el forro interior si lo deseas",
                "Cose una cremallera en la parte superior",
                "Fija las asas cosiendo bien para que sean resistentes",
                "Decora con bolsillos o parches si quieres personalizar"
            ),
            imageUrl = "jeans_bag"
        ),
        UpcyclingProject(
            title = "Comedero para Pájaros con Tetra Brik",
            description = "Ayuda a las aves de tu zona creando un comedero ecológico con un envase de cartón reciclado.",
            difficulty = DifficultyLevel.EASY,
            estimatedTime = 25,
            category = "Jardín",
            materials = listOf(
                "Tetra brik limpio y seco",
                "Cúter o tijeras",
                "Palo de madera o palillo largo",
                "Cuerda resistente",
                "Pintura acrílica resistente al agua"
            ),
            steps = listOf(
                "Lava y seca bien el tetra brik",
                "Corta una abertura rectangular en un lado (dejando bordes)",
                "Haz dos agujeros pequeños debajo de la abertura e inserta el palo",
                "Haz agujeros en la parte superior para pasar la cuerda",
                "Decora el exterior con pintura resistente al agua",
                "Rellena con semillas para pájaros",
                "Cuelga en un árbol o balcón"
            ),
            imageUrl = "bird_feeder"
        ),
        UpcyclingProject(
            title = "Estantería con Cajas de Madera",
            description = "Convierte cajas de madera de frutas en una estantería rústica y original para tu hogar.",
            difficulty = DifficultyLevel.MEDIUM,
            estimatedTime = 60,
            category = "Muebles",
            materials = listOf(
                "Cajas de madera (2-6 unidades)",
                "Lija",
                "Barniz o pintura",
                "Tornillos y tacos",
                "Escuadras metálicas",
                "Taladro"
            ),
            steps = listOf(
                "Lija todas las cajas para eliminar astillas",
                "Aplica barniz o pintura según tu gusto",
                "Decide la disposición de las cajas (vertical, horizontal, mixta)",
                "Une las cajas entre sí con tornillos y escuadras",
                "Fija la estructura a la pared con tacos y tornillos",
                "Decora con libros, plantas o recuerdos"
            ),
            imageUrl = "crate_shelf"
        ),
        UpcyclingProject(
            title = "Posavasos con CDs Viejos",
            description = "Reutiliza CDs rayados o que ya no uses para crear originales posavasos decorativos.",
            difficulty = DifficultyLevel.EASY,
            estimatedTime = 15,
            category = "Decoración",
            materials = listOf(
                "CDs viejos",
                "Fieltro adhesivo",
                "Tijeras",
                "Pegamento",
                "Pintura acrílica o rotuladores permanentes"
            ),
            steps = listOf(
                "Limpia los CDs con un paño suave",
                "Decora la superficie brillante con pintura o rotuladores",
                "Deja secar completamente",
                "Corta círculos de fieltro del tamaño del CD",
                "Pega el fieltro en la parte inferior para proteger las superficies",
                "Usa tus nuevos posavasos"
            ),
            imageUrl = "cd_coasters"
        ),
        UpcyclingProject(
            title = "Alfombra con Camisetas Viejas",
            description = "Transforma camisetas viejas en una suave y colorida alfombra trenzada. Proyecto perfecto para principiantes en manualidades textiles.",
            difficulty = DifficultyLevel.MEDIUM,
            estimatedTime = 120,
            category = "Textil",
            materials = listOf(
                "Camisetas viejas (5-10 según tamaño)",
                "Tijeras",
                "Aguja grande e hilo resistente",
                "Opcional: máquina de coser"
            ),
            steps = listOf(
                "Corta las camisetas en tiras largas de unos 3-4 cm de ancho",
                "Une las tiras cosiendo los extremos para hacer largas cuerdas",
                "Divide en tres cuerdas largas del mismo grosor",
                "Haz una trenza apretada con las tres cuerdas",
                "Enrolla la trenza en espiral desde el centro hacia fuera",
                "Ve cosiendo la espiral mientras enrollas para que quede firme",
                "Asegura el extremo cosiendo bien"
            ),
            imageUrl = "tshirt_rug"
        )
    )
}

fun getSampleBadges(): List<Badge> {
    return listOf(
        Badge(
            name = "Primer Paso",
            description = "Completa tu primer proyecto de upcycling",
            icon = "🌱",
            requirement = 1
        ),
        Badge(
            name = "Creador Novato",
            description = "Completa 3 proyectos",
            icon = "🔧",
            requirement = 3
        ),
        Badge(
            name = "Artesano",
            description = "Completa 5 proyectos",
            icon = "🎨",
            requirement = 5
        ),
        Badge(
            name = "Maestro del Reciclaje",
            description = "Completa 10 proyectos",
            icon = "🏆",
            requirement = 10
        ),
        Badge(
            name = "Compartidor",
            description = "Comparte 5 objetos en la comunidad",
            icon = "🤝",
            requirement = 5
        ),
        Badge(
            name = "Eco Guerrero",
            description = "Ahorra 10 kg de CO2",
            icon = "🌍",
            requirement = 10
        ),
        Badge(
            name = "Innovador",
            description = "Completa un proyecto difícil",
            icon = "💡",
            requirement = 1
        ),
        Badge(
            name = "Constante",
            description = "Mantén una racha de 7 días",
            icon = "🔥",
            requirement = 7
        )
    )
}

