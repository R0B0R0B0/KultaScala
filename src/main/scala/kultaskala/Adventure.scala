package kultaskala

/** The class `Adventure` represents text adventure games. An adventure consists of a player and
  * a number of BaseAreas that make up the game world. It provides methods for playing the game one
  * turn at a time and for checking the state of the game.
  *
  * N.B. This version of the class has a lot of “hard-coded” information that pertains to a very
  * specific adventure game that involves a small trip through a twisted forest. All newly created
  * instances of class `Adventure` are identical to each other. To create other kinds of adventure
  * games, you will need to modify or replace the source code of this class. */
class Adventure:

  /** the name of the game */
  val title = "KultaScalan seikkailut"

  private val koti        = BaseArea("Koti", "Oma koti kullan kallis. Enää puuttuu KultaScala.")

  private val scalepa     = BaseArea("Scalepa", "Olet lähikaupassasi. Täällä näyttäisi olevan kaikenlaista tavaraa.")
  private val piha        = BaseArea("Piha", "Olet kotipihallasi. ...")

  private val makuuhuone  = BaseArea("Makuuhuone", "Olet naapurisi makuuhuoneessa. ...")
  val parveke     = BaseArea("Parveke", "Olet naapurisi parvekkeella. Taivaanrannassa näyttäisi siintävän jotain.") //muokkaa gamecharacter, lentäväkalakukko
  private val keittio     = BaseArea("Keittiö", "Olet naapurisi keittiössä. ...")
  private val olohuone    = BaseArea("Olohuone", "Olet naapurisi olohuoneessa. ...")
  val verstas     = BaseArea("Verstas", "???") //muokkaa gamecharacter, lentäväkalakukko

  private val lammikko    = BaseArea("Lammikko", "Olet lammikon äärellä. ...") //mahd jotain KultaScalasta
  private val labyrintti: Labyrinth = Labyrinth(5)  //BaseArea("Scalainen labyrintti", "Olet scalaisessa labyrintissä. Osaatko kulkea sokkelon läpi?")
  //labyrintti saattaa olla isompi

  private val huone1      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone2      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone3      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone4      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone5      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone6      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone7      = BaseArea("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")

  private val kaytava1  = BaseArea("Käytävä", "Olet hieman hämärässä käytävässä. ...")
  private val kaytava2  = BaseArea("Käytävä", "Olet hieman hämärässä käytävässä. ...")

  private val tyhjyys     = EmptyArea
  private val destination = koti

  koti       .setDoors( Vector(Door(huone1), EmptyDoor, EmptyDoor, EmptyDoor) )

  keittio    .setDoors( Vector(Door(olohuone),EmptyDoor,EmptyDoor,Door(parveke) ))
  parveke    .setDoors( Vector(Door(makuuhuone),Door(keittio),EmptyDoor,Door(verstas, FlyingDoor)) )
  makuuhuone .setDoors( Vector(EmptyDoor,Door(olohuone),Door(parveke),EmptyDoor) )
  olohuone   .setDoors( Vector(Door(huone2),EmptyDoor,Door(keittio),Door(makuuhuone)) )
  verstas    .setDoors( Vector(EmptyDoor,Door(parveke, FlyingDoor),EmptyDoor,EmptyDoor) ) //mahdExtra(länsi) = ???

  huone1     .setDoors( Vector(Door(huone6, SecretDoor),Door(huone7),Door(koti),Door(huone2)) )
  huone2     .setDoors( Vector(Door(huone5, SecretDoor),Door(huone1),Door(olohuone),Door(huone3)) )
  huone3     .setDoors( Vector(Door(huone4),EmptyDoor,Door(huone2),Door(labyrintti)) )
  huone4     .setDoors( Vector(EmptyDoor,Door(huone5),Door(huone1, SecretDoor),Door(huone3)) )
  huone5     .setDoors( Vector(Door(lammikko, LockedDoor),Door(huone6),Door(huone7, SecretDoor),Door(huone4)) )
  huone6     .setDoors( Vector(EmptyDoor,Door(scalepa),Door(huone7),Door(huone5)) )
  huone7     .setDoors( Vector(Door(huone6),Door(scalepa),EmptyDoor,Door(huone1)) )
  scalepa    .setDoors( Vector(Door(huone6),EmptyDoor,Door(huone7),EmptyDoor) )

  kaytava1   .setDoors( Vector(EmptyDoor,Door(huone3),EmptyDoor,EmptyDoor) )

  lammikko   .setDoors( Vector(EmptyDoor,EmptyDoor,Door(huone5),Door(kaytava2)) )
  kaytava2   .setDoors( Vector(EmptyDoor,Door(lammikko),Door(huone4),EmptyDoor) )

  labyrintti.setup(huone3)

  //setDoors( Vector(Door(),Door(),Door(),Door()) )
  //pohj, itä, etelä, länsi
  //mietin oisko mahollista tehä toi setDoors ja makeDoorsList yhtee?

  val player = Player.getPlayer(parveke)


  koti.addItem(CharacterItem("Viisas kivi", "Viisas kivi on mukanasi kulkeva tiedon lähde. Puhu sille, kun tarvitset neuvoa.", MuuttuvaVastaus(a => s"Ympärilläsi olevat huoneet ovat ${a}.", this.player.location.neighbors), koti)) //2 muuttuvaa
  tyhjyys.addItem(Item("Scalapuikko", "Kertoo onko Peeveli viereisessäsi huoneessa."))
  tyhjyys.addItem(Item("Scalaatti", "Maistuu Ötökälle.")) //en tiiä kerrotaanko tää suoraa
  parveke.addItem(Item("Scalanmaksaöljy", "Maistuu Lentävälle Scalakukolle.")) // -*-
  tyhjyys.addItem(Item("scalaveitsi", "Pelastaa sinut kerran Peevelin kynsistä. Käytä harkiten.")) //en tiiä onko jälkimmäinen tarpeellinen
  keittio.addItem(Item("KultaScalan malja", "Tämä on KultaScalan malja. Tarvitset sen, jotta voit saada KultaScalan tulemaan mukaasi."))
  scalepa.addItem(Item("avaimen osa 1", "Kerää kaikki kolme osaa ja yhdistä ne."))
  kaytava1.addItem(Item("avaimen osa 2", "Kerää kaikki kolme osaa ja yhdistä ne."))
  tyhjyys.addItem(Item("avaimen osa 3", "Kerää kaikki kolme osaa ja yhdistä ne."))
  //muita tavaroita: Scalaovien etsijä (key), avain (key)

  lammikko.addCharacter("KultaScala", NormiVastaus("Ai moi!"))
  koti.addCharacter(Vainamoinen("Vainämöinen",NormiVastaus("Laulahan sinut suo'ohon"),koti)) // pitää muuttaa 2
  koti.addCharacter("ChatGPT", NormiVastaus("Juuh paljon asiaa."))
  huone6.addCharacter("Peeveli", NormiVastaus("Yritäp arvaap."))
  koti.addCharacter("Ötökkä", Kysymys("höpötihöpöti?", (a => if a == "höpötihöpöti" then 0 else 1), Vector(NormiVastaus("höpötihöpöti (tykkään scalaatista btw)"),NormiVastaus("höpötihöpöti(et vastannut höpötihöpöti :c)"))))
  parveke.addCharacter(LentavaScalaKukko("Lentävä Scalakukko", NormiVastaus("Terve pöytään."), parveke))
  //labyrintti.addCharacter("Talvi", NormiVastaus("???"))
  koti.addCharacter(Ilmarinen("Ilmarinen", NormiVastaus("Onkos avaimet?"),koti)) //pitää muuttaa 2
  keittio.addCharacter("Peruna", NormiVastaus("???"))

  /** The number of turns that have passed since the start of the game. */
  var turnCount = 0
  /** The maximum number of turns that this adventure game allows before time runs out. */
  val timeLimit = 80


  /** Determines if the adventure is complete, that is, if the player has won. */
  def isComplete = this.player.location == this.destination && player.has("KultaScala") && player.has("KultaScalan malja")

  /** Determines whether the player has won, lost, or quit, thereby ending the game. */
  def isOver = this.isComplete || this.player.hasQuit || this.turnCount == this.timeLimit

  /** Returns a message that is to be displayed to the player at the beginning of the game. */
  def welcomeMessage = "\nOlet kotonasi, mutta huomaat, että lemmikkikultakalasi KultaScala on kadonnut!\nKultaScala on sinulle hyvin tärkeä etkä selviä ilman sitä. Siksi on tärkeää löytää se nopeasti.\nTies vaikka mitä sille on jo ehtinyt käymään!\n\nApua saat aina komennolla apua/help."


  /** Returns a message that is to be displayed to the player at the end of the game. The message
    * will be different depending on whether the player has completed their quest. */
  def goodbyeMessage =
    if this.isComplete then
      "Vihdoin kotona... ja löysit KultaScalan! Onnea!"
    else if this.turnCount == this.timeLimit then
      "Voi ei! Aika on loppu. Et kestä enää ilman KultaScalaa ja lyyhistyt maahan.\nPeli on ohi!"
    else  // game over due to player quitting
      "Luovuttaja!"


  /** Plays a turn by executing the given in-game command, such as “go west”. Returns a textual
    * report of what happened, or an error message if the command was unknown. In the latter
    * case, no turns elapse. */
  def playTurn(command: String): String =
    val action = Action(command)
    val outcomeReport = action.execute(this.player)
    if outcomeReport.isDefined then
      this.turnCount += 1
    outcomeReport.getOrElse(s"""Tuntematon komento: "$command".""")


  //Tämäkään ei ole erityisen hyvä ja näin, mutta kattelee josko sitä jaksaa/ehtii tekemään kunnollisemmaksi
  private var currentDialogueNodeOption : Option[DialogueNode] = None
  private var currentSpeakerOption : Option[String] = None

  def setCurrentDialogue(dialogueNode: Option[DialogueNode], talker: Option[String]) =
    currentDialogueNodeOption = (dialogueNode)
    currentSpeakerOption = (talker)

  def hasDialogue = currentDialogueNodeOption.isDefined

  def currentDialogueNode : Option[DialogueNode] = currentDialogueNodeOption
  def currentSpeaker : Option[String] = currentSpeakerOption

  def printNormalDialogue(dialogueNode: DialogueNode, speakerName: String): String = s"${speakerName} : ${dialogueNode.toString}"



end Adventure

object Adventure:
  private val adventure = new Adventure()

  def getAdventure = adventure



