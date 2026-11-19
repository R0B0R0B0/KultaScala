package kultaskala

class Character(var name: String, var description: String, var alotusDia: DialogueNode):

  override def toString = name

  def puhu =
    alotusDia.sisalto

end Character

//sit jos kerkee ja jaksaa nii tekee ne muut puhekuplat
//tost puhu metodist voi käytännös tulla fancympi mut muute tää alkaa olla fine