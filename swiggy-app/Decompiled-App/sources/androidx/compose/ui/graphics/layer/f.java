package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.z;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {
    public int A;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.graphics.drawscope.b f7157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RenderNode f7158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f7160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Matrix f7161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b0 f7165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7167m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public boolean y;
    public v z;

    public f() {
        z zVar = new z();
        androidx.compose.ui.graphics.drawscope.b bVar = new androidx.compose.ui.graphics.drawscope.b();
        this.b = zVar;
        this.f7157c = bVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f7158d = renderNode;
        this.f7159e = 0L;
        renderNode.setClipToBounds(false);
        Q(renderNode, 0);
        this.f7163i = 1.0f;
        this.f7164j = 3;
        this.f7166l = 1.0f;
        this.f7167m = 1.0f;
        long j2 = a0.b;
        this.q = j2;
        this.r = j2;
        this.v = 8.0f;
        this.A = 0;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void A(float f2) {
        this.p = f2;
        this.f7158d.setElevation(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void B(float f2) {
        this.u = f2;
        this.f7158d.setRotationZ(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void C(Outline outline, long j2) {
        this.f7158d.setOutline(outline);
        this.f7162h = outline != null;
        P();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void D(float f2) {
        this.f7167m = f2;
        this.f7158d.setScaleY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void E(b0 b0Var) {
        this.f7165k = b0Var;
        Paint paint = this.f7160f;
        if (paint == null) {
            paint = new Paint();
            this.f7160f = paint;
        }
        paint.setColorFilter(b0Var != null ? b0Var.f7022a : null);
        R();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void F(long j2) {
        long j3 = 9223372034707292159L & j2;
        RenderNode renderNode = this.f7158d;
        if (j3 == 9205357640488583168L) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j2 >> 32)));
            this.f7158d.setPivotY(Float.intBitsToFloat((int) (j2 & 4294967295L)));
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void G(float f2) {
        this.f7163i = f2;
        this.f7158d.setAlpha(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float H() {
        return this.o;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float I() {
        return this.n;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float J() {
        return this.s;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void K(int i2) {
        this.A = i2;
        R();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void L(float f2) {
        this.n = f2;
        this.f7158d.setTranslationX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float M() {
        return this.p;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float N() {
        return this.f7167m;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void O(y yVar) {
        Canvas canvas = androidx.compose.ui.graphics.d.f7078a;
        ((androidx.compose.ui.graphics.c) yVar).f7024a.drawRenderNode(this.f7158d);
    }

    public final void P() {
        boolean z = this.w;
        boolean z2 = false;
        boolean z3 = z && !this.f7162h;
        if (z && this.f7162h) {
            z2 = true;
        }
        if (z3 != this.x) {
            this.x = z3;
            this.f7158d.setClipToBounds(z3);
        }
        if (z2 != this.y) {
            this.y = z2;
            this.f7158d.setClipToOutline(z2);
        }
    }

    public final void Q(RenderNode renderNode, int i2) {
        if (i2 == 1) {
            renderNode.setUseCompositingLayer(true, this.f7160f);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        Paint paint = this.f7160f;
        if (i2 == 2) {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, paint);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void R() {
        int i2 = this.A;
        if (i2 != 1 && this.f7164j == 3 && this.f7165k == null && this.z == null) {
            Q(this.f7158d, i2);
        } else {
            Q(this.f7158d, 1);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float a() {
        return this.f7163i;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final v b() {
        return this.z;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void c(float f2) {
        this.o = f2;
        this.f7158d.setTranslationY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void d(androidx.compose.ui.unit.d dVar, LayoutDirection layoutDirection, b bVar, Function1 function1) {
        androidx.compose.ui.graphics.drawscope.b bVar2 = this.f7157c;
        RecordingCanvas recordingCanvasBeginRecording = this.f7158d.beginRecording();
        try {
            z zVar = this.b;
            androidx.compose.ui.graphics.c cVar = zVar.f7448a;
            Canvas canvas = cVar.f7024a;
            cVar.f7024a = recordingCanvasBeginRecording;
            androidx.work.impl.model.z zVar2 = bVar2.b;
            zVar2.P(dVar);
            zVar2.R(layoutDirection);
            zVar2.f12685c = bVar;
            zVar2.T(this.f7159e);
            zVar2.O(cVar);
            ((GraphicsLayer$clipDrawBlock$1) function1).invoke(bVar2);
            zVar.f7448a.f7024a = canvas;
        } finally {
            this.f7158d.endRecording();
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void e(int i2) {
        this.f7164j = i2;
        Paint paint = this.f7160f;
        if (paint == null) {
            paint = new Paint();
            this.f7160f = paint;
        }
        paint.setBlendMode(androidx.compose.ui.graphics.b.o(i2));
        R();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void f() {
        this.f7158d.discardDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final int g() {
        return this.A;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final b0 h() {
        return this.f7165k;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void i(int i2, int i3, long j2) {
        this.f7158d.setPosition(i2, i3, ((int) (j2 >> 32)) + i2, ((int) (4294967295L & j2)) + i3);
        this.f7159e = com.facebook.appevents.cloudbridge.c.g0(j2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float j() {
        return this.t;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final boolean k() {
        return this.f7158d.hasDisplayList();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float l() {
        return this.u;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final long m() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final long n() {
        return this.r;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void o(long j2) {
        this.q = j2;
        this.f7158d.setAmbientShadowColor(i0.o(j2));
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void p(float f2) {
        this.f7166l = f2;
        this.f7158d.setScaleX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float q() {
        return this.v;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void r(boolean z) {
        this.w = z;
        P();
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void s(long j2) {
        this.r = j2;
        this.f7158d.setSpotShadowColor(i0.o(j2));
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final Matrix t() {
        Matrix matrix = this.f7161g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f7161g = matrix;
        }
        this.f7158d.getMatrix(matrix);
        return matrix;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void u(float f2) {
        this.v = f2;
        this.f7158d.setCameraDistance(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void v(v vVar) {
        this.z = vVar;
        if (Build.VERSION.SDK_INT >= 31) {
            v0.m(this.f7158d, vVar);
        }
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void w(float f2) {
        this.s = f2;
        this.f7158d.setRotationX(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final int x() {
        return this.f7164j;
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final void y(float f2) {
        this.t = f2;
        this.f7158d.setRotationY(f2);
    }

    @Override // androidx.compose.ui.graphics.layer.d
    public final float z() {
        return this.f7166l;
    }
}
