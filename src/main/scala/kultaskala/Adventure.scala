package kultaskala

/** The class `Adventure` represents text adventure games. An adventure consists of a player and
  * a number of areas that make up the game world. It provides methods for playing the game one
  * turn at a time and for checking the state of the game.
  *
  * N.B. This version of the class has a lot of “hard-coded” information that pertains to a very
  * specific adventure game that involves a small trip through a twisted forest. All newly created
  * instances of class `Adventure` are identical to each other. To create other kinds of adventure
  * games, you will need to modify or replace the source code of this class. */
class Adventure:

  /** the name of the game */
  val title = "KultaScalan seikkailut"

  private val koti        = Area("Koti", "Oma koti kullan kallis. Enää puuttuu KultaScala.")

  private val scalepa     = Area("Scalepa", "Olet lähikaupassasi. Täällä näyttäisi olevan kaikenlaista tavaraa.")
  private val piha        = Area("Piha", "Olet kotipihallasi. ...")

  private val makuuhuone  = Area("Makuuhuone", "Olet naapurisi makuuhuoneessa. ...")
  private val parveke     = Area("Parveke", "Olet naapurisi parvekkeella. Taivaanrannassa näyttäisi siintävän jotain.")
  private val keittio     = Area("Keittiö", "Olet naapurisi keittiössä. ...")
  private val olohuone    = Area("Olohuone", "Olet naapurisi olohuoneessa. ...")
  private val verstas     = Area("Verstas", "???")

  private val lammikko    = Area("Lammikko", "Olet lammikon äärellä. ...") //mahd jotain KultaScalasta
  private val labyrintti  = Area("Scalainen labyrintti", "Olet scalaisessa labyrintissä. Osaatko kulkea sokkelon läpi?")
  //labyrintti saattaa olla isompi

  private val huone1      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone2      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone3      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone4      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone5      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone6      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")
  private val huone7      = Area("Huone", "Olet tavallisessa huoneessa. Täällä ei ole mitään ihmeellistä.")

  private val kaytava1  = Area("Käytävä", "Olet hieman hämärässä käytävässä. ...")
  private val kaytava2  = Area("Käytävä", "Olet hieman hämärässä käytävässä. ...")

  private val tyhjyys     = Area("", "")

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
  huone6     .setDoors( Vector(EmptyDoor,EmptyDoor,Door(scalepa),Door(huone5)) )
  huone7     .setDoors( Vector(Door(scalepa),EmptyDoor,EmptyDoor,Door(huone1)) )
  scalepa    .setDoors( Vector(Door(huone6),EmptyDoor,Door(huone7),EmptyDoor) )

  labyrintti .setDoors( Vector(Door(tyhjyys),Door(huone3),Door(tyhjyys),Door(tyhjyys) )) //@kaikki = LabDoor (tai vastaava)
  kaytava1   .setDoors( Vector(EmptyDoor,Door(huone3),EmptyDoor,EmptyDoor) ) //huone3 = Door TAI SecretDoor

  lammikko   .setDoors( Vector(EmptyDoor,EmptyDoor,Door(huone5),Door(kaytava2)) )
  kaytava2   .setDoors( Vector(EmptyDoor,Door(lammikko),Door(huone4),EmptyDoor) ) //huone4 = Door TAI SecretDoor

  //setDoors( Vector(Door(),Door(),Door(),Door()) )
  //mietin oisko mahollista tehä toi setDoors ja makeDoorsList yhtee?

  //koti.addItem(Item("Scalaovien etsijä", "Kannettaessa ja käyttäessä näyttää salaovien sijainnit."))
  tyhjyys.addItem(Item("Viisas kivi", "Mukanasi kulkeva tiedon lähde."))
  tyhjyys.addItem(Item("Scalapuikko", "Kertoo onko Peeveli viereisessäsi huoneessa."))
  tyhjyys.addItem(Item("Scalaatti", "Maistuu Ötökälle.")) //en tiiä kerrotaanko tää suoraa
  tyhjyys.addItem(Item("Scalanmaksaöljy", "Maistuu Lentävälle Scalakukolle.")) // -*-
  tyhjyys.addItem(Item("scalaveitsi", "Pelastaa sinut kerran Peevelin kynsistä. Käytä harkiten.")) //en tiiä onko jälkimmäinen tarpeellinen
  keittio.addItem(Item("KultaScalan malja", "Tämä on KultaScalan malja. Tarvitset sen, jotta voit saada KultaScalan tulemaan mukaasi."))
  koti.addItem(Item("avaimen osa 1", "Kerää kaikki kolme osaa ja yhdistä ne.")) //scalepa
  koti.addItem(Item("avaimen osa 2", "Kerää kaikki kolme osaa ja yhdistä ne.")) //kaytava1
  koti.addItem(Item("avaimen osa 3", "Kerää kaikki kolme osaa ja yhdistä ne."))

  lammikko.addCharacter(GameCharacter("KultaScala", "se tyyppi, jota etitää", NormiRepl("Ai moi!")))
  koti.addCharacter(Vainamoinen("Väinämöinen", "joku vanha loilottaja, antaa etsijän", NormiRepl("Laulampahan teihät suohon.")))
  koti.addCharacter(GameCharacter("ChatGPT", "kaikkitietävä tyhjänpuhuja", NormiRepl("Juuh paljon asiaa.")))
  huone6.addCharacter(GameCharacter("Peeveli", "arvuutteleva vihollisesi", NormiRepl("Yritäp arvaap.")))
  koti.addCharacter(GameCharacter("Ötökkä", "??", NormiRepl("höpötihöpöti")))
  parveke.addCharacter(GameCharacter("Lentävä Scalakukko", "lennättää sinut Ilmarisen luo", NormiRepl("???")))
  labyrintti.addCharacter(GameCharacter("Talvi", "labyrinttityyppi", NormiRepl("???")))
  koti.addCharacter(Ilmarinen("Ilmarinen", "kasaa avaimen, seppä", NormiRepl("Onkos avaimet?")))
  keittio.addCharacter(GameCharacter("Peruna", "kulkee maljan kanssa karkuun", NormiRepl("???")))

  /** The character that the player controls in the game. */
  val player = Player.getPlayer(koti)

  /** The number of turns that have passed since the start of the game. */
  var turnCount = 0
  /** The maximum number of turns that this adventure game allows before time runs out. */
  val timeLimit = 80


  /** Determines if the adventure is complete, that is, if the player has won. */
  def isComplete = this.player.location == this.destination && player.has("battery") && player.has("remote")
  //voittoehot on hieman ehkä vielä pielessä

  /** Determines whether the player has won, lost, or quit, thereby ending the game. */
  def isOver = this.isComplete || this.player.hasQuit || this.turnCount == this.timeLimit

  /** Returns a message that is to be displayed to the player at the beginning of the game. */
  def welcomeMessage = "\nOlet kotonasi, mutta huomaat, että lemmikkikultakalasi KultaScala on kadonnut!\n\nJotain jotain KultaScalasta juu pitäs saada nopee takas ties mitä sille on käyny"


  /** Returns a message that is to be displayed to the player at the end of the game. The message
    * will be different depending on whether the player has completed their quest. */
  def goodbyeMessage =
    if this.isComplete then
      "Vihdoin kotona... ja löysit KultaScalan! Onnea!"
    else if this.turnCount == this.timeLimit then
      "Voi ei! Aika on loppu. Starved of entertainment, you collapse and weep like a child.\nPeli on ohi!"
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

end Adventure



