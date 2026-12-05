package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dodigitalmenu.usecase.FireDigitalMenuQrScanUseCase$QrScanException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46389a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f46390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f46391d;

    public /* synthetic */ c0(e0 e0Var, String str, String str2, int i2) {
        this.f46389a = i2;
        this.b = e0Var;
        this.f46390c = str;
        this.f46391d = str2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        String message;
        int i2 = this.f46389a;
        String str = "";
        String str2 = this.f46391d;
        String str3 = this.f46390c;
        e0 e0Var = this.b;
        switch (i2) {
            case 0:
                Object obj2 = ((Result) obj).f87264a;
                if (obj2 instanceof Result.Failure) {
                    Throwable thA = Result.a(obj2);
                    FireDigitalMenuQrScanUseCase$QrScanException fireDigitalMenuQrScanUseCase$QrScanException = thA instanceof FireDigitalMenuQrScanUseCase$QrScanException ? (FireDigitalMenuQrScanUseCase$QrScanException) thA : null;
                    Integer num = fireDigitalMenuQrScanUseCase$QrScanException != null ? fireDigitalMenuQrScanUseCase$QrScanException.f46229a : null;
                    in.swiggy.android.analytics.newrelic.b bVarQ4 = e0Var.q4();
                    Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str3);
                    Pair pair2 = new Pair("table_id", str2);
                    Pair pair3 = new Pair("status_code", new Integer(num != null ? num.intValue() : -1));
                    if (thA != null && (message = thA.getMessage()) != null) {
                        str = message;
                    }
                    bVarQ4.a("dm_qr_scan_failure", kotlin.collections.p0.i(pair, pair2, pair3, new Pair("error_message", str)));
                }
                break;
            default:
                Object obj3 = ((Result) obj).f87264a;
                Throwable thA2 = Result.a(obj3);
                if (thA2 == null) {
                    in.swiggy.android.dodigitalmenu.usecase.k kVar = (in.swiggy.android.dodigitalmenu.usecase.k) obj3;
                    String str4 = kVar.b;
                    int i3 = kVar.f46262c;
                    e0Var.Y4(str4, i3 == 0);
                    e0Var.q4().a("dm_quick_action_result", kotlin.collections.p0.i(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, e0Var.n2), new Pair("table_id", e0Var.o2), new Pair("action_id", str3), new Pair("action_name", str2), new Pair("is_success", Boolean.valueOf(i3 == 0)), new Pair("status_code", new Integer(i3))));
                } else {
                    e0Var.Y4(e0Var.f46398h.getString(in.swiggy.dls.dodigitalmenu.f.something_went_wrong), false);
                    in.swiggy.android.analytics.newrelic.b bVarQ5 = e0Var.q4();
                    Pair pair4 = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, e0Var.n2);
                    Pair pair5 = new Pair("table_id", e0Var.o2);
                    Pair pair6 = new Pair("action_id", str3);
                    Pair pair7 = new Pair("action_name", str2);
                    Pair pair8 = new Pair("is_success", Boolean.FALSE);
                    String message2 = thA2.getMessage();
                    bVarQ5.a("dm_quick_action_result", kotlin.collections.p0.i(pair4, pair5, pair6, pair7, pair8, new Pair("error_message", message2 != null ? message2 : "")));
                }
                break;
        }
        return Unit.f87273a;
    }
}
