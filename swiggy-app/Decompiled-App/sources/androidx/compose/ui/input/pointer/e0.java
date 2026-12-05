package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/e0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/input/pointer/i0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class e0 extends y0 {
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointerInputEventHandler f7518d;

    public e0(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler, int i2) {
        obj2 = (i2 & 2) != 0 ? null : obj2;
        this.b = obj;
        this.f7517c = obj2;
        this.f7518d = pointerInputEventHandler;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new i0(this.b, this.f7517c, this.f7518d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.b, e0Var.b) && Intrinsics.e(this.f7517c, e0Var.f7517c) && this.f7518d == e0Var.f7518d;
    }

    public final int hashCode() {
        Object obj = this.b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f7517c;
        return this.f7518d.hashCode() + ((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 961);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        i0 i0Var = (i0) pVar;
        Object obj = i0Var.o;
        Object obj2 = this.b;
        boolean z = !Intrinsics.e(obj, obj2);
        i0Var.o = obj2;
        Object obj3 = i0Var.p;
        Object obj4 = this.f7517c;
        if (!Intrinsics.e(obj3, obj4)) {
            z = true;
        }
        i0Var.p = obj4;
        Class<?> cls = i0Var.q.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f7518d;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            i0Var.c1();
        }
        i0Var.q = pointerInputEventHandler;
    }
}
