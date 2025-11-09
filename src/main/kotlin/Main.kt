package org.bytebloom
data class Player(var name: String ,var score:Int)
fun main() {
    //1.06
    val playerName = "Aisha"
    val StartingLives = 3
    println("Welcom to the game, $playerName !")
    println("You start with $StartingLives Lives.")
    var currentScore = 0
    println("your initial score is: $currentScore")
    currentScore = 100
    println("you found a treasure! your score is now: $currentScore")
    currentScore = 250
    println("you leveled up ! your score is now: $currentScore ")
    //1.07
    val level = 10 // Inferred as Int
    val healthPoints = 95.5
    val isGameOver = false
    val characterName = "Magnus"
    val firstInitial = 'M'
    println("player: $characterName")
    println("level: $level")
    println("HP: $healthPoints")
    println("Initial: $firstInitial")
    println("Game Over? : $isGameOver")
    //Epliicity Declaring Types
    val mana: Int = 100
    val magicResitance: Float = 0.75f
    val canCastspell: Boolean = true
    println("\nMana :$mana")
    println("Magic Resitance :$magicResitance")
    println("can cast spell :$canCastspell")

    //1.08
    var a = 10
    var b = a
    println("Initially : a = $a , b = $b")
    b=20
    println("After changing a : a = $a , b = $b <--- notic b is unchanged")

    val player1 = Player(name="Aisha" , score=200)
    val player2 = player1
    println("Initially : player1s score is: ${player1}")
    println("Initially : player2s score is: $player2")

    player2.score = 250
    println("\n...changed player2s score to 250 ...")

    println("\nAfter change: player1s score is now ${player1.score}")

    //1.09

    val baseAttack = 50
    val bonusDamage = 15
    val totalDamage = baseAttack+bonusDamage
    println("Total Damage: $totalDamage")

    var monsterHealth = 100
    monsterHealth-=totalDamage
    println("Monster Health after hit $monsterHealth")

    val lootGold = 103
    val partyMembers = 4
    val remainingGold = lootGold % partyMembers
    val goldperMember = lootGold / partyMembers
    println("Loot Split : $goldperMember gold per Member ,with $remainingGold gold left over. ")

    val plyerlevel = 10
    val requiredlevel = 12
    println("can enter dungeon? ${plyerlevel >= requiredlevel}")
    println("Is player level not 10 ? ${plyerlevel != 10}")

    val hasKey = true
    val isDoorLocked = false
    val canOpenDoor = hasKey && !isDoorLocked
    println("Has key : $hasKey , door is not locked : ${!isDoorLocked}, can open ? $canOpenDoor")
    val Mana = 15
    val health = 80
    val canperformSpecialMove = Mana >= 20 || health > 50
    println("Mana > 20 OR Health > 50 ? can perform Special Move ? $canperformSpecialMove ")

    //1.10
    val playername = "zara"
    val Level =5
    val CalssName = "Mage"
    val capitalizedplayerName = playername.replaceFirstChar{it -> it.uppercase()}
    val wlcomeMessage = "welcom,$capitalizedplayerName! your level ${Level+1} $CalssName is ready."
    println(wlcomeMessage)

    val playerBio ="""
        player profile:
        -Name: $playername
        -Class: $CalssName
        -Power: ${Level*100}
    """.trimIndent()
    println(playerBio)

    val questTittle = "The serpents lair "
    println("$questTittle")
    println("${questTittle.length}")
    println("${questTittle.uppercase()}")
    println("${questTittle.startsWith(prefix = "The")}")
    println("${questTittle.substring(4,11)}")
    val newTitle = questTittle.replace(oldValue = "Lair", newValue = "cove",true)
    println("New Title: $newTitle")

    //2.01
    val playerHealth = 45
    if(playerHealth == 100){
        println("player is at full health.")
    }else if(playerHealth > 50){
        println("player is in good shape")
    }else if(playerHealth > 20){
        println("player is injured.Find a position")
    }else{
        println("DANGER! player health i critical!")
    }

    var healthStatus = if(playerHealth == 100){
        "perfect."
    }else if(playerHealth > 50){
        "Good"
    }else if(playerHealth > 20){
        "Injured"
    }else{
        "critical!"
    }
    println("player status : $healthStatus")

   //2.02
    val diceRoll = 4
    when(diceRoll){
        1 -> println("critical Fail!you tripped on a rock")
        6 -> println("critical success!you deal double damage")
        else -> println(" A normal roll of $diceRoll")
    }
    val itemTier = when(diceRoll){
        1,2 -> "common"
        in 3..5 -> "uncommon"
        6 -> "Epic"
        else -> "Erorr"
    }
    println("you found a item of tire $itemTier")

    val massage = when(itemTier){
        "common" -> "you found a "
        "uncommon" -> " "
        "Epic" -> ""
        else -> "No item found"
    }
    println(massage)

    //2.03
    for(i in 1..5){
        println("preparing spell #$i")
    }

    val enemycount = 5
    for(i in 0 until enemycount){
        println("Targating enemy #$i")
    }

    for(i in 5 downTo 1){
        println("Launch in $i..")
    }
    println("Liftoff!")

    for(i in 0..10 step 2){
        println("charging power to $i%")
    }

    //2.04
    var MonsterHealth = 100
    var AttackDamage = 15
    var AttackCount = 0
    while(MonsterHealth > 0){
        AttackDamage++
        println("Attack #$AttackCount : Dealing $AttackDamage damage!")
        MonsterHealth-=AttackDamage
        if(MonsterHealth<0) MonsterHealth=0
        println("")
    }
    println("")

    var userChoice : Int
    do{
        println("choose a door (1,2, or 3):")
        userChoice = 3
        println("you chose door #$userChoice")
        if(userChoice !in 1..3){
            println("Invalid choice. Try again .")
        }
    }while(userChoice !in 1..3)
    println("you proceed through door #$userChoice")
}
