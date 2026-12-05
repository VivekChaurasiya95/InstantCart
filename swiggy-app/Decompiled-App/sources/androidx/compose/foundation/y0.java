package androidx.compose.foundation;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 extends androidx.compose.ui.node.j implements androidx.compose.ui.node.o {
    public final e q;
    public final p0 r;
    public final androidx.compose.foundation.layout.a2 s;

    public y0(androidx.compose.ui.input.pointer.i0 i0Var, e eVar, p0 p0Var, androidx.compose.foundation.layout.a2 a2Var) {
        this.q = eVar;
        this.r = p0Var;
        this.s = a2Var;
        a1(i0Var);
    }

    public static boolean d1(float f2, long j2, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f2);
        canvas.translate(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        boolean zD1;
        char c2;
        long j2;
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        long jH = bVar.h();
        e eVar = this.q;
        eVar.k(jH);
        if (androidx.compose.ui.geometry.e.e(bVar.h())) {
            h0Var.a();
            return;
        }
        h0Var.a();
        ((w2) eVar.f3024d).getValue();
        Canvas canvasA = androidx.compose.ui.graphics.d.a(bVar.b.k());
        p0 p0Var = this.r;
        boolean zF = p0.f(p0Var.f4315f);
        androidx.compose.foundation.layout.a2 a2Var = this.s;
        if (zF) {
            zD1 = d1(270.0f, (((long) Float.floatToRawIntBits(h0Var.v0(a2Var.b(h0Var.getLayoutDirection())))) & 4294967295L) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (bVar.h() & 4294967295L)))) << 32), p0Var.c(), canvasA);
        } else {
            zD1 = false;
        }
        if (p0.f(p0Var.f4313d)) {
            c2 = ' ';
            j2 = 4294967295L;
            zD1 = d1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(h0Var.v0(a2Var.d()))) & 4294967295L), p0Var.e(), canvasA) || zD1;
        } else {
            c2 = ' ';
            j2 = 4294967295L;
        }
        if (p0.f(p0Var.f4316g)) {
            zD1 = d1(90.0f, (((long) Float.floatToRawIntBits(h0Var.v0(a2Var.c(h0Var.getLayoutDirection())) + (-((float) kotlin.math.c.b(Float.intBitsToFloat((int) (bVar.h() >> c2))))))) & j2) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << c2), p0Var.d(), canvasA) || zD1;
        }
        if (p0.f(p0Var.f4314e)) {
            EdgeEffect edgeEffectB = p0Var.b();
            zD1 = d1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (bVar.h() >> c2)))) << c2) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (bVar.h() & j2))) + h0Var.v0(a2Var.a()))) & j2), edgeEffectB, canvasA) || zD1;
        }
        if (zD1) {
            eVar.e();
        }
    }
}
