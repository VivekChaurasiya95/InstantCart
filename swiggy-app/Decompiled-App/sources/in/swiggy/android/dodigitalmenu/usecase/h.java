package in.swiggy.android.dodigitalmenu.usecase;

import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.repository.a f46255a;

    public h(in.swiggy.android.dodigitalmenu.repository.a aVar) {
        this.f46255a = aVar;
    }

    public final z a(Boolean bool, String str, String str2) {
        str.getClass();
        str2.getClass();
        in.swiggy.android.dodigitalmenu.repository.a aVar = this.f46255a;
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
        in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
        return new z((kotlinx.coroutines.flow.g) new n(r.d(r.INSTANCE, zG ? bVar.b(str, str2, bool) : bVar.f(str, str2, bool), aVar.f46045c, aVar.f46047e, aVar.f46046d, aVar.f46048f, null, 66), new FetchCombinedDigitalMenuUseCase$invoke$curtainRaiserFlow$1(3, null), 1), (kotlinx.coroutines.flow.g) new n(aVar.a(bool, str, str2), new FetchCombinedDigitalMenuUseCase$invoke$digitalMenuFlow$1(3, null), 1), (kotlin.jvm.functions.c) new FetchCombinedDigitalMenuUseCase$invoke$1(3, null));
    }
}
