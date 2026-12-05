package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.google.android.material.shape.q;
import in.swiggy.android.commonapp.databinding.r2;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonType;
import java.util.ArrayList;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22351a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f22352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f22353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f22354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f22355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f22356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f22357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f22358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f22359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f22360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f22361l;

    public q() {
        this.b = new y[4];
        this.f22352c = new Matrix[4];
        this.f22353d = new Matrix[4];
        this.f22354e = new PointF();
        this.f22355f = new Path();
        this.f22356g = new Path();
        this.f22359j = new y();
        this.f22360k = new float[2];
        this.f22361l = new float[2];
        this.f22357h = new Path();
        this.f22358i = new Path();
        this.f22351a = true;
        for (int i2 = 0; i2 < 4; i2++) {
            ((y[]) this.b)[i2] = new y();
            ((Matrix[]) this.f22352c)[i2] = new Matrix();
            ((Matrix[]) this.f22353d)[i2] = new Matrix();
        }
    }

    public static View c(androidx.compose.runtime.internal.b bVar, boolean z, CroutonType croutonType) {
        ViewStub viewStub;
        boolean zM = bVar.m();
        View viewInflate = null;
        try {
            if (bVar.m()) {
                viewInflate = (View) bVar.f6553c;
            } else if (z && (viewStub = (ViewStub) bVar.f6552a) != null) {
                viewInflate = viewStub.inflate();
            }
        } catch (Exception unused) {
        }
        if (z && zM && croutonType == CroutonType.MRO_MULTI_CART_CROUTON) {
            androidx.databinding.z zVar = (androidx.databinding.z) bVar.b;
            if (zVar != null) {
                zVar.t();
            }
            androidx.databinding.z zVar2 = (androidx.databinding.z) bVar.b;
            if (zVar2 != null) {
                zVar2.j();
            }
        }
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(o oVar, float f2, RectF rectF, androidx.appcompat.app.w wVar, Path path) {
        char c2;
        int i2;
        e eVar;
        Path path2;
        androidx.appcompat.app.w wVar2;
        char c3;
        c cVar;
        com.facebook.appevents.f fVar;
        androidx.appcompat.app.w wVar3 = wVar;
        Path path3 = path;
        Matrix[] matrixArr = (Matrix[]) this.f22353d;
        float[] fArr = (float[]) this.f22360k;
        y[] yVarArr = (y[]) this.b;
        Matrix[] matrixArr2 = (Matrix[]) this.f22352c;
        path3.rewind();
        Path path4 = (Path) this.f22355f;
        path4.rewind();
        Path path5 = (Path) this.f22356g;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            c2 = 0;
            if (i3 >= 4) {
                break;
            }
            PointF pointF = (PointF) this.f22354e;
            if (i3 == 1) {
                cVar = oVar.f22344g;
            } else if (i3 != 2) {
                cVar = i3 != 3 ? oVar.f22343f : oVar.f22342e;
            } else {
                cVar = oVar.f22345h;
            }
            if (i3 == 1) {
                fVar = oVar.f22340c;
            } else if (i3 != 2) {
                fVar = i3 != 3 ? oVar.b : oVar.f22339a;
            } else {
                fVar = oVar.f22341d;
            }
            Matrix[] matrixArr3 = matrixArr;
            y yVar = yVarArr[i3];
            fVar.getClass();
            fVar.u(yVar, f2, cVar.a(rectF));
            int i4 = i3 + 1;
            float f3 = i4 * 90;
            matrixArr2[i3].reset();
            if (i3 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i3].setTranslate(pointF.x, pointF.y);
            matrixArr2[i3].preRotate(f3);
            y yVar2 = yVarArr[i3];
            fArr[0] = yVar2.f22375c;
            fArr[1] = yVar2.f22376d;
            matrixArr2[i3].mapPoints(fArr);
            matrixArr3[i3].reset();
            matrixArr3[i3].setTranslate(fArr[0], fArr[1]);
            matrixArr3[i3].preRotate(f3);
            i3 = i4;
            matrixArr = matrixArr3;
        }
        Matrix[] matrixArr4 = matrixArr;
        char c4 = 1;
        int i5 = 0;
        for (i2 = 4; i5 < i2; i2 = 4) {
            y yVar3 = yVarArr[i5];
            fArr[c2] = yVar3.f22374a;
            fArr[c4] = yVar3.b;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 0) {
                path3.moveTo(fArr[c2], fArr[c4]);
            } else {
                path3.lineTo(fArr[c2], fArr[c4]);
            }
            yVarArr[i5].c(matrixArr2[i5], path3);
            if (wVar3 != null) {
                y yVar4 = yVarArr[i5];
                Matrix matrix = matrixArr2[i5];
                i iVar = (i) wVar3.f330a;
                BitSet bitSet = iVar.f22315d;
                yVar4.getClass();
                bitSet.set(i5, (boolean) c2);
                x[] xVarArr = iVar.b;
                yVar4.b(yVar4.f22378f);
                xVarArr[i5] = new r(new ArrayList(yVar4.f22380h), new Matrix(matrix));
            }
            Path path6 = (Path) this.f22357h;
            y yVar5 = (y) this.f22359j;
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            y yVar6 = yVarArr[i5];
            y[] yVarArr2 = yVarArr;
            fArr[0] = yVar6.f22375c;
            fArr[1] = yVar6.f22376d;
            matrixArr2[i5].mapPoints(fArr);
            float[] fArr2 = (float[]) this.f22361l;
            y yVar7 = yVarArr2[i7];
            Matrix[] matrixArr5 = matrixArr2;
            fArr2[0] = yVar7.f22374a;
            fArr2[1] = yVar7.b;
            matrixArr5[i7].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            y yVar8 = yVarArr2[i5];
            fArr[0] = yVar8.f22375c;
            fArr[1] = yVar8.f22376d;
            matrixArr5[i5].mapPoints(fArr);
            float fAbs = (i5 == 1 || i5 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            yVar5.e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 270.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            if (i5 == 1) {
                eVar = oVar.f22348k;
            } else if (i5 != 2) {
                eVar = i5 != 3 ? oVar.f22347j : oVar.f22346i;
            } else {
                eVar = oVar.f22349l;
            }
            eVar.p(fMax, fAbs, f2, yVar5);
            path6.reset();
            yVar5.c(matrixArr4[i5], path6);
            if (this.f22351a && (eVar.o() || d(path6, i5) || d(path6, i7))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr[0] = yVar5.f22374a;
                c4 = 1;
                fArr[1] = yVar5.b;
                matrixArr4[i5].mapPoints(fArr);
                path4.moveTo(fArr[0], fArr[1]);
                yVar5.c(matrixArr4[i5], path4);
                path2 = path;
            } else {
                c4 = 1;
                path2 = path;
                yVar5.c(matrixArr4[i5], path2);
            }
            if (wVar != null) {
                Matrix matrix2 = matrixArr4[i5];
                wVar2 = wVar;
                i iVar2 = (i) wVar2.f330a;
                c3 = 0;
                iVar2.f22315d.set(i5 + 4, false);
                x[] xVarArr2 = iVar2.f22314c;
                yVar5.b(yVar5.f22378f);
                xVarArr2[i5] = new r(new ArrayList(yVar5.f22380h), new Matrix(matrix2));
            } else {
                wVar2 = wVar;
                c3 = 0;
            }
            path3 = path2;
            wVar3 = wVar2;
            i5 = i6;
            c2 = c3;
            yVarArr = yVarArr2;
            matrixArr2 = matrixArr5;
        }
        Path path7 = path3;
        path7.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public in.swiggy.dls.componentkit.basecrouton.ui.j b(kotlinx.coroutines.flow.g gVar, final CroutonType croutonType) {
        LifecycleCoroutineScope lifecycleCoroutineScope = (LifecycleCoroutineScope) this.b;
        Lifecycle lifecycle = (Lifecycle) this.f22352c;
        final int i2 = 0;
        Function1 function1 = new Function1(this) { // from class: in.swiggy.android.feature.landing.d
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                CroutonType croutonType2 = croutonType;
                q qVar = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i3) {
                    case 0:
                        com.facebook.applinks.c cVar = (com.facebook.applinks.c) qVar.f22353d;
                        croutonType2.getClass();
                        return q.c(c.a((c) cVar.b, (r2) cVar.f16241c, croutonType2), zBooleanValue, croutonType2);
                    default:
                        com.facebook.applinks.c cVar2 = (com.facebook.applinks.c) qVar.f22353d;
                        croutonType2.getClass();
                        c cVar3 = (c) cVar2.b;
                        r2 r2VarB = cVar3.b();
                        return q.c(r2VarB != null ? c.a(cVar3, r2VarB, croutonType2) : new androidx.compose.runtime.internal.b(new ViewStub(((in.swiggy.android.commonapp.databinding.f) cVar2.f16242d).f10142e.getContext())), zBooleanValue, croutonType2);
                }
            }
        };
        final int i3 = 1;
        return new in.swiggy.dls.componentkit.basecrouton.ui.j(gVar, lifecycleCoroutineScope, lifecycle, function1, new Function1(this) { // from class: in.swiggy.android.feature.landing.d
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                CroutonType croutonType2 = croutonType;
                q qVar = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i4) {
                    case 0:
                        com.facebook.applinks.c cVar = (com.facebook.applinks.c) qVar.f22353d;
                        croutonType2.getClass();
                        return q.c(c.a((c) cVar.b, (r2) cVar.f16241c, croutonType2), zBooleanValue, croutonType2);
                    default:
                        com.facebook.applinks.c cVar2 = (com.facebook.applinks.c) qVar.f22353d;
                        croutonType2.getClass();
                        c cVar3 = (c) cVar2.b;
                        r2 r2VarB = cVar3.b();
                        return q.c(r2VarB != null ? c.a(cVar3, r2VarB, croutonType2) : new androidx.compose.runtime.internal.b(new ViewStub(((in.swiggy.android.commonapp.databinding.f) cVar2.f16242d).f10142e.getContext())), zBooleanValue, croutonType2);
                }
            }
        });
    }

    public boolean d(Path path, int i2) {
        Path path2 = (Path) this.f22358i;
        path2.reset();
        ((y[]) this.b)[i2].c(((Matrix[]) this.f22352c)[i2], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public q(LifecycleCoroutineScope lifecycleCoroutineScope, Lifecycle lifecycle, com.facebook.applinks.c cVar) {
        this.b = lifecycleCoroutineScope;
        this.f22352c = lifecycle;
        this.f22353d = cVar;
    }
}
