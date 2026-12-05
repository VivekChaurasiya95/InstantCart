package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.model.content.LBlendMode;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14437a;
    public final com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Layer$LayerType f14440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f14441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f14442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f14443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.e f14444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f14446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f14447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f14448m;
    public final float n;
    public final float o;
    public final float p;
    public final com.airbnb.lottie.model.animatable.a q;
    public final in.swiggy.android.web.intentChooser.b r;
    public final com.airbnb.lottie.model.animatable.b s;
    public final List t;
    public final Layer$MatteType u;
    public final boolean v;
    public final com.google.android.gms.auth.api.signin.internal.h w;
    public final androidx.camera.core.imagecapture.k x;
    public final LBlendMode y;

    public f(List list, com.airbnb.lottie.j jVar, String str, long j2, Layer$LayerType layer$LayerType, long j3, String str2, List list2, com.airbnb.lottie.model.animatable.e eVar, int i2, int i3, int i4, float f2, float f3, float f4, float f5, com.airbnb.lottie.model.animatable.a aVar, in.swiggy.android.web.intentChooser.b bVar, List list3, Layer$MatteType layer$MatteType, com.airbnb.lottie.model.animatable.b bVar2, boolean z, com.google.android.gms.auth.api.signin.internal.h hVar, androidx.camera.core.imagecapture.k kVar, LBlendMode lBlendMode) {
        this.f14437a = list;
        this.b = jVar;
        this.f14438c = str;
        this.f14439d = j2;
        this.f14440e = layer$LayerType;
        this.f14441f = j3;
        this.f14442g = str2;
        this.f14443h = list2;
        this.f14444i = eVar;
        this.f14445j = i2;
        this.f14446k = i3;
        this.f14447l = i4;
        this.f14448m = f2;
        this.n = f3;
        this.o = f4;
        this.p = f5;
        this.q = aVar;
        this.r = bVar;
        this.t = list3;
        this.u = layer$MatteType;
        this.s = bVar2;
        this.v = z;
        this.w = hVar;
        this.x = kVar;
        this.y = lBlendMode;
    }

    public final String a(String str) {
        int i2;
        StringBuilder sbY = androidx.camera.camera2.internal.l.y(str);
        sbY.append(this.f14438c);
        sbY.append("\n");
        long j2 = this.f14441f;
        com.airbnb.lottie.j jVar = this.b;
        f fVar = (f) jVar.f14297i.b(j2);
        if (fVar != null) {
            sbY.append("\t\tParents: ");
            sbY.append(fVar.f14438c);
            for (f fVar2 = (f) jVar.f14297i.b(fVar.f14441f); fVar2 != null; fVar2 = (f) jVar.f14297i.b(fVar2.f14441f)) {
                sbY.append("->");
                sbY.append(fVar2.f14438c);
            }
            sbY.append(str);
            sbY.append("\n");
        }
        List list = this.f14443h;
        if (!list.isEmpty()) {
            sbY.append(str);
            sbY.append("\tMasks: ");
            sbY.append(list.size());
            sbY.append("\n");
        }
        int i3 = this.f14445j;
        if (i3 != 0 && (i2 = this.f14446k) != 0) {
            sbY.append(str);
            sbY.append("\tBackground: ");
            sbY.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(this.f14447l)));
        }
        List list2 = this.f14437a;
        if (!list2.isEmpty()) {
            sbY.append(str);
            sbY.append("\tShapes:\n");
            for (Object obj : list2) {
                sbY.append(str);
                sbY.append("\t\t");
                sbY.append(obj);
                sbY.append("\n");
            }
        }
        return sbY.toString();
    }

    public final String toString() {
        return a("");
    }
}
