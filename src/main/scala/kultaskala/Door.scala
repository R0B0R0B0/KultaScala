package kultaskala

sealed trait DoorType()

object NormalDoor extends DoorType
object FlyingDoor extends DoorType
object SecretDoor extends DoorType
object LockedDoor extends DoorType
//Labyrinth special doors
object LabyrinthMysteriousDoor extends DoorType
object LabyrinthCorrectDoor extends  DoorType

class Door(val area: Area, val doorType: DoorType = NormalDoor):
  override def toString: String = s"Door type: ${doorType}, Area behind ${area}."



object Door:
  def checkDoorArea(door: Door) : Option[Area] =
    door.doorType match
        case NormalDoor => Some(door.area)
        case FlyingDoor => None
        case SecretDoor => if Player.hasKey(CanSeeSecretDoors) then Some(door.area) else None
        case LockedDoor => if Player.hasKey(DoorKey) then Some(door.area) else None
        case default => Some(door.area)

  def addDoorMarkings(suunta: String, door: Door) : String =
    door.doorType match
        case NormalDoor => suunta
        case FlyingDoor => ""
        case SecretDoor => s"(${suunta})"
        case LockedDoor => s"[${suunta}]"
        case LabyrinthCorrectDoor => if Player.hasKey(LabyrinthKey) then s"*${suunta}*" else suunta
        case default => suunta
       