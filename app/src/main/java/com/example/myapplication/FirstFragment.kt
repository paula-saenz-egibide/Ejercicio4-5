package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentFirstBinding
import com.example.myapplication.modelo.Vehiculo

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val main = activity as MainActivity

        binding.btnInsertarDatos.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }

        binding.btnComprar.setOnClickListener {
            if (main.usuario == null) {
                Toast.makeText(requireContext(), "Primero inserta los datos", Toast.LENGTH_SHORT).show()
            } else {
                findNavController().navigate(R.id.action_FirstFragment_to_ThirdFragment)
            }
        }

        binding.tvBienvenida.text = if (main.usuario != null) {
            val vehiculos = if (main.usuario!!.vehiculos.isEmpty()) ""
            else "\nVehículos: ${main.usuario!!.vehiculos.joinToString { it.nombre }}"
            "¡Bienvenid@ ${main.usuario!!.nombre} ${main.usuario!!.apellidos}!$vehiculos"
        } else {
            "¡Bienvenid@!"
        }
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        menu.clear()
        inflater.inflate(R.menu.menu_fragment1, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val main = activity as MainActivity
        return when(item.itemId) {
            R.id.menu_insertar -> {
                findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
                true
            }
            R.id.menu_comprar -> {
                if (main.usuario == null) {
                    Toast.makeText(requireContext(), "Primero inserta los datos", Toast.LENGTH_SHORT).show()
                } else {
                    findNavController().navigate(R.id.action_FirstFragment_to_ThirdFragment)
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}