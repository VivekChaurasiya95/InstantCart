package app.rive.runtime.kotlin;

import com.android.volley.k;
import com.google.android.gms.tasks.f;
import in.juspay.hyperqr.InputImageScanner;
import in.juspay.hyperqr.QRCodeAnalyzer;
import in.juspay.hypersmshandler.SmsConsentHandler;
import in.juspay.hypersmshandler.SmsRetriever;
import in.juspay.hyperupi.UPIBridge;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements k, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12911a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a(int i2, Function1 function1) {
        this.f12911a = i2;
        this.b = function1;
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        int i2 = this.f12911a;
        Function1 function1 = this.b;
        switch (i2) {
            case 1:
                InputImageScanner.scanImage$lambda$0(function1, obj);
                break;
            case 2:
                QRCodeAnalyzer.analyze$lambda$0(function1, obj);
                break;
            case 3:
                SmsConsentHandler.a(function1, obj);
                break;
            case 4:
                SmsRetriever.a(function1, obj);
                break;
            case 5:
                UPIBridge.prepareIntegrityTokenProvider$lambda$2(function1, obj);
                break;
            case 6:
                UPIBridge.getPhoneNumber$lambda$8(function1, obj);
                break;
            default:
                UPIBridge.requestIntegrityToken$lambda$0(function1, obj);
                break;
        }
    }
}
