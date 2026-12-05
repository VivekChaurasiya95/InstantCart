package com.airbnb.lottie.model.layer;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.camera.camera2.internal.f2;
import androidx.collection.u;
import com.airbnb.lottie.animation.keyframe.o;
import com.airbnb.lottie.animation.keyframe.r;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.j0;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.content.n;
import com.airbnb.lottie.x;
import defpackage.w;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends b {
    public final StringBuilder D;
    public final StringBuilder E;
    public final StringBuilder F;
    public final StringBuilder G;
    public final RectF H;
    public final Matrix I;
    public final com.airbnb.lottie.animation.a J;
    public final com.airbnb.lottie.animation.a K;
    public final HashMap L;
    public final u M;
    public final ArrayList N;
    public final ArrayList O;
    public final com.airbnb.lottie.animation.keyframe.f P;
    public final x Q;
    public final com.airbnb.lottie.j R;
    public final TextRangeUnits S;
    public final com.airbnb.lottie.animation.keyframe.f T;
    public r U;
    public final com.airbnb.lottie.animation.keyframe.f V;
    public r W;
    public final com.airbnb.lottie.animation.keyframe.h X;
    public r Y;
    public final com.airbnb.lottie.animation.keyframe.h Z;
    public r a0;
    public final com.airbnb.lottie.animation.keyframe.f b0;
    public r c0;
    public r d0;
    public final com.airbnb.lottie.animation.keyframe.f e0;
    public final com.airbnb.lottie.animation.keyframe.f f0;
    public final com.airbnb.lottie.animation.keyframe.f g0;

    public l(x xVar, f fVar) {
        androidx.appcompat.view.f fVar2;
        androidx.appcompat.view.f fVar3;
        com.airbnb.lottie.model.animatable.a aVar;
        androidx.appcompat.view.f fVar4;
        com.airbnb.lottie.model.animatable.a aVar2;
        androidx.appcompat.view.f fVar5;
        com.airbnb.lottie.model.animatable.a aVar3;
        androidx.camera.core.imagecapture.k kVar;
        com.airbnb.lottie.model.animatable.a aVar4;
        androidx.camera.core.imagecapture.k kVar2;
        com.airbnb.lottie.model.animatable.b bVar;
        androidx.camera.core.imagecapture.k kVar3;
        com.airbnb.lottie.model.animatable.b bVar2;
        androidx.camera.core.imagecapture.k kVar4;
        com.airbnb.lottie.model.animatable.a aVar5;
        androidx.camera.core.imagecapture.k kVar5;
        com.airbnb.lottie.model.animatable.a aVar6;
        super(xVar, fVar);
        this.D = new StringBuilder(2);
        this.E = new StringBuilder(0);
        this.F = new StringBuilder(0);
        this.G = new StringBuilder(0);
        this.H = new RectF();
        this.I = new Matrix();
        com.airbnb.lottie.animation.a aVar7 = new com.airbnb.lottie.animation.a(1, 1);
        aVar7.setStyle(Paint.Style.FILL);
        this.J = aVar7;
        com.airbnb.lottie.animation.a aVar8 = new com.airbnb.lottie.animation.a(1, 2);
        aVar8.setStyle(Paint.Style.STROKE);
        this.K = aVar8;
        this.L = new HashMap();
        this.M = new u((Object) null);
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.S = TextRangeUnits.INDEX;
        this.Q = xVar;
        this.R = fVar.b;
        com.airbnb.lottie.animation.keyframe.f fVar6 = new com.airbnb.lottie.animation.keyframe.f((List) fVar.q.b, 2);
        this.P = fVar6;
        fVar6.a(this);
        h(fVar6);
        in.swiggy.android.web.intentChooser.b bVar3 = fVar.r;
        if (bVar3 != null && (kVar5 = (androidx.camera.core.imagecapture.k) bVar3.b) != null && (aVar6 = (com.airbnb.lottie.model.animatable.a) kVar5.f1365c) != null) {
            com.airbnb.lottie.animation.keyframe.e eVarC = aVar6.c();
            this.T = (com.airbnb.lottie.animation.keyframe.f) eVarC;
            eVarC.a(this);
            h(eVarC);
        }
        if (bVar3 != null && (kVar4 = (androidx.camera.core.imagecapture.k) bVar3.b) != null && (aVar5 = (com.airbnb.lottie.model.animatable.a) kVar4.f1366d) != null) {
            com.airbnb.lottie.animation.keyframe.e eVarC2 = aVar5.c();
            this.V = (com.airbnb.lottie.animation.keyframe.f) eVarC2;
            eVarC2.a(this);
            h(eVarC2);
        }
        if (bVar3 != null && (kVar3 = (androidx.camera.core.imagecapture.k) bVar3.b) != null && (bVar2 = (com.airbnb.lottie.model.animatable.b) kVar3.f1367e) != null) {
            com.airbnb.lottie.animation.keyframe.h hVarC = bVar2.c();
            this.X = hVarC;
            hVarC.a(this);
            h(hVarC);
        }
        if (bVar3 != null && (kVar2 = (androidx.camera.core.imagecapture.k) bVar3.b) != null && (bVar = (com.airbnb.lottie.model.animatable.b) kVar2.b) != null) {
            com.airbnb.lottie.animation.keyframe.h hVarC2 = bVar.c();
            this.Z = hVarC2;
            hVarC2.a(this);
            h(hVarC2);
        }
        if (bVar3 != null && (kVar = (androidx.camera.core.imagecapture.k) bVar3.b) != null && (aVar4 = (com.airbnb.lottie.model.animatable.a) kVar.f1368f) != null) {
            com.airbnb.lottie.animation.keyframe.e eVarC3 = aVar4.c();
            this.b0 = (com.airbnb.lottie.animation.keyframe.f) eVarC3;
            eVarC3.a(this);
            h(eVarC3);
        }
        if (bVar3 != null && (fVar5 = (androidx.appcompat.view.f) bVar3.f68557c) != null && (aVar3 = (com.airbnb.lottie.model.animatable.a) fVar5.b) != null) {
            com.airbnb.lottie.animation.keyframe.e eVarC4 = aVar3.c();
            this.e0 = (com.airbnb.lottie.animation.keyframe.f) eVarC4;
            eVarC4.a(this);
            h(eVarC4);
        }
        if (bVar3 != null && (fVar4 = (androidx.appcompat.view.f) bVar3.f68557c) != null && (aVar2 = (com.airbnb.lottie.model.animatable.a) fVar4.f369c) != null) {
            com.airbnb.lottie.animation.keyframe.e eVarC5 = aVar2.c();
            this.f0 = (com.airbnb.lottie.animation.keyframe.f) eVarC5;
            eVarC5.a(this);
            h(eVarC5);
        }
        if (bVar3 != null && (fVar3 = (androidx.appcompat.view.f) bVar3.f68557c) != null && (aVar = (com.airbnb.lottie.model.animatable.a) fVar3.f370d) != null) {
            com.airbnb.lottie.animation.keyframe.e eVarC6 = aVar.c();
            this.g0 = (com.airbnb.lottie.animation.keyframe.f) eVarC6;
            eVarC6.a(this);
            h(eVarC6);
        }
        if (bVar3 == null || (fVar2 = (androidx.appcompat.view.f) bVar3.f68557c) == null) {
            return;
        }
        this.S = (TextRangeUnits) fVar2.f371e;
    }

    public static void u(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        canvas.drawText(str, 0, str.length(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paint);
    }

    public static void v(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.model.f
    public final void f(in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, Object obj) {
        super.f(jVar, obj);
        PointF pointF = b0.f14127a;
        if (obj == 1) {
            r rVar = this.U;
            if (rVar != null) {
                o(rVar);
            }
            if (jVar == null) {
                this.U = null;
                return;
            }
            r rVar2 = new r(jVar, null);
            this.U = rVar2;
            rVar2.a(this);
            h(this.U);
            return;
        }
        if (obj == 2) {
            r rVar3 = this.W;
            if (rVar3 != null) {
                o(rVar3);
            }
            if (jVar == null) {
                this.W = null;
                return;
            }
            r rVar4 = new r(jVar, null);
            this.W = rVar4;
            rVar4.a(this);
            h(this.W);
            return;
        }
        if (obj == b0.q) {
            r rVar5 = this.Y;
            if (rVar5 != null) {
                o(rVar5);
            }
            if (jVar == null) {
                this.Y = null;
                return;
            }
            r rVar6 = new r(jVar, null);
            this.Y = rVar6;
            rVar6.a(this);
            h(this.Y);
            return;
        }
        if (obj == b0.r) {
            r rVar7 = this.a0;
            if (rVar7 != null) {
                o(rVar7);
            }
            if (jVar == null) {
                this.a0 = null;
                return;
            }
            r rVar8 = new r(jVar, null);
            this.a0 = rVar8;
            rVar8.a(this);
            h(this.a0);
            return;
        }
        if (obj == b0.D) {
            r rVar9 = this.c0;
            if (rVar9 != null) {
                o(rVar9);
            }
            if (jVar == null) {
                this.c0 = null;
                return;
            }
            r rVar10 = new r(jVar, null);
            this.c0 = rVar10;
            rVar10.a(this);
            h(this.c0);
            return;
        }
        if (obj != b0.K) {
            if (obj == b0.M) {
                com.airbnb.lottie.animation.keyframe.f fVar = this.P;
                fVar.getClass();
                fVar.k(new o(new com.airbnb.lottie.value.b(), jVar, new com.airbnb.lottie.model.b()));
                return;
            }
            return;
        }
        r rVar11 = this.d0;
        if (rVar11 != null) {
            o(rVar11);
        }
        if (jVar == null) {
            this.d0 = null;
            return;
        }
        r rVar12 = new r(jVar, null);
        this.d0 = rVar12;
        rVar12.a(this);
        h(this.d0);
    }

    @Override // com.airbnb.lottie.model.layer.b, com.airbnb.lottie.animation.content.f
    public final void g(RectF rectF, Matrix matrix, boolean z) {
        super.g(rectF, matrix, z);
        com.airbnb.lottie.j jVar = this.R;
        rectF.set(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jVar.f14299k.width(), jVar.f14299k.height());
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0370  */
    /* JADX WARN: Code duplicated, block: B:104:0x0373 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0375  */
    /* JADX WARN: Code duplicated, block: B:106:0x0378  */
    /* JADX WARN: Code duplicated, block: B:110:0x0380  */
    /* JADX WARN: Code duplicated, block: B:112:0x0388  */
    /* JADX WARN: Code duplicated, block: B:139:0x042f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0439  */
    /* JADX WARN: Code duplicated, block: B:142:0x043b  */
    /* JADX WARN: Code duplicated, block: B:146:0x044e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0467  */
    /* JADX WARN: Code duplicated, block: B:150:0x047e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0493 A[LOOP:7: B:151:0x0491->B:152:0x0493, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:157:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:158:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x04e7 A[LOOP:9: B:159:0x04e1->B:161:0x04e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:165:0x050a  */
    /* JADX WARN: Code duplicated, block: B:169:0x051c A[LOOP:10: B:167:0x0516->B:169:0x051c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0530  */
    /* JADX WARN: Code duplicated, block: B:176:0x0547  */
    /* JADX WARN: Code duplicated, block: B:179:0x0554  */
    /* JADX WARN: Code duplicated, block: B:182:0x056a A[LOOP:13: B:177:0x054e->B:182:0x056a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0582  */
    /* JADX WARN: Code duplicated, block: B:186:0x0589  */
    /* JADX WARN: Code duplicated, block: B:189:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:216:0x0570 A[EDGE_INSN: B:216:0x0570->B:183:0x0570 BREAK  A[LOOP:12: B:174:0x0541->B:181:0x0561], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:26:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:31:0x010a  */
    /* JADX WARN: Code duplicated, block: B:33:0x011d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0129  */
    /* JADX WARN: Code duplicated, block: B:38:0x0145  */
    /* JADX WARN: Code duplicated, block: B:39:0x0157  */
    /* JADX WARN: Code duplicated, block: B:41:0x0162  */
    /* JADX WARN: Code duplicated, block: B:42:0x0173  */
    /* JADX WARN: Code duplicated, block: B:44:0x018a A[LOOP:4: B:43:0x0188->B:44:0x018a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:57:0x0253  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:84:0x0306  */
    /* JADX WARN: Code duplicated, block: B:86:0x0312  */
    /* JADX WARN: Code duplicated, block: B:87:0x0319  */
    /* JADX WARN: Code duplicated, block: B:89:0x0321  */
    /* JADX WARN: Code duplicated, block: B:90:0x0328  */
    /* JADX WARN: Code duplicated, block: B:93:0x032e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0332 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0334  */
    /* JADX WARN: Code duplicated, block: B:96:0x0354  */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x0334, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.model.layer.b
    public final void k(Canvas canvas, Matrix matrix, int i2, com.airbnb.lottie.utils.b bVar) {
        int i3;
        f2 f2VarJ;
        String str;
        Typeface typefaceCreateFromAsset;
        in.swiggy.android.web.intentChooser.a aVar;
        HashMap map;
        Typeface typeface;
        HashMap map2;
        Typeface typeface2;
        com.airbnb.lottie.a aVar2;
        Typeface typefaceA;
        Typeface typeface3;
        boolean zContains;
        boolean zContains2;
        int i4;
        float fFloatValue;
        float fC;
        List listAsList;
        int size;
        int i5;
        int length;
        int i6;
        PointF pointF;
        float f2;
        float f3;
        int i7;
        List listZ;
        int i8;
        k kVar;
        int i9;
        int i10;
        String string;
        ArrayList arrayList;
        int length2;
        int i11;
        StringBuilder sb;
        int i12;
        String string2;
        String str2;
        int i13;
        ArrayList arrayList2;
        Bidi bidi;
        int runCount;
        byte[] bArr;
        Integer[] numArr;
        int i14;
        StringBuilder sb2;
        int i15;
        int runLevel;
        String strSubstring;
        StringBuilder sb3;
        int length3;
        float fFloatValue2;
        float f4;
        int i16;
        int i17;
        PointF pointF2;
        float f5;
        float f6;
        List listZ2;
        int i18;
        k kVar2;
        String str3;
        int i19;
        float f7;
        com.airbnb.lottie.j jVar;
        com.airbnb.lottie.model.d dVar;
        HashMap map3;
        ArrayList arrayList3;
        int size2;
        ArrayList arrayList4;
        int i20;
        List list;
        int i21;
        com.airbnb.lottie.animation.a aVar3;
        com.airbnb.lottie.animation.a aVar4;
        Path pathC;
        com.airbnb.lottie.animation.a aVar5;
        com.airbnb.lottie.animation.a aVar6;
        Canvas canvas2 = canvas;
        com.airbnb.lottie.model.b bVar2 = (com.airbnb.lottie.model.b) this.P.f();
        com.airbnb.lottie.j jVar2 = this.R;
        com.airbnb.lottie.model.c cVar = (com.airbnb.lottie.model.c) jVar2.f14294f.get(bVar2.b);
        if (cVar == null) {
            return;
        }
        String str4 = cVar.f14345c;
        String str5 = cVar.f14344a;
        canvas2.save();
        canvas.concat(matrix);
        t(bVar2, i2, 0);
        x xVar = this.Q;
        Map map4 = xVar.f14603k;
        String str6 = "\u0003";
        com.airbnb.lottie.animation.keyframe.h hVar = this.Z;
        int i22 = 0;
        com.airbnb.lottie.animation.a aVar7 = this.J;
        com.airbnb.lottie.animation.a aVar8 = this.K;
        if (map4 == null) {
            i3 = 2;
            if (xVar.n == null && xVar.f14594a.f14296h.e() > 0) {
                r rVar = this.c0;
                float fFloatValue3 = rVar != null ? ((Float) rVar.f()).floatValue() : bVar2.f14333c;
                Object obj = com.airbnb.lottie.utils.k.f14572e.get();
                float f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float[] fArr = (float[]) obj;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float f9 = com.airbnb.lottie.utils.k.f14573f;
                fArr[2] = f9;
                fArr[3] = f9;
                float f10 = fFloatValue3 / 100.0f;
                matrix.mapPoints(fArr);
                com.airbnb.lottie.animation.a aVar9 = aVar7;
                x xVar2 = xVar;
                com.airbnb.lottie.j jVar3 = jVar2;
                String str7 = str4;
                Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
                List listAsList2 = Arrays.asList(bVar2.f14332a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                int size3 = listAsList2.size();
                float f11 = bVar2.f14335e / 10.0f;
                r rVar2 = this.a0;
                if (rVar2 != null) {
                    fFloatValue2 = ((Float) rVar2.f()).floatValue();
                } else {
                    if (hVar != null) {
                        fFloatValue2 = ((Float) hVar.f()).floatValue();
                    }
                    f4 = f11;
                    i16 = 0;
                    i17 = -1;
                    while (i16 < size3) {
                        String str8 = (String) listAsList2.get(i16);
                        pointF2 = bVar2.f14343m;
                        if (pointF2 == null) {
                            f5 = f8;
                        } else {
                            f5 = pointF2.x;
                        }
                        f6 = f10;
                        i18 = i22;
                        for (listZ2 = z(str8, f5, cVar, f6, f4, true); i18 < listZ2.size(); listZ2 = listZ2) {
                            kVar2 = (k) listZ2.get(i18);
                            i17++;
                            canvas2.save();
                            if (y(canvas2, bVar2, i17, kVar2.b)) {
                                str3 = kVar2.f14450a;
                                i19 = i22;
                                while (i19 < str3.length()) {
                                    List list2 = listAsList2;
                                    String str9 = str7;
                                    int i23 = i18;
                                    f7 = f4;
                                    jVar = jVar3;
                                    dVar = (com.airbnb.lottie.model.d) jVar.f14296h.b(com.airbnb.lottie.model.d.a(str3.charAt(i19), str5, str9));
                                    if (dVar == null) {
                                        jVar3 = jVar;
                                        str3 = str3;
                                        size3 = size3;
                                        i16 = i16;
                                        i19 = i19;
                                        aVar3 = aVar8;
                                        xVar2 = xVar2;
                                        aVar4 = aVar9;
                                    } else {
                                        t(bVar2, i2, i19);
                                        map3 = this.L;
                                        if (map3.containsKey(dVar)) {
                                            list = (List) map3.get(dVar);
                                        } else {
                                            arrayList3 = dVar.f14414a;
                                            size2 = arrayList3.size();
                                            arrayList4 = new ArrayList(size2);
                                            i20 = i22;
                                            while (i20 < size2) {
                                                arrayList4.add(new com.airbnb.lottie.animation.content.e(xVar2, this, (n) arrayList3.get(i20), jVar));
                                                size2 = size2;
                                                i20++;
                                                arrayList3 = arrayList3;
                                            }
                                            map3.put(dVar, arrayList4);
                                            list = arrayList4;
                                        }
                                        i21 = i22;
                                        while (i21 < list.size()) {
                                            pathC = ((com.airbnb.lottie.animation.content.e) list.get(i21)).c();
                                            com.airbnb.lottie.j jVar4 = jVar;
                                            pathC.computeBounds(this.H, i22);
                                            Matrix matrix2 = this.I;
                                            matrix2.reset();
                                            List list3 = list;
                                            matrix2.preTranslate(f8, (-bVar2.f14337g) * com.airbnb.lottie.utils.k.c());
                                            matrix2.preScale(f6, f6);
                                            pathC.transform(matrix2);
                                            if (bVar2.f14341k) {
                                                aVar6 = aVar9;
                                                v(pathC, aVar6, canvas2);
                                                aVar5 = aVar8;
                                                v(pathC, aVar5, canvas2);
                                            } else {
                                                aVar5 = aVar8;
                                                aVar6 = aVar9;
                                                v(pathC, aVar5, canvas2);
                                                v(pathC, aVar6, canvas2);
                                            }
                                            i21++;
                                            aVar8 = aVar5;
                                            aVar9 = aVar6;
                                            list = list3;
                                            jVar = jVar4;
                                            i22 = 0;
                                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                        }
                                        jVar3 = jVar;
                                        aVar3 = aVar8;
                                        aVar4 = aVar9;
                                        canvas2.translate((com.airbnb.lottie.utils.k.c() * ((float) dVar.f14415c) * f6) + f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    }
                                    f4 = f7;
                                    aVar8 = aVar3;
                                    str7 = str9;
                                    aVar9 = aVar4;
                                    xVar2 = xVar2;
                                    i18 = i23;
                                    listAsList2 = list2;
                                    str3 = str3;
                                    i16 = i16;
                                    size3 = size3;
                                    i22 = 0;
                                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    i19++;
                                }
                            }
                            int i24 = i18;
                            float f12 = f4;
                            List list4 = listAsList2;
                            int i25 = size3;
                            int i26 = i16;
                            com.airbnb.lottie.animation.a aVar10 = aVar8;
                            x xVar3 = xVar2;
                            com.airbnb.lottie.animation.a aVar11 = aVar9;
                            String str10 = str7;
                            canvas2.restore();
                            f4 = f12;
                            aVar8 = aVar10;
                            str7 = str10;
                            aVar9 = aVar11;
                            xVar2 = xVar3;
                            listAsList2 = list4;
                            i16 = i26;
                            size3 = i25;
                            i22 = 0;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i18 = i24 + 1;
                        }
                        f10 = f6;
                        listAsList2 = listAsList2;
                        i22 = 0;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i16++;
                    }
                }
                f11 += fFloatValue2;
                f4 = f11;
                i16 = 0;
                i17 = -1;
                while (i16 < size3) {
                    String str11 = (String) listAsList2.get(i16);
                    pointF2 = bVar2.f14343m;
                    if (pointF2 == null) {
                        f5 = f8;
                    } else {
                        f5 = pointF2.x;
                    }
                    f6 = f10;
                    i18 = i22;
                    while (i18 < listZ2.size()) {
                        kVar2 = (k) listZ2.get(i18);
                        i17++;
                        canvas2.save();
                        if (y(canvas2, bVar2, i17, kVar2.b)) {
                            str3 = kVar2.f14450a;
                            i19 = i22;
                            while (i19 < str3.length()) {
                                List list5 = listAsList2;
                                String str12 = str7;
                                int i27 = i18;
                                f7 = f4;
                                jVar = jVar3;
                                dVar = (com.airbnb.lottie.model.d) jVar.f14296h.b(com.airbnb.lottie.model.d.a(str3.charAt(i19), str5, str12));
                                if (dVar == null) {
                                    jVar3 = jVar;
                                    str3 = str3;
                                    size3 = size3;
                                    i16 = i16;
                                    i19 = i19;
                                    aVar3 = aVar8;
                                    xVar2 = xVar2;
                                    aVar4 = aVar9;
                                } else {
                                    t(bVar2, i2, i19);
                                    map3 = this.L;
                                    if (map3.containsKey(dVar)) {
                                        list = (List) map3.get(dVar);
                                    } else {
                                        arrayList3 = dVar.f14414a;
                                        size2 = arrayList3.size();
                                        arrayList4 = new ArrayList(size2);
                                        i20 = i22;
                                        while (i20 < size2) {
                                            arrayList4.add(new com.airbnb.lottie.animation.content.e(xVar2, this, (n) arrayList3.get(i20), jVar));
                                            size2 = size2;
                                            i20++;
                                            arrayList3 = arrayList3;
                                        }
                                        map3.put(dVar, arrayList4);
                                        list = arrayList4;
                                    }
                                    i21 = i22;
                                    while (i21 < list.size()) {
                                        pathC = ((com.airbnb.lottie.animation.content.e) list.get(i21)).c();
                                        com.airbnb.lottie.j jVar5 = jVar;
                                        pathC.computeBounds(this.H, i22);
                                        Matrix matrix3 = this.I;
                                        matrix3.reset();
                                        List list6 = list;
                                        matrix3.preTranslate(f8, (-bVar2.f14337g) * com.airbnb.lottie.utils.k.c());
                                        matrix3.preScale(f6, f6);
                                        pathC.transform(matrix3);
                                        if (bVar2.f14341k) {
                                            aVar6 = aVar9;
                                            v(pathC, aVar6, canvas2);
                                            aVar5 = aVar8;
                                            v(pathC, aVar5, canvas2);
                                        } else {
                                            aVar5 = aVar8;
                                            aVar6 = aVar9;
                                            v(pathC, aVar5, canvas2);
                                            v(pathC, aVar6, canvas2);
                                        }
                                        i21++;
                                        aVar8 = aVar5;
                                        aVar9 = aVar6;
                                        list = list6;
                                        jVar = jVar5;
                                        i22 = 0;
                                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                    }
                                    jVar3 = jVar;
                                    aVar3 = aVar8;
                                    aVar4 = aVar9;
                                    canvas2.translate((com.airbnb.lottie.utils.k.c() * ((float) dVar.f14415c) * f6) + f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                }
                                f4 = f7;
                                aVar8 = aVar3;
                                str7 = str12;
                                aVar9 = aVar4;
                                xVar2 = xVar2;
                                i18 = i27;
                                listAsList2 = list5;
                                str3 = str3;
                                i16 = i16;
                                size3 = size3;
                                i22 = 0;
                                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                i19++;
                            }
                        }
                        int i28 = i18;
                        float f13 = f4;
                        List list7 = listAsList2;
                        int i29 = size3;
                        int i210 = i16;
                        com.airbnb.lottie.animation.a aVar12 = aVar8;
                        x xVar4 = xVar2;
                        com.airbnb.lottie.animation.a aVar13 = aVar9;
                        String str13 = str7;
                        canvas2.restore();
                        f4 = f13;
                        aVar8 = aVar12;
                        str7 = str13;
                        aVar9 = aVar13;
                        xVar2 = xVar4;
                        listAsList2 = list7;
                        i16 = i210;
                        size3 = i29;
                        i22 = 0;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i18 = i28 + 1;
                    }
                    f10 = f6;
                    listAsList2 = listAsList2;
                    i22 = 0;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i16++;
                }
            }
            canvas2.restore();
        }
        i3 = 2;
        r rVar3 = this.d0;
        if (rVar3 == null || (typefaceCreateFromAsset = (Typeface) rVar3.f()) == null) {
            Map map5 = xVar.f14603k;
            if (map5 == null) {
                f2VarJ = xVar.j();
                if (f2VarJ != null) {
                    aVar = (in.swiggy.android.web.intentChooser.a) f2VarJ.f1067a;
                    aVar.b = str5;
                    aVar.f68555c = str4;
                    map = (HashMap) f2VarJ.b;
                    typeface = (Typeface) map.get(aVar);
                    if (typeface != null) {
                        str6 = "\u0003";
                        typefaceCreateFromAsset = typeface;
                        str = "\n";
                    } else {
                        map2 = (HashMap) f2VarJ.f1068c;
                        typeface2 = (Typeface) map2.get(str5);
                        if (typeface2 != null) {
                            str6 = "\u0003";
                            typefaceCreateFromAsset = typeface2;
                            str = "\n";
                        } else {
                            str = "\n";
                            aVar2 = (com.airbnb.lottie.a) f2VarJ.f1070e;
                            if (aVar2 != null) {
                                typefaceA = aVar2.a(str5);
                            } else {
                                typefaceA = null;
                            }
                            typeface3 = cVar.f14346d;
                            if (typeface3 != null) {
                                typefaceCreateFromAsset = typeface3;
                                str6 = "\u0003";
                            } else {
                                if (typefaceA == null) {
                                    typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) f2VarJ.f1069d, "fonts/" + str5 + ((String) f2VarJ.f1071f));
                                } else {
                                    typefaceCreateFromAsset = typefaceA;
                                }
                                map2.put(str5, typefaceCreateFromAsset);
                            }
                        }
                        zContains = str4.contains("Italic");
                        zContains2 = str4.contains("Bold");
                        if (!zContains && zContains2) {
                            i4 = 3;
                        } else if (zContains) {
                            i4 = i3;
                        } else if (zContains2) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i4) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i4);
                        }
                        map.put(aVar, typefaceCreateFromAsset);
                    }
                } else {
                    str = "\n";
                    str6 = "\u0003";
                    typefaceCreateFromAsset = null;
                }
            } else {
                if (map5.containsKey(str5)) {
                    typefaceCreateFromAsset = (Typeface) map5.get(str5);
                } else {
                    String str14 = cVar.b;
                    if (map5.containsKey(str14)) {
                        typefaceCreateFromAsset = (Typeface) map5.get(str14);
                    } else {
                        String strM = w.m(str5, "-", str4);
                        if (map5.containsKey(strM)) {
                            typefaceCreateFromAsset = (Typeface) map5.get(strM);
                        } else {
                            f2VarJ = xVar.j();
                            if (f2VarJ != null) {
                                aVar = (in.swiggy.android.web.intentChooser.a) f2VarJ.f1067a;
                                aVar.b = str5;
                                aVar.f68555c = str4;
                                map = (HashMap) f2VarJ.b;
                                typeface = (Typeface) map.get(aVar);
                                if (typeface != null) {
                                    str6 = "\u0003";
                                    typefaceCreateFromAsset = typeface;
                                    str = "\n";
                                } else {
                                    map2 = (HashMap) f2VarJ.f1068c;
                                    typeface2 = (Typeface) map2.get(str5);
                                    if (typeface2 != null) {
                                        str6 = "\u0003";
                                        typefaceCreateFromAsset = typeface2;
                                        str = "\n";
                                    } else {
                                        str = "\n";
                                        aVar2 = (com.airbnb.lottie.a) f2VarJ.f1070e;
                                        if (aVar2 != null) {
                                            typefaceA = aVar2.a(str5);
                                        } else {
                                            typefaceA = null;
                                        }
                                        typeface3 = cVar.f14346d;
                                        if (typeface3 != null) {
                                            typefaceCreateFromAsset = typeface3;
                                            str6 = "\u0003";
                                        } else {
                                            if (typefaceA == null) {
                                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) f2VarJ.f1069d, "fonts/" + str5 + ((String) f2VarJ.f1071f));
                                            } else {
                                                typefaceCreateFromAsset = typefaceA;
                                            }
                                            map2.put(str5, typefaceCreateFromAsset);
                                        }
                                    }
                                    zContains = str4.contains("Italic");
                                    zContains2 = str4.contains("Bold");
                                    if (!zContains) {
                                        if (zContains) {
                                            i4 = i3;
                                        } else if (zContains2) {
                                            i4 = 1;
                                        } else {
                                            i4 = 0;
                                        }
                                    } else if (zContains) {
                                        i4 = i3;
                                    } else if (zContains2) {
                                        i4 = 1;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (typefaceCreateFromAsset.getStyle() != i4) {
                                        typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i4);
                                    }
                                    map.put(aVar, typefaceCreateFromAsset);
                                }
                            } else {
                                str = "\n";
                                str6 = "\u0003";
                                typefaceCreateFromAsset = null;
                            }
                        }
                    }
                }
                str = "\n";
                str6 = "\u0003";
            }
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = cVar.f14346d;
            }
        } else {
            str = "\n";
            str6 = "\u0003";
        }
        if (typefaceCreateFromAsset != null) {
            String str15 = bVar2.f14332a;
            j0 j0Var = xVar.n;
            if (j0Var != null) {
                String str16 = this.p.f14438c;
                HashMap map6 = j0Var.f14302a;
                boolean z = j0Var.f14303c;
                if (z && map6.containsKey(str15)) {
                    str15 = (String) map6.get(str15);
                } else if (z) {
                    map6.put(str15, str15);
                }
            }
            aVar7.setTypeface(typefaceCreateFromAsset);
            r rVar4 = this.c0;
            float fFloatValue4 = rVar4 != null ? ((Float) rVar4.f()).floatValue() : bVar2.f14333c;
            aVar7.setTextSize(com.airbnb.lottie.utils.k.c() * fFloatValue4);
            aVar8.setTypeface(aVar7.getTypeface());
            aVar8.setTextSize(aVar7.getTextSize());
            float f14 = bVar2.f14335e / 10.0f;
            r rVar5 = this.a0;
            if (rVar5 != null) {
                fFloatValue = ((Float) rVar5.f()).floatValue();
            } else {
                if (hVar != null) {
                    fFloatValue = ((Float) hVar.f()).floatValue();
                }
                fC = ((com.airbnb.lottie.utils.k.c() * f14) * fFloatValue4) / 100.0f;
                listAsList = Arrays.asList(str15.replaceAll("\r\n", "\r").replaceAll(str6, "\r").replaceAll(str, "\r").split("\r"));
                size = listAsList.size();
                i5 = 0;
                length = 0;
                i6 = -1;
                while (i5 < size) {
                    String str17 = (String) listAsList.get(i5);
                    pointF = bVar2.f14343m;
                    if (pointF == null) {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        f2 = pointF.x;
                    }
                    f3 = fC;
                    i7 = i3;
                    i8 = 0;
                    for (listZ = z(str17, f2, cVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, false); i8 < listZ.size(); listZ = listZ) {
                        kVar = (k) listZ.get(i8);
                        i6++;
                        canvas.save();
                        if (y(canvas, bVar2, i6, aVar7.measureText(kVar.f14450a))) {
                            string = kVar.f14450a;
                            if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                                bidi = new Bidi(string, -2);
                                runCount = bidi.getRunCount();
                                bArr = new byte[runCount];
                                numArr = new Integer[runCount];
                                i14 = 0;
                                while (i14 < runCount) {
                                    bArr[i14] = (byte) bidi.getRunLevel(i14);
                                    numArr[i14] = Integer.valueOf(i14);
                                    i14++;
                                    size = size;
                                }
                                i9 = size;
                                Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                                sb2 = this.F;
                                sb2.setLength(0);
                                i15 = 0;
                                while (i15 < runCount) {
                                    int iIntValue = numArr[i15].intValue();
                                    int i30 = runCount;
                                    int runStart = bidi.getRunStart(iIntValue);
                                    Integer[] numArr2 = numArr;
                                    int runLimit = bidi.getRunLimit(iIntValue);
                                    runLevel = bidi.getRunLevel(iIntValue);
                                    strSubstring = string.substring(runStart, runLimit);
                                    if ((runLevel & 1) == 0) {
                                        sb2.append(strSubstring);
                                    } else {
                                        sb3 = this.G;
                                        length3 = 0;
                                        sb3.setLength(0);
                                        while (length3 < strSubstring.length()) {
                                            String strS = s(length3, strSubstring);
                                            sb3.insert(0, strS);
                                            length3 += strS.length();
                                            strSubstring = strSubstring;
                                        }
                                        sb2.append((CharSequence) sb3);
                                    }
                                    i15++;
                                    runCount = i30;
                                    numArr = numArr2;
                                    bidi = bidi;
                                }
                                string = sb2.toString();
                            } else {
                                i9 = size;
                            }
                            arrayList = this.N;
                            arrayList.clear();
                            length2 = 0;
                            while (length2 < string.length()) {
                                String strS2 = s(length2, string);
                                arrayList.add(strS2);
                                length2 += strS2.length();
                            }
                            i11 = 0;
                            while (i11 < arrayList.size()) {
                                sb = this.E;
                                sb.setLength(0);
                                sb.append((String) arrayList.get(i11));
                                i12 = i11 + 1;
                                while (i12 < arrayList.size()) {
                                    str2 = (String) arrayList.get(i12);
                                    i13 = 0;
                                    while (true) {
                                        if (i13 < str2.length()) {
                                            break;
                                        }
                                        arrayList2 = arrayList;
                                        if (Character.getDirectionality(str2.codePointAt(i13)) == 2) {
                                            break;
                                        }
                                        i13++;
                                        arrayList = arrayList2;
                                    }
                                    sb.insert(0, str2);
                                    i12++;
                                    arrayList = arrayList2;
                                }
                                ArrayList arrayList5 = arrayList;
                                string2 = sb.toString();
                                t(bVar2, i2, i11 + length);
                                if (bVar2.f14341k) {
                                    u(string2, aVar7, canvas);
                                    u(string2, aVar8, canvas);
                                } else {
                                    u(string2, aVar8, canvas);
                                    u(string2, aVar7, canvas);
                                }
                                canvas.translate(aVar7.measureText(string2) + f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                i11 = i12;
                                arrayList = arrayList5;
                            }
                            i10 = 2;
                        } else {
                            f3 = f3;
                            listAsList = listAsList;
                            i9 = size;
                            i10 = 2;
                        }
                        length += kVar.f14450a.length();
                        canvas.restore();
                        i8++;
                        cVar = cVar;
                        i7 = i10;
                        f3 = f3;
                        listAsList = listAsList;
                        size = i9;
                    }
                    i5++;
                    cVar = cVar;
                    i3 = i7;
                    fC = f3;
                    listAsList = listAsList;
                    size = size;
                }
            }
            f14 += fFloatValue;
            fC = ((com.airbnb.lottie.utils.k.c() * f14) * fFloatValue4) / 100.0f;
            listAsList = Arrays.asList(str15.replaceAll("\r\n", "\r").replaceAll(str6, "\r").replaceAll(str, "\r").split("\r"));
            size = listAsList.size();
            i5 = 0;
            length = 0;
            i6 = -1;
            while (i5 < size) {
                String str18 = (String) listAsList.get(i5);
                pointF = bVar2.f14343m;
                if (pointF == null) {
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    f2 = pointF.x;
                }
                f3 = fC;
                i7 = i3;
                i8 = 0;
                while (i8 < listZ.size()) {
                    kVar = (k) listZ.get(i8);
                    i6++;
                    canvas.save();
                    if (y(canvas, bVar2, i6, aVar7.measureText(kVar.f14450a))) {
                        string = kVar.f14450a;
                        if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                            bidi = new Bidi(string, -2);
                            runCount = bidi.getRunCount();
                            bArr = new byte[runCount];
                            numArr = new Integer[runCount];
                            i14 = 0;
                            while (i14 < runCount) {
                                bArr[i14] = (byte) bidi.getRunLevel(i14);
                                numArr[i14] = Integer.valueOf(i14);
                                i14++;
                                size = size;
                            }
                            i9 = size;
                            Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                            sb2 = this.F;
                            sb2.setLength(0);
                            i15 = 0;
                            while (i15 < runCount) {
                                int iIntValue2 = numArr[i15].intValue();
                                int i31 = runCount;
                                int runStart2 = bidi.getRunStart(iIntValue2);
                                Integer[] numArr3 = numArr;
                                int runLimit2 = bidi.getRunLimit(iIntValue2);
                                runLevel = bidi.getRunLevel(iIntValue2);
                                strSubstring = string.substring(runStart2, runLimit2);
                                if ((runLevel & 1) == 0) {
                                    sb2.append(strSubstring);
                                } else {
                                    sb3 = this.G;
                                    length3 = 0;
                                    sb3.setLength(0);
                                    while (length3 < strSubstring.length()) {
                                        String strS3 = s(length3, strSubstring);
                                        sb3.insert(0, strS3);
                                        length3 += strS3.length();
                                        strSubstring = strSubstring;
                                    }
                                    sb2.append((CharSequence) sb3);
                                }
                                i15++;
                                runCount = i31;
                                numArr = numArr3;
                                bidi = bidi;
                            }
                            string = sb2.toString();
                        } else {
                            i9 = size;
                        }
                        arrayList = this.N;
                        arrayList.clear();
                        length2 = 0;
                        while (length2 < string.length()) {
                            String strS4 = s(length2, string);
                            arrayList.add(strS4);
                            length2 += strS4.length();
                        }
                        i11 = 0;
                        while (i11 < arrayList.size()) {
                            sb = this.E;
                            sb.setLength(0);
                            sb.append((String) arrayList.get(i11));
                            i12 = i11 + 1;
                            while (i12 < arrayList.size()) {
                                str2 = (String) arrayList.get(i12);
                                i13 = 0;
                                while (true) {
                                    if (i13 < str2.length()) {
                                        break;
                                        break;
                                    }
                                    arrayList2 = arrayList;
                                    if (Character.getDirectionality(str2.codePointAt(i13)) == 2) {
                                        break;
                                    }
                                    i13++;
                                    arrayList = arrayList2;
                                }
                                sb.insert(0, str2);
                                i12++;
                                arrayList = arrayList2;
                            }
                            ArrayList arrayList6 = arrayList;
                            string2 = sb.toString();
                            t(bVar2, i2, i11 + length);
                            if (bVar2.f14341k) {
                                u(string2, aVar7, canvas);
                                u(string2, aVar8, canvas);
                            } else {
                                u(string2, aVar8, canvas);
                                u(string2, aVar7, canvas);
                            }
                            canvas.translate(aVar7.measureText(string2) + f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            i11 = i12;
                            arrayList = arrayList6;
                        }
                        i10 = 2;
                    } else {
                        f3 = f3;
                        listAsList = listAsList;
                        i9 = size;
                        i10 = 2;
                    }
                    length += kVar.f14450a.length();
                    canvas.restore();
                    i8++;
                    cVar = cVar;
                    i7 = i10;
                    f3 = f3;
                    listAsList = listAsList;
                    size = i9;
                }
                i5++;
                cVar = cVar;
                i3 = i7;
                fC = f3;
                listAsList = listAsList;
                size = size;
            }
        }
        canvas2 = canvas;
        canvas2.restore();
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
    public final String s(int i2, String str) {
        int iCodePointAt = str.codePointAt(i2);
        int iCharCount = Character.charCount(iCodePointAt) + i2;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j2 = iCodePointAt;
        u uVar = this.M;
        if (uVar.c(j2) >= 0) {
            return (String) uVar.b(j2);
        }
        StringBuilder sb = this.D;
        sb.setLength(0);
        while (i2 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i2);
            sb.appendCodePoint(iCodePointAt3);
            i2 += Character.charCount(iCodePointAt3);
        }
        String string = sb.toString();
        uVar.f(j2, string);
        return string;
    }

    public final void t(com.airbnb.lottie.model.b bVar, int i2, int i3) {
        r rVar = this.U;
        com.airbnb.lottie.animation.a aVar = this.J;
        if (rVar != null) {
            aVar.setColor(((Integer) rVar.f()).intValue());
        } else {
            com.airbnb.lottie.animation.keyframe.f fVar = this.T;
            if (fVar == null || !x(i3)) {
                aVar.setColor(bVar.f14338h);
            } else {
                aVar.setColor(((Integer) fVar.f()).intValue());
            }
        }
        r rVar2 = this.W;
        com.airbnb.lottie.animation.a aVar2 = this.K;
        if (rVar2 != null) {
            aVar2.setColor(((Integer) rVar2.f()).intValue());
        } else {
            com.airbnb.lottie.animation.keyframe.f fVar2 = this.V;
            if (fVar2 == null || !x(i3)) {
                aVar2.setColor(bVar.f14339i);
            } else {
                aVar2.setColor(((Integer) fVar2.f()).intValue());
            }
        }
        com.airbnb.lottie.animation.keyframe.e eVar = this.w.p;
        int iIntValue = 100;
        int iIntValue2 = eVar == null ? 100 : ((Integer) eVar.f()).intValue();
        com.airbnb.lottie.animation.keyframe.f fVar3 = this.b0;
        if (fVar3 != null && x(i3)) {
            iIntValue = ((Integer) fVar3.f()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i2) / 255.0f);
        aVar.setAlpha(iRound);
        aVar2.setAlpha(iRound);
        r rVar3 = this.Y;
        if (rVar3 != null) {
            aVar2.setStrokeWidth(((Float) rVar3.f()).floatValue());
            return;
        }
        com.airbnb.lottie.animation.keyframe.h hVar = this.X;
        if (hVar == null || !x(i3)) {
            aVar2.setStrokeWidth(com.airbnb.lottie.utils.k.c() * bVar.f14340j);
        } else {
            aVar2.setStrokeWidth(((Float) hVar.f()).floatValue());
        }
    }

    public final k w(int i2) {
        ArrayList arrayList = this.O;
        for (int size = arrayList.size(); size < i2; size++) {
            k kVar = new k();
            kVar.f14450a = "";
            kVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            arrayList.add(kVar);
        }
        return (k) arrayList.get(i2 - 1);
    }

    public final boolean x(int i2) {
        com.airbnb.lottie.animation.keyframe.f fVar;
        int length = ((com.airbnb.lottie.model.b) this.P.f()).f14332a.length();
        com.airbnb.lottie.animation.keyframe.f fVar2 = this.e0;
        if (fVar2 == null || (fVar = this.f0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) fVar2.f()).intValue(), ((Integer) fVar.f()).intValue());
        int iMax = Math.max(((Integer) fVar2.f()).intValue(), ((Integer) fVar.f()).intValue());
        com.airbnb.lottie.animation.keyframe.f fVar3 = this.g0;
        if (fVar3 != null) {
            int iIntValue = ((Integer) fVar3.f()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.S == TextRangeUnits.INDEX) {
            return i2 >= iMin && i2 < iMax;
        }
        float f2 = (i2 / length) * 100.0f;
        return f2 >= ((float) iMin) && f2 < ((float) iMax);
    }

    public final boolean y(Canvas canvas, com.airbnb.lottie.model.b bVar, int i2, float f2) {
        PointF pointF = bVar.f14342l;
        PointF pointF2 = bVar.f14343m;
        float fC = com.airbnb.lottie.utils.k.c();
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f4 = (i2 * bVar.f14336f * fC) + (pointF == null ? 0.0f : (bVar.f14336f * fC) + pointF.y);
        if (this.Q.x && pointF2 != null && pointF != null && f4 >= pointF.y + pointF2.y + bVar.f14333c) {
            return false;
        }
        float f5 = pointF == null ? 0.0f : pointF.x;
        if (pointF2 != null) {
            f3 = pointF2.x;
        }
        int i3 = j.f14449a[bVar.f14334d.ordinal()];
        if (i3 == 1) {
            canvas.translate(f5, f4);
            return true;
        }
        if (i3 == 2) {
            canvas.translate((f5 + f3) - f2, f4);
            return true;
        }
        if (i3 != 3) {
            return true;
        }
        canvas.translate(((f3 / 2.0f) + f5) - (f2 / 2.0f), f4);
        return true;
    }

    public final List z(String str, float f2, com.airbnb.lottie.model.c cVar, float f3, float f4, boolean z) {
        float fMeasureText;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (z) {
                com.airbnb.lottie.model.d dVar = (com.airbnb.lottie.model.d) this.R.f14296h.b(com.airbnb.lottie.model.d.a(cCharAt, cVar.f14344a, cVar.f14345c));
                if (dVar != null) {
                    fMeasureText = (com.airbnb.lottie.utils.k.c() * ((float) dVar.f14415c) * f3) + f4;
                }
            } else {
                fMeasureText = this.J.measureText(str.substring(i5, i5 + 1)) + f4;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f7 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i4 = i5;
                f6 = fMeasureText;
            } else {
                f6 += fMeasureText;
            }
            f5 += fMeasureText;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f5 >= f2 && cCharAt != ' ') {
                i2++;
                k kVarW = w(i2);
                if (i4 == i3) {
                    String strSubstring = str.substring(i3, i5);
                    String strTrim = strSubstring.trim();
                    float length = (f5 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f7);
                    kVarW.f14450a = strTrim;
                    kVarW.b = length;
                    i3 = i5;
                    i4 = i3;
                    f5 = fMeasureText;
                    f6 = f5;
                } else {
                    String strSubstring2 = str.substring(i3, i4 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f5 - f6) - ((strSubstring2.length() - strTrim2.length()) * f7)) - f7;
                    kVarW.f14450a = strTrim2;
                    kVarW.b = length2;
                    f5 = f6;
                    i3 = i4;
                }
            }
        }
        if (f5 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            i2++;
            k kVarW2 = w(i2);
            kVarW2.f14450a = str.substring(i3);
            kVarW2.b = f5;
        }
        return this.O.subList(0, i2);
    }
}
