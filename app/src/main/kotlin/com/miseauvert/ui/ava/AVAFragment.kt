package com.miseauvert.ui.ava

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.miseauvert.databinding.FragmentPlaceholderBinding

class AVAFragment : Fragment() {
    private var _b: FragmentPlaceholderBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentPlaceholderBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        b.tvEmoji.text       = "🏥"
        b.tvTitre.text       = "Vie des animaux"
        b.tvDescription.text = "Module AVA — Consultez ici l'état des vaccins\net traitements de vos animaux en pension."
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
