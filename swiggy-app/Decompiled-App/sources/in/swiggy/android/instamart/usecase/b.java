package in.swiggy.android.instamart.usecase;

import in.swiggy.android.instamart.models.f;
import in.swiggy.android.instamart.repository.e;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f54166a;

    public b(e eVar) {
        eVar.getClass();
        this.f54166a = eVar;
    }

    public final Object a(f fVar, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new GetShoppingListUseCase$invoke$2(this, fVar, null), dVar);
    }
}
