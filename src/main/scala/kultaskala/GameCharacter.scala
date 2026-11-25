package kultaskala

import scala.io.StdIn.*
import scala.io.Source


trait BaseCharacter(private val name: String, private var alotusDia: DialogueNode, private var sijainti: Area):
  override def toString = name
  def puhu: String = name + ": " + alotusDia
  def moveCharacterTowards(suunta: String) =
    val vanhaSijainti = this.sijainti
    val uusiSijainti = this.sijainti.naapuri(suunta).getOrElse(this.sijainti)
    moveCharacter(uusiSijainti)

  def moveCharacter(uusiSijainti: Area) =
    val vanhaSijainti = this.sijainti
    vanhaSijainti.removeCharacter(this.name)
    uusiSijainti.addCharacter(this)
    this.sijainti = uusiSijainti

  def getStartingDialogueNode = alotusDia
  def setStartingLocation(location: Area) = sijainti = location
  def location = this.sijainti
  //en keksinyt parempaa tapaa tehdä gamecharactereiden konrtruktoriessa asioita silloin ku vaativat viittauksian itseensä
  def setAloitusDia(dialogueNode: DialogueNode) = alotusDia = dialogueNode

//PERUSHAHMOT//

class GameCharacter(name: String, alotusDia: DialogueNode, sijainti: Area) extends BaseCharacter(name, alotusDia, sijainti)

//VÄINÄMÖINEN//

val vainamoisenPuheet = NormiVastaus("No päivää! Olen tässä miettinyt, että olisiko kampelana olo mukavaa.", Some(AvaimellinenVastaus(CanSeeSecretDoors,NormiVastaus("Taidan olla taikonut sinut jo. Voin taikoa sinut uudelleen jos keksin jotain uutta, mutta en sinuna odottaisi sitä."),KeyVastaus("Ota tästä muuten taikaa. Voit nähdä sillä seinien läpi *taikoo sinut*",CanSeeSecretDoors))))
class Vainamoinen(paikka: Area) extends BaseCharacter("Väinämöinen",vainamoisenPuheet, paikka)

/*
class Vainamoinen(name: String, alotusDia: DialogueNode, sijainti: Area) extends BaseCharacter(name, alotusDia, sijainti):
  var antanutAvaimen: Boolean = false
  override def puhu =
    if !antanutAvaimen then
      Player.addItem( "Scalaovien etsijä", Item("Scalaovien etsijä", "kannettaessa ja käyttäessä näyttää salaovien sijainnit.") ) //tosin tää ei toimi koska ei välttii oo samas paikas
      antanutAvaimen = true
      name + ": " + "Tässä Scalaovien etsijä (tavaroissasi). " + alotusDia
    else
      name + ": " + alotusDia

object Vainamoinen extends GameCharacter("Väinämöinen",
  KonditionaalinenVastaus(
    if Player.hasKey(CanSeeSecretDoors) then 1 else 0,
    Vector(FunktioVastaus("Tässä Scalaovien etsijä. Nyt voit nähdä salaisia Scalaovia ja mennä niistä läpi.", Player.addKey(CanSeeSecretDoors)),
           NormiVastaus("Laulampahan teihät suohon."))
  ))
*/
def ilmarinenTakoo() =
      Player.removeItem("avaimen osa 1")
      Player.removeItem("avaimen osa 2")
      Player.removeItem("avaimen osa 3")
      val avain = KeyItem("Avain", "avaa lukitun oven", DoorKey)
      Player.addItem( avain )

val ilmarinenKeskustelut = SilentIfVastaus(if (Player.hasItem("avaimen osa 1") && Player.hasItem("avaimen osa 2") && Player.hasItem("avaimen osa 3")) then 0 else if Player.hasItem("Avain") then 1 else 0, Vector(FunktioVastaus("Tässä korjattu avain (tavaroissasi).", ilmarinenTakoo()), NormiVastaus("Hei, olen Ilmarinen. Voin korjata avaimen, jos tuot kaikki osat minulle tänne verstaalle."), NormiVastaus("Terveppä terve. Me ollaankin jo tavattu ja avaimesi sait. Meneppäs siitä häiritsemästä. Työt kutsuu.")))
class Ilmarinen(sijainti: Area) extends BaseCharacter("Ilmarinen", ilmarinenKeskustelut, sijainti)

//LENTÄVÄ SCALAKUKKO//

private def oliMaksaOljy(hahmo: BaseCharacter) =
      Player.addKey(HasFliedKey)
      Player.removeItem("scalanmaksaöljy")
      Player.move("länsi")
      hahmo.moveCharacterTowards("länsi")
