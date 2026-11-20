package kultaskala

/** täällä on otettu asioita pois koska ei toimi */

/* import o1.util.readFileLines */

class GameState(val missesAllowed: Int, val previousGuesses: String, val visibleWord: String, val viableSolutions: Vector[String]):

  def this(missesAllowed: Int, length: Int, vocabulary: Vector[String]) =
    this(missesAllowed, "", Unrevealed.toString * length, vocabulary.map( _.toUpperCase )) // This means: pass these parameters to the "default constructor" defined in the class header.

  def wordLength = this.visibleWord.length
  def numberOfSolutions = this.viableSolutions.size

  def isLost = missesAllowed < 0
  def isWon = !this.isLost && numberOfSolutions == 1 && !this.visibleWord.contains('_')

  //revel(__LL_) = C_LLO (kun C___O)
  private def reveal(patternToReveal: String): String =
    var paljastus = ""
    for kirjNr <- 0 to wordLength - 1 do
      if visibleWord(kirjNr) != '_' then
        paljastus = paljastus + visibleWord(kirjNr)
      else if patternToReveal(kirjNr) != '_' then
        paljastus = paljastus + patternToReveal(kirjNr)
      else
        paljastus = paljastus + '_'
    paljastus

  //selvSijt(CELLO, E) = _E___
  private def selvSijt(sana: String, kirjain: String): String =
    var sijainnit = ""
    for kirjNr <- 0 to wordLength - 1 do
      if sana(kirjNr).toString == kirjain then
        sijainnit = sijainnit + sana(kirjNr)
      else
        sijainnit = sijainnit + '_'
    sijainnit

  def guessLetter(guess: String): GameState =
    val actualGuess = guess.toUpperCase

    val rykelma: Map[String, Vector[String]] = this.viableSolutions.groupBy(selvSijt(_, actualGuess))
    val maaranPerusteella: Vector[(String, Int)] = rykelma.map( (sij, sanat) => sij -> sanat.size ).toVector
    val parasSij: String = maaranPerusteella.sortBy( (sij, maara) => maara ).reverse.head(0)

    val sanatJaljel = rykelma(parasSij)
    val nakyvaSana = this.reveal(parasSij)
    val missauksetJaljel = if this.visibleWord != nakyvaSana then this.missesAllowed else this.missesAllowed - 1
    val arvauksetTahanMennessa = this.previousGuesses + actualGuess

    GameState(missauksetJaljel, arvauksetTahanMennessa, nakyvaSana, sanatJaljel)
  end guessLetter

  /** Returns a string description of the game state. */
  override def toString =
    val guessesMade = if this.previousGuesses.isEmpty then "none" else this.previousGuesses
    s"$visibleWord, missed guesses allowed: $missesAllowed, guesses made: $guessesMade, solutions left: $numberOfSolutions"

end GameState


/** the character with which Peeveli signifies unrevealed letters */
val Unrevealed = '_'

//ettis sanaston
/*
def vocabulary =
  val words = readFileLines("sanasto/suomenSanasto.txt").getOrElse(throw RuntimeException("Failed to load vocabulary file."))
  words.groupBy( _.length )
 */