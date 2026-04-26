<?php
/**
 * ====================================================
 * MODELET DHE LOGJIKA E BIZNESIT - PHP Order Service
 * ====================================================
 */

// ==========================================
// EXCEPTION E PERSONALIZUAR
// OCP: Mund te shtojme exception te reja pa modifikuar ekzistueset
// ==========================================
class PorosiNukUGjet extends RuntimeException {
    public function __construct(string $mesazh) {
        parent::__construct($mesazh);
    }
}

class ValidationGabim extends RuntimeException {
    public function __construct(string $mesazh) {
        parent::__construct($mesazh);
    }
}

// ==========================================
// MODELI - Porosi
// ==========================================
class Porosi {
    public int    $id;
    public string $klienti_emri;
    public string $klienti_email;
    public array  $artikujt;       // [{produkt_id, emri, sasia, cmimi}]
    public float  $totali;
    public string $statusi;        // PRITUR, DUKE_U_PROCESUAR, DERGUAR, PERFUNDUAR, ANULUAR
    public string $adresa_dergimit;
    public string $krijuar_ne;
    public string $perditesuar_ne;

    public function __construct(
        int    $id,
        string $klienti_emri,
        string $klienti_email,
        array  $artikujt,
        float  $totali,
        string $statusi,
        string $adresa_dergimit
    ) {
        $this->id               = $id;
        $this->klienti_emri     = $klienti_emri;
        $this->klienti_email    = $klienti_email;
        $this->artikujt         = $artikujt;
        $this->totali           = $totali;
        $this->statusi          = $statusi;
        $this->adresa_dergimit  = $adresa_dergimit;
        $this->krijuar_ne       = date('Y-m-d H:i:s');
        $this->perditesuar_ne   = date('Y-m-d H:i:s');
    }

    public function neArray(): array {
        return [
            'id'              => $this->id,
            'klienti_emri'    => $this->klienti_emri,
            'klienti_email'   => $this->klienti_email,
            'artikujt'        => $this->artikujt,
            'totali'          => $this->totali,
            'statusi'         => $this->statusi,
            'adresa_dergimit' => $this->adresa_dergimit,
            'krijuar_ne'      => $this->krijuar_ne,
            'perditesuar_ne'  => $this->perditesuar_ne,
        ];
    }
}

// ==========================================
// INTERFACE E RUAJTESIT (Repository Interface)
// DIP: Sherbimi varet nga kjo interface, jo nga implementimi
// OCP: Mund te kemi implementime te ndryshme (DB, File, Memory)
// ==========================================
interface PorosiRuajtesi {
    public function merreTeGjitha(): array;
    public function merreNgaId(int $id): ?Porosi;
    public function ruaj(Porosi $porosi): Porosi;
    public function fshij(int $id): bool;
    public function ekziston(int $id): bool;
    public function merreRadhiteshmerin(): int;
    public function merreAktive(): array;
}

// ==========================================
// IMPLEMENTIMI IN-MEMORY I RUAJTESIT
// (Ne prodhim do te ishte MySQL/PostgreSQL)
// ==========================================
class PorosiRuajtesiMemory implements PorosiRuajtesi {
    private array $porosi_db = [];
    private int   $radhiteshmer = 0;

    public function __construct() {
        // Te dhena fillestare per testim
        $this->shtoTedhenaFillestare();
    }

    private function shtoTedhenaFillestare(): void {
        $p1 = new Porosi(
            ++$this->radhiteshmer,
            "Arta Kelmendi",
            "arta@email.com",
            [["produkt_id" => 1, "emri" => "Laptop Dell XPS 15", "sasia" => 1, "cmimi" => 1299.99]],
            1299.99,
            "PERFUNDUAR",
            "Rruga Myslym Shyri, Tiranë"
        );
        $p2 = new Porosi(
            ++$this->radhiteshmer,
            "Blerim Hasani",
            "blerim@email.com",
            [
                ["produkt_id" => 2, "emri" => "iPhone 15 Pro", "sasia" => 1, "cmimi" => 999.00],
                ["produkt_id" => 5, "emri" => "Tastiere Mekanike", "sasia" => 1, "cmimi" => 129.99]
            ],
            1128.99,
            "DUKE_U_PROCESUAR",
            "Bulevardi Bajram Curri, Prishtinë"
        );
        $p3 = new Porosi(
            ++$this->radhiteshmer,
            "Drita Morina",
            "drita@email.com",
            [["produkt_id" => 3, "emri" => "Samsung TV 4K 55\"", "sasia" => 1, "cmimi" => 799.50]],
            799.50,
            "PRITUR",
            "Rruga Nënë Tereza, Shkodër"
        );
        $this->porosi_db[$p1->id] = $p1;
        $this->porosi_db[$p2->id] = $p2;
        $this->porosi_db[$p3->id] = $p3;
    }

