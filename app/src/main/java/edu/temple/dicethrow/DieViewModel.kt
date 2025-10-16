package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel(){
    private var dieSides: Int = 6
    private val rolledNumber : MutableLiveData<Int> = MutableLiveData()

    fun rollDie(){

        rolledNumber.value = (Random.nextInt(dieSides) + 1)

    }
    fun getRolledNumber() : LiveData<Int> {

        return rolledNumber

    }

}