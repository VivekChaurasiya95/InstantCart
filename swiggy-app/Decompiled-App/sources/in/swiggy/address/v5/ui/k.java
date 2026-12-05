package in.swiggy.address.v5.ui;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29058a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f29061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f29062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f29063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.address.ui.map.data.c f29064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f29065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f29066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f29067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f29068l;

    public k(String str, String str2, boolean z, boolean z2, l lVar, g gVar, List list, in.swiggy.address.ui.map.data.c cVar, boolean z3, boolean z4, boolean z5) {
        list.getClass();
        this.f29058a = str;
        this.b = str2;
        this.f29059c = z;
        this.f29060d = z2;
        this.f29061e = lVar;
        this.f29062f = gVar;
        this.f29063g = list;
        this.f29064h = cVar;
        this.f29065i = z3;
        this.f29066j = z4;
        this.f29067k = z5;
        this.f29068l = z || z2;
    }

    public static k a(k kVar, String str, String str2, boolean z, boolean z2, l lVar, g gVar, List list, in.swiggy.address.ui.map.data.c cVar, boolean z3, boolean z4, boolean z5, int i2) {
        if ((i2 & 1) != 0) {
            str = kVar.f29058a;
        }
        String str3 = str;
        if ((i2 & 2) != 0) {
            str2 = kVar.b;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            z = kVar.f29059c;
        }
        boolean z6 = z;
        boolean z7 = (i2 & 8) != 0 ? kVar.f29060d : z2;
        l lVar2 = (i2 & 16) != 0 ? kVar.f29061e : lVar;
        g gVar2 = (i2 & 32) != 0 ? kVar.f29062f : gVar;
        List list2 = (i2 & 64) != 0 ? kVar.f29063g : list;
        in.swiggy.address.ui.map.data.c cVar2 = (i2 & 128) != 0 ? kVar.f29064h : cVar;
        boolean z8 = (i2 & 256) != 0 ? kVar.f29065i : z3;
        boolean z9 = (i2 & 512) != 0 ? kVar.f29066j : z4;
        boolean z10 = (i2 & 1024) != 0 ? kVar.f29067k : z5;
        kVar.getClass();
        gVar2.getClass();
        list2.getClass();
        return new k(str3, str4, z6, z7, lVar2, gVar2, list2, cVar2, z8, z9, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f29058a.equals(kVar.f29058a) && this.b.equals(kVar.b) && this.f29059c == kVar.f29059c && this.f29060d == kVar.f29060d && this.f29061e.equals(kVar.f29061e) && this.f29062f.equals(kVar.f29062f) && Intrinsics.e(this.f29063g, kVar.f29063g) && Intrinsics.e(this.f29064h, kVar.f29064h) && this.f29065i == kVar.f29065i && this.f29066j == kVar.f29066j && this.f29067k == kVar.f29067k;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(w.c((this.f29061e.hashCode() + w.c(w.c(w.b(this.f29058a.hashCode() * 31, 31, this.b), 31, this.f29059c), 31, this.f29060d)) * 31, 31, this.f29062f.f29054a), 31, this.f29063g);
        in.swiggy.address.ui.map.data.c cVar = this.f29064h;
        return Boolean.hashCode(this.f29067k) + w.c(w.c((iD + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.f29065i), 31, this.f29066j);
    }

    public final String toString() {
        StringBuilder sbW = w.w("InfoCardState(title=", this.f29058a, ", completeAddress=", this.b, ", showFullShimmer=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29059c, ", showSubtitleShimmer=", this.f29060d, ", locationNudgeState=");
        sbW.append(this.f29061e);
        sbW.append(", confirmLocationCtaState=");
        sbW.append(this.f29062f);
        sbW.append(", towers=");
        sbW.append(this.f29063g);
        sbW.append(", selectedTower=");
        sbW.append(this.f29064h);
        sbW.append(", selectFromMapEnabled=");
        com.airbnb.lottie.compose.a.A(sbW, this.f29065i, ", inSelectFromMapMode=", this.f29066j, ", mapLabelSelect=");
        return w.q(sbW, this.f29067k, ")");
    }
}
