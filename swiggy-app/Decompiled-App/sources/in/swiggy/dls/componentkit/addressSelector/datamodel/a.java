package in.swiggy.dls.componentkit.addressSelector.datamodel;

import defpackage.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f79936a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f79938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f79939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f79940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.a f79941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f79942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f79943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ThemeType f79944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.dineout.loyalty.a f79945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f79946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IconColor f79947m;
    public final boolean n;
    public final BusinessLineType o;
    public final int p;

    public a(b bVar, String str, String str2, n nVar, h hVar, Function0 function0, in.swiggy.android.dls.a aVar, o oVar, boolean z, ThemeType themeType, in.swiggy.dls.componentkit.dineout.loyalty.a aVar2, int i2, IconColor iconColor, boolean z2, BusinessLineType businessLineType, int i3) {
        themeType.getClass();
        businessLineType.getClass();
        this.f79936a = bVar;
        this.b = str;
        this.f79937c = str2;
        this.f79938d = nVar;
        this.f79939e = hVar;
        this.f79940f = function0;
        this.f79941g = aVar;
        this.f79942h = oVar;
        this.f79943i = z;
        this.f79944j = themeType;
        this.f79945k = aVar2;
        this.f79946l = i2;
        this.f79947m = iconColor;
        this.n = z2;
        this.o = businessLineType;
        this.p = i3;
    }

    public static a a(a aVar, h hVar, int i2) {
        b bVar = aVar.f79936a;
        String str = aVar.b;
        String str2 = aVar.f79937c;
        n nVar = (i2 & 8) != 0 ? aVar.f79938d : j.f79965a;
        h hVar2 = (i2 & 16) != 0 ? aVar.f79939e : hVar;
        Function0 function0 = aVar.f79940f;
        in.swiggy.android.dls.a aVar2 = aVar.f79941g;
        o oVar = aVar.f79942h;
        boolean z = aVar.f79943i;
        ThemeType themeType = aVar.f79944j;
        in.swiggy.dls.componentkit.dineout.loyalty.a aVar3 = aVar.f79945k;
        int i3 = aVar.f79946l;
        IconColor iconColor = aVar.f79947m;
        boolean z2 = aVar.n;
        BusinessLineType businessLineType = aVar.o;
        int i4 = aVar.p;
        aVar.getClass();
        hVar2.getClass();
        themeType.getClass();
        businessLineType.getClass();
        return new a(bVar, str, str2, nVar, hVar2, function0, aVar2, oVar, z, themeType, aVar3, i3, iconColor, z2, businessLineType, i4);
    }

    public final Function0 b() {
        return this.f79940f;
    }

    public final in.swiggy.android.dls.a c() {
        return this.f79941g;
    }

    public final int d() {
        return this.f79946l;
    }

    public final b e() {
        return this.f79936a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f79936a.equals(aVar.f79936a) && this.b.equals(aVar.b) && this.f79937c.equals(aVar.f79937c) && this.f79938d.equals(aVar.f79938d) && this.f79939e.equals(aVar.f79939e) && this.f79940f.equals(aVar.f79940f) && this.f79941g.equals(aVar.f79941g) && Intrinsics.e(this.f79942h, aVar.f79942h) && this.f79943i == aVar.f79943i && this.f79944j == aVar.f79944j && Intrinsics.e(this.f79945k, aVar.f79945k) && this.f79946l == aVar.f79946l && this.f79947m == aVar.f79947m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p;
    }

    public final IconColor f() {
        return this.f79947m;
    }

    public final h g() {
        return this.f79939e;
    }

    public final int h() {
        return this.p;
    }

    public final int hashCode() {
        int iHashCode = (this.f79941g.hashCode() + androidx.activity.a.e(this.f79940f, (this.f79939e.hashCode() + ((this.f79938d.hashCode() + w.b(w.b(this.f79936a.f79948a.hashCode() * 31, 31, this.b), 31, this.f79937c)) * 31)) * 31, 31)) * 31;
        o oVar = this.f79942h;
        int iHashCode2 = (this.f79944j.hashCode() + w.c((iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31, 31, this.f79943i)) * 31;
        in.swiggy.dls.componentkit.dineout.loyalty.a aVar = this.f79945k;
        int iB = androidx.camera.camera2.internal.l.b(this.f79946l, (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31, 31);
        IconColor iconColor = this.f79947m;
        return Integer.hashCode(this.p) + ((this.o.hashCode() + w.c((iB + (iconColor != null ? iconColor.hashCode() : 0)) * 31, 31, this.n)) * 31);
    }

    public final String i() {
        return this.f79937c;
    }

    public final n j() {
        return this.f79938d;
    }

    public final ThemeType k() {
        return this.f79944j;
    }

    public final String l() {
        return this.b;
    }

    public final o m() {
        return this.f79942h;
    }

    public final boolean n() {
        return this.f79943i;
    }

    public final boolean o() {
        return this.n;
    }

    public final String toString() {
        return "AddressSelectorDataModel(iconInfo=" + this.f79936a + ", title=" + this.b + ", subtitle=" + this.f79937c + ", swiggyOneInfo=" + this.f79938d + ", profileInfo=" + this.f79939e + ", clickListener=" + this.f79940f + ", componentAccessibilityInfo=" + this.f79941g + ", toolBarInfo=" + this.f79942h + ", isLoading=" + this.f79943i + ", themeType=" + this.f79944j + ", loyaltyAnimationManager=" + this.f79945k + ", defaultColor=" + this.f79946l + ", iconTintColor=" + this.f79947m + ", isProfileIconTinted=" + this.n + ", businessLine=" + this.o + ", slaDimensions=" + this.p + ")";
    }
}
