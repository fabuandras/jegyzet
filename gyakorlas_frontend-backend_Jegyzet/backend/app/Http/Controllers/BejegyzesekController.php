<?php

namespace App\Http\Controllers;

use App\Models\Bejegyzesek;
use Illuminate\Http\Request;

class BejegyzesekController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        $bejegyzeseks = Bejegyzesek::with('tevekenyseg')->get();
        return response()->json($bejegyzeseks);
    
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
        $request->validate([
            'name' => 'required|min:3|max:150',
            'description' => 'required|string',
        ]);

        $bejegyzeseks = Bejegyzesek::create($request->all());

        return response()->json($bejegyzeseks, 201);
    }

    /**
     * Display the specified resource.
     */
      public function show($id)
    {
        $bejegyzeseks = Bejegyzesek::find($id);

        if (!$bejegyzeseks) {
            return response()->json(['message' => 'Nincs ilyen bejegyzés!'], 404);
        }

        return response()->json($bejegyzeseks);
    }
    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Bejegyzesek $bejegyzesek)
    {
        //
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, Bejegyzesek $bejegyzesek)
    {
         $bejegyzeseks = Bejegyzesek::find($id);

        if (!$bejegyzeseks) {
            return response()->json(['message' => 'Nincs ilyen bejegyzés!'], 404);
        }

        $request->validate([
            'name' => 'required|min:3|max:150',
            'description' => 'required|string',
        ]);

        $bejegyzeseks->update($request->all());

        return response()->json($bejegyzeseks);
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Bejegyzesek $bejegyzesek)
    {
        //
    }
}