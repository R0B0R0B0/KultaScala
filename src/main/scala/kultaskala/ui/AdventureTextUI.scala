package kultaskala.ui

import kultaskala.*
import scala.io.StdIn.*

/** Starts a fully text-based version of the Adventure game in the console.
  * (Cf. `startAdventureGUI`.)
  *
  * NOTE: The AdventureDraft module is not even close to being well-designed.
  * See Chapter 9.3 in the course materials. */
@main def startAdventureTextUI() =
  TextUI(Adventure.getAdventure).run()


private class TextUI(val game: Adventure):
  val player = game.player

  /** Runs the game. First, a welcome message is printed, then the player gets the chance to
    * play any number of turns until the game is over, and finally a goodbye message is printed. */
  def run() =
    println(this.game.welcomeMessage)
    while !this.game.isOver do
      this.printAreaInfo()
      if this.playTurn() then readLine("\n[Paina rivinvaihtoa päästäksesi eteenpäin]")
    println("\n" + this.game.goodbyeMessage)

  /** Prints out a description of the player character’s current location, as seen by the character. */
  def printAreaInfo() =
    val area: Area = this.player.location
    println("\n\n" + area.name)
    println("-" * area.name.length)
    println(area.fullDescription + "\n")


  /** Requests a command from the player, plays a game turn accordingly, and prints out a
    * report of what happened.  */
  //Palauttaa true jos haluaa entterin painamisen
  def playTurn() : Boolean =
    def caseNormal(node: DialogueNode) =
      println(game.printNormalDialogue(node, game.currentSpeaker.getOrElse("Virhe")))
      //readLine("\n(...)")
      game.setCurrentDialogue(node.nextNode(""), game.currentSpeaker)

    def caseQuestion(node: DialogueNode) =
      println(game.printNormalDialogue(node, game.currentSpeaker.getOrElse("Virhe")))
      game.setCurrentDialogue(node.nextNode(readLine("Vastaa: ")), game.currentSpeaker)

    def silentDialogueNode(node: DialogueNode) =
      game.setCurrentDialogue(node.nextNode(""), game.currentSpeaker)

    println()
    val command = readLine("Komento: ")
    val turnReport = this.game.playTurn(command)
    //Tämä ei todellakaan ole hyvä, mutta menköön nyt - tämä ei anna virheitä, jos kirjottaa väärin muuttujan :(( -> jos ehtii nii fiksaa
    //rikkoo asioit joten pakko fiksaa
    if command.takeWhile( _ != ' ' ).trim.toLowerCase == "puhu" || command.takeWhile( _ != ' ' ).trim.toLowerCase == "speak" then
      if !game.hasDialogue then println("Huoneessa ei ole ketään sen nimistä, jolle voisit puhua.")
      while game.hasDialogue do
        val node = game.currentDialogueNode.getOrElse(NormiVastaus("virhe #213456"))
        node.getDialogueNodeType match
          case NormalDialogueNode => caseNormal(node)
          case QuestionDialogueNode => caseQuestion(node)
          case SilentDialogueNode => silentDialogueNode(node)
      true
    else
      if turnReport.nonEmpty then
        println(turnReport)
      true

end TextUI

