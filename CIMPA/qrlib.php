<?php
    require_once 'lib/phpqrcode/qrlib.php';
    // https://github.com/t0k4rt/phpqrcode.git
    //ftp: luisgracia
    //contraseña: F1pw1Z6&18,
    //https://paneles.gestionesdecuenta.com/

    if($_SERVER['REQUEST_METHOD'] == 'POST') {
        $url = trim($_POST['url']);

        if(!filter_var($url, FILTER_VALIDATE_URL)) {
           die("La URL no es válida.");
        }
        &filename='qr_temp.png';

        QRcode::png($url, $filename);
    } else {
        echo "Invalid request method.";
    }
?>