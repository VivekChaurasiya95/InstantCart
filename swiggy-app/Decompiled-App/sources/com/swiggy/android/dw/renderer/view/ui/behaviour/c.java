package com.swiggy.android.dw.renderer.view.ui.behaviour;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import androidx.work.impl.model.p;
import com.swiggy.android.dw.renderer.view.h;
import com.swiggy.android.dw.renderer.view.utils.f;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.b8;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.p7;
import com.swiggy.android.dw.schema.properties.q0;
import com.swiggy.android.dw.schema.properties.u0;
import com.swiggy.android.dw.schema.properties.u7;
import com.swiggy.android.dw.schema.properties.v0;
import com.swiggy.android.dw.schema.properties.x7;
import com.swiggy.android.dw.schema.properties.z7;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements d, View.OnClickListener, View.OnLayoutChangeListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f25717a;
    public m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f25718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.swiggy.android.dw.renderer.view.utils.b f25719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f25720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Path f25721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Path f25722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f25725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f25726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.dls.tilt.b f25728m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final a t;

    public c(h hVar) {
        hVar.getClass();
        this.f25717a = hVar;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f25726k = paint;
        this.f25727l = true;
        this.t = new a(new coil3.disk.a(this, 6));
    }

    public final int a(int i2, int i3) {
        k1 k1VarB;
        k1 k1VarB2;
        m1 m1Var = this.b;
        float f2 = (m1Var == null || (k1VarB2 = m1Var.b()) == null) ? 0.0f : k1VarB2.f26056g;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            m1 m1Var2 = this.b;
            if (Intrinsics.e((m1Var2 == null || (k1VarB = m1Var2.b()) == null) ? null : k1VarB.f26053d, b8.INSTANCE) && View.MeasureSpec.getMode(i2) == 1073741824) {
                return View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i2) / f2), 1073741824);
            }
        }
        return i3;
    }

    public final int b(int i2, int i3) {
        k1 k1VarB;
        k1 k1VarB2;
        m1 m1Var = this.b;
        float f2 = (m1Var == null || (k1VarB2 = m1Var.b()) == null) ? 0.0f : k1VarB2.f26056g;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            m1 m1Var2 = this.b;
            if (Intrinsics.e((m1Var2 == null || (k1VarB = m1Var2.b()) == null) ? null : k1VarB.f26052c, b8.INSTANCE) && View.MeasureSpec.getMode(i3) == 1073741824) {
                return View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i3) * f2), 1073741824);
            }
        }
        return i2;
    }

    public final int c(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return (int) (this.f25717a.c() * f2);
    }

    public final int d(c8 c8Var) {
        if (Intrinsics.e(c8Var, b8.INSTANCE)) {
            return -2;
        }
        if (Intrinsics.e(c8Var, z7.INSTANCE)) {
            return -1;
        }
        if (c8Var instanceof x7) {
            return c(((x7) c8Var).b);
        }
        p.j();
        return 0;
    }

    public final void e(View view) {
        u1 u1Var = this.f25725j;
        if (u1Var != null) {
            u1Var.e(null);
        }
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        this.f25725j = n.w(n.a(g.c(w1VarD, m.f88127a.f87714d)), null, null, new ViewBehaviour$listenConsumerEvents$1(this, view, null), 3);
    }

    public final void f() {
        in.swiggy.android.dls.tilt.b bVar = this.f25728m;
        if (bVar != null) {
            View view = bVar.f45243a;
            in.swiggy.android.dls.tilt.model.b bVar2 = bVar.f45244c;
            if (bVar2 == null) {
                in.swiggy.android.dls.tilt.c cVar = bVar.b;
                if (cVar != null) {
                    cVar.b();
                    return;
                }
                return;
            }
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                bVar.a(bVar2, bVar.f45245d);
            } else {
                if (bVar.f45246e != null || bVar.f45244c == null) {
                    return;
                }
                bVar.f45246e = new com.facebook.shimmer.a(bVar, 2);
                view.getViewTreeObserver().addOnGlobalLayoutListener(bVar.f45246e);
            }
        }
    }

    public final void g(Canvas canvas, View view) {
        in.swiggy.android.dls.tilt.b bVar;
        view.getClass();
        canvas.getClass();
        if (this.q) {
            k(view);
            Path path = this.f25721f;
            if (path != null) {
                canvas.drawPath(path, this.f25726k);
            }
        }
        if (!this.n || (bVar = this.f25728m) == null) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        in.swiggy.android.dls.tilt.c cVar = bVar.b;
        if (cVar != null) {
            cVar.a(canvas, width, height);
        }
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public final m1 getDataModel() {
        return this.b;
    }

    public final void h(Canvas canvas, View view) {
        view.getClass();
        canvas.getClass();
    }

    public final void i(Canvas canvas, View view) {
        view.getClass();
        canvas.getClass();
    }

    public final void j(Canvas canvas, View view) {
        view.getClass();
        canvas.getClass();
        if (!this.o || this.p) {
            return;
        }
        k(view);
        Path path = this.f25722g;
        if (path != null) {
            canvas.clipPath(path);
        }
    }

    public final void k(View view) {
        k1 k1VarB;
        k1 k1VarB2;
        com.swiggy.android.dw.schema.model.v2.properties.h hVar;
        int color;
        if (this.f25723h) {
            m1 m1Var = this.b;
            Path pathA = null;
            if (m1Var != null && (k1VarB2 = m1Var.b()) != null && (hVar = k1VarB2.o) != null && (hVar instanceof com.swiggy.android.dw.schema.model.v2.properties.d)) {
                com.swiggy.android.dw.schema.model.v2.properties.d dVar = (com.swiggy.android.dw.schema.model.v2.properties.d) hVar;
                List list = dVar.f26086c;
                float width = view.getWidth();
                float height = view.getHeight();
                Paint paint = this.f25726k;
                if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || list.size() < 2) {
                    paint.setShader(null);
                    String str = (String) CollectionsKt.firstOrNull(list);
                    if (str == null) {
                        str = "#000000";
                    }
                    try {
                        color = Color.parseColor(str);
                    } catch (Exception unused) {
                        color = -16777216;
                    }
                    paint.setColor(color);
                } else {
                    int[] iArrW = in.swiggy.android.widget.grid.rxcards.view.di.b.W(list);
                    double radians = Math.toRadians(dVar.f26087d);
                    float f2 = width / 2.0f;
                    float f3 = height / 2.0f;
                    float fSqrt = ((float) Math.sqrt((height * height) + (width * width))) / 2.0f;
                    float fCos = ((float) Math.cos(radians)) * fSqrt;
                    float fSin = ((float) Math.sin(radians)) * fSqrt;
                    float[] fArr = {f2 - fCos, f3 - fSin, f2 + fCos, f3 + fSin};
                    paint.setShader(new LinearGradient(fArr[0], fArr[1], fArr[2], fArr[3], iArrW, (float[]) null, Shader.TileMode.CLAMP));
                }
            }
            this.f25723h = false;
            float width2 = view.getWidth();
            float height2 = view.getHeight();
            f fVar = this.f25718c;
            if (fVar == null) {
                Intrinsics.l("outlineProvider");
                throw null;
            }
            float[] fArr2 = this.f25720e;
            if (fArr2 == null) {
                Intrinsics.l("corners");
                throw null;
            }
            this.f25722g = fVar.b(fArr2, width2, height2);
            m1 m1Var2 = this.b;
            if (((m1Var2 == null || (k1VarB = m1Var2.b()) == null) ? null : k1VarB.o) != null) {
                com.swiggy.android.dw.renderer.view.utils.b bVar = this.f25719d;
                if (bVar == null) {
                    Intrinsics.l("borderProvider");
                    throw null;
                }
                float[] fArr3 = this.f25720e;
                if (fArr3 == null) {
                    Intrinsics.l("corners");
                    throw null;
                }
                pathA = bVar.a(fArr3, view.getWidth(), view.getHeight());
            }
            this.f25721f = pathA;
        }
    }

    public final void l() {
        in.swiggy.android.dls.tilt.b bVar = this.f25728m;
        if (bVar != null) {
            in.swiggy.android.dls.tilt.c cVar = bVar.b;
            if (cVar != null) {
                cVar.c();
            }
            com.facebook.shimmer.a aVar = bVar.f45246e;
            if (aVar != null) {
                bVar.f45243a.getViewTreeObserver().removeOnGlobalLayoutListener(aVar);
            }
            bVar.f45246e = null;
        }
        this.f25728m = null;
        this.n = false;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x039d  */
    /* JADX WARN: Code duplicated, block: B:151:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:155:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:162:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:164:0x03ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x03fb A[LOOP:2: B:166:0x03f9->B:167:0x03fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x0447  */
    /* JADX WARN: Code duplicated, block: B:173:0x0456  */
    /* JADX WARN: Code duplicated, block: B:176:0x0465  */
    /* JADX WARN: Code duplicated, block: B:181:0x0475  */
    /* JADX WARN: Code duplicated, block: B:183:0x047f  */
    /* JADX WARN: Code duplicated, block: B:191:0x049d  */
    /* JADX WARN: Code duplicated, block: B:206:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v14 java.lang.Object, still in use, count: 2, list:
          (r6v14 java.lang.Object) from 0x0399: PHI (r6 I:??) = (r6v8 java.lang.Object), (r6v14 java.lang.Object) binds: [B:147:0x0398, B:203:0x0399] A[DONT_GENERATE, DONT_INLINE]
          (r6v14 java.lang.Object) from 0x0391: CHECK_CAST (com.swiggy.android.dw.schema.properties.k8) (r6v14 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final void m(android.view.View r29, com.swiggy.android.dw.schema.model.v2.m1 r30, com.swiggy.android.dw.schema.model.v2.w r31) {
        /*
            Method dump skipped, instruction units count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.renderer.view.ui.behaviour.c.m(android.view.View, com.swiggy.android.dw.schema.model.v2.m1, com.swiggy.android.dw.schema.model.v2.w):void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        k1 k1VarB;
        Map map;
        in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar;
        k1 k1VarB2;
        v0 v0Var;
        m1 m1Var = this.b;
        h hVar = this.f25717a;
        if (m1Var != null && (k1VarB2 = m1Var.b()) != null && (v0Var = k1VarB2.p) != null) {
            hVar.getClass();
            if (v0Var instanceof u0) {
                hVar.f25694e.invoke(((u0) v0Var).b);
            } else {
                if (!(v0Var instanceof q0)) {
                    p.j();
                    return;
                }
                q0 q0Var = (q0) v0Var;
                in.swiggy.android.widget.item.meals.g gVar = (in.swiggy.android.widget.item.meals.g) hVar.n.get(q0Var.b);
                if (gVar != null) {
                    gVar.a(q0Var.f26243c);
                }
            }
        }
        m1 m1Var2 = this.b;
        if (m1Var2 == null || (k1VarB = m1Var2.b()) == null || (map = k1VarB.s) == null) {
            return;
        }
        hVar.getClass();
        for (u7 u7Var : map.values()) {
            if ((u7Var instanceof p7) && (aVar = hVar.f25699j) != null) {
                aVar.b(u7Var);
            }
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        if (this.r && !this.s && view != null && view.getWidth() > 0 && view.getHeight() > 0) {
            this.t.b(view);
        }
        if (this.f25724i) {
            int i10 = i5 - i3;
            int i11 = i9 - i7;
            if (i4 - i2 == i8 - i6 && i10 == i11) {
                return;
            }
            this.f25723h = true;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        this.s = false;
        e(view);
        if (!this.r || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        this.t.b(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        view.removeOnLayoutChangeListener(this);
        view.removeOnAttachStateChangeListener(this);
        this.t.a();
        u1 u1Var = this.f25725j;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public final void setDebugMode(boolean z) {
        this.p = z;
    }
}
