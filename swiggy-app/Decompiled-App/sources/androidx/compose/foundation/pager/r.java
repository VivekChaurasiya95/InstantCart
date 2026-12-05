package androidx.compose.foundation.pager;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements androidx.compose.foundation.lazy.layout.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4407a;
    public final kotlin.jvm.functions.d b;

    public r(Function1 function1, kotlin.jvm.functions.d dVar) {
        this.f4407a = function1;
        this.b = dVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.a0
    public final Function1 getKey() {
        return this.f4407a;
    }
}
