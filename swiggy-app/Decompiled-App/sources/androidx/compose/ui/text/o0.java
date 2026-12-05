package androidx.compose.ui.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements androidx.compose.runtime.saveable.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f8564a;
    public final /* synthetic */ Function1 b;

    public o0(Function2 function2, Function1 function1) {
        this.f8564a = function2;
        this.b = function1;
    }

    @Override // androidx.compose.runtime.saveable.j
    public final Object a(androidx.compose.runtime.saveable.l lVar, Object obj) {
        return this.f8564a.invoke(lVar, obj);
    }

    @Override // androidx.compose.runtime.saveable.j
    public final Object b(Object obj) {
        return this.b.invoke(obj);
    }
}
