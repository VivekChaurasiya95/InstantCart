package in.swiggy.android.imCart.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52392a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.collection.compose.b f52394d;

    public a(String str, String str2, String str3, in.swiggy.android.feature.collection.compose.b bVar) {
        str2.getClass();
        this.f52392a = str;
        this.b = str2;
        this.f52393c = str3;
        this.f52394d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f52392a.equals(aVar.f52392a) && Intrinsics.e(this.b, aVar.b) && this.f52393c.equals(aVar.f52393c) && this.f52394d == aVar.f52394d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f52394d.hashCode() + w.b(w.b(this.f52392a.hashCode() * 31, 31, this.b), 31, this.f52393c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BxGyNavigationRequest(offerId=", this.f52392a, ", spinId=", this.b, ", ctaLink=");
        sbW.append(this.f52393c);
        sbW.append(", navigate=");
        sbW.append(this.f52394d);
        sbW.append(")");
        return sbW.toString();
    }
}
