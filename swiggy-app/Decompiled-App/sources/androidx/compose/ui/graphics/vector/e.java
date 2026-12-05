package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7298a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f7305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f7306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7307k;

    public e(float f2, float f3, float f4, float f5, long j2, int i2, boolean z, int i3) {
        String str = (i3 & 1) != 0 ? "" : "emptyImageVector";
        long j3 = (i3 & 32) != 0 ? androidx.compose.ui.graphics.a0.f7015k : j2;
        int i4 = (i3 & 64) != 0 ? 5 : i2;
        boolean z2 = (i3 & 128) != 0 ? false : z;
        this.f7298a = str;
        this.b = f2;
        this.f7299c = f3;
        this.f7300d = f4;
        this.f7301e = f5;
        this.f7302f = j3;
        this.f7303g = i4;
        this.f7304h = z2;
        ArrayList arrayList = new ArrayList();
        this.f7305i = arrayList;
        d dVar = new d(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 1023);
        this.f7306j = dVar;
        arrayList.add(dVar);
    }

    public final void a(String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, List list) {
        if (this.f7307k) {
            androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        this.f7305i.add(new d(str, f2, f3, f4, f5, f6, f7, f8, list, 512));
    }

    public final f c() {
        if (this.f7307k) {
            androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (this.f7305i.size() > 1) {
            d();
        }
        d dVar = this.f7306j;
        f fVar = new f(this.f7298a, this.b, this.f7299c, this.f7300d, this.f7301e, new h0(dVar.f7277a, dVar.b, dVar.f7278c, dVar.f7279d, dVar.f7280e, dVar.f7281f, dVar.f7282g, dVar.f7283h, dVar.f7284i, dVar.f7285j), this.f7302f, this.f7303g, this.f7304h);
        this.f7307k = true;
        return fVar;
    }

    public final void d() {
        if (this.f7307k) {
            androidx.compose.ui.internal.a.c("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ArrayList arrayList = this.f7305i;
        d dVar = (d) arrayList.remove(arrayList.size() - 1);
        ((d) androidx.camera.camera2.internal.l.g(1, arrayList)).f7285j.add(new h0(dVar.f7277a, dVar.b, dVar.f7278c, dVar.f7279d, dVar.f7280e, dVar.f7281f, dVar.f7282g, dVar.f7283h, dVar.f7284i, dVar.f7285j));
    }
}
