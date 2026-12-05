package in.swiggy.android.pnrscan_kit;

import com.payu.threeDS2.constants.LoggingConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f62230a;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f62230a = aVar;
    }

    public static void a(a aVar, String str) {
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f62230a;
        aVar2.d(aVar2.t("irctc_pnr_scan", str, "-", 9999));
    }

    public static /* synthetic */ void c(a aVar, String str, String str2, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        aVar.b(str, str2, null);
    }

    public final void b(String str, String str2, Map map) {
        if (str2 == null) {
            str2 = "-";
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f62230a;
        aVar.a(aVar.s("irctc_pnr_scan", str, str2, 9999, null, map));
    }

    public final void d(boolean z) {
        c(this, "irctc_pnr_llm_fallback", z ? "success" : LoggingConstants.FAILURE, 4);
    }
}
