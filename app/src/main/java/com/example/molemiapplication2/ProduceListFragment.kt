package com.example.molemiapplication2.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.molemiapplication2.R
import com.example.molemiapplication2.adapters.ProduceAdapter
import com.example.molemiapplication2.data.FakeRepository

class ProduceListFragment : Fragment() {

    private lateinit var rvProducts: RecyclerView
    private lateinit var produceAdapter: ProduceAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_my_products, container, false)

        rvProducts = view.findViewById(R.id.rvMyProducts)
        rvProducts.layoutManager = LinearLayoutManager(requireContext())

        produceAdapter = ProduceAdapter(FakeRepository.produceList)
        rvProducts.adapter = produceAdapter

        return view
    }
}
