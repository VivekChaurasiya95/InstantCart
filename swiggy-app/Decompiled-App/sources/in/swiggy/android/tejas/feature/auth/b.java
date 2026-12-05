package in.swiggy.android.tejas.feature.auth;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends e {

    @NotNull
    private final in.swiggy.android.tejas.feature.auth.repository.b loginRepo;

    public b(in.swiggy.android.tejas.feature.auth.repository.a aVar) {
        super(0);
        this.loginRepo = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.feature.auth.models.b bVar = (in.swiggy.android.tejas.feature.auth.models.b) obj;
        bVar.getClass();
        return ((in.swiggy.android.tejas.feature.auth.repository.a) this.loginRepo).d(bVar);
    }
}
