package kultaskala

sealed trait DialogueNode(private val sisalto: String):
  override def toString: String = sisalto

class NormiVastaus(sisalto: String) extends DialogueNode(sisalto)

/*
Käyttö: override def toString: String = sisalto(muuttuja)banaani = MuuttujaVastaus(a => s"Joku hieno ${a}", emt mitä tähän ny haluu laittaa välii?)
 */
class MuuttuvaVastaus(sisalto: String => String, muuttuja: => String) extends DialogueNode("?"):
  override def toString: String = sisalto(muuttuja)

class FunktioVastaus(sisalto: String, funktionaalisuus: => Unit) extends DialogueNode(sisalto):
  override def toString: String =
    funktionaalisuus
    super.toString

class KonditionaalinenVastaus(decider: => Int ,val vaihtoehdot: Vector[DialogueNode])
  extends DialogueNode(vaihtoehdot(decider).toString)
