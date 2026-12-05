package androidx.compose.foundation;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.w2;
import androidx.compose.ui.unit.LayoutDirection;
import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: classes3.dex */
public final class q2 extends androidx.compose.ui.node.j implements androidx.compose.ui.node.o {
    public final e q;
    public final p0 r;
    public RenderNode s;

    public q2(androidx.compose.ui.input.pointer.i0 i0Var, e eVar, p0 p0Var) {
        this.q = eVar;
        this.r = p0Var;
        a1(i0Var);
    }

    public static boolean d1(float f2, EdgeEffect edgeEffect, Canvas canvas) {
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f2);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01ea A[PHI: r19
  0x01ea: PHI (r19v2 boolean) = (r19v1 boolean), (r19v11 boolean) binds: [B:92:0x01a1, B:100:0x01bb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        float f2;
        boolean zD1;
        char c2;
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        long jH = bVar.h();
        e eVar = this.q;
        eVar.k(jH);
        Canvas canvasA = androidx.compose.ui.graphics.d.a(bVar.b.k());
        ((w2) eVar.f3024d).getValue();
        if (androidx.compose.ui.geometry.e.e(bVar.h())) {
            h0Var.a();
            return;
        }
        boolean zIsHardwareAccelerated = canvasA.isHardwareAccelerated();
        p0 p0Var = this.r;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = p0Var.f4313d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = p0Var.f4314e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = p0Var.f4315f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = p0Var.f4316g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = p0Var.f4317h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = p0Var.f4318i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = p0Var.f4319j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = p0Var.f4320k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            h0Var.a();
            return;
        }
        float fV0 = h0Var.v0(30.0f);
        boolean z = p0.f(p0Var.f4313d) || p0.g(p0Var.f4317h) || p0.f(p0Var.f4314e) || p0.g(p0Var.f4318i);
        boolean z2 = p0.f(p0Var.f4315f) || p0.g(p0Var.f4319j) || p0.f(p0Var.f4316g) || p0.g(p0Var.f4320k);
        if (z && z2) {
            e1().setPosition(0, 0, canvasA.getWidth(), canvasA.getHeight());
        } else if (z) {
            e1().setPosition(0, 0, (kotlin.math.c.b(fV0) * 2) + canvasA.getWidth(), canvasA.getHeight());
        } else {
            if (!z2) {
                h0Var.a();
                return;
            }
            e1().setPosition(0, 0, canvasA.getWidth(), (kotlin.math.c.b(fV0) * 2) + canvasA.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = e1().beginRecording();
        if (p0.g(p0Var.f4319j)) {
            EdgeEffect edgeEffectA = p0Var.f4319j;
            if (edgeEffectA == null) {
                edgeEffectA = p0Var.a(Orientation.Horizontal);
                p0Var.f4319j = edgeEffectA;
            }
            d1(90.0f, edgeEffectA, recordingCanvasBeginRecording);
            edgeEffectA.finish();
        }
        if (p0.f(p0Var.f4315f)) {
            EdgeEffect edgeEffectC = p0Var.c();
            zD1 = d1(270.0f, edgeEffectC, recordingCanvasBeginRecording);
            f2 = 1.0f;
            if (p0.g(p0Var.f4315f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.d() & 4294967295L));
                EdgeEffect edgeEffectA2 = p0Var.f4319j;
                if (edgeEffectA2 == null) {
                    edgeEffectA2 = p0Var.a(Orientation.Horizontal);
                    p0Var.f4319j = edgeEffectA2;
                }
                int i2 = Build.VERSION.SDK_INT;
                float fB = i2 >= 31 ? n.b(edgeEffectC) : 0.0f;
                float f3 = 1.0f - fIntBitsToFloat;
                if (i2 >= 31) {
                    n.c(edgeEffectA2, fB, f3);
                } else {
                    edgeEffectA2.onPull(fB, f3);
                }
            }
        } else {
            f2 = 1.0f;
            zD1 = false;
        }
        if (p0.g(p0Var.f4317h)) {
            EdgeEffect edgeEffectA3 = p0Var.f4317h;
            if (edgeEffectA3 == null) {
                edgeEffectA3 = p0Var.a(Orientation.Vertical);
                p0Var.f4317h = edgeEffectA3;
            }
            d1(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
            edgeEffectA3.finish();
        }
        if (p0.f(p0Var.f4313d)) {
            EdgeEffect edgeEffectE = p0Var.e();
            zD1 = d1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, edgeEffectE, recordingCanvasBeginRecording) || zD1;
            if (p0.g(p0Var.f4313d)) {
                long jD = eVar.d();
                c2 = SafeJsonPrimitive.NULL_CHAR;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD >> 32));
                EdgeEffect edgeEffectA4 = p0Var.f4317h;
                if (edgeEffectA4 == null) {
                    edgeEffectA4 = p0Var.a(Orientation.Vertical);
                    p0Var.f4317h = edgeEffectA4;
                }
                int i3 = Build.VERSION.SDK_INT;
                float fB2 = i3 >= 31 ? n.b(edgeEffectE) : 0.0f;
                if (i3 >= 31) {
                    n.c(edgeEffectA4, fB2, fIntBitsToFloat2);
                } else {
                    edgeEffectA4.onPull(fB2, fIntBitsToFloat2);
                }
            } else {
                c2 = SafeJsonPrimitive.NULL_CHAR;
            }
        } else {
            c2 = SafeJsonPrimitive.NULL_CHAR;
        }
        if (p0.g(p0Var.f4320k)) {
            EdgeEffect edgeEffectA5 = p0Var.f4320k;
            if (edgeEffectA5 == null) {
                edgeEffectA5 = p0Var.a(Orientation.Horizontal);
                p0Var.f4320k = edgeEffectA5;
            }
            d1(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
            edgeEffectA5.finish();
        }
        if (p0.f(p0Var.f4316g)) {
            EdgeEffect edgeEffectD = p0Var.d();
            zD1 = d1(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zD1;
            if (p0.g(p0Var.f4316g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (eVar.d() & 4294967295L));
                EdgeEffect edgeEffectA6 = p0Var.f4320k;
                if (edgeEffectA6 == null) {
                    edgeEffectA6 = p0Var.a(Orientation.Horizontal);
                    p0Var.f4320k = edgeEffectA6;
                }
                int i4 = Build.VERSION.SDK_INT;
                float fB3 = i4 >= 31 ? n.b(edgeEffectD) : 0.0f;
                if (i4 >= 31) {
                    n.c(edgeEffectA6, fB3, fIntBitsToFloat3);
                } else {
                    edgeEffectA6.onPull(fB3, fIntBitsToFloat3);
                }
            }
        }
        if (p0.g(p0Var.f4318i)) {
            EdgeEffect edgeEffectA7 = p0Var.f4318i;
            if (edgeEffectA7 == null) {
                edgeEffectA7 = p0Var.a(Orientation.Vertical);
                p0Var.f4318i = edgeEffectA7;
            }
            d1(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, edgeEffectA7, recordingCanvasBeginRecording);
            edgeEffectA7.finish();
        }
        if (p0.f(p0Var.f4314e)) {
            EdgeEffect edgeEffectB = p0Var.b();
            boolean z3 = d1(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zD1;
            if (p0.g(p0Var.f4314e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (eVar.d() >> c2));
                EdgeEffect edgeEffectA8 = p0Var.f4318i;
                if (edgeEffectA8 == null) {
                    edgeEffectA8 = p0Var.a(Orientation.Vertical);
                    p0Var.f4318i = edgeEffectA8;
                }
                int i5 = Build.VERSION.SDK_INT;
                float fB4 = i5 >= 31 ? n.b(edgeEffectB) : 0.0f;
                float f4 = f2 - fIntBitsToFloat4;
                if (i5 >= 31) {
                    n.c(edgeEffectA8, fB4, f4);
                } else {
                    edgeEffectA8.onPull(fB4, f4);
                }
            }
            zD1 = z3;
        }
        if (zD1) {
            eVar.e();
        }
        float f5 = z2 ? 0.0f : fV0;
        if (z) {
            fV0 = 0.0f;
        }
        LayoutDirection layoutDirection = h0Var.getLayoutDirection();
        androidx.compose.ui.graphics.c cVar = new androidx.compose.ui.graphics.c();
        cVar.f7024a = recordingCanvasBeginRecording;
        long jH2 = bVar.h();
        androidx.compose.ui.unit.d dVarQ = bVar.b.q();
        LayoutDirection layoutDirectionW = bVar.b.w();
        androidx.compose.ui.graphics.y yVarK = bVar.b.k();
        long jY = bVar.b.y();
        androidx.work.impl.model.z zVar = bVar.b;
        androidx.compose.ui.graphics.layer.b bVar2 = (androidx.compose.ui.graphics.layer.b) zVar.f12685c;
        zVar.P(h0Var);
        zVar.R(layoutDirection);
        zVar.O(cVar);
        zVar.T(jH2);
        zVar.f12685c = null;
        cVar.save();
        try {
            ((androidx.appcompat.app.v) bVar.b.b).B(f5, fV0);
            try {
                h0Var.a();
                float f6 = -f5;
                float f7 = -fV0;
                ((androidx.appcompat.app.v) bVar.b.b).B(f6, f7);
                cVar.a();
                androidx.work.impl.model.z zVar2 = bVar.b;
                zVar2.P(dVarQ);
                zVar2.R(layoutDirectionW);
                zVar2.O(yVarK);
                zVar2.T(jY);
                zVar2.f12685c = bVar2;
                e1().endRecording();
                int iSave = canvasA.save();
                canvasA.translate(f6, f7);
                canvasA.drawRenderNode(e1());
                canvasA.restoreToCount(iSave);
            } catch (Throwable th) {
                ((androidx.appcompat.app.v) bVar.b.b).B(-f5, -fV0);
                throw th;
            }
        } catch (Throwable th2) {
            cVar.a();
            androidx.work.impl.model.z zVar3 = bVar.b;
            zVar3.P(dVarQ);
            zVar3.R(layoutDirectionW);
            zVar3.O(yVarK);
            zVar3.T(jY);
            zVar3.f12685c = bVar2;
            throw th2;
        }
    }

    public final RenderNode e1() {
        RenderNode renderNode = this.s;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = p2.a();
        this.s = renderNodeA;
        return renderNodeA;
    }
}
