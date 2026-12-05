package in.swiggy.android.tejas.feature.address.v2.usecase;

import in.swiggy.android.tejas.oldapi.network.requests.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.e {

    @NotNull
    private final in.swiggy.android.tejas.feature.address.v2.repository.b repository;

    public b(in.swiggy.android.tejas.feature.address.v2.repository.c cVar) {
        super(0);
        this.repository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        h hVar = (h) obj;
        hVar.getClass();
        return this.repository.c(hVar);
    }
}
