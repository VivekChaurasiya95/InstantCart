package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.a0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4154a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f4155c;

    public c(Function1 function1, Function1 function2, androidx.compose.runtime.internal.f fVar) {
        this.f4154a = function1;
        this.b = function2;
        this.f4155c = fVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getKey() {
        return this.f4154a;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getType() {
        return this.b;
    }
}
