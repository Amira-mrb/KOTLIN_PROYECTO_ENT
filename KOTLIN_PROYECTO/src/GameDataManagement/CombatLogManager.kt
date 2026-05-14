package GameDataManagement

import java.io.FileWriter
import java.io.IOException
import java.io.PrintWriter

/**
 * Clase CombatLogManager.
 * Se encarga de crear, escribir y cerrar el archivo de log del combate.
 */
class CombatLogManager {

    companion object {

        /** Escritor del archivo de log. */
        private var writer: PrintWriter? = null

        /**
         * Inicia el archivo de log.
         * Si no existe, lo crea; si existe, añade al final.
         */
        fun startLog(combatLog: String) {
            try {
                writer = PrintWriter(
                    FileWriter(GameLogger.defaultDirectory + combatLog + ".txt", true)
                )
            } catch (e: IOException) {
                System.err.println("Unable to start logging the combat.")
            }
        }

        /**
         * Escribe un mensaje en consola y en el archivo de log.
         */
        fun out(msg: String) {
            println(msg)

            writer?.let {
                it.println(msg)
                it.flush()
            }
        }

        /**
         * Cierra el archivo de log si está abierto.
         */
        fun closeLog() {
            writer?.close()
        }

        /**
         * Indica si el log ya está iniciado.
         */
        fun hasLogStarted(): Boolean {
            return writer != null
        }
    }
}
