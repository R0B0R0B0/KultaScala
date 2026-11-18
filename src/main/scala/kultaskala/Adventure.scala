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
  val title = "A Forest Adventure"

  private val middle      = Area("Forest", "You are somewhere in the forest. There are a lot of trees here.\nBirds are singing.")
  private val northForest = Area("Forest", "You are somewhere in the forest. A tangle of bushes blocks further passage north.\nBirds are singing.")
  private val southForest = Area("Forest", "The forest just goes on and on.")
  private val clearing    = Area("Forest Clearing", "You are at a small clearing in the middle of the forest.\nNearly invisible, twisted paths lead in many directions.")
  private val tangle      = Area("Tangle of Bushes", "You are in a dense tangle of bushes. It's hard to see exactly where you're going.")
  private val home        = Area("Home", "Home sweet home! Now the only thing you need is a working remote control.")
  private val destination = home
  
  
  
  //Ok eli tämä saattaa olla hyödyllinen tai saattaa vain tehdä vaikeammaksi lukea.
  // Ideana olisi, että tekee annetuista ovista vain sen huonelistan, missä on edessä
  // suunta ja toisena ovi. Tämän pitäisi tehdä siten, että myötäpäivään ja aloittaa ensimmmäisestä
  // eli
  // 1. North
  // 2. East
  // 3. South
  // 4. West
  // I
  private def makeDoorsList(doors: Vector[Door]) : Vector[(String, Door)] =
     val directions : Vector[String] = Vector("north","east","south","west")
     directions.zip(doors).filter((a,b) => b != EmptyDoor)

  //middle     .setDoors(Vector("north" -> Door(northForest), "east" -> Door(tangle), "south" -> Door(southForest), "west" -> Door(clearing)   ))
  middle     .setDoors(makeDoorsList(Vector(Door(northForest),Door(tangle),Door(southForest),Door(clearing))))
  northForest.setDoors(Vector(                              "east" -> Door(tangle), "south" -> Door(middle),      "west" -> Door(clearing)   ))
  southForest.setDoors(Vector("north" -> Door(middle),      "east" -> Door(tangle), "south" -> Door(southForest), "west" -> Door(clearing)   ))
  clearing   .setDoors(Vector("north" -> Door(northForest), "east" -> Door(middle), "south" -> Door(southForest), "west" -> Door(northForest)))
  tangle     .setDoors(Vector("north" -> Door(northForest), "east" -> Door(home),   "south" -> Door(southForest), "west" -> Door(northForest)))
  home       .setDoors(Vector(                                                                                    "west" -> Door(tangle)     ))

  clearing.addItem(Item("battery", "It's a small battery cell. Looks new."))
  southForest.addItem(Item("remote", "It's the remote control for your TV.\nWhat it is doing in the forest, you have no idea.\nProblem is, there's no battery."))

  /** The character that the player controls in the game. */
  val player = Player.getPlayer(middle)

  /** The number of turns that have passed since the start of the game. */
  var turnCount = 0
  /** The maximum number of turns that this adventure game allows before time runs out. */
  val timeLimit = 40


  /** Determines if the adventure is complete, that is, if the player has won. */
  def isComplete = this.player.location == this.destination && player.has("battery") && player.has("remote")

  /** Determines whether the player has won, lost, or quit, thereby ending the game. */
  def isOver = this.isComplete || this.player.hasQuit || this.turnCount == this.timeLimit

  /** Returns a message that is to be displayed to the player at the beginning of the game. */
  def welcomeMessage = "You are lost in the woods. Find your way back home.\n\nBetter hurry, 'cause Scalatut elämät is on real soon now. And you can't miss Scalkkarit, right?"


  /** Returns a message that is to be displayed to the player at the end of the game. The message
    * will be different depending on whether the player has completed their quest. */
  def goodbyeMessage =
    if this.isComplete then
      "Home at last... and phew, just in time! Well done!"
    else if this.turnCount == this.timeLimit then
      "Oh no! Time's up. Starved of entertainment, you collapse and weep like a child.\nGame over!"
    else  // game over due to player quitting
      "Quitter!"


  /** Plays a turn by executing the given in-game command, such as “go west”. Returns a textual
    * report of what happened, or an error message if the command was unknown. In the latter
    * case, no turns elapse. */
  def playTurn(command: String): String =
    val action = Action(command)
    val outcomeReport = action.execute(this.player)
    if outcomeReport.isDefined then
      this.turnCount += 1
    outcomeReport.getOrElse(s"""Unknown command: "$command".""")

end Adventure

val EmptyDoor = Door(Area("tyhjyys", "Sinun ei pitäisi olla täällä"))

