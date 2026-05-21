<?php

namespace App\Http\Controllers;

use App\Models\Tevekenyseg;
use Illuminate\Http\Request;

class TevekenysegController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $tevekenysegs = Tevekenyseg::all(); 
        return response()->json($tevekenysegs);
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        //
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(Request $request)
    {
        $validated = $request->validate([
            'tevekenyseg_id' => 'required|integer|exists:tevekenysegs,tevekenyseg_id',
            'osztaly_nev' => 'required|string|min:2|max:50',
            'allapot' => 'required|boolean',
        ]);

        $tevekenysegs = Tevekenyseg::create($validated);

        return response()->json($tevekenysegs, 201);
    
    }

    /**
     * Display the specified resource.
     */
    public function show(Tevekenyseg $tevekenyseg)
    {
        //
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Tevekenyseg $tevekenyseg)
    {
        //
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, Tevekenyseg $tevekenyseg)
    {
        //
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Tevekenyseg $tevekenyseg)
    {
        //
    }
}