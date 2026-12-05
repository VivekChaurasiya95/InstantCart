package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class n1 extends j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.coroutines.d f88173d;

    public n1(CoroutineContext coroutineContext, Function2 function2) {
        super(coroutineContext, true, false);
        this.f88173d = kotlin.coroutines.intrinsics.a.b(function2, this, this);
    }

    @Override // kotlinx.coroutines.m1
    public final void c0() throws Throwable {
        try {
            kotlin.coroutines.d dVarC = kotlin.coroutines.intrinsics.a.c(this.f88173d);
            kotlin.k kVar = Result.b;
            kotlinx.coroutines.internal.f.d(Unit.f87273a, dVarC);
        } catch (Throwable th) {
            com.bumptech.glide.e.i(th, this);
            throw null;
        }
    }
}
