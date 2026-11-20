package kultaskala

class GameCharacter(var name: String, var description: String, var alotusDia: DialogueNode):

  override def toString = name

  val id = name.toLowerCase

  def puhu =
    name + ": " + alotusDia.sisalto

end GameCharacter

//sit jos kerkee ja jaksaa nii tekee ne muut puhekuplat
//tost puhu metodist voi käytännös tulla fancympi mut muute tää alkaa olla fine