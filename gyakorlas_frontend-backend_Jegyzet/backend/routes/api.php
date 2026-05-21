<?php
use App\Http\Controllers\BejegyzesekController;
use App\Http\Controllers\TevekenysegController;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;

Route::get('/user', function (Request $request) {
    return $request->user();
})->middleware('auth:sanctum');

Route::get('/bejegyzeseks', [BejegyzesekController::class, 'index']);

Route::get('/bejegyzeseks/{id}', [BejegyzesekController::class, 'show']);

Route::post('/bejegyzeseks', [BejegyzesekController::class, 'store']);