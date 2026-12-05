package in.swiggy.android.tejas.feature.home.launchconfig;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {

    @NotNull
    private final c repository;

    public d(c cVar) {
        super(0);
        this.repository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.home.launchconfig.model.b bVar = (in.swiggy.android.tejas.feature.home.launchconfig.model.b) obj;
        bVar.getClass();
        return this.repository.a(bVar);
    }
}
