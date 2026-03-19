package com.miseauvert.ui.gpb

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import com.miseauvert.databinding.FragmentPlaceholderBinding

class GPBFragment : Fragment() {
    private var _b: FragmentPlaceholderBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentPlaceholderBinding.inflate(i, c, false); return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        b.tvEmoji.text       = "🏠"
        b.tvTitre.text       = "Pensions & Box"
        b.tvDescription.text = "Module GPB — Consultez les pensions,\nleurs tarifs et les box disponibles."
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
