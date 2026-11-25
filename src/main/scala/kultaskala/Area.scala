package kultaskala

import scala.collection.mutable.Map
import scala.util.Random

/** The class `Area` represents locations in a text adventure game world. A game world
  * consists of areas. In general, an “area” can be pretty much anything: a room, a building,
  * an acre of forest, or something completely different. What different areas have in
  * common is that players can be located in them and that they can have exits leading to
  * other, neighboring areas. An area also has a name and a description.
  * @param name         the name of the area
  * @param description  a basic description of the area (typically not including information about items) */
trait Area(var name: String, var description: String):

  //private val neighbors = Map[String, Area]()

  private val doors = Map[String, Door]()
  private val items = Map[String, BaseItem]()
  private val characters = Map[String, BaseCharacter]()

  /** Returns the area that can be reached from this area by moving in the given direction. The result
    * is returned in an `Option`; `None` is returned if there is no exit in the given direction. */
  def neighbor(direction: String) : Option[Area] =
    if this.containsCharacter("Peeveli") then None
    else
      doors.get(direction) match {
        case Some(door) => Door.checkDoorArea(door)
        case None => None
      }

  def naapuri(direction: String) : Option[Area] =
    doors.get(direction).map(_.area)
  
  def neighbors: String =
    if this.doors.nonEmpty then
      val vaaratOviTyypit = Vector(SecretDoor, LabyrinthMysteriousDoor, FlyingDoor)
      val oviSuuntaVektori = this.doors.values.zip(this.doors.keys).filterNot( (ovi, suunta) => vaaratOviTyypit.contains(ovi.doorType) )
      oviSuuntaVektori.map( (ovi, suunta) => ovi.area.name.toLowerCase + " (" + suunta + ")" ).mkString(", ")
    else
      "Ympärilläsi ei ole ainuttakaan huonetta."

  def neighboringAreas: Vector[Area] =
    doors.map((a,b) => b.area).toVector

  /** Adds an exit from this area to the given area. The neighboring area is reached by moving in
    * the specified direction from this area. */
  def setDoor(direction: String, door: Door) =
    doors += direction -> door

  /** Adds exits from this area to the given areas. Calling this method is equivalent to calling
    * the `setNeighbor` method on each of the given direction–area pairs.
    * @param exits  contains pairs consisting of a direction and the neighboring area in that direction
    * @see [[setNeighbor]] */
  def setDoors(exits: Vector[(String,Door)]) =
    doors ++= exits
  
    //Ok eli tämä saattaa olla hyödyllinen tai saattaa vain tehdä vaikeammaksi lukea.
  // Ideana olisi, että tekee annetuista ovista vain sen huonelistan, missä on edessä
  // suunta ja toisena ovi. Tämän pitäisi tehdä siten, että myötäpäivään ja aloittaa ensimmmäisestä
  // eli
  // 1. North
  // 2. East
  // 3. South
  // 4. West
  // I
  def setDoors(newDoors: Vector[Door]) : Unit =
    val directions : Vector[String] = Vector("pohjoinen","itä","etelä","länsi")
     doors ++= directions.zip(newDoors).filter((a,b) => b != EmptyDoor)

  def setDoorsOfLabyrinth(newDoors: Vector[Door]) : Unit =
    val directions : Vector[String] = Vector("pohjoinen","länsi","etelä","takaisin")
     doors ++= directions.zip(newDoors).filter((a,b) => b != EmptyDoor)

  def addItem(item: BaseItem) : Unit =
    this.items.addOne(item.name.toLowerCase -> item)

  def removeItem(itemName: String) : Option[BaseItem] =
    items.remove(itemName.toLowerCase)

  def containsItem(itemName: String) : Boolean =
    items.contains(itemName.toLowerCase)

  def addCharacter(character: BaseCharacter): Unit =
    characters.addOne(character.toString.toLowerCase -> character)
  
  def addCharacter(nimi: String, vastaus: DialogueNode) =
    characters.addOne(nimi.toLowerCase -> GameCharacter(nimi, vastaus, this))

  def removeCharacter(charName: String): Option[BaseCharacter] =
    characters.remove(charName.toLowerCase)

  def containsCharacter(charName: String): Boolean =
    characters.contains(charName.toLowerCase)

  def hahmoLista = this.characters

  /** Returns a multi-line description of the area as a player sees it. This includes a basic
    * description of the area as well as information about exits and items. If there are no
    * items present, the return value has the form "DESCRIPTION\n\nExits available:
    * DIRECTIONS SEPARATED BY SPACES". If there are one or more items present, the return
    * value has the form "DESCRIPTION\nYou see here: ITEMS SEPARATED BY SPACES\n\nExits available:
    * DIRECTIONS SEPARATED BY SPACES". The items and directions are listed in an arbitrary order. */
  def fullDescription: String =
    def usableDoors = if this.containsCharacter("Peeveli") then Vector("Peeveli on huonessa, et voi poistua ennen kuin puhut hänelle") else this.doors.filter((a,b) => Door.checkDoorArea(b).isDefined).map((a,b) => Door.addDoorMarkings(a,b))
    val exitList = "\nMahdolliset reitit: " + usableDoors.mkString(", ")
    if items.isEmpty && characters.isEmpty then
      this.description + exitList
    else if items.isEmpty && characters.nonEmpty then
      val hahmoList = "\nHuoneessa on " + this.characters.values.mkString(", ") //ois kiva jos ois => hahmonNimi (hahmonNimi.description)
      this.description + hahmoList + exitList
    else if items.nonEmpty && characters.isEmpty then
      val itemsList = "\nEdessäsi näet: " + this.items.values.mkString(", ")
      this.description + itemsList + exitList
    else
      val itemsList = "\nEdessäsi näet: " + this.items.values.mkString(", ")
      val hahmoList = "\nHuoneessa on " + this.characters.values.mkString(", ")
      //tää desctription ei oikee toimi täs
      this.description + hahmoList + itemsList + exitList


  /** Returns a single-line description of the area for debugging purposes. */
  override def toString =
    this.name + ": " + this.description.replaceAll("\n", " ").take(150)

end Area