    public function merreTeGjitha(): array {
        return array_values($this->porosi_db);
    }

    public function merreNgaId(int $id): ?Porosi {
        return $this->porosi_db[$id] ?? null;
    }

    public function ruaj(Porosi $porosi): Porosi {
        if ($porosi->id === 0) {
            $porosi->id = ++$this->radhiteshmer;
        }
        $porosi->perditesuar_ne = date('Y-m-d H:i:s');
        $this->porosi_db[$porosi->id] = $porosi;
        return $porosi;
    }

    public function fshij(int $id): bool {
        if (isset($this->porosi_db[$id])) {
            unset($this->porosi_db[$id]);
            return true;
        }
        return false;
    }

    public function ekziston(int $id): bool {
        return isset($this->porosi_db[$id]);
    }

    public function merreRadhiteshmerin(): int {
        return $this->radhiteshmer;
    }

    public function merreAktive(): array {
        return array_values(array_filter(
            $this->porosi_db,
            fn($p) => $p->statusi !== 'ANULUAR'
        ));
    }
}

// ==========================================
// INTERFACE E SHERBIMIT
// OCP: Interface eshte e mbyllur per modifikim
// ==========================================
interface PorosiSherbim {
    public function merreTeGjitha(): array;
    public function merreNgaId(int $id): Porosi;
    public function krijo(array $te_dhenat): Porosi;
    public function perditeso(int $id, array $te_dhenat): Porosi;
    public function fshij(int $id): void;
    public function merreAktive(): array;
    public function sipasStatusit(string $statusi): array;
}

// ==========================================
// IMPLEMENTIMI I SHERBIMIT
// SRP: Vetem logjika e biznesit per porositë
// DIP: Varet nga PorosiRuajtesi (interface)
// ==========================================
class PorosiSherbimImpl implements PorosiSherbim {
    
    private PorosiRuajtesi $ruajtesi;
    
    private const STATUSET_VLEFSHME = [
        'PRITUR', 'DUKE_U_PROCESUAR', 'DERGUAR', 'PERFUNDUAR', 'ANULUAR'
    ];

    // Constructor Injection (DIP)
    public function __construct(PorosiRuajtesi $ruajtesi) {
        $this->ruajtesi = $ruajtesi;
    }

    public function merreTeGjitha(): array {
        return array_map(fn($p) => $p->neArray(), $this->ruajtesi->merreTeGjitha());
    }

    public function merreNgaId(int $id): Porosi {
        $porosi = $this->ruajtesi->merreNgaId($id);
        if (!$porosi) {
            throw new PorosiNukUGjet("Porosia me ID $id nuk u gjet!");
        }
        return $porosi;
    }

    public function krijo(array $te_dhenat): Porosi {
        $this->validoTedhenaPorosie($te_dhenat);

        $totali = $this->llogaritTotalin($te_dhenat['artikujt']);

        $porosi = new Porosi(
            0, // ID do te caktohet nga ruajtesi
            $te_dhenat['klienti_emri'],
            $te_dhenat['klienti_email'],
            $te_dhenat['artikujt'],
            $totali,
            'PRITUR',
            $te_dhenat['adresa_dergimit']
        );

        return $this->ruajtesi->ruaj($porosi);
    }

