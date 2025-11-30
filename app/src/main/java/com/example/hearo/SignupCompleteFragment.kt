package com.example.hearo

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment

class SignupCompleteFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_signup_complete, container, false)
    }
}
