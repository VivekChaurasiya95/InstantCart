package in.swiggy.android.tejas.feature.user;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final y repository;

    public u(z zVar) {
        super(0);
        this.repository = zVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        return new t(((z) this.repository).a(iVar));
    }
}
