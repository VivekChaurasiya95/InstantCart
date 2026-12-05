package androidx.compose.ui.text.platform.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.drawscope.e;
import androidx.compose.ui.graphics.drawscope.g;
import androidx.compose.ui.graphics.drawscope.h;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.o0;
import androidx.compose.ui.graphics.p0;
import androidx.compose.ui.graphics.q0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.work.impl.model.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f8602a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f8604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f8606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.unit.d f8607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8609i;

    public b(z0 z0Var, float f2, float f3, float f4, w wVar, float f5, e eVar, androidx.compose.ui.unit.d dVar, float f6) {
        this.f8602a = z0Var;
        this.b = f2;
        this.f8603c = f3;
        this.f8604d = wVar;
        this.f8605e = f5;
        this.f8606f = eVar;
        this.f8607g = dVar;
        int iB = kotlin.math.c.b(f2 + f4);
        this.f8608h = iB;
        this.f8609i = kotlin.math.c.b(f6) - iB;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(final Canvas canvas, final Paint paint, int i2, final int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z, Layout layout) {
        Paint.Cap cap;
        Paint.Join join;
        if (canvas == null) {
            return;
        }
        final float f2 = (i4 + i6) / 2.0f;
        int i9 = i2 - this.f8608h;
        if (i9 < 0) {
            i9 = 0;
        }
        final int i10 = i9;
        charSequence.getClass();
        if (((Spanned) charSequence).getSpanStart(this) != i7 || paint == null) {
            return;
        }
        Paint.Style style = paint.getStyle();
        g gVar = g.f7088a;
        e eVar = this.f8606f;
        Integer numValueOf = null;
        if (Intrinsics.e(eVar, gVar)) {
            paint.setStyle(Paint.Style.FILL);
        } else {
            if (!(eVar instanceof h)) {
                p.j();
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            h hVar = (h) eVar;
            paint.setStrokeWidth(hVar.f7089a);
            paint.setStrokeMiter(hVar.b);
            int i11 = hVar.f7090c;
            if (i11 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i11 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i11 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            paint.setStrokeCap(cap);
            int i12 = hVar.f7091d;
            if (i12 == 0) {
                join = Paint.Join.MITER;
            } else if (i12 == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i12 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            paint.setStrokeJoin(join);
            m mVar = hVar.f7092e;
            paint.setPathEffect(mVar != null ? mVar.f7190a : null);
        }
        final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.b)) << 32) | (((long) Float.floatToRawIntBits(this.f8603c)) & 4294967295L);
        Function0 function0 = new Function0() { // from class: androidx.compose.ui.text.platform.style.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                b bVar = this.f8596a;
                z0 z0Var = bVar.f8602a;
                int i13 = i3;
                i0 i0VarA = z0Var.a(jFloatToRawIntBits, i13 > 0 ? LayoutDirection.Ltr : LayoutDirection.Rtl, bVar.f8607g);
                float f3 = i10;
                boolean z2 = i0VarA instanceof o0;
                Canvas canvas2 = canvas;
                Paint paint2 = paint;
                float f4 = f2;
                if (z2) {
                    canvas2.save();
                    o0 o0Var = (o0) i0VarA;
                    androidx.compose.ui.geometry.c cVarG = o0Var.g();
                    canvas2.translate(f3, f4 - ((cVarG.f6995d - cVarG.b) / 2.0f));
                    l lVar = o0Var.f7199c;
                    if (!(lVar instanceof l)) {
                        kotlinx.io.a.y("Unable to obtain android.graphics.Path");
                        return null;
                    }
                    canvas2.drawPath(lVar.f7125a, paint2);
                    canvas2.restore();
                } else if (i0VarA instanceof q0) {
                    androidx.compose.ui.geometry.d dVar = ((q0) i0VarA).f7216c;
                    if (com.bumptech.glide.d.f0(dVar)) {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f6999e >> 32));
                        canvas2.drawRoundRect(f3, f4 - (dVar.a() / 2.0f), (dVar.b() * i13) + f3, (dVar.a() / 2.0f) + f4, fIntBitsToFloat, fIntBitsToFloat, paint2);
                    } else {
                        l lVarA = androidx.compose.ui.graphics.p.a();
                        l.d(lVarA, dVar);
                        canvas2.save();
                        canvas2.translate(f3, f4 - (dVar.a() / 2.0f));
                        canvas2.drawPath(lVarA.f7125a, paint2);
                        canvas2.restore();
                    }
                } else {
                    if (!(i0VarA instanceof p0)) {
                        p.j();
                        return null;
                    }
                    androidx.compose.ui.geometry.c cVar = ((p0) i0VarA).f7200c;
                    float f5 = (cVar.f6995d - cVar.b) / 2.0f;
                    canvas2.drawRect(f3, f4 - f5, a1.a(cVar.f6994c, cVar.f6993a, i13, f3), f5 + f4, paint2);
                }
                return Unit.f87273a;
            }
        };
        w wVar = this.f8604d;
        float f3 = this.f8605e;
        if (wVar == null) {
            if (!Float.isNaN(f3)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f3 * 255.0f));
            }
            function0.invoke();
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
            }
        } else if (wVar instanceof b1) {
            int color = paint.getColor();
            if (!Float.isNaN(f3)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f3 * 255.0f));
            }
            paint.setColor(i0.o(((b1) wVar).f7023a));
            function0.invoke();
            paint.setColor(color);
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
            }
        } else {
            if (!(wVar instanceof x0)) {
                p.j();
                return;
            }
            Shader shader = paint.getShader();
            if (!Float.isNaN(f3)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f3 * 255.0f));
            }
            paint.setShader(((x0) wVar).b(jFloatToRawIntBits));
            function0.invoke();
            paint.setShader(shader);
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
            }
        }
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        int i2 = this.f8609i;
        if (i2 >= 0) {
            return 0;
        }
        return Math.abs(i2);
    }
}
