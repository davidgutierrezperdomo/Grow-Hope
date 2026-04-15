<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Grow Hope</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
      <h1>Grow Hope</h1>    
      <ul>
        <li><a href="registro.jsp">Registro</a></li>
        <li><a href="#nosotros">Nosotros</a></li>
        <li><a href="#laborsocial">Labor social</a></li>
        <li><a href="#covenios">Convenios</a></li>
      </ul>
    </header>
    <main>
        <section id="nosotros">
            <img src="${pageContext.request.contextPath}/images/imgExito.png" alt="">
            <h2>Nosotros</h2>
            <p>Somos una organización dedicada a facilitar el acceso a la alimentación para personas y familias en situación de vulnerabilidad. Nuestro propósito es cerrar la brecha de inseguridad alimentaria mediante la gestión eficiente de recursos, permitiendo que quienes enfrentan dificultades económicas puedan acceder a productos de calidad de manera gratuita y digna.</p>
        </section>
        <section id="laborsocial">
            <img src="${pageContext.request.contextPath}/images/imgD1.png" alt="">
            <h2>Labor social</h2>
            <p>Nuestra actividad principal se centra en la gestión y rescate de alimentos en óptimas condiciones para su redistribución gratuita. Actuamos como un canal logístico solidario: recolectamos excedentes de nuestros aliados comerciales y los entregamos directamente a personas y familias que enfrentan inseguridad alimentaria. De este modo, no solo combatimos el hambre, sino que también promovemos el aprovechamiento responsable de los recursos.</p>
        </section><section id="covenios">
            <img src="${pageContext.request.contextPath}/images/logosConvenio.png" alt="">
            <h2>Convenios</h2>
            <p>Trabajamos de la mano con las principales cadenas de suministro y supermercados del país para garantizar la seguridad alimentaria de nuestros protegidos. Actualmente, contamos con convenios de donación de alimentos con:</p>
            <ul>
                <li><a href="https://aratiendas.com/">Tiendas Ara</a></li>
                <li><a href="https://d1.com.co/historia/">Tiendas D1</a></li>
                <li><a href="https://tiendasisimo.com/">Ísimo</a></li>
                <li><a href="https://www.olimpica.com/">Supermercados Olímpica</a></li>
                <li><a href="https://www.exito.com/">Grupo Éxito</a></li>
            </ul>
        </section>
    </main>
</body>
</html>