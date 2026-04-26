<?php
/**
 * ====================================================
 * MIKROSHERBIMI 2 - PHP
 * Order Service - Menaxhon porositë
 * Port: 8081 (php -S localhost:8081)
 * ====================================================
 * 
 * Parimet e aplikuara:
 * - OCP: Klasat jane te hapura per zgjerim, te mbyllura per modifikim
 * - SRP: Cdo klase ka nje pergjegjesi
 * - DIP: Varshmeria nga interface-a dhe abstraksione
 * 
 * Endpoints:
 * GET    /api/porosi              - Merr te gjitha porositë
 * GET    /api/porosi/{id}         - Merr nje porosi sipas ID
 * POST   /api/porosi              - Krijo porosi te re
 * PUT    /api/porosi/{id}         - Perditeso porosi
 * DELETE /api/porosi/{id}         - Fshij porosi
 * GET    /api/porosi/statusi/{s}  - Porosi sipas statusit
 * GET    /api/porosi/health       - Health check
 */

// Lejo CORS per frontenden
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS");
header("Access-Control-Allow-Headers: Content-Type, Authorization");
header("Content-Type: application/json; charset=UTF-8");

// Menaxho OPTIONS request (preflight CORS)
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit();
}

// Ngarko logjiken e biznesit
require_once __DIR__ . '/logjika.php';

// Merr URL-ne e kerkeses
$uri = parse_url($_SERVER['REQUEST_URI'], PHP_URL_PATH);
$metoda = $_SERVER['REQUEST_METHOD'];

// Inicializo kontejnerin e varshmerive (Dependency Injection)
$ruajtesi = new PorosiRuajtesiMemory();
$sherbimi = new PorosiSherbimImpl($ruajtesi);
$kontrolluesi = new PorosiController($sherbimi);

// === ROUTERI ===
try {
    // Health check
    if ($uri === '/api/porosi/health' && $metoda === 'GET') {
        pergjigjeJSON(true, "Order Service po funksionon!", ["statusi" => "OK", "sherbimi" => "PHP Order Service", "port" => "8081"]);

    // Sipas statusit: /api/porosi/statusi/DUKE_U_PROCESUAR
    } elseif (preg_match('/^\/api\/porosi\/statusi\/([^\/]+)$/', $uri, $ndeshje) && $metoda === 'GET') {
        $kontrolluesi->sipasStatusit($ndeshje[1]);

    // Merr te gjitha: GET /api/porosi
    } elseif ($uri === '/api/porosi' && $metoda === 'GET') {
        $kontrolluesi->merreTeGjitha();

    // Krijo te re: POST /api/porosi
    } elseif ($uri === '/api/porosi' && $metoda === 'POST') {
        $trupi = json_decode(file_get_contents('php://input'), true);
        $kontrolluesi->krijo($trupi);

    // Veprime me ID: /api/porosi/{id}
    } elseif (preg_match('/^\/api\/porosi\/(\d+)$/', $uri, $ndeshje)) {
        $id = (int) $ndeshje[1];
        if ($metoda === 'GET') {
            $kontrolluesi->merreNgaId($id);
        } elseif ($metoda === 'PUT') {
            $trupi = json_decode(file_get_contents('php://input'), true);
            $kontrolluesi->perditeso($id, $trupi);
        } elseif ($metoda === 'DELETE') {
            $kontrolluesi->fshij($id);
        }
    } else {
        http_response_code(404);
        pergjigjeJSON(false, "Route nuk u gjet: " . $uri, null);
    }
} catch (PorosiNukUGjet $e) {
    http_response_code(404);
    pergjigjeJSON(false, $e->getMessage(), null);
} catch (Exception $e) {
    http_response_code(500);
    pergjigjeJSON(false, "Gabim i brendshëm: " . $e->getMessage(), null);
}

// === FUNKSION NDIHMËSE ===
function pergjigjeJSON(bool $sukses, string $mesazh, $te_dhenat): void {
    echo json_encode([
        "sukses"     => $sukses,
        "mesazh"     => $mesazh,
        "te_dhenat"  => $te_dhenat
    ], JSON_UNESCAPED_UNICODE | JSON_PRETTY_PRINT);
}
