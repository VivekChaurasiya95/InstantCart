package in.swiggy.android.tejas.feature.address.v2.usecase;

import in.swiggy.android.tejas.feature.address.model.k;
import in.swiggy.android.tejas.feature.address.model.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.tejas.feature.address.v2.repository.b repository;

    public g(in.swiggy.android.tejas.feature.address.v2.repository.c cVar) {
        super(0);
        this.repository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        return this.repository.a(lVar);
    }

    public final Object c(k kVar, in.swiggy.android.tejas.feature.address.model.b bVar, kotlin.coroutines.d dVar) {
        return this.repository.f(kVar, bVar, dVar);
    }

    public final kotlinx.coroutines.flow.g d(l lVar) {
        return this.repository.h(lVar);
    }
}
