package androidx.compose.foundation.text;

import androidx.compose.foundation.MutatePriority;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class g2 implements androidx.compose.foundation.gestures.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.gestures.f1 f4727a;
    public final androidx.compose.runtime.a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f4728c;

    public g2(androidx.compose.foundation.gestures.f1 f1Var, final i2 i2Var) {
        this.f4727a = f1Var;
        final int i2 = 0;
        this.b = androidx.compose.runtime.t.h(new Function0() { // from class: androidx.compose.foundation.text.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                i2 i2Var2 = i2Var;
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(i2Var2.f4769a.i() < i2Var2.b.i());
                    default:
                        return Boolean.valueOf(i2Var2.f4769a.i() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            }
        });
        final int i3 = 1;
        this.f4728c = androidx.compose.runtime.t.h(new Function0() { // from class: androidx.compose.foundation.text.f2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                i2 i2Var2 = i2Var;
                switch (i4) {
                    case 0:
                        return Boolean.valueOf(i2Var2.f4769a.i() < i2Var2.b.i());
                    default:
                        return Boolean.valueOf(i2Var2.f4769a.i() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            }
        });
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean a() {
        return this.f4727a.a();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean b() {
        return ((Boolean) this.f4728c.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar) {
        return this.f4727a.c(mutatePriority, function2, dVar);
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.f1
    public final float e(float f2) {
        return this.f4727a.e(f2);
    }
}
