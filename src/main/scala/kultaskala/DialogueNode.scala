package kultaskala

sealed trait DialogueNodeType
object NormalDialogueNode extends DialogueNodeType
object QuestionDialogueNode extends DialogueNodeType
object SilentDialogueNode extends DialogueNodeType

sealed trait DialogueNode(private val dialogueNodeType: DialogueNodeType, private val sisalto: String, private val seuraava: Option[DialogueNode]):
  override def toString: String = sisalto
  def doesContinue : Boolean = seuraava.isDefined
  def nextNode(context: String): Option[DialogueNode] = seuraava
  def getDialogueNodeType = dialogueNodeType

class NormiVastaus(sisalto: String, seuraava: Option[DialogueNode] = None) extends DialogueNode(NormalDialogueNode, sisalto, seuraava)



//class Kysymys(sisalto: String, seuraava: Option[DialogueNode]) extends DialogueNode(QuestionDialogueNode, sisalto, seuraava)

/*
Käyttö: override def toString: String = sisalto(muuttuja)banaani = MuuttujaVastaus(a => s"Joku hieno ${a}", emt mitä tähän ny haluu laittaa välii?)
 */
class MuuttuvaVastaus(sisalto: String => String, muuttuja: => String, seuraava: Option[DialogueNode] = None) extends DialogueNode(NormalDialogueNode, "?", seuraava):
  override def toString: String = sisalto(muuttuja)

class FunktioVastaus(sisalto: String, funktionaalisuus: => Unit, seuraava: Option[DialogueNode] = None) extends DialogueNode(NormalDialogueNode, sisalto,seuraava):
  override def toString: String =
    funktionaalisuus
    super.toString

//Vaihtoehtoja vain 2
class AvaimellinenVastaus(key: Key, vaihtoehto1: DialogueNode, vaihtoehto2: DialogueNode) extends DialogueNode(SilentDialogueNode,"",None):
  override def nextNode(context: String): Option[DialogueNode] = if Player.hasKey(key) then Some(vaihtoehto1) else Some(vaihtoehto2)

class TavarallinenVastaus(item: Item, vaihtoehto1: DialogueNode, vaihtoehto2: DialogueNode) extends DialogueNode(SilentDialogueNode,"",None):
  override def nextNode(context: String): Option[DialogueNode] = if Player.hasItem(item.name) then Some(vaihtoehto1) else Some(vaihtoehto2)

class TavarallinenVastausNimella(itemName: String, vaihtoehto1: DialogueNode, vaihtoehto2: DialogueNode) extends DialogueNode(SilentDialogueNode,"",None):
  override def nextNode(context: String): Option[DialogueNode] = if Player.hasItem(itemName) then Some(vaihtoehto1) else Some(vaihtoehto2)

class ItemVastaus(teksti: String, item: Item, seuraava: Option[DialogueNode] = None) extends DialogueNode(NormalDialogueNode,teksti,seuraava):
  override def toString: String =
    Player.addItem(item)
    super.toString

class KeyVastaus(teksti: String, key: Key, seuraava: Option[DialogueNode] = None) extends DialogueNode(NormalDialogueNode,teksti,seuraava):
  override def toString: String =
    Player.addKey(key)
    super.toString

class Kysymys(question : String ,whichOne: String => Int, val vaihtoehdot :Vector[DialogueNode]) extends DialogueNode(QuestionDialogueNode, question, None):
  override def nextNode(context: String): Option[DialogueNode] = Some(vaihtoehdot(whichOne(context)))

class SilentIfVastaus(whichOne: => Int, val vaihtoehdot :Vector[DialogueNode]) extends DialogueNode(SilentDialogueNode, "", None):
  override def nextNode(context: String): Option[DialogueNode] = Some(vaihtoehdot(whichOne))
