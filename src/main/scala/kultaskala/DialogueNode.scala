package kultaskala

sealed trait DialogueNode(val sisalto: String):
  override def toString = sisalto

class Tyhja(sisalto: String) extends DialogueNode(sisalto)