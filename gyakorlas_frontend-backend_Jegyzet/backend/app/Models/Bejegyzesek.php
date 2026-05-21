<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;

class Bejegyzesek extends Model
{
    /** @use HasFactory<\Database\Factories\BejegyzesekFactory> */
    use HasFactory;

    protected $primaryKey = 'id';

    protected $fillable = [
        'tevekenyseg_id',
        'osztaly_nev',
        'allapot',
    ];

    protected $casts = [
        'allapot' => 'boolean',
    ];

    public function tevekenyseg(): BelongsTo
    {
        return $this->belongsTo(Tevekenyseg::class, 'tevekenyseg_id', 'tevekenyseg_id');
    }
}
