package kultaskala

import kultaskala.Player.removeItem

import scala.collection.mutable
import scala.collection.mutable.Map
import scala.io.StdIn.*

/** A `Player` object represents a player character controlled by the real-life user
  * of the program.
  *
  * A player object’s state is mutable: the player’s location and possessions can change,
  * for instance.
  */
class Player:

  private var currentLocation = EmptyDoor.area      // gatherer: changes in relation to the previous location
  private var quitCommandGiven = false              // one-way flag
  private val items = Map[String, BaseItem]()
  private val keys = mutable.Buffer[Key]()

  def setStartingArea(startingArea: Area) : Unit =
    currentLocation = startingArea

  /** Determines if the player has indicated a desire to quit the game. */
  def hasQuit = this.quitCommandGiven

  /** Returns the player’s current location. */
  def location = this.currentLocation

  /** Attempts to move the player in the given direction. This is successful if there
    * is an exit from the player’s current location towards the direction name. Returns
    * a description of the result: "You go DIRECTION." or "You can't go DIRECTION." */
  def go(direction: String) =
    val destination : Option[Area] = this.location.neighbor(direction)
    this.currentLocation = destination.getOrElse(this.currentLocation)
    if destination.isDefined then s"Menet suuntaan $direction." else s"Et voi mennä suuntaan $direction."


  /** Causes the player to rest for a short while (this has no substantial effect in game terms).
    * Returns a description of what happened. */
  def rest() = "Lepäät hetken. Nyt kannattaa tosin kiirehtiä!" //jotain fancympää?


  /** Signals that the player wants to quit the game. Returns a description of what happened
    * within the game as a result (which is the empty string, in this case). */
  def quit() =
    this.quitCommandGiven = true
    ""

  def drop(nimi: String): String =
    val itemName = nimi.toLowerCase
    if has(itemName) then
      items(itemName).onItemDrop()
      items(itemName).onItemDrop()
      location.addItem(items(itemName))
      items.remove(itemName)
      s"Tiputat esineen ${itemName}."
    else
      "Sinulla ei ole tuota!"

  def examine(nimi: String) : String =
    val itemName = nimi.toLowerCase
    if has(itemName) then
      s"Tutkit tarkasti esinettä ${items(itemName)}:\n" + items(itemName).description
    else
      "Jotta voit tutkia esinettä, sinun täytyy olla se mukanasi."

  def get(nimi: String) : String =
    val itemName = nimi.toLowerCase
    if location.containsItem(itemName) then
       if itemName == "kultascala" then "Et voi ottaa kultascalaa käsilläsi."
       else
          items.addOne(itemName -> location.removeItem(itemName)
            .getOrElse(Item("Salainen virhe banaani","Violetti ja musta")))
          items(itemName).onItemPickup()
          "Otat esineen " + nimi + "."
    else
      "Huoneessa ei ole esinettä " + nimi + "."

  def inventory: String =
    if items.nonEmpty then
      s"Sinulla on mukanasi: \n ${items.values.mkString("\n")}"
    else
      "Sinulla ei ole mitään mukana tällä hetkellä."

  def has(nimi: String): Boolean =
    val itemName = nimi.toLowerCase
    items.contains(itemName)

  //ei ihan parhaalla tavalla toteutettu tällähetkellä
  def puhu(nimi: String) : String =
    val hahmonNimi = nimi.toLowerCase
    if location.containsCharacter(hahmonNimi) then
      val hahmo : BaseCharacter = location.hahmoLista(hahmonNimi)
      Adventure.getAdventure.setCurrentDialogue(Some(hahmo.getStartingDialogueNode), Some(hahmo.toString))
      location.hahmoLista(hahmonNimi).puhu
    else if this.has(hahmonNimi) && items(hahmonNimi).baseCharacter.isDefined then
      val hahmo : BaseCharacter = items(hahmonNimi).baseCharacter.getOrElse(EmptyGameCharacter)
      Adventure.getAdventure.setCurrentDialogue(Some(hahmo.getStartingDialogueNode), Some(hahmo.toString))
      items(hahmonNimi).baseCharacter.map(_.puhu).getOrElse("what, tässä on vihre: puhu kun tavara&hahmo")
    else
      "Huoneessa ei ole " + nimi + " nimistä hahmoa, jolle voisit puhua."

  def help: String =
    "Tässä on hieman apuja pelin pelaamiseen."
    + "\nPelissä on seuraavia komentoja: "
    + "\n  mene/go [suunta]       - liikut kyseiseen suuntaan, voit mennä vain näytöllä näkyviin suuntiin"
    + "\n  lepää/rest             - lepäät hetken"
    + "\n  ota/get [tavara]       - otat kyseisen tavaran, voit ottaa vain huoneessa olevia tavaroita"
    + "\n  pudota/drop [tavara]   - pudotat tavaran, voit pudottaa vain mukanasi olevia tavaroita"
    + "\n  tutki/examine [tavara] - tutkit tavaraa, voit tutkia vain mukanasi olevia tavaroita"
    + "\n  käytä/use [tavara]     - käytät tavaraa, voit käyttää vain mukanasi olevia tavaroita"
    + "\n  tavarat/inventory      - näet tavaraluettelosi (= mitä sinulla on mukana)"
    + "\n  puhu/speak [hahmo]     - juttelet hahmolle, voit jutella vain huoneessa oleville hahmoille"
    + "\n  lopeta/quit            - lopetat pelin"
    + "\n  apua/help              - saat lisäohjeita"
    + "\n\nKomennot pitää kirjoittaa perusmuodossa. Esim. 'mene pohjoinen' tai 'puhu Peeveli'. Ei ole väliä kirjoitetaanko nimet isolla vai pienellä."
    + "\nKomennot toimivat niin suomeksi kuin englanniksi, mutta (hahmojen ja tavaroiden) nimet ovat suomeksi."
    + "\nJos ilmansuunnissa on sanan ympärillä merkkejä (kuten sulkuja tai tähtiä), älä kirjoita niitä."

  def use(nimi: String): String =
    val itemName = nimi.toLowerCase
    if this.has(itemName) then
      items(itemName).use
    else
      "Jotta voit käyttää esinettä, sinulla täytyy olla se mukanasi."
  
  /** Returns a brief description of the player’s state, for debugging purposes. */
  override def toString = "Olet huoneessa " + this.location.name

end Player

object Player:

  private val player = new Player

  def hasKey(key: Key) : Boolean = player.keys.contains(key)
  def addKey(key: Key) : Unit = player.keys.addOne(key)
  def removeKey(key: Key): Option[Key] = Some(player.keys.remove(player.keys.indexOf(key)))

  def hasItem(itemName: String): Boolean = player.items.contains(itemName)
  def addItem(item: BaseItem) =
    item.onItemPickup()
    player.items.addOne(item.name.toLowerCase -> item)
  def removeItem(itemName: String) = player.items.remove(itemName)

  def move(suunta: String) = 
    player.currentLocation = player.location.naapuri(suunta).getOrElse(player.currentLocation)
  
  //Should only be called once.
  def setupPlayer(startingPosition: Area) : Player =
    player.setStartingArea(startingPosition)
    player

  def getPlayerLocation: Area = player.location