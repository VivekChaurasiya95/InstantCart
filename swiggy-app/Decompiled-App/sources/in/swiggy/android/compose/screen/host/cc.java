package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cc implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34750a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f34751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f34755g;

    public /* synthetic */ cc(in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVar, boolean z, float f2, Integer num, Boolean bool, int i2) {
        this.f34753e = fVar;
        this.b = z;
        this.f34751c = f2;
        this.f34754f = num;
        this.f34755g = bool;
        this.f34752d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f34750a;
        Object obj3 = this.f34755g;
        Object obj4 = this.f34754f;
        Object obj5 = this.f34753e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                hc.a((String) obj5, this.b, this.f34752d, this.f34751c, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(this.f34752d | 1);
                boolean z = this.b;
                float f2 = this.f34751c;
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.e((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj5, z, f2, (Integer) obj4, (Boolean) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ cc(String str, boolean z, int i2, float f2, Function0 function0, androidx.compose.ui.q qVar, int i3) {
        this.f34753e = str;
        this.b = z;
        this.f34752d = i2;
        this.f34751c = f2;
        this.f34754f = function0;
        this.f34755g = qVar;
    }
}
