package in.swiggy.android.dodigitalmenu.usecase;

import in.swiggy.android.dodigitalmenu.model.request.QuickActionRequestBody;
import in.swiggy.android.dodigitalmenu.model.request.UpdateUserConsentRequestBody;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.repository.a f46263a;

    public /* synthetic */ l(in.swiggy.android.dodigitalmenu.repository.a aVar) {
        this.f46263a = aVar;
    }

    public c a(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        QuickActionRequestBody quickActionRequestBody = new QuickActionRequestBody(str, str2, str3, str4);
        in.swiggy.android.dodigitalmenu.repository.a aVar = this.f46263a;
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
        in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
        return new c(r.d(r.INSTANCE, zG ? bVar.q(quickActionRequestBody) : bVar.k(quickActionRequestBody), null, aVar.f46051i, null, aVar.f46052j, null, 86), 1);
    }

    public n b(String str, String str2, boolean z) {
        str.getClass();
        UpdateUserConsentRequestBody updateUserConsentRequestBody = new UpdateUserConsentRequestBody("LEGAL_DRINKING_AGE_CONSENT", z);
        in.swiggy.android.dodigitalmenu.repository.a aVar = this.f46263a;
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
        in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
        return new n(new c(r.d(r.INSTANCE, zG ? bVar.o(str2, str, updateUserConsentRequestBody) : bVar.t(str2, str, updateUserConsentRequestBody), null, aVar.q, null, aVar.r, null, 86), 2), new UpdateLegalDrinkingAgeConsentUseCase$invoke$2(3, null), 1);
    }
}
