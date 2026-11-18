package kultaskala

class Character(var name: String, var description: String, var alotusDia: DialogueNode):

  override def toString = name

  def puhu =
    alotusDia

  //moi viesti
  //mahd muut viestit



end Character