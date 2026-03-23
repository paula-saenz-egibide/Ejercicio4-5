package com.example.myapplication

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentThirdBinding
import com.example.myapplication.modelo.Vehiculo

class ThirdFragment : Fragment() {

    private var _binding: FragmentThirdBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentThirdBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val main = activity as MainActivity
        val usuario = main.usuario

        if (usuario == null) {
            Toast.makeText(requireContext(), "Primero inserta los datos", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
            return
        }

        if (usuario.edad < 18) {
            binding.cbCoche1.visibility = View.GONE
            binding.cbCoche2.visibility = View.GONE
            binding.cbCoche3.visibility = View.GONE
        }

        binding.btnComprarVehiculo.setOnClickListener {
            comprarVehiculo(usuario)
        }
    }

    private fun comprarVehiculo(usuario: com.example.myapplication.modelo.Usuario) {
        val seleccionados = mutableListOf<Vehiculo>()
        if (binding.cbCoche1.isChecked) seleccionados.add(Vehiculo("Coche 1", "Coche"))
        if (binding.cbCoche2.isChecked) seleccionados.add(Vehiculo("Coche 2", "Coche"))
        if (binding.cbCoche3.isChecked) seleccionados.add(Vehiculo("Coche 3", "Coche"))
        if (binding.cbMoto1.isChecked) seleccionados.add(Vehiculo("Moto 1", "Moto"))
        if (binding.cbMoto2.isChecked) seleccionados.add(Vehiculo("Moto 2", "Moto"))
        if (binding.cbMoto3.isChecked) seleccionados.add(Vehiculo("Moto 3", "Moto"))

        if (seleccionados.isEmpty()) {
            Toast.makeText(requireContext(), "Selecciona al menos un vehículo", Toast.LENGTH_SHORT).show()
            return
        }

        usuario.vehiculos.addAll(seleccionados)
        findNavController().navigate(R.id.action_ThirdFragment_to_FirstFragment)
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        menu.clear()
        inflater.inflate(R.menu.menu_fragment3, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val main = activity as MainActivity
        val usuario = main.usuario
        return when(item.itemId) {
            R.id.menu_comprar -> {
                if (usuario != null) {
                    comprarVehiculo(usuario)
                } else {
                    Toast.makeText(requireContext(), "Primero inserta los datos", Toast.LENGTH_SHORT).show()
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