    public function perditeso(int $id, array $te_dhenat): Porosi {
        $porosi = $this->merreNgaId($id);

        // Perditeso vetem fushat e dhenura
        if (isset($te_dhenat['klienti_emri'])) {
            $porosi->klienti_emri = $te_dhenat['klienti_emri'];
        }
        if (isset($te_dhenat['klienti_email'])) {
            $porosi->klienti_email = $te_dhenat['klienti_email'];
        }
        if (isset($te_dhenat['adresa_dergimit'])) {
            $porosi->adresa_dergimit = $te_dhenat['adresa_dergimit'];
        }
        if (isset($te_dhenat['statusi'])) {
            $this->validoStatusin($te_dhenat['statusi']);
            $porosi->statusi = $te_dhenat['statusi'];
        }
        if (isset($te_dhenat['artikujt'])) {
            $porosi->artikujt = $te_dhenat['artikujt'];
            $porosi->totali = $this->llogaritTotalin($te_dhenat['artikujt']);
        }

        return $this->ruajtesi->ruaj($porosi);
    }

    public function fshij(int $id): void {
        if (!$this->ruajtesi->ekziston($id)) {
            throw new PorosiNukUGjet("Porosia me ID $id nuk u gjet!");
        }
        $this->ruajtesi->fshij($id);
    }

    public function merreAktive(): array {
        return array_map(fn($p) => $p->neArray(), $this->ruajtesi->merreAktive());
    }

    public function sipasStatusit(string $statusi): array {
        $this->validoStatusin($statusi);
        $te_gjitha = $this->ruajtesi->merreTeGjitha();
        $te_filtruara = array_filter($te_gjitha, fn($p) => $p->statusi === $statusi);
        return array_map(fn($p) => $p->neArray(), array_values($te_filtruara));
    }

    // === Metoda private ndihmese ===

    private function validoTedhenaPorosie(array $te_dhenat): void {
        $fushat_detyrueshme = ['klienti_emri', 'klienti_email', 'artikujt', 'adresa_dergimit'];
        foreach ($fushat_detyrueshme as $fusha) {
            if (empty($te_dhenat[$fusha])) {
                throw new ValidationGabim("Fusha '$fusha' është e detyrueshme!");
            }
        }
        if (!is_array($te_dhenat['artikujt']) || count($te_dhenat['artikujt']) === 0) {
            throw new ValidationGabim("Porosia duhet të ketë të paktën një artikull!");
        }
    }

    private function validoStatusin(string $statusi): void {
        if (!in_array($statusi, self::STATUSET_VLEFSHME)) {
            throw new ValidationGabim("Statusi '$statusi' nuk është i vlefshëm! Statuset e vlefshme: " . implode(', ', self::STATUSET_VLEFSHME));
        }
    }

    private function llogaritTotalin(array $artikujt): float {
        return array_sum(array_map(
            fn($a) => ($a['cmimi'] ?? 0) * ($a['sasia'] ?? 1),
            $artikujt
        ));
    }
}

// ==========================================
// CONTROLLER
// SRP: Menaxhon vetem HTTP input/output
// ==========================================
class PorosiController {

    private PorosiSherbim $sherbimi;

    public function __construct(PorosiSherbim $sherbimi) {
        $this->sherbimi = $sherbimi;
    }

    public function merreTeGjitha(): void {
        $porosi = $this->sherbimi->merreTeGjitha();
        pergjigjeJSON(true, "Porositë u morën me sukses", $porosi);
    }

    public function merreNgaId(int $id): void {
        $porosi = $this->sherbimi->merreNgaId($id);
        pergjigjeJSON(true, "Porosia u gjet", $porosi->neArray());
    }

    public function krijo(array $trupi): void {
        $porosi = $this->sherbimi->krijo($trupi);
        http_response_code(201);
        pergjigjeJSON(true, "Porosia u krijua me sukses", $porosi->neArray());
    }

    public function perditeso(int $id, array $trupi): void {
        $porosi = $this->sherbimi->perditeso($id, $trupi);
        pergjigjeJSON(true, "Porosia u përditësua me sukses", $porosi->neArray());
    }

    public function fshij(int $id): void {
        $this->sherbimi->fshij($id);
        pergjigjeJSON(true, "Porosia u fshi me sukses", null);
    }

    public function sipasStatusit(string $statusi): void {
        $porosi = $this->sherbimi->sipasStatusit($statusi);
        pergjigjeJSON(true, "Porositë me status '$statusi'", $porosi);
    }
}
