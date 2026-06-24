package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [BlankFragment2.newInstance] factory method to
 * create an instance of this fragment.
 */
class BlankFragment2 : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("Harsh BlankFragment2", "onCreate called")
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        Log.d("Harsh BlankFragment2", "onCreateView called")
        return inflater.inflate(R.layout.fragment_blank2, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        Log.d("Harsh BlankFragment2", "onViewCreated called")
        super.onViewCreated(view, savedInstanceState)
//
//        view.findViewById<View>(R.id.gh).setOnClickListener {
//            parentFragmentManager.beginTransaction().add(
//                R.id.fragment_container_view, BlankFragment.newInstance("", ""))
//                .addToBackStack(null).commit()
//        }
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d("Harsh BlankFragment2", "onAttach called with context: $context")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Harsh BlankFragment2", "onResume called")
    }

    override fun onStart() {
        super.onStart()
        Log.d("Harsh BlankFragment2", "onStart called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Harsh BlankFragment2", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Harsh BlankFragment2", "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Harsh BlankFragment2", "onDestroy called")

    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("Harsh BlankFragment2", "onDestroyView called")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d("Harsh BlankFragment2", "onDetach called")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("Harsh BlankFragment2", "onSaveInstanceState called")
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        Log.d("Harsh BlankFragment2", "onActivityCreated called")
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment BlankFragment2.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic fun newInstance(param1: String, param2: String) =
                BlankFragment2().apply {
                    arguments = Bundle().apply {
                        putString(ARG_PARAM1, param1)
                        putString(ARG_PARAM2, param2)
                    }
                }
    }
}