package kultaskala


import kultaskala.Labyrinth.LabyrinthInBetweenArea

import scala.util.Random

class Labyrinth(val depth: Int) extends Area("Labyrinttisali", "Olet koleassa ja korkeassa salissa labyrintin sisällä. Viima virtaa läpi sammalkivisen huoneen, josta joka ilmansuuntaan kulkee käytävä."):

  def setup(startingArea: Area, endingArea: Area) : Labyrinth =
    LabyrinthInBetweenArea.setDoor("alkuun", Door(startingArea))
    this.setDoorsOfLabyrinth(createDoors(startingArea, endingArea))

    if depth ==  4 then this.addCharacter(Labyrinth.Talvi)
    this

  def createDoors(startingArea: Area, endingArea: Area): Vector[Door] =
    if depth > 0 then
      (Random.shuffle(Vector(Door(Labyrinth(depth - 1).setup(startingArea, endingArea), LabyrinthCorrectDoor), Labyrinth.WrongDoor, Labyrinth.WrongDoor)) ++ Vector(Door(startingArea)))
    else
      (Random.shuffle(Vector(Door(endingArea, LabyrinthCorrectDoor), Labyrinth.WrongDoor, Labyrinth.WrongDoor)) ++ Vector(Door(startingArea)))


object Labyrinth:
  val LabyrinthInBetweenArea = BaseArea("Jossain labyrintissa ","Olet menettänyt suuntavaistosi etkä tiedä enää minne mennä. Ainut tapa edetä on seurata jälkiäsi alkuun.")
  val WrongDoor = Door(LabyrinthInBetweenArea, LabyrinthMysteriousDoor)
  val Talvi = GameCharacter("Talvi", KeyVastaus("Oletko eksynyt? Voin auttaa. Ethän häiritse minua sen enempää, olen lepäämässä. (Voit nyt nähdä oikean reitin labyrintissa)", LabyrinthKey), EmptyDoor.area)

