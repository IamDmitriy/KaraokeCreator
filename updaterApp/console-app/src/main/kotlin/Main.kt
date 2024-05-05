import com.easyapps.updaterModule.UpdaterModuleApp
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val updaterRepository = UpdaterModuleApp.getUpdaterRepository()
    updaterRepository.updateSync()
}