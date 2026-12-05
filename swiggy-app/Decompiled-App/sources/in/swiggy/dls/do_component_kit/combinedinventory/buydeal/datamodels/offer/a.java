package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer;

import defpackage.w;
import in.swiggy.android.dochatbot.viewmodels.f;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82569a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CtaType f82570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f82571d;

    public a(String str, String str2, CtaType ctaType, f fVar) {
        ctaType.getClass();
        this.f82569a = str;
        this.b = str2;
        this.f82570c = ctaType;
        this.f82571d = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f82569a.equals(aVar.f82569a) && this.b.equals(aVar.b) && this.f82570c == aVar.f82570c && this.f82571d == aVar.f82571d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82571d.hashCode() + ((this.f82570c.hashCode() + w.b(this.f82569a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CTA(text=", this.f82569a, ", link=", this.b, ", ctaType=");
        sbW.append(this.f82570c);
        sbW.append(", onClick=");
        sbW.append(this.f82571d);
        sbW.append(")");
        return sbW.toString();
    }
}
