package androidx.compose.ui.graphics.layer;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.z;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements d {
    public static final g D = new g();
    public float A;
    public float B;
    public v C;
    public final androidx.compose.ui.graphics.layer.view.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f7168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f7169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f7170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f7171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Paint f7172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7178m;
    public int n;
    public b0 o;
    public int p;
    public float q;
    public boolean r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public long x;
    public long y;
    public float z;

    public h(androidx.compose.ui.graphics.layer.view.a aVar) {
        z zVar = new z();
        androidx.compose.ui.graphics.drawscope.b bVar = new androidx.compose.ui.graphics.drawscope.b();
        this.b = aVar;
        this.f7168c = zVar;
        l lVar = new l(aVar, zVar, bVar);
        this.f7169d = lVar;
        this.f7170e = aVar.getResources();
        this.f7171f = new Rect();
        aVar.addView(lVar);
        lVar.setClipBounds(null);
        this.f7175j = 0L;
        View.generateViewId();
        this.n = 3;
        this.p = 0;
        this.q = 1.0f;
        this.s = 1.0f;
        this.t = 1.0f;
        long j2 = a0.b;
        this.x = j2;
        this.y = j2;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void A(float f2) {
        this.w = f2;
        this.f7169d.setElevation(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void B(float f2) {
        this.B = f2;
        this.f7169d.setRotation(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void C(Outline outline, long j2) {
        l lVar = this.f7169d;
        lVar.f7184e = outline;
        lVar.invalidateOutline();
        if ((this.f7178m || lVar.getClipToOutline()) && outline != null) {
            lVar.setClipToOutline(true);
            if (this.f7178m) {
                this.f7178m = false;
                this.f7176k = true;
            }
        }
        this.f7177l = outline != null;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void D(float f2) {
        this.t = f2;
        this.f7169d.setScaleY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void E(b0 b0Var) {
        this.o = b0Var;
        Paint paint = this.f7172g;
        if (paint == null) {
            paint = new Paint();
            this.f7172g = paint;
        }
        paint.setColorFilter(b0Var != null ? b0Var.f7022a : null);
        Q();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void F(long j2) {
        long j3 = 9223372034707292159L & j2;
        l lVar = this.f7169d;
        if (j3 != 9205357640488583168L) {
            this.r = false;
            lVar.setPivotX(Float.intBitsToFloat((int) (j2 >> 32)));
            lVar.setPivotY(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                m.i(lVar);
                return;
            }
            this.r = true;
            lVar.setPivotX(((int) (this.f7175j >> 32)) / 2.0f);
            lVar.setPivotY(((int) (this.f7175j & 4294967295L)) / 2.0f);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void G(float f2) {
        this.q = f2;
        this.f7169d.setAlpha(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float H() {
        return this.v;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float I() {
        return this.u;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float J() {
        return this.z;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void K(int i2) {
        this.p = i2;
        Q();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void L(float f2) {
        this.u = f2;
        this.f7169d.setTranslationX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float M() {
        return this.w;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float N() {
        return this.t;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void O(y yVar) {
        Rect rect;
        boolean z = this.f7176k;
        l lVar = this.f7169d;
        if (z) {
            if ((this.f7178m || lVar.getClipToOutline()) && !this.f7177l) {
                rect = this.f7171f;
                rect.left = 0;
                rect.top = 0;
                rect.right = lVar.getWidth();
                rect.bottom = lVar.getHeight();
            } else {
                rect = null;
            }
            lVar.setClipBounds(rect);
        }
        Canvas canvas = androidx.compose.ui.graphics.d.f7078a;
        if (((androidx.compose.ui.graphics.c) yVar).f7024a.isHardwareAccelerated()) {
            this.b.a(yVar, lVar, lVar.getDrawingTime());
        }
    }

    public final void P(int i2) {
        l lVar = this.f7169d;
        boolean z = true;
        if (i2 == 1) {
            lVar.setLayerType(2, this.f7172g);
        } else {
            Paint paint = this.f7172g;
            if (i2 == 2) {
                lVar.setLayerType(0, paint);
                z = false;
            } else {
                lVar.setLayerType(0, paint);
            }
        }
        lVar.setCanUseCompositingLayer$ui_graphics(z);
    }

    public final void Q() {
        int i2 = this.p;
        if (i2 != 1 && this.n == 3 && this.o == null) {
            P(i2);
        } else {
            P(1);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float a() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final v b() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void c(float f2) {
        this.v = f2;
        this.f7169d.setTranslationY(f2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.ui.graphics.layer.d
    public final void d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection, b bVar, Function1 function1) {
        l lVar = this.f7169d;
        ViewParent parent = lVar.getParent();
        androidx.compose.ui.graphics.layer.view.a aVar = this.b;
        if (parent == null) {
            aVar.addView(lVar);
        }
        lVar.f7186g = dVar;
        lVar.f7187h = layoutDirection;
        lVar.f7188i = function1;
        lVar.f7189j = bVar;
        if (lVar.isAttachedToWindow()) {
            lVar.setVisibility(4);
            lVar.setVisibility(0);
            try {
                z zVar = this.f7168c;
                g gVar = D;
                androidx.compose.ui.graphics.c cVar = zVar.f7448a;
                Canvas canvas = cVar.f7024a;
                cVar.f7024a = gVar;
                aVar.a(cVar, lVar, lVar.getDrawingTime());
                zVar.f7448a.f7024a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void e(int i2) {
        this.n = i2;
        Paint paint = this.f7172g;
        if (paint == null) {
            paint = new Paint();
            this.f7172g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.b.p(i2)));
        Q();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void f() {
        this.b.removeViewInLayout(this.f7169d);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final int g() {
        return this.p;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final b0 h() {
        return this.o;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void i(int i2, int i3, long j2) {
        boolean zB = androidx.compose.ui.unit.m.b(this.f7175j, j2);
        l lVar = this.f7169d;
        if (zB) {
            int i4 = this.f7173h;
            if (i4 != i2) {
                lVar.offsetLeftAndRight(i2 - i4);
            }
            int i5 = this.f7174i;
            if (i5 != i3) {
                lVar.offsetTopAndBottom(i3 - i5);
            }
        } else {
            if (this.f7178m || lVar.getClipToOutline()) {
                this.f7176k = true;
            }
            int i6 = (int) (j2 >> 32);
            int i7 = (int) (4294967295L & j2);
            lVar.layout(i2, i3, i2 + i6, i3 + i7);
            this.f7175j = j2;
            if (this.r) {
                lVar.setPivotX(i6 / 2.0f);
                lVar.setPivotY(i7 / 2.0f);
            }
        }
        this.f7173h = i2;
        this.f7174i = i3;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float j() {
        return this.A;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float l() {
        return this.B;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final long m() {
        return this.x;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final long n() {
        return this.y;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void o(long j2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.x = j2;
            m.k(this.f7169d, i0.o(j2));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void p(float f2) {
        this.s = f2;
        this.f7169d.setScaleX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float q() {
        return this.f7169d.getCameraDistance() / this.f7170e.getDisplayMetrics().densityDpi;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void r(boolean z) {
        boolean z2 = false;
        this.f7178m = z && !this.f7177l;
        this.f7176k = true;
        if (z && this.f7177l) {
            z2 = true;
        }
        this.f7169d.setClipToOutline(z2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void s(long j2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.y = j2;
            m.l(this.f7169d, i0.o(j2));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final Matrix t() {
        return this.f7169d.getMatrix();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void u(float f2) {
        this.f7169d.setCameraDistance(f2 * this.f7170e.getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void v(v vVar) {
        this.C = vVar;
        if (Build.VERSION.SDK_INT >= 31) {
            v0.n(this.f7169d, vVar);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void w(float f2) {
        this.z = f2;
        this.f7169d.setRotationX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final int x() {
        return this.n;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void y(float f2) {
        this.A = f2;
        this.f7169d.setRotationY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float z() {
        return this.s;
    }
}
