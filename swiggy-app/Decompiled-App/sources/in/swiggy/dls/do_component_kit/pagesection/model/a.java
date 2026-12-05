package in.swiggy.dls.do_component_kit.pagesection.model;

import defpackage.w;
import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83187a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f83188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f83190e;

    public a(String str, String str2, k kVar, String str3, c cVar) {
        str.getClass();
        str2.getClass();
        this.f83187a = str;
        this.b = str2;
        this.f83188c = kVar;
        this.f83189d = str3;
        this.f83190e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f83187a, aVar.f83187a) && Intrinsics.e(this.b, aVar.b) && this.f83188c.equals(aVar.f83188c) && Intrinsics.e(this.f83189d, aVar.f83189d) && this.f83190e.equals(aVar.f83190e);
    }

    public final int hashCode() {
        int iHashCode = (this.f83188c.hashCode() + w.b(this.f83187a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.f83189d;
        return this.f83190e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NavTabData(id=", this.f83187a, ", title=", this.b, ", tabStyle=");
        sbW.append(this.f83188c);
        sbW.append(", ctaLink=");
        sbW.append(this.f83189d);
        sbW.append(", onTabClick=");
        sbW.append(this.f83190e);
        sbW.append(")");
        return sbW.toString();
    }
}
