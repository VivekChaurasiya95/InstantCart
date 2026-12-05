package in.swiggy.dls.componentkit.restaurantcollection;

import defpackage.w;
import in.swiggy.android.dls.u;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81812a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f81813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f81814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f81815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.c f81819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f81820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f81821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f81822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f81823m;

    public e(String str, String str2, e0 e0Var, u uVar, d0 d0Var, String str3, String str4, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.c cVar, boolean z, b bVar, LinkedHashMap linkedHashMap, boolean z2) {
        str.getClass();
        this.f81812a = str;
        this.b = str2;
        this.f81813c = e0Var;
        this.f81814d = uVar;
        this.f81815e = d0Var;
        this.f81816f = str3;
        this.f81817g = str4;
        this.f81818h = eVar;
        this.f81819i = cVar;
        this.f81820j = z;
        this.f81821k = bVar;
        this.f81822l = linkedHashMap;
        this.f81823m = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f81812a, eVar.f81812a) && this.b.equals(eVar.b) && this.f81813c.equals(eVar.f81813c) && this.f81814d.equals(eVar.f81814d) && this.f81815e.equals(eVar.f81815e) && this.f81816f.equals(eVar.f81816f) && this.f81817g.equals(eVar.f81817g) && Intrinsics.e(this.f81818h, eVar.f81818h) && this.f81819i.equals(eVar.f81819i) && this.f81820j == eVar.f81820j && Intrinsics.e(this.f81821k, eVar.f81821k) && this.f81822l.equals(eVar.f81822l) && this.f81823m == eVar.f81823m;
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f81815e.hashCode() + ((this.f81814d.hashCode() + ((this.f81813c.hashCode() + w.b(this.f81812a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31, 31, this.f81816f), 31, this.f81817g);
        in.swiggy.android.dls.imageloading.e eVar = this.f81818h;
        int iC = w.c((this.f81819i.hashCode() + ((iB + (eVar == null ? 0 : eVar.hashCode())) * 31)) * 31, 31, this.f81820j);
        b bVar = this.f81821k;
        return Boolean.hashCode(this.f81823m) + ((this.f81822l.hashCode() + ((iC + (bVar != null ? bVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestaurantCollectionDataModel(title=", this.f81812a, ", description=", this.b, ", subtext1=");
        sbW.append(this.f81813c);
        sbW.append(", subtext2=");
        sbW.append(this.f81814d);
        sbW.append(", slaInfo=");
        sbW.append(this.f81815e);
        sbW.append(", accessibilityLabel=");
        sbW.append(this.f81816f);
        sbW.append(", accessibilityCtaLabel=");
        sbW.append(this.f81817g);
        sbW.append(", imageData=");
        sbW.append(this.f81818h);
        sbW.append(", favoriteInfo=");
        sbW.append(this.f81819i);
        sbW.append(", isFoodDegradationEnabled=");
        sbW.append(this.f81820j);
        sbW.append(", rxCollectionVariant=");
        sbW.append(this.f81821k);
        sbW.append(", xpMetaData=");
        sbW.append(this.f81822l);
        sbW.append(", showFavoriteIcon=");
        return w.q(sbW, this.f81823m, ")");
    }
}
