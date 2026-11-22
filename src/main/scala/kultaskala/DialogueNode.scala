package kultaskala

sealed trait DialogueNode(val sisalto: String):
  override def toString = sisalto

class NormiRepl(sisalto: String) extends DialogueNode(sisalto)