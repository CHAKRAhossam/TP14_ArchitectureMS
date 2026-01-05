package ma.projet.soapclient.beans

import java.util.Date

/**
 * Modèle représentant un compte bancaire
 * @author CHAKRA Hossam
 */
data class Compte(
    val id: Long?,              // Identifiant unique
    val solde: Double,          // Solde du compte
    val dateCreation: Date,     // Date de création
    val type: TypeCompte        // Type de compte (COURANT ou EPARGNE)
)

/** Types de comptes bancaires disponibles */
enum class TypeCompte {
    COURANT, EPARGNE
}