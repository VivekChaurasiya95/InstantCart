package androidx.compose.runtime;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f6817a;

    public v0(Function0 function0) {
        this.f6817a = LazyKt.lazy(function0);
    }

    @Override // androidx.compose.runtime.c3
    public final Object a(androidx.compose.runtime.internal.k kVar) {
        return this.f6817a.getF87262a();
    }
}
