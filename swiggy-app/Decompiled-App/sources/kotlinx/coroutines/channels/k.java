package kotlinx.coroutines.channels;

import androidx.core.view.d2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final BufferOverflow f87765m;

    public k(int i2, BufferOverflow bufferOverflow, Function1 function1) {
        super(i2, function1);
        this.f87765m = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            d2.h(kotlin.jvm.internal.q.a(b.class).f(), "This implementation does not support suspension for senders, use ", " instead");
            throw null;
        }
        if (i2 >= 1) {
            return;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.j(i2, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    public final Object L(Object obj, boolean z) {
        i iVar;
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionO;
        if (this.f87765m == BufferOverflow.DROP_LATEST) {
            Object objG = super.g(obj);
            if (!(objG instanceof g) || (objG instanceof f)) {
                return objG;
            }
            if (!z || (function1 = this.b) == null || (undeliveredElementExceptionO = coil3.svg.internal.a.o(function1, obj, null)) == null) {
                return Unit.f87273a;
            }
            throw undeliveredElementExceptionO;
        }
        Object obj2 = c.f87750d;
        i iVar2 = (i) b.f87741h.get(this);
        while (true) {
            long andIncrement = b.f87737d.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zW = this.w(andIncrement, false);
            int i2 = c.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (iVar2.f88133c != j4) {
                i iVarA = b.a(this, j4, iVar2);
                if (iVarA != null) {
                    iVar = iVarA;
                } else if (zW) {
                    return new f(this.t());
                }
            } else {
                iVar = iVar2;
            }
            int iC = b.c(this, iVar, i3, obj, j2, obj2, zW);
            iVar2 = iVar;
            if (iC == 0) {
                iVar2.a();
                return Unit.f87273a;
            }
            if (iC == 1) {
                return Unit.f87273a;
            }
            if (iC == 2) {
                if (zW) {
                    iVar2.i();
                    return new f(this.t());
                }
                e2 e2Var = obj2 instanceof e2 ? (e2) obj2 : null;
                if (e2Var != null) {
                    e2Var.a(iVar2, i3 + i2);
                }
                this.o((iVar2.f88133c * j3) + ((long) i3));
                return Unit.f87273a;
            }
            if (iC == 3) {
                defpackage.e.f("unexpected");
                return null;
            }
            if (iC == 4) {
                if (j2 < b.f87738e.get(this)) {
                    iVar2.a();
                }
                return new f(this.t());
            }
            if (iC == 5) {
                iVar2.a();
            }
            this = this;
            obj = obj;
        }
    }

    @Override // kotlinx.coroutines.channels.b, kotlinx.coroutines.channels.p
    public final Object g(Object obj) {
        return L(obj, false);
    }

    @Override // kotlinx.coroutines.channels.b, kotlinx.coroutines.channels.p
    public final Object n(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionO;
        if (!(L(obj, true) instanceof f)) {
            return Unit.f87273a;
        }
        Function1 function1 = this.b;
        if (function1 == null || (undeliveredElementExceptionO = coil3.svg.internal.a.o(function1, obj, null)) == null) {
            throw t();
        }
        kotlin.e.a(undeliveredElementExceptionO, t());
        throw undeliveredElementExceptionO;
    }

    @Override // kotlinx.coroutines.channels.b
    public final boolean z() {
        return this.f87765m == BufferOverflow.DROP_OLDEST;
    }
}
