package in.swiggy.android.tejas.feature.user;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final y repository;

    public l(z zVar) {
        super(0);
        this.repository = zVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        return ((z) this.repository).d(kVar);
    }
}
