<?php
return [
    // Base de données (celle utilisée par AroAina)
    'db_host' => '127.0.0.1',
    'db_name' => 'sys_sante',
    'db_user' => 'root',
    'db_pass' => '',

    // Dossier réel où le programme écrit les images
    'cdn_dir' => '/home/jeannie/Documents/IT-University/L3/EXTRA/extra_S6/qrcode/patients',

    // Lien encodé dans le QR : la page PHP
    'lien_fiche' => 'http://localhost:8000/fiche.php',

    // Clé secrète servant à signer les liens : à garder privée
    //'cle_secrete' => '937cb68c683e1423f7314ee866ea49a144ea8ba8fba850f837aeef14b61675f6',
];