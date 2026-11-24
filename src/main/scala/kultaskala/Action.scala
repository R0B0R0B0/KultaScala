package kultaskala

/** The class `Action` represents actions that a player may take in a text adventure game.
  * `Action` objects are constructed on the basis of textual commands and are, in effect,
  * parsers for such commands. An action object is immutable after creation.
  * @param input  a textual in-game command such as “go east” or “rest” */
class Action(input: String):

  private val commandText = input.trim.toLowerCase
  private val verb        = commandText.takeWhile( _ != ' ' )
  private val modifiers   = commandText.drop(verb.length).trim

  /** Causes the given player to take the action represented by this object, assuming
    * that the command was understood. Returns a description of what happened as a result
    * of the action (such as “You go west.”). The description is returned in an `Option`
    * wrapper; if the command was not recognized, `None` is returned. */
  def execute(actor: Player): Option[String] =
    this.verb match
      case "go"        => Some(actor.go(this.modifiers))
      case "rest"      => Some(actor.rest())
      case "quit"      => Some(actor.quit())
      case "ååå"       => Some("The å tastes yummy.")
      case "get"       => Some(actor.get(modifiers))
      case "drop"      => Some(actor.drop(modifiers))
      case "inventory" => Some(actor.inventory)
      case "examine"   => Some(actor.examine(modifiers))
      case "speak"     => Some(actor.puhu(modifiers))
      case "help"      => Some(actor.help)
      case "use"       => Some(actor.use(modifiers))

      case "mene"      => Some(actor.go(this.modifiers))
      case "lepää"     => Some(actor.rest())
      case "lopeta"    => Some(actor.quit())
      case "ota"       => Some(actor.get(modifiers))
      case "pudota"    => Some(actor.drop(modifiers))
      case "tavarat"   => Some(actor.inventory)
      case "tutki"     => Some(actor.examine(modifiers))
      case "puhu"      => Some(actor.puhu(modifiers))
      case "apua"      => Some(actor.help)
      case "käytä"     => Some(actor.use(modifiers))

      case other       => None
  end execute


  /** Returns a textual description of the action object, for debugging purposes. */
  override def toString = s"$verb (modifiers: $modifiers)"

end Action

