package in.swiggy.android.tejas.feature.user;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final y repository;

    public r(z zVar) {
        super(0);
        this.repository = zVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        obj.getClass();
        return new q(((z) this.repository).b());
    }
}
