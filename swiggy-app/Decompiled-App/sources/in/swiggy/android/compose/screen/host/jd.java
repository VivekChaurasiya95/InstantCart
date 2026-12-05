package in.swiggy.android.compose.screen.host;

import in.swiggy.android.widget.compose.kit.ItemFocusScrollBehavior;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class jd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35125a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f35128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f35129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f35130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35131h;

    public jd(MenuRoute menuRoute) {
        menuRoute.getClass();
        String str = menuRoute.r;
        str = (str == null || StringsKt.T(str)) ? null : str;
        this.f35125a = str;
        String str2 = menuRoute.s;
        str2 = (str2 == null || StringsKt.T(str2)) ? null : str2;
        this.b = str2;
        this.f35126c = (str == null && str2 == null) ? false : true;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f35127d = q0VarA;
        this.f35128e = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f35130g = 1L;
    }

    public final void a(int i2, String str, String str2) {
        if (this.f35131h || this.f35126c) {
            return;
        }
        if ((str == null || StringsKt.T(str)) && (str2 == null || StringsKt.T(str2))) {
            return;
        }
        m mVar = this.f35129f;
        if (i2 <= (mVar != null ? mVar.f35221a : Integer.MIN_VALUE)) {
            return;
        }
        long j2 = this.f35130g;
        this.f35130g = 1 + j2;
        this.f35129f = new m(i2, new in.swiggy.android.widget.compose.kit.a0(j2, (str == null || StringsKt.T(str)) ? null : str, (str2 == null || StringsKt.T(str2)) ? null : str2, ItemFocusScrollBehavior.Animated));
    }
}
