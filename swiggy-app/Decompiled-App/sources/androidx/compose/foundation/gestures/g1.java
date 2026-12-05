package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3355a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g1(Object obj, int i2) {
        this.f3355a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3355a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Float f2 = (Float) obj;
                f2.getClass();
                return Float.valueOf(((Number) ((Function1) ((androidx.compose.runtime.h1) obj2).getValue()).invoke(f2)).floatValue());
            default:
                j1 j1Var = (j1) obj2;
                return new androidx.compose.ui.geometry.b(j1Var.c(j1Var.f3383k, ((androidx.compose.ui.geometry.b) obj).f6991a, j1Var.f3382j));
        }
    }
}
