package com.user.carwash_washer.util

import android.graphics.Color
import android.os.Build
import android.view.View
import android.view.WindowManager
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.user.carwash_washer.R

val String.isValidname: Boolean
    get() = this.length in 1..30

val String.isValidNameWithRegex: Boolean
    get() = this.length in 1..30 && this.matches(Regex("^\\w+(?: \\w+)+$"))


val String.isValidMobile: Boolean
    get() = this.length in 10..10

val String.isValidCardNumber: Boolean
    get() = this.length in 16..16

fun String.isValidExpiryDate(): Boolean {
    // Regular expression for mm/yy format
    val regex = """^(0[1-9]|1[0-2])\/(\d{2})$""".toRegex()

    // Check if the string matches the regex
    if (!regex.matches(this)) {
        return false
    }

    // Split the string into month and year parts
    val parts = this.split("/")
    val month = parts[0].toInt()
    val year = parts[1].toInt()

    // Check if the month is between 1 and 12
    if (month < 1 || month > 12) {
        return false
    }

    // Check if the year is greater than 0
    if (year < 1) {
        return false
    }

    // Expiry date is considered valid
    return true
}

fun String.isValidCVV(): Boolean {
    val regex = """^\d{3}$""".toRegex()
    return regex.matches(this)
}

val String.isValidPassword: Boolean
    get() = if (this.length < 8 || this.length > 16)
        false
    else {
        this.matches(AppConstant.PASSWORD_PATTERN.toRegex())
    }

fun AppCompatActivity.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}



/*fun AppCompatActivity.showFullToast(message: String) {
    val layoutInflater = LayoutInflater.from(this)
    val layout = layoutInflater.inflate(R.layout.custom_toast_layout, null)
    val textViewMessage = layout.findViewById<TextView>(R.id.textViewToastMessage)
    textViewMessage.text = message
    with(Toast(this)) {
        duration = Toast.LENGTH_SHORT
        view = layout
        show()
    }
}*/

fun AppCompatActivity.fullScreen() {
    window.apply {
        setFlags(512,512)
        decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        statusBarColor = Color.TRANSPARENT
    }
}

fun EditText.getValue(): String = this.text.toString().trim()

fun TextView.getValue(): String = this.text.toString().trim()


fun AppCompatActivity.statusBarTransparentWithWhite() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        window.apply {
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            statusBarColor = Color.TRANSPARENT
        }
    }
}

fun AppCompatActivity.statusBarTransparentWithBlackIcons() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        window.apply {
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            statusBarColor = Color.TRANSPARENT
        }
    }
}

fun AppCompatActivity.statusBarTransparent() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        window.apply {
            statusBarColor = Color.TRANSPARENT
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                        View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
        }
    }

}

fun AppCompatActivity.myFullScreen() {
    window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
    window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
    window.statusBarColor = this.resources.getColor(R.color.white)
}

fun AppCompatActivity.myFullScreenWhite() {
    window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
    window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
    window.statusBarColor = this.resources.getColor(R.color.white)
    window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
}


