package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements androidx.compose.foundation.lazy.layout.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f3894a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f3895c;

    public i(Function1 function1, Function1 function2, androidx.compose.runtime.internal.f fVar) {
        this.f3894a = function1;
        this.b = function2;
        this.f3895c = fVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getKey() {
        return this.f3894a;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getType() {
        return this.b;
    }
}
