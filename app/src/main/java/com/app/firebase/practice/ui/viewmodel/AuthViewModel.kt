package com.app.firebase.practice.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = Firebase.auth

    private val _ui = MutableStateFlow(AuthUiState())
    val ui: StateFlow<AuthUiState> = _ui

    fun updateEmail(v: String) { _ui.value = _ui.value.copy(email = v, error = null) }
    fun updatePassword(v: String) { _ui.value = _ui.value.copy(password = v, error = null) }

    fun signIn(onSuccess: () -> Unit) {
        val (email, pw) = _ui.value.let { it.email.trim() to it.password }
        if (email.isEmpty() || pw.isEmpty()) {
            _ui.value = _ui.value.copy(error = "이메일/비밀번호를 입력하세요")
            return
        }
        _ui.value = _ui.value.copy(isLoading = true, error = null)

        auth.signInWithEmailAndPassword(email, pw).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                _ui.value = _ui.value.copy(isLoading = false)
                onSuccess()
            } else {
                _ui.value = _ui.value.copy(
                    isLoading = false,
                    error = task.exception?.localizedMessage ?: "로그인 실패"
                )
            }
        }
    }

    fun signUp(onSuccess: () -> Unit) {
        val (email, pw) = _ui.value.let { it.email.trim() to it.password }
        if (email.isEmpty() || pw.length < 6) {
            _ui.value = _ui.value.copy(error = "유효한 이메일과 6자 이상 비밀번호를 입력하세요")
            return
        }
        _ui.value = _ui.value.copy(isLoading = true, error = null)

        auth.createUserWithEmailAndPassword(email, pw).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                _ui.value = _ui.value.copy(isLoading = false)
                onSuccess()
            } else {
                _ui.value = _ui.value.copy(
                    isLoading = false,
                    error = task.exception?.localizedMessage ?: "회원가입 실패"
                )
            }
        }
    }
}