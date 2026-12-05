package androidx.compose.ui.graphics.layer;

import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.v;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7145a = c.f7144a;

    void A(float f2);

    void B(float f2);

    void C(Outline outline, long j2);

    void D(float f2);

    void E(b0 b0Var);

    void F(long j2);

    void G(float f2);

    float H();

    float I();

    float J();

    void K(int i2);

    void L(float f2);

    float M();

    float N();

    void O(y yVar);

    float a();

    v b();

    void c(float f2);

    void d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection, b bVar, Function1 function1);

    void e(int i2);

    void f();

    int g();

    b0 h();

    void i(int i2, int i3, long j2);

    float j();

    default boolean k() {
        return true;
    }

    float l();

    long m();

    long n();

    void o(long j2);

    void p(float f2);

    float q();

    void r(boolean z);

    void s(long j2);

    Matrix t();

    void u(float f2);

    void v(v vVar);

    void w(float f2);

    int x();

    void y(float f2);

    float z();
}
