package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5256a;
    public final /* synthetic */ androidx.compose.foundation.text.selection.p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f5257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5258d;

    public /* synthetic */ v(androidx.compose.foundation.text.selection.p0 p0Var, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.f5256a = i3;
        this.b = p0Var;
        this.f5257c = fVar;
        this.f5258d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5256a;
        int i3 = this.f5258d;
        androidx.compose.runtime.internal.f fVar = this.f5257c;
        androidx.compose.foundation.text.selection.p0 p0Var = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t0.c(p0Var, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                t0.d(p0Var, fVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
