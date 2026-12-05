package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class k1 extends androidx.compose.runtime.internal.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f6598a;

    public k1(Function0 function0) {
        this.f6598a = function0;
    }

    @Override // androidx.compose.runtime.internal.a
    public final void a() {
        this.f6598a = null;
    }

    public final void c() {
        Function0 function0 = this.f6598a;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.compose.runtime.internal.a
    public final void b(Throwable th) throws Throwable {
        throw th;
    }
}
