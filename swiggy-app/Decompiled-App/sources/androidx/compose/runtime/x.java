package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class x extends v1 {
    public final /* synthetic */ int b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6831c;

    public x(Function1 function1) {
        super(new defpackage.h(13));
        this.f6831c = new y(function1);
    }

    @Override // androidx.compose.runtime.v1
    public final w1 a(Object obj) {
        switch (this.b) {
            case 0:
                return new w1(this, obj, obj == null, null, true);
            default:
                return new w1(this, obj, obj == null, (w0) this.f6831c, true);
        }
    }

    @Override // androidx.compose.runtime.v1
    public c3 b() {
        switch (this.b) {
            case 0:
                return (y) this.f6831c;
            default:
                return super.b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Function0 function0) {
        super(function0);
        w0 w0Var = w0.f6823f;
        this.f6831c = w0Var;
    }
}
