package com.example.mobileapp.repository

import com.example.mobileapp.model.UserModel
import com.google.firebase.auth.FirebaseUser
import javax.security.auth.callback.Callback

interface UserRepo {

//    user related features haru yesari lekhne



//    "success"="false"
//  message=incorrect pw or email



    fun login(email:String,
              password:String,
              callback: (Boolean, String) -> Unit)



//    "user id"="1234jkhds"

    fun register(email:String,
                 password: String,
                 callback: (Boolean, String,String) -> Unit)



//    "success"="true"
    //  message=register successful

    fun addUserToDatabase(
        userId:String,
        model: UserModel,
        callback: (Boolean, String) -> Unit

        )





    fun updateProfile(userId: String,
                      model: UserModel,
                      callback: (Boolean, String) -> Unit)




    fun deleteAccount(userId: String,
                      callback: (Boolean, String) -> Unit)




    fun getUserById(userId: String,
                    callback: (Boolean, String, UserModel?) -> Unit)


    fun getAllUser(callback: (Boolean, String, List<UserModel>) -> Unit)

    fun getCurrentUser(): FirebaseUser?

    fun logOut(callback: (Boolean, String) -> Unit)


    fun forgot(callback: (Boolean, String) -> Unit)
}