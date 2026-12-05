package androidx.compose.runtime;

import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.compose.runtime.internal.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.m f6427a;
    public Function1 b;

    @Override // androidx.compose.runtime.internal.a
    public final void a() {
        this.b = null;
        this.f6427a = null;
    }

    @Override // androidx.compose.runtime.internal.a
    public final void b(Throwable th) {
        kotlinx.coroutines.m mVar = this.f6427a;
        if (mVar != null) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(kotlin.l.a(th));
        }
    }
}
