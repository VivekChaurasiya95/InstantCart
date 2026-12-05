package in.swiggy.android.tejas.feature.address.v2.repository;

import in.swiggy.android.tejas.feature.address.model.i;
import in.swiggy.android.tejas.feature.address.model.k;
import in.swiggy.android.tejas.feature.address.model.l;
import in.swiggy.android.tejas.oldapi.network.requests.h;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {

    @NotNull
    private final b repository;

    public c(a aVar) {
        this.repository = aVar;
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g a(l lVar) {
        lVar.getClass();
        return this.repository.a(lVar);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g b(String str) {
        str.getClass();
        return this.repository.b(str);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g c(h hVar) {
        hVar.getClass();
        return this.repository.c(hVar);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g d(String str) {
        str.getClass();
        return this.repository.d(str);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g e(i iVar) {
        iVar.getClass();
        return this.repository.e(iVar);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final Object f(k kVar, in.swiggy.android.tejas.feature.address.model.b bVar, d dVar) {
        return this.repository.f(kVar, bVar, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final Object g(i iVar, in.swiggy.android.tejas.feature.address.model.b bVar, d dVar) {
        return this.repository.g(iVar, bVar, dVar);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g getAddressById(String str) {
        str.getClass();
        return this.repository.getAddressById(str);
    }

    @Override // in.swiggy.android.tejas.feature.address.v2.repository.b
    public final g h(l lVar) {
        return this.repository.h(lVar);
    }
}
