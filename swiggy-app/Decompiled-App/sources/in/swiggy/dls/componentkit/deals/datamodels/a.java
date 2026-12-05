package in.swiggy.dls.componentkit.deals.datamodels;

import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80840a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CtaType f80841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f80842d;

    public a(String str, String str2, CtaType ctaType, Function0 function0) {
        ctaType.getClass();
        this.f80840a = str;
        this.b = str2;
        this.f80841c = ctaType;
        this.f80842d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80840a.equals(aVar.f80840a) && this.b.equals(aVar.b) && this.f80841c == aVar.f80841c && this.f80842d.equals(aVar.f80842d);
    }

    public final int hashCode() {
        return this.f80842d.hashCode() + ((this.f80841c.hashCode() + w.b(this.f80840a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CTA(text=", this.f80840a, ", link=", this.b, ", ctaType=");
        sbW.append(this.f80841c);
        sbW.append(", onClick=");
        sbW.append(this.f80842d);
        sbW.append(")");
        return sbW.toString();
    }
}
