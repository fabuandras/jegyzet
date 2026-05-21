<?php

namespace Database\Seeders;

use App\Models\User;
use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;

class DatabaseSeeder extends Seeder
{
    use WithoutModelEvents;

    /**
     * Seed the application's database.
     */
    public function run(): void
    {
       
        User::factory()->count(8)->create();

        User::factory()->create([
            'name' => 'Test User',
            'email' => 'test@example.com',
            'osztaly_nev' => '10.A',
        ]);

        $tevekenysegs = Tevekenyseg::factory()->count(7)->create();

        Tevekenyseg::factory()->count(20)->recycle($tevekenysegs)->create();

        Bejegyzesek::factory()->create([
            'tevekenyseg_id' => $tevekenysegs->first()->tevekenyseg_id,
            'osztaly_nev' => '12.A',
            'allapot' => true,
        ]);
    }
    
}