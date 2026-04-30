package com.miseauvert.models

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class AnimalTest {

    @Test
    fun testAnimalCreation() {
        val animal = Animal(nom = "Rex", espece = "Chien", age = 4, poids = 12.5)
        assertEquals("Rex", animal.nom)
        assertEquals("Chien", animal.espece)
        assertEquals(4, animal.age)
        assertEquals(12.5, animal.poids)
    }

    @Test
    fun testAnimalDefaultValues() {
        val animal = Animal()
        assertEquals(0, animal.id)
        assertEquals("", animal.nom)
        assertEquals("", animal.espece)
        assertNull(animal.age)
        assertNull(animal.poids)
        assertNull(animal.description)
        assertFalse(animal.carnetVaccination)
        assertFalse(animal.vaccinAJour)
        assertFalse(animal.vermifugeAJour)
    }

    @Test
    fun testAnimalChat() {
        val animal = Animal(nom = "Mina", espece = "Chat")
        assertEquals("Chat", animal.espece)
    }

    @Test
    fun testAnimalChien() {
        val animal = Animal(nom = "Rex", espece = "Chien")
        assertEquals("Chien", animal.espece)
    }

    @Test
    fun testAnimalCopy() {
        val original = Animal(nom = "Rex", espece = "Chien", age = 3)
        val copy = original.copy(nom = "Rex 2")
        assertEquals("Rex 2", copy.nom)
        assertEquals("Chien", copy.espece)
        assertEquals(3, copy.age)
    }

    @Test
    fun testAnimalNomValide() {
        val animal = Animal(nom = "Luna", espece = "Chat")
        assertTrue(animal.nom.isNotBlank())
    }

    @Test
    fun testAnimalEspeceValide() {
        val validSpecies = setOf("Chien", "Chat", "Lapin", "Oiseau", "Autre")
        val animal = Animal(nom = "Nox", espece = "Lapin")
        assertTrue(validSpecies.contains(animal.espece))
    }

    @Test
    fun testAnimalAge() {
        val animal = Animal(nom = "Rex", espece = "Chien", age = 5)
        assertEquals(5, animal.age)
    }

    @Test
    fun testAnimalPoids() {
        val animal = Animal(nom = "Rex", espece = "Chien", poids = 9.2)
        assertEquals(9.2, animal.poids)
    }

    @Test
    fun testAnimalAvecDescription() {
        val animal = Animal(nom = "Rex", espece = "Chien", description = "Tres joueur")
        assertEquals("Tres joueur", animal.description)
    }

    @Test
    fun testAnimalSansDescription() {
        val animal = Animal(nom = "Rex", espece = "Chien")
        assertNull(animal.description)
    }

    @Test
    fun testAnimalDescriptionVide() {
        val animal = Animal(nom = "Rex", espece = "Chien", description = "")
        assertEquals("", animal.description)
    }

    @Test
    fun testAnimalVaccinAJour() {
        val animal = Animal(nom = "Rex", espece = "Chien", vaccinAJour = true)
        assertTrue(animal.vaccinAJour)
    }

    @Test
    fun testAnimalVermifugeAJour() {
        val animal = Animal(nom = "Rex", espece = "Chien", vermifugeAJour = true)
        assertTrue(animal.vermifugeAJour)
    }

    @Test
    fun testAnimalModificationVaccin() {
        val animal = Animal(nom = "Rex", espece = "Chien", vaccinAJour = false)
        val updated = animal.copy(vaccinAJour = true)
        assertTrue(updated.vaccinAJour)
    }

    @Test
    fun testAnimalCarnetVaccinationP() {
        val animal = Animal(nom = "Rex", espece = "Chien", carnetVaccination = true)
        assertTrue(animal.carnetVaccination)
    }

    @Test
    fun testAnimalSansDocuments() {
        val animal = Animal(nom = "Rex", espece = "Chien")
        assertFalse(animal.carnetVaccination)
        assertFalse(animal.vaccinAJour)
        assertFalse(animal.vermifugeAJour)
    }

    @Test
    fun testAnimalModificationAge() {
        val animal = Animal(nom = "Rex", espece = "Chien", age = 2)
        val updated = animal.copy(age = 6)
        assertEquals(6, updated.age)
    }

    @Test
    fun testAnimalAgeNégatif() {
        val animal = Animal(nom = "Rex", espece = "Chien", age = -1)
        assertTrue((animal.age ?: 0) < 0)
    }

    @Test
    fun testAnimalPoidsNegatif() {
        val animal = Animal(nom = "Rex", espece = "Chien", poids = -2.3)
        assertTrue((animal.poids ?: 0.0) < 0.0)
    }

    @Test
    fun testAnimalWithPartialData() {
        val animal = Animal(nom = "Milo", espece = "Chat", age = 2)
        assertEquals("Milo", animal.nom)
        assertEquals("Chat", animal.espece)
        assertEquals(2, animal.age)
        assertNull(animal.poids)
        assertNull(animal.description)
    }

    @Test
    fun testListeAnimauxMultiples() {
        val animaux = listOf(
            Animal(nom = "Rex", espece = "Chien"),
            Animal(nom = "Mina", espece = "Chat"),
            Animal(nom = "Nox", espece = "Lapin")
        )
        assertEquals(3, animaux.size)
        assertEquals("Rex", animaux[0].nom)
        assertEquals("Mina", animaux[1].nom)
        assertEquals("Nox", animaux[2].nom)
    }
}
