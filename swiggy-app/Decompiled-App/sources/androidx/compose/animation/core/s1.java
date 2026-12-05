package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2657a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ s1(q1 q1Var, int i2) {
        this.f2657a = i2;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f2657a;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                return new t1(q1Var, 1);
            default:
                return new t1(q1Var, 0);
        }
    }
}
