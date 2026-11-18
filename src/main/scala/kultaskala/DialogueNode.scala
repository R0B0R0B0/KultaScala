package kultaskala

trait DialogueNode(sisalto: String):
  override def toString = sisalto

class Tyhja(val sisalto: String) extends DialogueNode(sisalto)

