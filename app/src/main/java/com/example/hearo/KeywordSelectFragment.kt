package com.example.hearo

import android.os.Bundle
import android.view.*
import android.widget.Button
import androidx.fragment.app.Fragment

class KeywordSelectFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_keyword_select, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val btnDone = view.findViewById<Button>(R.id.btnDone)

        btnDone.setOnClickListener {
            (activity as SignupActivity).moveToNext(SignupCompleteFragment())
        }
    }
}
