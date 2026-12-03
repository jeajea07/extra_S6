<?php
require __DIR__ . '/vendor/autoload.php';

use chillerlan\QRCode\QRCode;
use chillerlan\QRCode\QROptions;
use chillerlan\QRCode\Output\QROutputInterface;

$config = require __DIR__ . '/config.php';

// 1. Connexion à la base
$pdo = new PDO(
    "mysql:host={$config['db_host']};dbname={$config['db_name']};charset=utf8mb4",
    $config['db_user'],
    $config['db_pass'],
    [PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION]
);

// 2. Réglages du QR code (image JPG)
$options = new QROptions([
    'outputType' => QROutputInterface::GDIMAGE_JPG,
    'scale'      => 10,    // taille de chaque carré en pixels
    'quality'    => 100,   // qualité JPG maximale
]);
$generateur = new QRCode($options);

// 3. Liste des patients : on lit uniquement l'id
$ids = $pdo->query('SELECT id FROM patients')->fetchAll(PDO::FETCH_COLUMN);

$crees = 0;
$existants = 0;
$erreurs = 0;

foreach ($ids as $id) {
    $dossier = "{$config['cdn_dir']}/$id/qrcode";
    $fichier = "$dossier/$id-qrcode.jpg";

    // 4. Déjà là ? On ne refait rien.
    if (file_exists($fichier)) {
        $existants++;
        continue;
    }

    try {
        // 5. Création du dossier s'il n'existe pas
        if (!is_dir($dossier) && !mkdir($dossier, 0755, true)) {
            throw new Exception("impossible de créer $dossier");
        }
        // 6. Génération : le QR contient le lien vers la fiche
        // Signature courte : prouve que le lien vient bien de ce programme
        //$signature = substr(hash_hmac('sha256', (string) $id, $config['cle_secrete']), 0, 16);
        //$lien = $config['lien_fiche'] . '?id=' . $id . '&sig=' . $signature;
        $lien = $config['lien_fiche'] . '?id=' . $id;

        (new QRCode($options))->render($lien, $fichier);
        $crees++;
        echo "Patient $id : QR code créé\n";
    } catch (Throwable $e) {
        $erreurs++;
        echo "Patient $id : ERREUR - " . $e->getMessage() . "\n";
    }
}
