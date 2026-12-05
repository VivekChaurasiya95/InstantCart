package in.swiggy.android.tejas.feature.overlay;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private String businessLine;
    private Function1<? super String, Unit> onOverlayFailure;
    private Function0<Unit> onOverlaySuccess;
    private String orderId;
    private String screenName;

    public final String a() {
        return this.businessLine;
    }

    public final Function1 b() {
        return this.onOverlayFailure;
    }

    public final Function0 c() {
        return this.onOverlaySuccess;
    }

    public final String d() {
        return this.orderId;
    }

    public final String e() {
        return this.screenName;
    }

    public final void f(Function1 function1) {
        this.onOverlayFailure = function1;
    }

    public final void g(Function0 function0) {
        this.onOverlaySuccess = function0;
    }

    public final void h(String str, String str2, String str3) {
        this.orderId = str;
        if (str2 != null && !StringsKt.T(str2)) {
            this.screenName = str2;
        }
        this.businessLine = str3;
    }
}
