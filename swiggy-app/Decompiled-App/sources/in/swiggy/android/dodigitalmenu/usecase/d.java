package in.swiggy.android.dodigitalmenu.usecase;

import in.swiggy.android.dodigitalmenu.model.request.UserSessionConfigClaimRequestBody;
import in.swiggy.android.tejas.r;
import java.util.List;
import kotlin.collections.z;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.repository.a f46244a;

    public d(in.swiggy.android.dodigitalmenu.repository.a aVar) {
        this.f46244a = aVar;
    }

    public final n a(String str, String str2) {
        str.getClass();
        List listC = z.c("LEGAL_DRINKING_AGE_CONSENT");
        listC.getClass();
        UserSessionConfigClaimRequestBody userSessionConfigClaimRequestBody = new UserSessionConfigClaimRequestBody(listC);
        in.swiggy.android.dodigitalmenu.repository.a aVar = this.f46244a;
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
        in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
        return new n(new c(r.d(r.INSTANCE, zG ? bVar.d(str2, str, userSessionConfigClaimRequestBody) : bVar.a(str2, str, userSessionConfigClaimRequestBody), null, aVar.o, null, aVar.p, null, 86), 0), new ClaimLegalDrinkingAgeSessionUseCase$invoke$2(3, null), 1);
    }
}
