package kultaskala

import scala.io.StdIn.*

sealed trait BaseChar(val name: String, val description: String, val alotusDia: DialogueNode):
  override def toString = name
  def puhu: String = name + ": " + alotusDia.sisalto


class GameCharacter(name: String, description: String, alotusDia: DialogueNode) extends BaseChar(name, description, alotusDia)

class Vainamoinen(name: String, description: String, alotusDia: DialogueNode) extends BaseChar(name, description, alotusDia):
  var antanutAvaimen: Boolean = false
  override def puhu =
    if !antanutAvaimen then
      Player.addItem( "Scalaovien etsijä", Item("Scalaovien etsijä", "kannettaessa ja käyttäessä näyttää salaovien sijainnit.") ) //tosin tää ei toimi koska ei välttii oo samas paikas
      antanutAvaimen = true
      name + ": " + "Tässä Scalaovien etsijä (tavaroissasi). " + alotusDia.sisalto
    else
      name + ": " + alotusDia.sisalto

class Ilmarinen(name: String, description: String, alotusDia: DialogueNode) extends BaseChar(name, description, alotusDia):
  override def puhu =
    if Player.hasItem("avaimen osa 1") && Player.hasItem("avaimen osa 2") && Player.hasItem("avaimen osa 3") then
      Player.removeItem("avaimen osa 1")
      Player.removeItem("avaimen osa 2")
      Player.removeItem("avaimen osa 3")
      Player.addItem( "Avain", Item("Avain", "avaa lukitun oven") )
      name + ": " + "Tässä korjattu avain (tavaroissasi). " + alotusDia.sisalto
    else
      name + ": " + alotusDia.sisalto

//class Peeveli(name: String, description: String, alotusDia: DialogueNode) extends BaseChar(name, description, alotusDia):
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