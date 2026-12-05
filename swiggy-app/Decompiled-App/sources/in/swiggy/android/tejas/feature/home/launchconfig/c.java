package in.swiggy.android.tejas.feature.home.launchconfig;

import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NotNull
    private final ILaunchConfigAPI api;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.launchconfig.transformer.a launchConfigTransformer;

    public c(ILaunchConfigAPI iLaunchConfigAPI, in.swiggy.android.tejas.feature.home.launchconfig.transformer.a aVar) {
        this.api = iLaunchConfigAPI;
        this.launchConfigTransformer = aVar;
    }

    public final n a(in.swiggy.android.tejas.feature.home.launchconfig.model.b bVar) {
        bVar.getClass();
        return r.d(r.INSTANCE, this.api.getLaunchConfigData(bVar), null, this.launchConfigTransformer, null, null, null, 118);
    }
}
