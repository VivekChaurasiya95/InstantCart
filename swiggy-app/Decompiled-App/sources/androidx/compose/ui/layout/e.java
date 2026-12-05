package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements g, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f7625a;
    public final LayoutDirection b;

    public e(c cVar, LayoutDirection layoutDirection) {
        this.f7625a = cVar;
        this.b = layoutDirection;
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.f7625a.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.f7625a.B0(j2);
    }

    @Override // androidx.compose.ui.layout.b1
    public final a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if ((i2 & (-16777216)) != 0 || ((-16777216) & i3) != 0) {
            androidx.compose.ui.internal.a.c("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new d(i2, i3, map, function1);
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.f7625a.H0(j2);
    }

    @Override // androidx.compose.ui.layout.w
    public final boolean M() {
        return this.f7625a.M();
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.f7625a.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.f7625a.U(j2);
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.b;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7625a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.f7625a.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return this.f7625a.o0(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.f7625a.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.f7625a.q(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7625a.s0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.f7625a.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.f7625a.v0(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.f7625a.z(i2);
    }
}
