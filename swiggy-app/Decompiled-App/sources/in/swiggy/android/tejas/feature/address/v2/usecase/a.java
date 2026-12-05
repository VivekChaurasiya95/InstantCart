package in.swiggy.android.tejas.feature.address.v2.usecase;

import in.swiggy.android.tejas.feature.address.model.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.tejas.feature.address.v2.repository.b repository;

    public a(in.swiggy.android.tejas.feature.address.v2.repository.c cVar) {
        super(0);
        this.repository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        return this.repository.e(iVar);
    }

    public final Object c(i iVar, in.swiggy.android.tejas.feature.address.model.b bVar, kotlin.coroutines.d dVar) {
        return this.repository.g(iVar, bVar, dVar);
    }
}
