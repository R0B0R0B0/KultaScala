package kultaskala

/** The class `Item` represents items in a text adventure game. Each item has a name
  * and a longer description. (In later versions of the adventure game, items may
  * have other features as well.)
  *
  * N.B. It is assumed, but not enforced by this class, that items have unique names.
  * That is, no two items in a game world have the same name.
  *
  * @param name         the item’s name
  * @param description  the item’s description */
class Item(name: String, description: String) extends BaseItem(name, description)

class KeyItem(name: String, description: String, val key: Key) extends BaseItem(name, description):
  override def onItemPickup(): Unit = Player.addKey(key)
  override def onItemDrop(): Unit = Player.removeKey(key)
end KeyItem

class KayttoItem(name: String, description: String, kayttoFunktio: => String, kertakayttoinen: Boolean = true) extends BaseItem(name, description):
  override def use: String =
    if kertakayttoinen then Player.removeItem(this.name.toLowerCase)
    kayttoFunktio

class CharacterItem(newName : String, description: String, dialogueNode: DialogueNode, location: Area) extends BaseCharacter(newName, dialogueNode, location), BaseItem(newName, description):
  override val name: String = newName
  override def baseCharacter: Option[BaseCharacter] = Some(this)

trait BaseItem(val name: String, val description: String):
   /** Returns a short textual representation of the item (its name, that is). */
   override def toString = this.name
   def onItemPickup() = ()
   def onItemDrop() = ()

   def baseCharacter : Option[BaseCharacter] = None
   def use: String = "Tätä tavaraa ei voi käyttää."
