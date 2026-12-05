package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5305a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5308e;

    public /* synthetic */ z0(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f5305a = i3;
        this.f5306c = obj;
        this.f5307d = obj2;
        this.f5308e = obj3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5305a;
        int i3 = this.b;
        Object obj2 = this.f5308e;
        Object obj3 = this.f5307d;
        Object obj4 = this.f5306c;
        switch (i2) {
            case 0:
                a1 a1Var = (a1) obj4;
                androidx.compose.ui.layout.b1 b1Var = (androidx.compose.ui.layout.b1) obj3;
                androidx.compose.ui.layout.t1 t1Var = (androidx.compose.ui.layout.t1) obj2;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int i4 = a1Var.f4561c;
                i2 i2Var = a1Var.b;
                androidx.compose.ui.text.input.g0 g0Var = a1Var.f4562d;
                m2 m2Var = (m2) a1Var.f4563e.invoke();
                i2Var.a(Orientation.Horizontal, t0.j(s1Var, i4, g0Var, m2Var != null ? m2Var.f4920a : null, b1Var.getLayoutDirection() == LayoutDirection.Rtl, t1Var.f7711a), i3, t1Var.f7711a);
                androidx.compose.ui.layout.s1.k(s1Var, t1Var, Math.round(-i2Var.f4769a.i()), 0);
                return Unit.f87273a;
            default:
                androidx.compose.runtime.internal.h hVar = (androidx.compose.runtime.internal.h) obj3;
                androidx.collection.h0 h0Var = (androidx.collection.h0) obj2;
                if (obj == ((androidx.compose.runtime.a0) obj4)) {
                    defpackage.e.f("A derived state calculation cannot read itself");
                    return null;
                }
                if (obj instanceof androidx.compose.runtime.snapshots.c0) {
                    int i5 = hVar.f6575a - i3;
                    int iD = h0Var.d(obj);
                    h0Var.h(Math.min(i5, iD >= 0 ? h0Var.f2141c[iD] : Integer.MAX_VALUE), obj);
                }
                return Unit.f87273a;
        }
    }
}