object CurrencyHelper {
    private val currencyMap = mapOf(
        "AD" to "EUR",
        "AE" to "AED",
        "AF" to "AFN",
        "AG" to "XCD",
        "AI" to "XCD",
        "AL" to "ALL",
        "AM" to "AMD",
        "AO" to "AOA",
        "AQ" to "None",
        "AR" to "ARS",
        "AS" to "USD",
        "AT" to "EUR",
        "AU" to "AUD",
        "AW" to "AWG",
        "AX" to "EUR",
        "AZ" to "AZN",
        "BA" to "BAM",
        "BB" to "BBD",
        "BD" to "BDT",
        "BE" to "EUR",
        "BF" to "XOF",
        "BG" to "BGN",
        "BH" to "BHD",
        "BI" to "BIF",
        "BJ" to "XOF",
        "BL" to "EUR",
        "BM" to "BMD",
        "BN" to "BND",
        "BO" to "BOB",
        "BQ" to "USD",
        "BR" to "BRL",
        "BS" to "BSD",
        "BT" to "BTN",
        "BV" to "NOK",
        "BW" to "BWP",
        "BY" to "BYN",
        "BZ" to "BZD",
        "CA" to "CAD",
        "CC" to "AUD",
        "CD" to "CDF",
        "CF" to "XAF",
        "CG" to "XAF",
        "CH" to "CHF",
        "CI" to "XOF",
        "CK" to "NZD",
        "CL" to "CLP",
        "CM" to "XAF",
        "CN" to "CNY",
        "CO" to "COP",
        "CR" to "CRC",
        "CU" to "CUP",
        "CV" to "CVE",
        "CW" to "ANG",
        "CX" to "AUD",
        "CY" to "EUR",
        "CZ" to "CZK",
        "DE" to "EUR",
        "DJ" to "DJF",
        "DK" to "DKK",
        "DM" to "XCD",
        "DO" to "DOP",
        "DZ" to "DZD",
        "EC" to "USD",
        "EE" to "EUR",
        "EG" to "EGP",
        "EH" to "MAD",
        "ER" to "ERN",
        "ES" to "EUR",
        "ET" to "ETB",
        "FI" to "EUR",
        "FJ" to "FJD",
        "FK" to "FKP",
        "FM" to "USD",
        "FO" to "DKK",
        "FR" to "EUR",
        "GA" to "XAF",
        "GB" to "GBP",
        "GD" to "XCD",
        "GE" to "GEL",
        "GF" to "EUR",
        "GG" to "GBP",
        "GH" to "GHS",
        "GI" to "GIP",
        "GL" to "DKK",
        "GM" to "GMD",
        "GN" to "GNF",
        "GP" to "EUR",
        "GQ" to "XAF",
        "GR" to "EUR",
        "GS" to "None",
        "GT" to "GTQ",
        "GU" to "USD",
        "GW" to "XOF",
        "GY" to "GYD",
        "HK" to "HKD",
        "HM" to "AUD",
        "HN" to "HNL",
        "HR" to "HRK",
        "HT" to "HTG",
        "HU" to "HUF",
        "ID" to "IDR",
        "IE" to "EUR",
        "IL" to "ILS",
        "IM" to "GBP",
        "IN" to "INR",
        "IO" to "USD",
        "IQ" to "IQD",
        "IR" to "IRR",
        "IS" to "ISK",
        "IT" to "EUR",
        "JE" to "GBP",
        "JM" to "JMD",
        "JO" to "JOD",
        "JP" to "JPY",
        "KE" to "KES",
        "KG" to "KGS",
        "KH" to "KHR",
        "KI" to "AUD",
        "KM" to "KMF",
        "KN" to "XCD",
        "KP" to "KPW",
        "KR" to "KRW",
        "KW" to "KWD",
        "KY" to "KYD",
        "KZ" to "KZT",
        "LA" to "LAK",
        "LB" to "LBP",
        "LC" to "XCD",
        "LI" to "CHF",
        "LK" to "LKR",
        "LR" to "LRD",
        "LS" to "LSL",
        "LT" to "EUR",
        "LU" to "EUR",
        "LV" to "EUR",
        "LY" to "LYD",
        "MA" to "MAD",
        "MC" to "EUR",
        "MD" to "MDL",
        "ME" to "EUR",
        "MF" to "EUR",
        "MG" to "MGA",
        "MH" to "USD",
        "MK" to "MKD",
        "ML" to "XOF",
        "MM" to "MMK",
        "MN" to "MNT",
        "MO" to "MOP",
        "MP" to "USD",
        "MQ" to "EUR",
        "MR" to "MRU",
        "MS" to "XCD",
        "MT" to "EUR",
        "MU" to "MUR",
        "MV" to "MVR",
        "MW" to "MWK",
        "MX" to "MXN",
        "MY" to "MYR",
        "MZ" to "MZN",
        "NA" to "NAD",
        "NC" to "XPF",
        "NE" to "XOF",
        "NF" to "AUD",
        "NG" to "NGN",
        "NI" to "NIO",
        "NL" to "EUR",
        "NO" to "NOK",
        "NP" to "NPR",
        "NR" to "AUD",
        "NU" to "NZD",
        "NZ" to "NZD",
        "OM" to "OMR",
        "PA" to "PAB",
        "PE" to "PEN",
        "PF" to "XPF",
        "PG" to "PGK",
        "PH" to "PHP",
        "PK" to "PKR",
        "PL" to "PLN",
        "PM" to "EUR",
        "PN" to "NZD",
        "PR" to "USD",
        "PS" to "ILS",
        "PT" to "EUR",
        "PW" to "USD",
        "PY" to "PYG",
        "QA" to "QAR",
        "RE" to "EUR",
        "RO" to "RON",
        "RS" to "RSD",
        "RU" to "RUB",
        "RW" to "RWF",
        "SA" to "SAR",
        "SB" to "SBD",
        "SC" to "SCR",
        "SD" to "SDG",
        "SE" to "SEK",
        "SG" to "SGD",
        "SH" to "SHP",
        "SI" to "EUR",
        "SJ" to "NOK",
        "SK" to "EUR",
        "SL" to "SLL",
        "SM" to "EUR",
        "SN" to "XOF",
        "SO" to "SOS",
        "SR" to "SRD",
        "SS" to "SSP",
        "ST" to "STN",
        "SV" to "SVC",
        "SX" to "ANG",
        "SY" to "SYP",
        "SZ" to "SZL",
        "TC" to "USD",
        "TD" to "XAF",
        "TF" to "EUR",
        "TG" to "XOF",
        "TH" to "THB",
        "TJ" to "TJS",
        "TK" to "NZD",
        "TL" to "USD",
        "TM" to "TMT",
        "TN" to "TND",
        "TO" to "TOP",
        "TR" to "TRY",
        "TT" to "TTD",
        "TV" to "AUD",
        "TW" to "TWD",
        "TZ" to "TZS",
        "UA" to "UAH",
        "UG" to "UGX",
        "UM" to "USD",
        "US" to "USD",
        "UY" to "UYU",
        "UZ" to "UZS",
        "VA" to "EUR",
        "VC" to "XCD",
        "VE" to "VES",
        "VG" to "USD",
        "VI" to "USD",
        "VN" to "VND",
        "VU" to "VUV",
        "WF" to "XPF",
        "WS" to "WST",
        "XK" to "EUR",
        "YE" to "YER",
        "YT" to "EUR",
        "ZA" to "ZAR",
        "ZM" to "ZMW",
        "ZW" to "ZWL"
    )

    fun getCurrencySymbol(countryCode: String): String {
        return currencyMap[countryCode] ?: ""
    }
}





