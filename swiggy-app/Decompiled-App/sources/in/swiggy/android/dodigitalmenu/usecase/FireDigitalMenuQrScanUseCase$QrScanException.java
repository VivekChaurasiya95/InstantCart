package in.swiggy.android.dodigitalmenu.usecase;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"in/swiggy/android/dodigitalmenu/usecase/FireDigitalMenuQrScanUseCase$QrScanException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FireDigitalMenuQrScanUseCase$QrScanException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f46229a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireDigitalMenuQrScanUseCase$QrScanException(Integer num, String str) {
        super(str);
        str.getClass();
        this.f46229a = num;
    }
}
