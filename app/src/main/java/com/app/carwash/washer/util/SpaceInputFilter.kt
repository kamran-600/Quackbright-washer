import android.text.InputFilter
import android.text.Spanned

class SpaceInputFilter : InputFilter {
    override fun filter(
        source: CharSequence,
        start: Int,
        end: Int,
        dest: Spanned,
        dstart: Int,
        dend: Int
    ): CharSequence? {
        // Check if the source is a space character
        if (source == " ") {
            // Check if it's being inserted at the beginning
            if (dstart == 0) {
                // If so, block it
                return ""
            }
        }
        // Accept all other characters
        return null
    }
}
