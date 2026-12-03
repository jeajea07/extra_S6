<?php
$config = require __DIR__ . '/../config.php';

// 1. Lire l'id du lien et vérifier que c'est bien un nombre
$id = filter_input(INPUT_GET, 'id', FILTER_VALIDATE_INT);

if (!$id) {
    http_response_code(400);
    exit('Lien invalide.');
}

// 2. Lire le patient (sans le mot de passe)
$pdo = new PDO(
    "mysql:host={$config['db_host']};dbname={$config['db_name']};charset=utf8mb4",
    $config['db_user'],
    $config['db_pass'],
    [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION]
);
$requete = $pdo->prepare(
    'SELECT id, nom, prenom, mail, contact, poids, taille, groupe_sanguin
     FROM patients WHERE id = ?'
);
$requete->execute([$id]);
$p = $requete->fetch(PDO::FETCH_ASSOC);

if (!$p) {
    http_response_code(404);
    exit('Patient introuvable.');
}

// 3. Protéger l'affichage contre l'injection de HTML
function e($valeur) {
    return htmlspecialchars((string) $valeur, ENT_QUOTES, 'UTF-8');
}
?>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Fiche patient</title>
</head>
<body>
    <h1>Fiche patient</h1>
    <table border="1">
        <tr><th>ID</th><td><?= e($p['id']) ?></td></tr>
        <tr><th>Nom</th><td><?= e($p['nom']) ?></td></tr>
        <tr><th>Prénom</th><td><?= e($p['prenom']) ?></td></tr>
        <tr><th>Mail</th><td><?= e($p['mail']) ?></td></tr>
        <tr><th>Contact</th><td><?= e($p['contact']) ?></td></tr>
        <tr><th>Poids (kg)</th><td><?= e($p['poids']) ?></td></tr>
        <tr><th>Taille (cm)</th><td><?= e($p['taille']) ?></td></tr>
        <tr><th>Groupe sanguin</th><td><?= e($p['groupe_sanguin']) ?></td></tr>
    </table>
</body>
</html>