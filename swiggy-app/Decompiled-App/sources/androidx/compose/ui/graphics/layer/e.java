package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.z;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements d {
    public static final AtomicBoolean D = new AtomicBoolean(true);
    public boolean A;
    public boolean B;
    public v C;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.graphics.drawscope.b f7146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RenderNode f7147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f7149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Matrix f7150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b0 f7155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7156m;
    public boolean n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public long t;
    public long u;
    public float v;
    public float w;
    public float x;
    public float y;
    public boolean z;

    public e(u uVar, z zVar, androidx.compose.ui.graphics.drawscope.b bVar) {
        this.b = zVar;
        this.f7146c = bVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", uVar);
        this.f7147d = renderNodeCreate;
        this.f7148e = 0L;
        this.f7152i = 0L;
        if (D.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                j.c(renderNodeCreate, j.a(renderNodeCreate));
                j.d(renderNodeCreate, j.b(renderNodeCreate));
            }
            i.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        Q(0);
        this.f7153j = 0;
        this.f7154k = 3;
        this.f7156m = 1.0f;
        this.o = 1.0f;
        this.p = 1.0f;
        long j2 = a0.b;
        this.t = j2;
        this.u = j2;
        this.y = 8.0f;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void A(float f2) {
        this.s = f2;
        this.f7147d.setElevation(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void B(float f2) {
        this.x = f2;
        this.f7147d.setRotation(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void C(Outline outline, long j2) {
        this.f7152i = j2;
        this.f7147d.setOutline(outline);
        this.f7151h = outline != null;
        P();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void D(float f2) {
        this.p = f2;
        this.f7147d.setScaleY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void E(b0 b0Var) {
        this.f7155l = b0Var;
        if (b0Var == null) {
            R();
            return;
        }
        Q(1);
        RenderNode renderNode = this.f7147d;
        Paint paint = this.f7149f;
        if (paint == null) {
            paint = new Paint();
            this.f7149f = paint;
        }
        paint.setColorFilter(b0Var.f7022a);
        renderNode.setLayerPaint(paint);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void F(long j2) {
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            this.n = true;
            this.f7147d.setPivotX(((int) (this.f7148e >> 32)) / 2.0f);
            this.f7147d.setPivotY(((int) (4294967295L & this.f7148e)) / 2.0f);
        } else {
            this.n = false;
            this.f7147d.setPivotX(Float.intBitsToFloat((int) (j2 >> 32)));
            this.f7147d.setPivotY(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void G(float f2) {
        this.f7156m = f2;
        this.f7147d.setAlpha(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float H() {
        return this.r;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float I() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float J() {
        return this.v;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void K(int i2) {
        this.f7153j = i2;
        R();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void L(float f2) {
        this.q = f2;
        this.f7147d.setTranslationX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float M() {
        return this.s;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float N() {
        return this.p;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void O(y yVar) {
        Canvas canvas = androidx.compose.ui.graphics.d.f7078a;
        DisplayListCanvas displayListCanvas = ((androidx.compose.ui.graphics.c) yVar).f7024a;
        displayListCanvas.getClass();
        displayListCanvas.drawRenderNode(this.f7147d);
    }

    public final void P() {
        boolean z = this.z;
        boolean z2 = false;
        boolean z3 = z && !this.f7151h;
        if (z && this.f7151h) {
            z2 = true;
        }
        if (z3 != this.A) {
            this.A = z3;
            this.f7147d.setClipToBounds(z3);
        }
        if (z2 != this.B) {
            this.B = z2;
            this.f7147d.setClipToOutline(z2);
        }
    }

    public final void Q(int i2) {
        RenderNode renderNode = this.f7147d;
        if (i2 == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f7149f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i2 == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f7149f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f7149f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void R() {
        int i2 = this.f7153j;
        if (i2 != 1 && this.f7154k == 3 && this.f7155l == null) {
            Q(i2);
        } else {
            Q(1);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float a() {
        return this.f7156m;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final v b() {
        return this.C;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void c(float f2) {
        this.r = f2;
        this.f7147d.setTranslationY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection, b bVar, Function1 function1) {
        Canvas canvasStart = this.f7147d.start(Math.max((int) (this.f7148e >> 32), (int) (this.f7152i >> 32)), Math.max((int) (this.f7148e & 4294967295L), (int) (this.f7152i & 4294967295L)));
        try {
            z zVar = this.b;
            androidx.compose.ui.graphics.c cVar = zVar.f7448a;
            Canvas canvas = cVar.f7024a;
            cVar.f7024a = canvasStart;
            androidx.compose.ui.graphics.drawscope.b bVar2 = this.f7146c;
            long jG0 = com.facebook.appevents.cloudbridge.c.g0(this.f7148e);
            androidx.work.impl.model.z zVar2 = bVar2.b;
            androidx.work.impl.model.z zVar3 = bVar2.b;
            androidx.compose.ui.unit.d dVarQ = zVar2.q();
            LayoutDirection layoutDirectionW = zVar3.w();
            y yVarK = zVar3.k();
            long jY = zVar3.y();
            b bVar3 = (b) zVar3.f12685c;
            zVar3.P(dVar);
            zVar3.R(layoutDirection);
            zVar3.O(cVar);
            zVar3.T(jG0);
            zVar3.f12685c = bVar;
            cVar.save();
            try {
                ((GraphicsLayer$clipDrawBlock$1) function1).invoke(bVar2);
                cVar.a();
                zVar3.P(dVarQ);
                zVar3.R(layoutDirectionW);
                zVar3.O(yVarK);
                zVar3.T(jY);
                zVar3.f12685c = bVar3;
                zVar.f7448a.f7024a = canvas;
                this.f7147d.end(canvasStart);
            } catch (Throwable th) {
                cVar.a();
                androidx.work.impl.model.z zVar4 = bVar2.b;
                zVar4.P(dVarQ);
                zVar4.R(layoutDirectionW);
                zVar4.O(yVarK);
                zVar4.T(jY);
                zVar4.f12685c = bVar3;
                throw th;
            }
        } catch (Throwable th2) {
            this.f7147d.end(canvasStart);
            throw th2;
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void e(int i2) {
        if (this.f7154k == i2) {
            return;
        }
        this.f7154k = i2;
        Paint paint = this.f7149f;
        if (paint == null) {
            paint = new Paint();
            this.f7149f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.b.p(i2)));
        R();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void f() {
        i.a(this.f7147d);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final int g() {
        return this.f7153j;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final b0 h() {
        return this.f7155l;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void i(int i2, int i3, long j2) {
        int i4 = (int) (j2 >> 32);
        int i5 = (int) (4294967295L & j2);
        this.f7147d.setLeftTopRightBottom(i2, i3, i2 + i4, i3 + i5);
        if (androidx.compose.ui.unit.m.b(this.f7148e, j2)) {
            return;
        }
        if (this.n) {
            this.f7147d.setPivotX(i4 / 2.0f);
            this.f7147d.setPivotY(i5 / 2.0f);
        }
        this.f7148e = j2;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float j() {
        return this.w;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final boolean k() {
        return this.f7147d.isValid();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float l() {
        return this.x;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final long m() {
        return this.t;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final long n() {
        return this.u;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void o(long j2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.t = j2;
            j.c(this.f7147d, i0.o(j2));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void p(float f2) {
        this.o = f2;
        this.f7147d.setScaleX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float q() {
        return this.y;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void r(boolean z) {
        this.z = z;
        P();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void s(long j2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.u = j2;
            j.d(this.f7147d, i0.o(j2));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final Matrix t() {
        Matrix matrix = this.f7150g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f7150g = matrix;
        }
        this.f7147d.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void u(float f2) {
        this.y = f2;
        this.f7147d.setCameraDistance(-f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void v(v vVar) {
        this.C = vVar;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void w(float f2) {
        this.v = f2;
        this.f7147d.setRotationX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final int x() {
        return this.f7154k;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void y(float f2) {
        this.w = f2;
        this.f7147d.setRotationY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float z() {
        return this.o;
    }

    public /* synthetic */ e(u uVar) {
        this(uVar, new z(), new androidx.compose.ui.graphics.drawscope.b());
    }
}
