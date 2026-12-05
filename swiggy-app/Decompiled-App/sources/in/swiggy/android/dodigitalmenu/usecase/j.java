package in.swiggy.android.dodigitalmenu.usecase;

import in.swiggy.android.dodigitalmenu.model.request.QrScanRequestBody;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.repository.a f46260a;

    public j(in.swiggy.android.dodigitalmenu.repository.a aVar) {
        this.f46260a = aVar;
    }

    public final n a(String str, String str2) {
        str.getClass();
        str2.getClass();
        QrScanRequestBody qrScanRequestBody = new QrScanRequestBody(str, str2);
        in.swiggy.android.dodigitalmenu.repository.a aVar = this.f46260a;
        boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.b).g();
        in.swiggy.android.dodigitalmenu.api.b bVar = aVar.f46044a;
        return new n(new c(new coil.compose.h(zG ? bVar.n(qrScanRequestBody) : bVar.p(qrScanRequestBody), 9), 3), new FireDigitalMenuQrScanUseCase$invoke$2(3, null), 1);
    }
}
