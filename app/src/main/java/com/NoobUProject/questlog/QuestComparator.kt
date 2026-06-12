package com.NoobUProject.questlog
import java.util.Comparator

class QuestComparator : Comparator<Quest> {

    private fun getQuadrantScore(quest: Quest): Int {
        return when {
            quest.isImportant && quest.isUrgent -> 4
            quest.isImportant && !quest.isUrgent -> 3
            !quest.isImportant && quest.isUrgent -> 2
            else -> 1
        }
    }

    override fun compare(q1: Quest, q2: Quest): Int {
        val score1 = getQuadrantScore(q1)
        val score2 = getQuadrantScore(q2)

        if (score1 != score2) {
            return score2.compareTo(score1)
        }

        return q1.deadline.compareTo(q2.deadline)
    }
}