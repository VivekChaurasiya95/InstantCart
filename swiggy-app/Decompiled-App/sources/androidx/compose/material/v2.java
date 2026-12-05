package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v2 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6023a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f6027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f6028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6029h;

    public /* synthetic */ v2(in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVar, boolean z, int i2, int i3, boolean z2, Function0 function0, androidx.compose.ui.q qVar, int i4) {
        this.f6029h = fVar;
        this.b = z;
        this.f6024c = i2;
        this.f6025d = i3;
        this.f6026e = z2;
        this.f6027f = function0;
        this.f6028g = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6023a;
        Object obj3 = this.f6029h;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                w2.a(this.b, this.f6027f, this.f6028g, this.f6026e, (q0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f6024c | 1), this.f6025d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.composable.e.a((in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj3, this.b, this.f6024c, this.f6025d, this.f6026e, this.f6027f, this.f6028g, (androidx.compose.runtime.m) obj, iT);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ v2(boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, q0 q0Var, int i2, int i3) {
        this.b = z;
        this.f6027f = function0;
        this.f6028g = qVar;
        this.f6026e = z2;
        this.f6029h = q0Var;
        this.f6024c = i2;
        this.f6025d = i3;
    }
}
