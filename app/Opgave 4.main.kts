fun isValidCpr(cpr: String): Boolean {
    // Tjekker om CPR-nummeret har præcis 10 cifre
    if (cpr.length != 10) {
        return false
    }

    // Tager de første 2 cifre (dag)
    val day = cpr.substring(0, 2).toInt()

    // Tager de midterste 2 cifre (måned)
    val month = cpr.substring(2, 4).toInt()

    // Hvis dag er over 31, er CPR-nummeret ugyldigt
    if (day > 31) {
        return false
    }

    // Hvis måned er over 12, er CPR-nummeret ugyldigt
    if (month > 12) {
        return false
    }

    // Hvis alle tjek er ok, er CPR-nummeret gyldigt
    return true
}

