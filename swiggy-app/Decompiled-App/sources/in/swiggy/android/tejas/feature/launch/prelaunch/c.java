package in.swiggy.android.tejas.feature.launch.prelaunch;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.android.tejas.oldapi.network.requests.s;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    @NotNull
    private final IPreLaunchAPI preLaunchApi;

    public c(IPreLaunchAPI iPreLaunchAPI) {
        super(0);
        this.preLaunchApi = iPreLaunchAPI;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        return r.d(r.INSTANCE, this.preLaunchApi.getPreLaunchData(sVar), null, null, null, null, null, 126);
    }
}
