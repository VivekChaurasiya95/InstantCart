package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements androidx.compose.foundation.lazy.layout.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f3808a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f3809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.internal.f f3810d;

    public g(Function1 function1, Function2 function2, Function1 function3, androidx.compose.runtime.internal.f fVar) {
        this.f3808a = function1;
        this.b = function2;
        this.f3809c = function3;
        this.f3810d = fVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getKey() {
        return this.f3808a;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getType() {
        return this.f3809c;
    }
}
