package kultaskala

import scala.util.Random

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

  //ALUEET//
  
  private val koti        = BaseArea("Koti", "Oma koti kullan kallis. Kotona on rauhallista ja kaikki näyttäisi olevan paikallaan. Paitsi KultaScala.")

  private val scalepa     = BaseArea("Scalepa", "Olet lähikaupassasi. Täältä löytyy koko kylän tarpeet ja tänne tulet aina tekemään ostoksesi.")

  private val makuuhuone  = BaseArea("Makuuhuone", "Olet naapurisi makuuhuoneessa. Huoneessa tuoksuu aavistuksen edelleen aavistuksen puhtailta lakanoilta, jotka on vaihdettu ennen naapurisi lähtöä.\nSänky on pedattu päiväpeittoineen ja seinällä on kuva naapurisi perheestä merenrannalla.")
  val parveke             = BaseArea("Parveke", "Olet naapurisi parvekkeella. Parvekkeella on pieni pöytä tuoleineen. Läntisessä taivaanrannassa näyttäisi siintävän jotain.") //muokkaa gamecharacter, lentäväkalakukko
  private val keittio     = BaseArea("Keittiö", "Olet naapurisi keittiössä. Keittiön tasoille on jo ehtinyt kertyä hienoinen kerros pölyä. Seinällä on naapurisi perheen kalenteri,\njossa näiden viikkojen kohdalla on teksti 'Loma :)'.")
  private val olohuone    = BaseArea("Olohuone", "Olet naapurisi olohuoneessa. Kenkähyllyssä on jäljellä vain talvisaapikkaat ja oikeallasi on sohva, jolla lojuu täyteen ruksittu pakkauslista.")
  val verstas             = BaseArea("Verstas", "Olet Ilmarisen verstaassa. Hohkaava sulatusuuni tekee huoneesta erityisen kuuman, ja seinillä roikkuu monia työkaluja.") //muokkaa gamecharacter, lentäväkalakukko

  private val lammikko    = BaseArea("Lammikko", "Olet lammikon äärellä. Ympärillä on rauhallista ja kalat polskivat.") //mahd jotain KultaScalasta
  private val labyrintti: Labyrinth = Labyrinth(5)  //BaseArea("Scalainen labyrintti", "Olet scalaisessa labyrintissä. Osaatko kulkea sokkelon läpi?")

  private val piha        = BaseArea("Piha", "Olet kotipihallasi talosi edessä. Piha näyttää melko hyvin hoidetulta ja oikein viihtyisältä.")
  private val nPiha       = BaseArea("Naapurin piha", "Olet naapurisi talon edessä hänen pihallaan. Piha näyttää vähän ylikasvaneelta, koska naapurisi on ollut\npitkällä lomamatkalla eikä siten joutanut hoitamaan pihaansa. Heti naapurisi talosta länteen alkaa sankka metsä.")
  private val metsa       = BaseArea("Metsä", "Olet sankassa metsässä. Metsä on vanha ja sammaleen peittämä. Kylillä kulkee juoruja,\nettä metsä piilottelee jotain salaperäistä sisällään. Kauempana lännessä näyttäisi olevan joitain kivipinoja.")
  private val hautausmaa  = BaseArea("Hautausmaa", "Olet kylän hautausmaalla. On hiljaista ja rauhallista. Vanhat sammalpeitteiset hautakivet seisovat ylväinä pystyssä.")
  private val puisto      = BaseArea("Puistoalue", "Olet kylän puistossa. Täällä ihmiset käyvät virkistäytymissä ja lenkittämässä koiriaan. Puistossa on jäätelökoju, joka on näin kesästä kiireinen.\nPohjoisessa näkyy myös lampi, joka kuuluu puistoon. Ennen sitä on tiellä kuitenkin jymerä metalliportti kutemisajan rauhoittamiseksi.")
  private val kylatalo    = BaseArea("Kylätalo", "Olet kyläntalon edustalla. Tämä on kylä tärkein rakennus, jossa järjestetään niin tapahtumia kuin äänestetään vaaleissa.")
  private val aukio       = BaseArea("Keskusaukio", "Olet kylän keskusaukealla, josta näet monet kylän rakennukset. Takanasi on leipomo, joka tuoksuu taivaalliselta \nja sivullasi näet koulun, joka on autio kesäloman vuoksi. Myös oma talosi ja lähikauppasi näkyvät.")

  private val kaytava1  = BaseArea("Käytävä", "Olet hieman vetoisessa ja viileässä käytävässä. On hämärää, mutta näet idässä himmeää valoa.")
  private val polku  = BaseArea("Polku", "Olet kapealla polulla tiheän ryteikön keskellä. Kuulet veden loiskunnan.")

  private val tyhjyys     = EmptyArea
  private val destination = koti

  koti       .setDoors( Vector(Door(piha), EmptyDoor, EmptyDoor, EmptyDoor) )

  keittio    .setDoors( Vector(Door(olohuone),EmptyDoor,EmptyDoor,Door(parveke) ))
  parveke    .setDoors( Vector(Door(makuuhuone),Door(keittio),EmptyDoor,Door(verstas, FlyingDoor)) )
  makuuhuone .setDoors( Vector(EmptyDoor,Door(olohuone),Door(parveke),EmptyDoor) )
  olohuone   .setDoors( Vector(Door(nPiha),EmptyDoor,Door(keittio),Door(makuuhuone)) )
  verstas    .setDoors( Vector(EmptyDoor,Door(parveke, FlyingDoor),EmptyDoor,EmptyDoor) ) //mahdExtra(länsi) = ???

  piha         .setDoors( Vector(Door(kylatalo, SecretDoor),Door(aukio),Door(koti),Door(nPiha)) )
  nPiha        .setDoors( Vector(Door(puisto, SecretDoor),Door(piha),Door(olohuone),Door(metsa)) )
  metsa        .setDoors( Vector(Door(hautausmaa),EmptyDoor,Door(nPiha),Door(labyrintti)) )
  hautausmaa   .setDoors( Vector(EmptyDoor,Door(puisto),Door(piha, SecretDoor),Door(metsa)) )
  puisto       .setDoors( Vector(Door(lammikko, LockedDoor),Door(kylatalo),Door(aukio, SecretDoor),Door(hautausmaa)) )
  kylatalo     .setDoors( Vector(EmptyDoor,Door(scalepa),Door(aukio),Door(puisto)) )
  aukio        .setDoors( Vector(Door(kylatalo),Door(scalepa),EmptyDoor,Door(piha)) )
  scalepa      .setDoors( Vector(Door(kylatalo),EmptyDoor,Door(aukio),EmptyDoor) )

  kaytava1   .setDoors( Vector(EmptyDoor,Door(metsa),EmptyDoor,EmptyDoor) )

  lammikko   .setDoors( Vector(EmptyDoor,EmptyDoor,Door(puisto),Door(polku)) )
  polku   .setDoors( Vector(EmptyDoor,Door(lammikko),Door(hautausmaa),EmptyDoor) )

  labyrintti.setup(metsa, kaytava1)

  //setDoors( Vector(Door(),Door(),Door(),Door()) )
  //pohj, itä, etelä, länsi

  val player = Player.setupPlayer(koti)

  val peeveliHuoneet: Vector[Area] = Vector(piha, nPiha, metsa, hautausmaa, puisto, kylatalo, aukio, scalepa, makuuhuone, olohuone, keittio, parveke)

  //TAVARAT//

  def peeveliSiirtyma() =
      val seuraavaSijainti: Area = Random.shuffle(peeveliHuoneet.filterNot(_ == player.location)).head
      seuraavaSijainti.addCharacter(player.location.removeCharacter("Peeveli").getOrElse(GameCharacter("Ukko",NormiVastaus("Ukggels"),seuraavaSijainti)))

  def scalaVeitsiFunktio: String =
    if player.location.containsCharacter("Peeveli") then
      peeveliSiirtyma()
      "Pääsit Scalaveitsen avulla Peevelin kynsistä. Onnea!\nValittavasti veitsi murtui kamppailussa ja et voi käyttää sitä enää."
    else
      "Huoneessa ei ole Peeveliä, joten on turha käyttää Scalaveistä. Säästä se myöhempiä taisteluita varten."


  def kulhoFunktio : String =
    if Player.getPlayerLocation.containsItem("kultascala") then
       Player.addItem(Player.getPlayerLocation.removeItem("kultascala")
          .getOrElse(Item("Salainen virhe banaani","Violetti ja musta")))
          s"Laitoit KultaScalan maljaan. Nyt voitte lähteä yhdessä kotiin!"
    else
      "Et voi käyttää kulhoa mihinkään tässä huoneessa"


  koti.addItem(CharacterItem("Viisas kivi", "Viisas kivi on mukanasi kulkeva tiedon lähde. Puhu sille, kun tarvitset neuvoa.", MuuttuvaVastaus(a => s"Ympärilläsi olevat huoneet ovat ${a}.", this.player.location.neighbors), koti)) //2 muuttuvaa
  //tyhjyys.addItem(KayttoItem("Scalapuikko", "Kertoo onko Peeveli viereisessäsi huoneessa. Ei sovellu syötäväksi, toivottavasti otit omat eväät mukaan.", ???)) //teep
  scalepa.addItem(Item("Scalaatti", "Rapoisaa salaattia."))
  scalepa.addItem(Item("Scalanmaksaöljy", "Täyteläisen makuista kalanmaksaöljyä. PS. KultaScala autuaan tietämättömänä edelleen polskii iloisesti.\nPPS. KultaScalan serkusta purkissa ei voi välttämättä sanoa samaa."))
  polku.addItem(KayttoItem("Scalaveitsi", "Pelastaa sinut *kerran* Peevelin kynsistä.", scalaVeitsiFunktio))
  keittio.addItem(KayttoItem("KultaScalan malja", "Tämä on KultaScalan malja. Tarvitset sen, jotta voit saada KultaScalan tulemaan mukaasi.", kulhoFunktio))
  scalepa.addItem(Item("avaimen osa 1", "Kerää kaikki kolme osaa ja yhdistä ne saadakseksi tarvitsemasi avaimen."))
  kaytava1.addItem(Item("avaimen osa 2", "Kerää kaikki kolme osaa ja yhdistä ne saadakseksi tarvitsemasi avaimen."))
  makuuhuone.addItem(Item("avaimen osa 3", "Kerää kaikki kolme osaa ja yhdistä ne saadakseksi tarvitsemasi avaimen."))
  lammikko.addItem(CharacterItem("KultaScala", "Oma tärkeä kultakalasi KultaScala!", NormiVastaus("Ai moi! Lähdin seikkailulle"), lammikko))
  //muita tavaroita: Scalaovien etsijä (key), avain (key)

  
  //HAHMOT//
  
  nPiha.addCharacter(Vainamoinen(nPiha))
  hautausmaa.addCharacter("ChatGPT", MuuttuvaVastaus(a => s"Hei! Mitä ohjelmassa on tänään? Tässä on kattava listaus erilaisista aiheista, jotka huokuvat *ajankohtaisuutta ja isoja muutoksia*: 'kivet', 'sää' ja 'tyhjyys'.\nKultaScala on suunnassa $a. Voinko auttaa jossain muussa?", Random.shuffle(Vector("pohjoinen", "etelä", "itä", "länsi")).head))
  metsa.addCharacter(Peeveli("Peeveli", NormiVastaus("Hehheh nähdään taas pian..."), metsa)) //Olen kehittänyt ilmiömäisen pelin. En tiedä oletko kuullut siitä aikaisemmin, mutta sen nimi on Peeveli ja se toimii vähän kuin hirsipuu
  polku.addCharacter(Otokka(polku))
  parveke.addCharacter(LentavaScalaKukko(parveke).setup())
  verstas.addCharacter(Ilmarinen(verstas))
  keittio.addCharacter("Peruna", NormiVastaus("Moi. Tykkään tehdä erilaisia kepposia."))

  /** The number of turns that have passed since the start of the game. */
  var turnCount = 0
  /** The maximum number of turns that this adventure game allows before time runs out. */
  val timeLimit = 80


  /** Determines if the adventure is complete, that is, if the player has won. */
  def isComplete = this.player.location == this.destination && player.has("kultascala")

  var peeveliHavitty = false

  /** Determines whether the player has won, lost, or quit, thereby ending the game. */
  def isOver = this.isComplete || this.player.hasQuit || peeveliHavitty

  /** Returns a message that is to be displayed to the player at the beginning of the game. */
  def welcomeMessage = "\nOlet kotonasi, mutta huomaat, että lemmikkikultakalasi KultaScala on kadonnut!\nKultaScala on sinulle hyvin tärkeä etkä selviä ilman sitä. Siksi on tärkeää löytää se nopeasti.\nKannattaa varoa kuitenkin vaaroja matkan varrella. Erityisesti eräs huijaava sanataituri kannattaa kiertää kaukaa.\n\nApua saat aina komennolla apua/help."

  /** Returns a message that is to be displayed to the player at the end of the game. The message
    * will be different depending on whether the player has completed their quest. */
  def goodbyeMessage =
    "-----\n" +
      (if this.isComplete then
        "Vihdoin kotona... ja löysit KultaScalan! Onnea!"
      else if this.peeveliHavitty then
        "Voi ei! Peeveli voitti sinut.\nPeli on ohi!"
      else  // game over due to player quitting
        "Luovuttaja!")
      + "-----"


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



