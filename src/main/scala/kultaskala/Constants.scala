package kultaskala

val EmptyDoor = Door(BaseArea("tyhjyys", "Sinun ei pitäisi olla täällä"))
val EmptyArea = EmptyDoor.area
val EmptyGameCharacter = GameCharacter("Nobody", NormiVastaus("Olen ei kukaan ja en ole kukaan."), EmptyArea)