package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentSecondBinding
import com.example.myapplication.modelo.Usuario

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val main = activity as MainActivity

        binding.btnInsertar.setOnClickListener {
            insertarDatos(main)
        }
    }

    private fun insertarDatos(main: MainActivity) {
        val nombre = binding.etNombre.text.toString().trim()
        val apellidos = binding.etApellidos.text.toString().trim()
        val edadStr = binding.etEdad.text.toString().trim()

        if (nombre.isEmpty() || apellidos.isEmpty() || edadStr.isEmpty()) {
            Toast.makeText(requireContext(), "Rellena todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadStr.toIntOrNull()
        if (edad == null || edad < 16 || edad > 80) {
            Toast.makeText(requireContext(), "Edad debe estar entre 16 y 80", Toast.LENGTH_SHORT).show()
            return
        }

        main.usuario = Usuario(nombre, apellidos, edad)
        findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        menu.clear()
        inflater.inflate(R.menu.menu_fragment2, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    // Manejar acción del menú
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val main = activity as MainActivity
        return when(item.itemId) {
            R.id.menu_insertar -> {
                insertarDatos(main)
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