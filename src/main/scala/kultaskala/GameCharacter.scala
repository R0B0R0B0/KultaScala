package kultaskala

import scala.io.StdIn.*

trait BaseCharacter(private val name: String, private val alotusDia: DialogueNode, private var sijainti: Area):
  override def toString = name
  def puhu: String = name + ": " + alotusDia
  def liiku(suunta: String) = this.sijainti = this.sijainti.neighbor(suunta).getOrElse(this.sijainti)
  def getStartingDialogueNode = alotusDia
  def setStartingLocation(location: Area) = sijainti = location


class GameCharacter(name: String, alotusDia: DialogueNode, sijainti: Area) extends BaseCharacter(name, alotusDia, sijainti)
/*
object Vainamoinen extends GameCharacter("Väinämöinen",
  KonditionaalinenVastaus(
    if Player.hasKey(CanSeeSecretDoors) then 1 else 0,
    Vector(FunktioVastaus("Tässä Scalaovien etsijä. Nyt voit nähdä salaisia Scalaovia ja mennä niistä läpi.", Player.addKey(CanSeeSecretDoors)),
           NormiVastaus("Laulampahan teihät suohon."))
  ))
*/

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
*/
class Ilmarinen(name: String, alotusDia: DialogueNode, sijainti: Area) extends BaseCharacter(name, alotusDia, sijainti):
  override def puhu =
    if Player.hasItem("avaimen osa 1") && Player.hasItem("avaimen osa 2") && Player.hasItem("avaimen osa 3") then
      Player.removeItem("avaimen osa 1")
      Player.removeItem("avaimen osa 2")
      Player.removeItem("avaimen osa 3")
      val avain = Item("Avain", "avaa lukitun oven")
      Player.addItem( avain )
      name + ": " + "Tässä korjattu avain (tavaroissasi). " + alotusDia
    else
      name + ": " + alotusDia

class LentavaScalaKukko(name: String, repliikki: DialogueNode, sijainti: Area) extends BaseCharacter(name, repliikki, sijainti):
  override def puhu =
    var mennytKerran = false
    if Player.hasItem("scalanmaksaöljy") && !mennytKerran then
      Player.removeItem("scalanmaksaöljy")
      Player.move("länsi")
      this.liiku("länsi")
      mennytKerran = true
      "Moi, kiitos scalanmaksaöljystä. Tykkään siitä tosi paljon. Kiitokseksi lennätin sinut verstaalle. Kun haluat takaisin, puhu vain minulle uudelleen."
    else if ??? then
      ???
    else
      repliikki.toString

val otokkaKeskustelut = Kysymys("höpötihöpöti?", (a => if a == "höpötihöpöti" then 0 else 1), Vector(NormiVastaus("höpötihöpöti (tykkään scalaatista btw)"),NormiVastaus("höpötihöpöti(et vastannut höpötihöpöti :c)")))
class Otokka(sijainti: Area) extends BaseCharacter("Ötökkä", otokkaKeskustelut, sijainti)

//class Peeveli(name: String, alotusDia: DialogueNode) extends BaseChar(name, alotusDia):
  //val sananPituus = 8
  //var peli = GameState(5, "", Unrevealed.toString * sananPituus, vocabulary(sananPituus))

  //override def puhu =
    //println("Näkyvä sana tähän mennessä: " + peli.visibleWord)
    //println("Arvauksia jäljellä: " + peli.missesAllowed)
    //println("Arvatut kirjaimet tähän mennessä: " + peli.previousGuesses)
    //val arvaus = readLine("Anna arvauksesi (yksi kirjain): ")
    //peli = peli.guessLetter(arvaus)
    //"Sana nyt: " + peli.visibleWord

//sit jos kerkee ja jaksaa nii tekee ne muut puhekuplat
//tost puhu metodist voi käytännös tulla fancympi mut muute tää alkaa olla fine

