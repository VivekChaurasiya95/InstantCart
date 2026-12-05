package in.swiggy.android.tejas.feature.auth;

import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends e {

    @NotNull
    private final in.swiggy.android.tejas.feature.auth.repository.b loginRepo;

    public c(in.swiggy.android.tejas.feature.auth.repository.a aVar) {
        super(0);
        this.loginRepo = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        obj.getClass();
        return ((in.swiggy.android.tejas.feature.auth.repository.a) this.loginRepo).b();
    }
}
