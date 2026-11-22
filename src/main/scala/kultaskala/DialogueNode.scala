package kultaskala

sealed trait DialogueNode(val sisalto: String):
  override def toString = sisalto

class NormiVastaus(sisalto: String) extends DialogueNode(sisalto)

/*
Käyttö: banaani = MuuttujaVastaus(a => s"Joku hieno ${a}", emt mitä tähän ny haluu laittaa välii?)
 */
class MuuttujaVastaus(sisalto: String => String, muuttuja: => String) extends DialogueNode(sisalto(muuttuja))

class FunktioVastaus(sisalto: String, funktionaalisuus: => Unit) extends DialogueNode(sisalto):
  override def toString: String =
    funktionaalisuus
    super.toString

class KonditionaalinenVastaus(decider: => Int ,val vaihtoehdot: Vector[DialogueNode])
  extends DialogueNode(vaihtoehdot(decider).toString)