private def kukkoLentanytJoKerran(hahmo: BaseCharacter) =
     if hahmo.location == Adventure.getAdventure.parveke then
        hahmo.moveCharacterTowards("länsi")
        Player.move("länsi")
     else if hahmo.location == Adventure.getAdventure.verstas then
        hahmo.moveCharacterTowards("itä")
        Player.move("itä")

def lentavaScalaKukkoKeskustelu(hahmo: BaseCharacter) : DialogueNode = AvaimellinenVastaus(HasFliedKey, FunktioVastaus("Ai hei, sinuthan minä jo tunnenkin. Jatkossa voin lennättää sinua haluamaasi paikkaan. Nyt haluanet tuonne.", kukkoLentanytJoKerran(hahmo)),TavarallinenVastausNimella("scalanmaksaöljy", FunktioVastaus("Moi, kiitos scalanmaksaöljystä. Tykkään siitä tosi paljon. Kiitokseksi lennätin sinut verstaalle. Kun haluat takaisin, puhu vain minulle uudelleen.", oliMaksaOljy(hahmo)), NormiVastaus("Moi. Voin lennättää sinut Ilmarisen luo, mutta haluan ensin scalanmaksaöljyä.\nSe on lempiherkkuani. Etsi se ja tule sitten juttelemaan minulle uudelleen.")))
class LentavaScalaKukko(alku: Area) extends BaseCharacter("Lentävä Scalakukko", NormiVastaus("temp"), alku):
  //Tämän voisi erittäin todennäköisesti tehdä paremmin mutta en juuri nyt keksi/muista miten se tehtäisiin
  def setup() : BaseCharacter =
    setAloitusDia(lentavaScalaKukkoKeskustelu(this))
    this

//ÖTÖKKÄ//

val otokkaKeskustelut = Kysymys("höpötihöpöti?", (a => if a == "höpötihöpöti" then 0 else 1), Vector(NormiVastaus("höpötihöpöti (tykkään scalaatista btw)"),NormiVastaus("höpötihöpöti(et vastannut höpötihöpöti :c)")))
class Otokka(sijainti: Area) extends BaseCharacter("Ötökkä", otokkaKeskustelut, sijainti)

def scalaPuikkoEtsinta() : String = if Player.getPlayerLocation.neighboringAreas.exists(_.containsCharacter("Peeveli")) then "Peeveli on viereisessä huoneessa" else "Peeveliä ei näy"

val scalaPuikko = KayttoItem("Scalapuikko", "Kertoo onko Peeveli viereisessäsi huoneessa.", scalaPuikkoEtsinta())

//PEEVELI//

class Peeveli(name: String, alotusDia: DialogueNode, sijainti: Area) extends BaseCharacter(name, alotusDia, sijainti):
  val file = Source.fromFile("src/main/scala/sanasto/suomenSanasto.txt")
  var vocabulary = Map[Int, Vector[String]]()
  try
    var valiVektori = Vector[String]()
    file.getLines().foreach(n => valiVektori = valiVektori :+ n)
    vocabulary = valiVektori.groupBy(_.length)
  finally
    file.close()

  val sananPituus = 8
  var peli: GameStateOfficial = GameStateOfficial(5, "", Unrevealed.toString * sananPituus, vocabulary(sananPituus)) //vocabulary(sananPituus)

  override def puhu =
    println("Kiäh kiäh vastaappa tähän. Jos sinä häviät niin minä syön sinut ja häviät pelin hih hih hiii.")
    println("Näkyvä sana tähän mennessä: " + peli.visibleWord)
    println("Arvauksia jäljellä: " + peli.missesAllowed)
    println("Arvatut kirjaimet tähän mennessä: " + peli.previousGuesses)
    val arvaus = readLine("Anna arvauksesi (yksi kirjain): ")
    val arvauksiaJaljella = peli.missesAllowed
    peli = peli.guessLetter(if arvaus.toCharArray.length > 0 then arvaus.toCharArray.apply(0) else ' ')
    if arvauksiaJaljella > peli.missesAllowed then println("VÄÄRIN")
    println("Sana nyt: " + peli.visibleWord)
    Adventure.getAdventure.peeveliSiirtyma()
    if peli.isLost then
      Adventure.getAdventure.peeveliHavitty = true
    else if !Player.hasKey(HasSeenPeeveli) then
      Player.addItem(scalaPuikko)
      Player.addKey(HasSeenPeeveli)
    ""



end Peeveli

