# Resumen
Este proyecto consiste en una aplicación de escritorio básica desarrollada en Java utilizando JavaFX. El objetivo principal de este ejercicio es comprender cómo anidar diferentes paneles de distribución (layouts) para organizar los componentes visuales, además de implementar una interacción básica mediante eventos.

## Características
Anidamiento de Layouts: Introduce un contenedor horizontal (HBox) dentro de un contenedor de capas (StackPane), permitiendo combinar las propiedades de alineación de ambos.

Adición Secuencial de Nodos: Utiliza el método tradicional .getChildren().add() de forma independiente para ir construyendo la jerarquía de la interfaz paso a paso.

Modificación de Estado en Tiempo de Real: Al interactuar con el botón, la etiqueta (Label) actualiza su propiedad de texto inmediatamente de forma reactiva.
