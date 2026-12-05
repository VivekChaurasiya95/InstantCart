package androidx.compose.runtime;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f6616a;
    public final /* synthetic */ b1 b;

    public n(s sVar, b1 b1Var) {
        this.f6616a = sVar;
        this.b = b1Var;
    }

    @Override // androidx.compose.runtime.z1
    public final InvalidationResult c(y1 y1Var, Object obj) {
        InvalidationResult invalidationResultC;
        s sVar = this.f6616a;
        s sVar2 = sVar instanceof z1 ? sVar : null;
        if (sVar2 == null || (invalidationResultC = sVar2.c(y1Var, obj)) == null) {
            invalidationResultC = InvalidationResult.IGNORED;
        }
        if (invalidationResultC != InvalidationResult.IGNORED) {
            return invalidationResultC;
        }
        b1 b1Var = this.b;
        b1Var.f6284f = CollectionsKt.k0(new Pair(y1Var, obj), b1Var.f6284f);
        return InvalidationResult.SCHEDULED;
    }

    @Override // androidx.compose.runtime.z1
    public final void d(Object obj) {
    }

    @Override // androidx.compose.runtime.z1
    public final void a() {
    }
}
