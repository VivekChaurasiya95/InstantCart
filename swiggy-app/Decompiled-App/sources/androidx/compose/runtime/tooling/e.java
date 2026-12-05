package androidx.compose.runtime.tooling;

import androidx.compose.runtime.composer.gapbuffer.changelist.l0;
import androidx.compose.runtime.i0;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d, l0, CoroutineContext.Element {
    public static final com.moengage.firebase.a b = new com.moengage.firebase.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f6805a;

    public e(i0 i0Var) {
        this.f6805a = i0Var;
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.l0
    public final List f(Integer num) {
        return this.f6805a.N();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.l0
    public final boolean g() {
        return this.f6805a.C;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final /* bridge */ CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.a(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final kotlin.coroutines.h getKey() {
        return b;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final /* bridge */ CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.b(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final /* bridge */ CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.g.c(this, coroutineContext);
    }
}
