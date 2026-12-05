package in.swiggy.android.tejas.feature.irctc;

import in.swiggy.android.mvvm.home.viewmodel.t;
import in.swiggy.koordinates.core.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private String pnr;
    private String stationAddressId;
    private String stationId;
    private e stationLatLng;

    @NotNull
    private b irctcPayload = new b(0);

    @NotNull
    private Function1<? super b, Unit> invokePostBridgeDataRecieved = new t(16);

    public static void i(a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i2) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        if ((i2 & 32) != 0) {
            str6 = null;
        }
        aVar.getClass();
        if (str != null && !StringsKt.T(str)) {
            aVar.irctcPayload.m(str);
        }
        if (str2 != null && !StringsKt.T(str2)) {
            aVar.irctcPayload.n(str2);
        }
        if (str3 != null && !StringsKt.T(str3)) {
            aVar.irctcPayload.o(str3);
        }
        if (str4 != null && !StringsKt.T(str4)) {
            aVar.irctcPayload.k(str4);
        }
        if (str5 != null && !StringsKt.T(str5)) {
            aVar.irctcPayload.l(str5);
        }
        if (str6 == null || StringsKt.T(str6)) {
            return;
        }
        aVar.irctcPayload.p(str6);
    }

    public final String a() {
        return this.irctcPayload.getEncodedIrctcData();
    }

    public final b b() {
        return this.irctcPayload;
    }

    public final String c() {
        return this.pnr;
    }

    public final String d() {
        return this.stationAddressId;
    }

    public final String e() {
        return this.stationId;
    }

    public final e f() {
        return this.stationLatLng;
    }

    public final void g(b bVar) {
        this.invokePostBridgeDataRecieved.invoke(bVar);
    }

    public final void h(Function1 function1) {
        this.invokePostBridgeDataRecieved = function1;
    }

    public final void j(String str) {
        this.stationAddressId = str;
    }

    public final void k(String str) {
        this.stationId = str;
    }

    public final void l(e eVar) {
        this.stationLatLng = eVar;
    }

    public final void m(b bVar) {
        this.irctcPayload = bVar;
    }
}
