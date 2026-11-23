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

class NormiVastaus(sisalto: String, seuraava: Option[DialogueNode] = None) extends DialogueNode(NormalDialogueNode,sisalto, seuraava)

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

//Onko tämä mitenkään tarpeellinen??
class KonditionaalinenVastaus(decider: => Int ,val vaihtoehdot: Vector[DialogueNode], seuraava: Option[DialogueNode] = None) extends DialogueNode(SilentDialogueNode ,"kymysys",seuraava):
  override def toString: String = vaihtoehdot(decider).toString

class Kysymys(question : String ,whichOne: String => Int, val vaihtoehdot :Vector[DialogueNode]) extends DialogueNode(QuestionDialogueNode, question, None):
  override def nextNode(context: String): Option[DialogueNode] = Some(vaihtoehdot(whichOne(context)))