package com.example.arkania.model.service

import com.example.arkania.model.dao.JoueurDAO
import com.example.arkania.model.entity.Administrateur
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class MyUserDetailsService(private val joueurDAO: JoueurDAO) : UserDetailsService {
    /**
     * Méthode appelée automatiquement par Spring Security lors
     * du login, afin de récupérer un utilisateur grâce à son username.
     *
     * @param username : ici il s'agit de l'email entré dans le formulaire/login
     * @return UserDetails : objet utilisé par Spring Security pour authentifier l'utilisateur.
     */
    override fun loadUserByUsername(username: String): UserDetails {

        /**
         * Récupération de l'utilisateur via son email (username).
         * Si aucun utilisateur n'est trouvé, on lance une exception attendue par Spring Security :
         * UsernameNotFoundException.
         */
        val utilisateur = joueurDAO.findByEmail(username)
            ?: throw UsernameNotFoundException("User not found")


          val leRole = when(utilisateur) {
              is Administrateur -> "ADMIN"
              else -> "USER"
         }


        /**
         * Construction de l'objet UserDetails attendu par Spring Security.
         *
         * - .withUsername() = username utilisé pour se connecter
         * - .password()     = mot de passe stocké (DOIT être encodé en BCrypt ou autres)
         * - .roles()        = rôle(s) attribué(s)
         *
         * ⚠️ Attention :
         * Spring Security ajoute automatiquement "ROLE_" devant les rôles.
         * Exemple : roles("ADMIN") deviendra "ROLE_ADMIN"
         */
        return org.springframework.security.core.userdetails.User
            .withUsername(utilisateur.email)   // Identifiant de connexion
            .password(utilisateur.motDePasseHash)         // Mot de passe hashé
            .roles(leRole)                     // Rôle(s) attribué(s)
            .build()
    }

}