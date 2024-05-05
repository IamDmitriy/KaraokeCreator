import com.easyapps.updaterModule.repository.UpdaterRepositoryBuilder

fun main() {
    val updaterRepository = UpdaterRepositoryBuilder().build()

    updaterRepository.update()
}