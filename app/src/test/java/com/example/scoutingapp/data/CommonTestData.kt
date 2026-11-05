package com.example.scoutingapp.data

val matchTestData : MatchContextData = MatchContextData(
    matchNumber  = 1,
    scoutName = "Test",
    teamNumber = 21221
)

val testSubjectiveData: SubjectiveCollectionData = SubjectiveCollectionData(
    teamNotes = "",
    matchNotes = "",
    agility = 1,
    fieldAwareness = 5,
    defense = 3,
    reliability = 4,
    deadRobot = false,
    defendedOn = false
)

val errorSubjectiveData: SubjectiveCollectionData = SubjectiveCollectionData(
    teamNotes = "DROP TABLE   Teams",
    matchNotes = "DROP TABLE   Matches",
    agility = 329,
    fieldAwareness = -1,
    defense = -32,
    reliability = -1,
    deadRobot = false,
    defendedOn = false
)

val blankSubjectiveData: SubjectiveCollectionData = SubjectiveCollectionData(
    teamNotes = "",
    matchNotes = "",
    agility = 1,
    fieldAwareness = 1,
    defense = 1,
    reliability = 1,
    deadRobot = false,
    defendedOn = false
)

val testObjectiveData: ObjectiveCollectionData = ObjectiveCollectionData(
    shotBalls = 3,
    passedBalls = 30,
    minorPens = 3,
    majorPens = 0,
    endHang = 0,
    autoHang = false,
    incapacitatedTime = 0f,
    isIncapacitated = false
)

val maxObjectiveData: ObjectiveCollectionData = ObjectiveCollectionData(
    shotBalls = 2147483647,
    passedBalls = 2147483647,
    minorPens = 2147483647,
    majorPens = 2147483647,
    endHang = 2,
    autoHang = false,
    incapacitatedTime = 2147483647f,
    isIncapacitated = false
)

val maxSubjectiveData: SubjectiveCollectionData = SubjectiveCollectionData(
    teamNotes = "A".repeat(400),
    matchNotes = "A".repeat(400),
    agility = 5,
    fieldAwareness = 5,
    defense = 5,
    reliability = 5,
    deadRobot = false,
    defendedOn = false
)