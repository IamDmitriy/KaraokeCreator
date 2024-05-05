import com.easyapps.updaterConsoleApp.remoteDataSource.firebase.FirebaseRDSImpl
import com.easyapps.updaterConsoleApp.remoteDataSource.firebase.core.FirestoreAppService
import com.easyapps.updaterModule.UpdaterModuleApp
import com.easyapps.updaterModule.remoteDataSource.firebase.FirebaseRDS
import com.easyapps.updaterModule.remoteDataSource.firebase.core.FbProject
import kotlinx.coroutines.runBlocking
import org.koin.dsl.module

fun main() = runBlocking {

    val fbProject = FbProject(
        bucketName = "currencyconverter-4267a.appspot.com",
        projectName = "currencyConverter",
        isApkAvailable = true
    )

    UpdaterModuleApp.init(
        koinModule = module {
            single {
                this.javaClass.getResourceAsStream("/currencyconverter-admin-key.json")
                    ?.let { it1 ->
                        FirestoreAppService(
                            fbProject = fbProject,
                            inputStream = it1
                        )
                    }
            }

            single<FirebaseRDS> {
                FirebaseRDSImpl(
                    firebaseAppService = get()
                )
            }
        }
    )


    val updaterRepository = UpdaterModuleApp.getUpdaterRepository()
    updaterRepository.updateSync()
}