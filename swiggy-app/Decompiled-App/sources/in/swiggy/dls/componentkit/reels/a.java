package in.swiggy.dls.componentkit.reels;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81669a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.payment.utility.placeorder.e f81671d;

    public a(String str, String str2, String str3, in.swiggy.android.payment.utility.placeorder.e eVar) {
        str.getClass();
        str3.getClass();
        this.f81669a = str;
        this.b = str2;
        this.f81670c = str3;
        this.f81671d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f81669a, aVar.f81669a) && this.b.equals(aVar.b) && Intrinsics.e(this.f81670c, aVar.f81670c) && this.f81671d == aVar.f81671d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f81671d.hashCode() + w.b(w.b(this.f81669a.hashCode() * 31, 31, this.b), 31, this.f81670c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Offer(text=", this.f81669a, ", ctaText=", this.b, ", uniqueId=");
        sbW.append(this.f81670c);
        sbW.append(", onCtaClick=");
        sbW.append(this.f81671d);
        sbW.append(")");
        return sbW.toString();
    }
}
