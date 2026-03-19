package com.example.shoppingusingkmp.data.model

sealed class AuthNavState{
    object toLogin: AuthNavState()
    object toSignUp: AuthNavState()
    object toMain: AuthNavState()
    object Idle: AuthNavState()
}