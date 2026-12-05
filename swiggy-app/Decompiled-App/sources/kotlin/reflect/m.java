package kotlin.reflect;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public m(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static KTypeProjection a(a0 a0Var) {
        return new KTypeProjection(KVariance.INVARIANT, a0Var);
    }
}
