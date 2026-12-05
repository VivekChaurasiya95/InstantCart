package androidx.compose.foundation.text;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class t1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5241a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t1(Object obj, int i2) {
        this.f5241a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5241a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                float[] fArr = ((androidx.compose.ui.graphics.n0) obj).f7197a;
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj2;
                if (c0Var.f()) {
                    com.facebook.internal.x.O(c0Var).k(c0Var, fArr);
                }
                return Unit.f87273a;
            case 1:
                ((androidx.compose.runtime.h) obj2).cancel();
                return Unit.f87273a;
            default:
                kotlin.k kVar = Result.b;
                Unit unit = Unit.f87273a;
                ((kotlinx.coroutines.m) obj2).resumeWith(unit);
                return unit;
        }
    }
}
