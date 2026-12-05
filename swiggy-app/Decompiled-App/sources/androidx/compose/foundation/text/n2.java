package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class n2 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f4988a;
    public final /* synthetic */ Function1 b;

    public n2(p2 p2Var, Function1 function1) {
        this.f4988a = p2Var;
        this.b = function1;
    }

    @Override // androidx.compose.runtime.c0
    public final void dispose() {
        this.f4988a.f5017c.remove(this.b);
    }
}
