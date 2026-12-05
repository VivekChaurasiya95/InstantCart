package in.swiggy.android.tejas.feature.address.v2.repository;

import in.swiggy.android.tejas.feature.address.model.i;
import in.swiggy.android.tejas.feature.address.model.k;
import in.swiggy.android.tejas.feature.address.model.l;
import in.swiggy.android.tejas.oldapi.network.requests.h;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes7.dex */
public interface b {
    g a(l lVar);

    g b(String str);

    g c(h hVar);

    g d(String str);

    g e(i iVar);

    Object f(k kVar, in.swiggy.android.tejas.feature.address.model.b bVar, d dVar);

    Object g(i iVar, in.swiggy.android.tejas.feature.address.model.b bVar, d dVar);

    g getAddressById(String str);

    g h(l lVar);
}
