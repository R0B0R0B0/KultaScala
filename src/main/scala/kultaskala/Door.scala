package kultaskala

sealed trait DoorType()

object NormalDoor extends DoorType
object FlyingDoor extends DoorType
object SecretDoor extends DoorType
object LockedDoor extends DoorType

class Door(val area: Area, val doorType: DoorType = NormalDoor):
  override def toString: String = s"Door type: ${doorType}, Area behind ${area}."

//täst puuttuu muut ovet (flying, secret) ja lisäks sun se makeDoorsList ottaa vaan Dooreja

object Door:

  def checkDoorArea(door: Door) : Option[Area] =
    door.doorType match
        case NormalDoor => Some(door.area)
        case FlyingDoor => if Player.hasKey(CanFlyKey) then Some(door.area) else None
        case SecretDoor => if Player.hasKey(CanSeeSecretDoors) then Some(door.area) else None
        case LockedDoor => if Player.hasKey(DoorKey) then Some(door.area) else None
