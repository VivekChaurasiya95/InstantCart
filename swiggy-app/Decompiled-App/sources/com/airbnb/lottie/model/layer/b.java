package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.animation.keyframe.p;
import com.airbnb.lottie.animation.keyframe.q;
import com.airbnb.lottie.e0;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements com.airbnb.lottie.animation.content.f, com.airbnb.lottie.animation.keyframe.a, com.airbnb.lottie.model.f {
    public float A;
    public BlurMaskFilter B;
    public com.airbnb.lottie.animation.a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f14424a = new Path();
    public final Matrix b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f14425c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f14426d = new com.airbnb.lottie.animation.a(1, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f14427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f14428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f14429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.airbnb.lottie.animation.a f14430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f14431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f14432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f14433k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f14434l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RectF f14435m;
    public final Matrix n;
    public final x o;
    public final f p;
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a q;
    public final com.airbnb.lottie.animation.keyframe.h r;
    public b s;
    public b t;
    public List u;
    public final ArrayList v;
    public final q w;
    public boolean x;
    public boolean y;
    public com.airbnb.lottie.animation.a z;

    public b(x xVar, f fVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f14427e = new com.airbnb.lottie.animation.a(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f14428f = new com.airbnb.lottie.animation.a(mode2);
        com.airbnb.lottie.animation.a aVar = new com.airbnb.lottie.animation.a(1, 0);
        this.f14429g = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        com.airbnb.lottie.animation.a aVar2 = new com.airbnb.lottie.animation.a();
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f14430h = aVar2;
        this.f14431i = new RectF();
        this.f14432j = new RectF();
        this.f14433k = new RectF();
        this.f14434l = new RectF();
        this.f14435m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.o = xVar;
        this.p = fVar;
        String str = fVar.f14438c;
        List list = fVar.f14443h;
        str.concat("#draw");
        if (fVar.u == Layer$MatteType.INVERT) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        com.airbnb.lottie.model.animatable.e eVar = fVar.f14444i;
        eVar.getClass();
        q qVar = new q(eVar);
        this.w = qVar;
        qVar.b(this);
        if (list != null && !list.isEmpty()) {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(list);
            this.q = aVar3;
            Iterator it = ((ArrayList) aVar3.b).iterator();
            while (it.hasNext()) {
                ((com.airbnb.lottie.animation.keyframe.e) it.next()).a(this);
            }
            for (com.airbnb.lottie.animation.keyframe.e eVar2 : (ArrayList) this.q.f73383c) {
                h(eVar2);
                eVar2.a(this);
            }
        }
        f fVar2 = this.p;
        if (fVar2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        com.airbnb.lottie.animation.keyframe.h hVar = new com.airbnb.lottie.animation.keyframe.h(fVar2.t);
        this.r = hVar;
        hVar.b = true;
        hVar.a(new p(this, 3));
        boolean z = ((Float) this.r.f()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        h(this.r);
    }

    @Override // com.airbnb.lottie.animation.keyframe.a
    public final void a() {
        this.o.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.d
    public final void b(List list, List list2) {
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0241  */
    /* JADX WARN: Code duplicated, block: B:102:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0249  */
    /* JADX WARN: Code duplicated, block: B:104:0x0274  */
    /* JADX WARN: Code duplicated, block: B:105:0x0296  */
    /* JADX WARN: Code duplicated, block: B:107:0x029b  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:113:0x0300  */
    /* JADX WARN: Code duplicated, block: B:114:0x032a  */
    /* JADX WARN: Code duplicated, block: B:115:0x033b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0344  */
    /* JADX WARN: Code duplicated, block: B:121:0x034b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0359 A[LOOP:2: B:119:0x0345->B:124:0x0359, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0375  */
    /* JADX WARN: Code duplicated, block: B:140:0x036c A[EDGE_INSN: B:140:0x036c->B:127:0x036c BREAK  A[LOOP:1: B:90:0x01fa->B:126:0x0364], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0243 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x020c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0233  */
    /* JADX WARN: Code duplicated, block: B:96:0x023b  */
    /* JADX WARN: Code duplicated, block: B:98:0x023e  */
    @Override // com.airbnb.lottie.animation.content.f
    public final void d(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        Path path;
        float f2;
        int i3;
        com.airbnb.lottie.animation.a aVar;
        com.airbnb.lottie.animation.a aVar2;
        int i4;
        List list;
        ArrayList arrayList;
        List list2;
        com.airbnb.lottie.animation.keyframe.e eVar;
        com.airbnb.lottie.animation.keyframe.e eVar2;
        boolean z;
        int i5;
        int i6;
        Path path2;
        int i7;
        Paint paint;
        Integer num;
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        if (this.x) {
            f fVar = this.p;
            boolean z2 = fVar.v;
            LBlendMode lBlendMode = fVar.y;
            if (z2) {
                return;
            }
            i();
            Matrix matrix2 = this.b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((b) this.u.get(size)).w.e());
            }
            AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
            q qVar = this.w;
            com.airbnb.lottie.animation.keyframe.e eVar3 = qVar.p;
            int iIntValue = (int) ((((i2 / 255.0f) * ((eVar3 == null || (num = (Integer) eVar3.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.s == null && !m() && lBlendMode == LBlendMode.NORMAL) {
                matrix2.preConcat(qVar.e());
                k(canvas, matrix2, iIntValue, bVar);
                n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
            }
            RectF rectF = this.f14431i;
            g(rectF, matrix2, false);
            if (this.s != null && fVar.u != Layer$MatteType.INVERT) {
                RectF rectF2 = this.f14434l;
                rectF2.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.s.g(rectF2, matrix, true);
                if (!rectF.intersect(rectF2)) {
                    rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            }
            matrix2.preConcat(qVar.e());
            RectF rectF3 = this.f14433k;
            rectF3.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            boolean zM = m();
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = this.q;
            Path path3 = this.f14424a;
            if (zM) {
                int size2 = ((List) aVar3.f73384d).size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        com.airbnb.lottie.model.content.g gVar = (com.airbnb.lottie.model.content.g) ((List) aVar3.f73384d).get(i8);
                        Path path4 = (Path) ((com.airbnb.lottie.animation.keyframe.e) ((ArrayList) aVar3.b).get(i8)).f();
                        if (path4 == null) {
                            i3 = size2;
                        } else {
                            path3.set(path4);
                            path3.transform(matrix2);
                            i3 = size2;
                            int i9 = a.b[gVar.f14372a.ordinal()];
                            if (i9 != 1 && i9 != 2) {
                                if (i9 == 3 || i9 == 4) {
                                    if (gVar.f14374d) {
                                    }
                                }
                                RectF rectF4 = this.f14435m;
                                path3.computeBounds(rectF4, false);
                                if (i8 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                                i8++;
                                size2 = i3;
                                path3 = path3;
                            }
                            path = path3;
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        i8++;
                        size2 = i3;
                        path3 = path3;
                    } else {
                        path = path3;
                        if (rectF.intersect(rectF3)) {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        }
                    }
                }
            } else {
                path = path3;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            RectF rectF5 = this.f14432j;
            rectF5.set(f2, f2, width, height);
            Matrix matrix3 = this.f14425c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF.intersect(rectF5)) {
                rectF.set(f2, f2, f2, f2);
            }
            AsyncUpdates asyncUpdates3 = com.airbnb.lottie.d.f14273a;
            if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                com.airbnb.lottie.animation.a aVar4 = this.f14426d;
                aVar4.setAlpha(255);
                androidx.core.graphics.d.b(aVar4, lBlendMode.toNativeBlendMode());
                com.airbnb.lottie.utils.k.f(canvas, rectF, aVar4);
                if (lBlendMode != LBlendMode.MULTIPLY) {
                    j(canvas);
                } else {
                    if (Build.VERSION.SDK_INT < 29) {
                        if (this.C == null) {
                            com.airbnb.lottie.animation.a aVar5 = new com.airbnb.lottie.animation.a();
                            this.C = aVar5;
                            aVar5.setColor(-1);
                        }
                        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.C);
                    }
                    k(canvas, matrix2, iIntValue, bVar);
                    if (m()) {
                        aVar2 = this.f14427e;
                        com.airbnb.lottie.utils.k.f(canvas, rectF, aVar2);
                        if (Build.VERSION.SDK_INT < 28) {
                            j(canvas);
                        }
                        i4 = 0;
                        while (true) {
                            list = (List) aVar3.f73384d;
                            arrayList = (ArrayList) aVar3.b;
                            list2 = (List) aVar3.f73384d;
                            if (i4 < list.size()) {
                                break;
                            }
                            com.airbnb.lottie.model.content.g gVar2 = (com.airbnb.lottie.model.content.g) list2.get(i4);
                            eVar = (com.airbnb.lottie.animation.keyframe.e) arrayList.get(i4);
                            eVar2 = (com.airbnb.lottie.animation.keyframe.e) ((ArrayList) aVar3.f73383c).get(i4);
                            int[] iArr = a.b;
                            Mask$MaskMode mask$MaskMode = gVar2.f14372a;
                            z = gVar2.f14374d;
                            i5 = iArr[mask$MaskMode.ordinal()];
                            i6 = i4;
                            if (i5 != 1) {
                                paint = this.f14428f;
                                if (i5 != 2) {
                                    path2 = path;
                                    if (i6 == 0) {
                                        aVar4.setColor(-16777216);
                                        aVar4.setAlpha(255);
                                        canvas.drawRect(rectF, aVar4);
                                    }
                                    if (z) {
                                        com.airbnb.lottie.utils.k.f(canvas, rectF, paint);
                                        canvas.drawRect(rectF, aVar4);
                                        paint.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                        path2.set((Path) eVar.f());
                                        path2.transform(matrix2);
                                        canvas.drawPath(path2, paint);
                                        canvas.restore();
                                    } else {
                                        path2.set((Path) eVar.f());
                                        path2.transform(matrix2);
                                        canvas.drawPath(path2, paint);
                                    }
                                } else if (i5 != 3) {
                                    path2 = path;
                                    if (z) {
                                        com.airbnb.lottie.utils.k.f(canvas, rectF, aVar2);
                                        canvas.drawRect(rectF, aVar4);
                                        paint.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                        path2.set((Path) eVar.f());
                                        path2.transform(matrix2);
                                        canvas.drawPath(path2, paint);
                                        canvas.restore();
                                    } else {
                                        com.airbnb.lottie.utils.k.f(canvas, rectF, aVar2);
                                        path2.set((Path) eVar.f());
                                        path2.transform(matrix2);
                                        aVar4.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                        canvas.drawPath(path2, aVar4);
                                        canvas.restore();
                                    }
                                } else if (i5 != 4) {
                                    path2 = path;
                                } else if (z) {
                                    com.airbnb.lottie.utils.k.f(canvas, rectF, aVar4);
                                    canvas.drawRect(rectF, aVar4);
                                    path2 = path;
                                    path2.set((Path) eVar.f());
                                    path2.transform(matrix2);
                                    aVar4.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                    canvas.drawPath(path2, paint);
                                    canvas.restore();
                                } else {
                                    path2 = path;
                                    path2.set((Path) eVar.f());
                                    path2.transform(matrix2);
                                    aVar4.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                    canvas.drawPath(path2, aVar4);
                                }
                            } else {
                                path2 = path;
                                if (arrayList.isEmpty()) {
                                    i7 = 0;
                                    while (true) {
                                        if (i7 < list2.size()) {
                                            aVar4.setAlpha(255);
                                            canvas.drawRect(rectF, aVar4);
                                            break;
                                        } else if (((com.airbnb.lottie.model.content.g) list2.get(i7)).f14372a != Mask$MaskMode.MASK_MODE_NONE) {
                                            i7++;
                                        }
                                    }
                                }
                                i4 = i6 + 1;
                                path = path2;
                            }
                            i4 = i6 + 1;
                            path = path2;
                        }
                        AsyncUpdates asyncUpdates4 = com.airbnb.lottie.d.f14273a;
                        canvas.restore();
                    }
                    if (this.s != null) {
                        com.airbnb.lottie.utils.k.f(canvas, rectF, this.f14429g);
                        j(canvas);
                        this.s.d(canvas, matrix, i2, null);
                        canvas.restore();
                    }
                    canvas.restore();
                }
                k(canvas, matrix2, iIntValue, bVar);
                if (m()) {
                    aVar2 = this.f14427e;
                    com.airbnb.lottie.utils.k.f(canvas, rectF, aVar2);
                    if (Build.VERSION.SDK_INT < 28) {
                        j(canvas);
                    }
                    i4 = 0;
                    while (true) {
                        list = (List) aVar3.f73384d;
                        arrayList = (ArrayList) aVar3.b;
                        list2 = (List) aVar3.f73384d;
                        if (i4 < list.size()) {
                            break;
                            break;
                        }
                        com.airbnb.lottie.model.content.g gVar3 = (com.airbnb.lottie.model.content.g) list2.get(i4);
                        eVar = (com.airbnb.lottie.animation.keyframe.e) arrayList.get(i4);
                        eVar2 = (com.airbnb.lottie.animation.keyframe.e) ((ArrayList) aVar3.f73383c).get(i4);
                        int[] iArr2 = a.b;
                        Mask$MaskMode mask$MaskMode2 = gVar3.f14372a;
                        z = gVar3.f14374d;
                        i5 = iArr2[mask$MaskMode2.ordinal()];
                        i6 = i4;
                        if (i5 != 1) {
                            paint = this.f14428f;
                            if (i5 != 2) {
                                path2 = path;
                                if (i6 == 0) {
                                    aVar4.setColor(-16777216);
                                    aVar4.setAlpha(255);
                                    canvas.drawRect(rectF, aVar4);
                                }
                                if (z) {
                                    com.airbnb.lottie.utils.k.f(canvas, rectF, paint);
                                    canvas.drawRect(rectF, aVar4);
                                    paint.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                    path2.set((Path) eVar.f());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, paint);
                                    canvas.restore();
                                } else {
                                    path2.set((Path) eVar.f());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, paint);
                                }
                            } else if (i5 != 3) {
                                path2 = path;
                                if (z) {
                                    com.airbnb.lottie.utils.k.f(canvas, rectF, aVar2);
                                    canvas.drawRect(rectF, aVar4);
                                    paint.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                    path2.set((Path) eVar.f());
                                    path2.transform(matrix2);
                                    canvas.drawPath(path2, paint);
                                    canvas.restore();
                                } else {
                                    com.airbnb.lottie.utils.k.f(canvas, rectF, aVar2);
                                    path2.set((Path) eVar.f());
                                    path2.transform(matrix2);
                                    aVar4.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                    canvas.drawPath(path2, aVar4);
                                    canvas.restore();
                                }
                            } else if (i5 != 4) {
                                path2 = path;
                            } else if (z) {
                                com.airbnb.lottie.utils.k.f(canvas, rectF, aVar4);
                                canvas.drawRect(rectF, aVar4);
                                path2 = path;
                                path2.set((Path) eVar.f());
                                path2.transform(matrix2);
                                aVar4.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                canvas.drawPath(path2, paint);
                                canvas.restore();
                            } else {
                                path2 = path;
                                path2.set((Path) eVar.f());
                                path2.transform(matrix2);
                                aVar4.setAlpha((int) (((Integer) eVar2.f()).intValue() * 2.55f));
                                canvas.drawPath(path2, aVar4);
                            }
                        } else {
                            path2 = path;
                            if (arrayList.isEmpty()) {
                                i7 = 0;
                                while (true) {
                                    if (i7 < list2.size()) {
                                        aVar4.setAlpha(255);
                                        canvas.drawRect(rectF, aVar4);
                                        break;
                                        break;
                                    } else if (((com.airbnb.lottie.model.content.g) list2.get(i7)).f14372a != Mask$MaskMode.MASK_MODE_NONE) {
                                        i7++;
                                    }
                                }
                            }
                            i4 = i6 + 1;
                            path = path2;
                        }
                        i4 = i6 + 1;
                        path = path2;
                    }
                    AsyncUpdates asyncUpdates5 = com.airbnb.lottie.d.f14273a;
                    canvas.restore();
                }
                if (this.s != null) {
                    com.airbnb.lottie.utils.k.f(canvas, rectF, this.f14429g);
                    j(canvas);
                    this.s.d(canvas, matrix, i2, null);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.y && (aVar = this.z) != null) {
                aVar.setStyle(Paint.Style.STROKE);
                this.z.setColor(-251901);
                this.z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF, this.z);
                this.z.setStyle(Paint.Style.FILL);
                this.z.setColor(1357638635);
                canvas.drawRect(rectF, this.z);
            }
            n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    @Override // com.airbnb.lottie.model.f
    public final void e(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
        b bVar = this.s;
        f fVar = this.p;
        if (bVar != null) {
            String str = bVar.p.f14438c;
            com.airbnb.lottie.model.e eVar3 = new com.airbnb.lottie.model.e(eVar2);
            eVar3.f14419a.add(str);
            if (eVar.a(i2, this.s.p.f14438c)) {
                b bVar2 = this.s;
                com.airbnb.lottie.model.e eVar4 = new com.airbnb.lottie.model.e(eVar3);
                eVar4.b = bVar2;
                arrayList.add(eVar4);
            }
            if (eVar.c(i2, this.s.p.f14438c) && eVar.d(i2, fVar.f14438c)) {
                this.s.p(eVar, eVar.b(i2, this.s.p.f14438c) + i2, arrayList, eVar3);
            }
        }
        String str2 = fVar.f14438c;
        String str3 = fVar.f14438c;
        if (eVar.c(i2, str2)) {
            if (!"__container".equals(str3)) {
                com.airbnb.lottie.model.e eVar5 = new com.airbnb.lottie.model.e(eVar2);
                eVar5.f14419a.add(str3);
                if (eVar.a(i2, str3)) {
                    com.airbnb.lottie.model.e eVar6 = new com.airbnb.lottie.model.e(eVar5);
                    eVar6.b = this;
                    arrayList.add(eVar6);
                }
                eVar2 = eVar5;
            }
            if (eVar.d(i2, str3)) {
                p(eVar, eVar.b(i2, str3) + i2, arrayList, eVar2);
            }
        }
    }

    @Override // com.airbnb.lottie.model.f
    public void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        this.w.c(jVar, obj);
    }

    @Override // com.airbnb.lottie.animation.content.f
    public void g(RectF rectF, Matrix matrix, boolean z) {
        this.f14431i.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        i();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.u.get(size)).w.e());
                }
            } else {
                b bVar = this.t;
                if (bVar != null) {
                    matrix2.preConcat(bVar.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    public final void h(com.airbnb.lottie.animation.keyframe.e eVar) {
        if (eVar == null) {
            return;
        }
        this.v.add(eVar);
    }

    public final void i() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (b bVar = this.t; bVar != null; bVar = bVar.t) {
            this.u.add(bVar);
        }
    }

    public final void j(Canvas canvas) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        RectF rectF = this.f14431i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f14430h);
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar);

    public com.google.android.gms.auth.api.signin.internal.h l() {
        return this.p.w;
    }

    public final boolean m() {
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = this.q;
        return (aVar == null || ((ArrayList) aVar.b).isEmpty()) ? false : true;
    }

    public final void n(float f2) {
        e0 e0Var = this.o.f14594a.f14290a;
        String str = this.p.f14438c;
        HashMap map = e0Var.f14284c;
        if (e0Var.f14283a) {
            com.airbnb.lottie.utils.g gVar = (com.airbnb.lottie.utils.g) map.get(str);
            if (gVar == null) {
                gVar = new com.airbnb.lottie.utils.g();
                map.put(str, gVar);
            }
            int i2 = gVar.f14554a + 1;
            gVar.f14554a = i2;
            if (i2 == Integer.MAX_VALUE) {
                gVar.f14554a = i2 / 2;
            }
            if (str.equals("__container")) {
                androidx.collection.h hVar = e0Var.b;
                hVar.getClass();
                androidx.collection.f fVar = new androidx.collection.f(hVar);
                if (fVar.hasNext()) {
                    fVar.next().getClass();
                    defpackage.e.c();
                }
            }
        }
    }

    public final void o(com.airbnb.lottie.animation.keyframe.e eVar) {
        this.v.remove(eVar);
    }

    public void q(boolean z) {
        if (z && this.z == null) {
            this.z = new com.airbnb.lottie.animation.a();
        }
        this.y = z;
    }

    public void r(float f2) {
        AsyncUpdates asyncUpdates = com.airbnb.lottie.d.f14273a;
        q qVar = this.w;
        com.airbnb.lottie.animation.keyframe.e eVar = qVar.p;
        if (eVar != null) {
            eVar.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.e eVar2 = qVar.v;
        if (eVar2 != null) {
            eVar2.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.e eVar3 = qVar.w;
        if (eVar3 != null) {
            eVar3.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.e eVar4 = qVar.f14124l;
        if (eVar4 != null) {
            eVar4.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.e eVar5 = qVar.f14125m;
        if (eVar5 != null) {
            eVar5.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.e eVar6 = qVar.n;
        if (eVar6 != null) {
            eVar6.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.e eVar7 = qVar.o;
        if (eVar7 != null) {
            eVar7.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.h hVar = qVar.q;
        if (hVar != null) {
            hVar.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.h hVar2 = qVar.r;
        if (hVar2 != null) {
            hVar2.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.h hVar3 = qVar.s;
        if (hVar3 != null) {
            hVar3.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.h hVar4 = qVar.t;
        if (hVar4 != null) {
            hVar4.j(f2);
        }
        com.airbnb.lottie.animation.keyframe.h hVar5 = qVar.u;
        if (hVar5 != null) {
            hVar5.j(f2);
        }
        int i2 = 0;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = this.q;
        if (aVar != null) {
            ArrayList arrayList = (ArrayList) aVar.b;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((com.airbnb.lottie.animation.keyframe.e) arrayList.get(i3)).j(f2);
            }
            AsyncUpdates asyncUpdates2 = com.airbnb.lottie.d.f14273a;
        }
        com.airbnb.lottie.animation.keyframe.h hVar6 = this.r;
        if (hVar6 != null) {
            hVar6.j(f2);
        }
        b bVar = this.s;
        if (bVar != null) {
            bVar.r(f2);
        }
        while (true) {
            ArrayList arrayList2 = this.v;
            if (i2 >= arrayList2.size()) {
                AsyncUpdates asyncUpdates3 = com.airbnb.lottie.d.f14273a;
                return;
            } else {
                ((com.airbnb.lottie.animation.keyframe.e) arrayList2.get(i2)).j(f2);
                i2++;
            }
        }
    }

    public void p(com.airbnb.lottie.model.e eVar, int i2, ArrayList arrayList, com.airbnb.lottie.model.e eVar2) {
    }
}
