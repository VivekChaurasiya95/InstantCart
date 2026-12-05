package in.swiggy.android.header_widget;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.databinding.ObservableField;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51770a = 2;
    public final /* synthetic */ p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f51771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f51772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f51773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f51774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ObservableField f51775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f51776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function0 f51777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Function0 f51778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Function0 f51779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function0 f51780l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Function1 f51781m;
    public final /* synthetic */ Function1 n;
    public final /* synthetic */ Function1 o;
    public final /* synthetic */ Function0 p;
    public final /* synthetic */ Function1 q;
    public final /* synthetic */ Function1 r;
    public final /* synthetic */ Function1 s;
    public final /* synthetic */ Function2 t;
    public final /* synthetic */ in.swiggy.android.header_widget.analytics.b u;
    public final /* synthetic */ int v;
    public final /* synthetic */ boolean w;

    public /* synthetic */ b(p0 p0Var, Function0 function0, p0 p0Var2, p0 p0Var3, ObservableField observableField, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function9, Function1 function10, Function1 function11, Function1 function12, Function2 function13, in.swiggy.android.header_widget.analytics.b bVar, int i2, boolean z, boolean z2) {
        this.b = p0Var;
        this.f51773e = function0;
        this.f51772d = p0Var2;
        this.f51774f = p0Var3;
        this.f51775g = observableField;
        this.f51776h = function1;
        this.f51777i = function2;
        this.f51778j = function3;
        this.f51779k = function4;
        this.f51780l = function5;
        this.f51781m = function6;
        this.n = function7;
        this.o = function8;
        this.p = function9;
        this.q = function10;
        this.r = function11;
        this.s = function12;
        this.t = function13;
        this.u = bVar;
        this.v = i2;
        this.f51771c = z;
        this.w = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ThemeColorMode themeColorMode;
        switch (this.f51770a) {
            case 0:
                ((Integer) obj2).getClass();
                f.a(this.b, this.f51773e, this.f51772d, this.f51774f, this.f51775g, this.f51776h, this.f51777i, this.f51778j, this.f51779k, this.f51780l, this.f51781m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.f51771c, this.w, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    p0 p0Var = this.b;
                    BusinessLine businessLine = (BusinessLine) FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
                    BusinessLine businessLine2 = BusinessLine.Dineout;
                    boolean z = this.f51771c;
                    if (businessLine == businessLine2) {
                        ThemeType themeType = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                        themeType.getClass();
                        int i2 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
                        if (i2 != 1) {
                            themeColorMode = i2 != 2 ? ThemeColorMode.Light : ThemeColorMode.DineoutDark;
                        } else {
                            themeColorMode = ThemeColorMode.DineoutLight;
                        }
                    } else {
                        themeColorMode = ThemeColorMode.Light;
                    }
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-532033521, new b(this.f51772d, this.f51773e, p0Var, this.f51774f, this.f51775g, this.f51776h, this.f51777i, this.f51778j, this.f51779k, this.f51780l, this.f51781m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, z), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    f.a(this.b, this.f51773e, this.f51772d, this.f51774f, this.f51775g, this.f51776h, this.f51777i, this.f51778j, this.f51779k, this.f51780l, this.f51781m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.f51771c, this.w, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(p0 p0Var, Function0 function0, p0 p0Var2, p0 p0Var3, ObservableField observableField, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function9, Function1 function10, Function1 function11, Function1 function12, Function2 function13, in.swiggy.android.header_widget.analytics.b bVar, int i2, boolean z, boolean z2, int i3) {
        this.b = p0Var;
        this.f51773e = function0;
        this.f51772d = p0Var2;
        this.f51774f = p0Var3;
        this.f51775g = observableField;
        this.f51776h = function1;
        this.f51777i = function2;
        this.f51778j = function3;
        this.f51779k = function4;
        this.f51780l = function5;
        this.f51781m = function6;
        this.n = function7;
        this.o = function8;
        this.p = function9;
        this.q = function10;
        this.r = function11;
        this.s = function12;
        this.t = function13;
        this.u = bVar;
        this.v = i2;
        this.f51771c = z;
        this.w = z2;
    }

    public /* synthetic */ b(p0 p0Var, boolean z, p0 p0Var2, Function0 function0, p0 p0Var3, ObservableField observableField, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function1 function8, Function0 function9, Function1 function10, Function1 function11, Function1 function12, Function2 function13, in.swiggy.android.header_widget.analytics.b bVar, int i2, boolean z2) {
        this.b = p0Var;
        this.f51771c = z;
        this.f51772d = p0Var2;
        this.f51773e = function0;
        this.f51774f = p0Var3;
        this.f51775g = observableField;
        this.f51776h = function1;
        this.f51777i = function2;
        this.f51778j = function3;
        this.f51779k = function4;
        this.f51780l = function5;
        this.f51781m = function6;
        this.n = function7;
        this.o = function8;
        this.p = function9;
        this.q = function10;
        this.r = function11;
        this.s = function12;
        this.t = function13;
        this.u = bVar;
        this.v = i2;
        this.w = z2;
    }
}
