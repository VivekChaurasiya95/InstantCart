package in.swiggy.android.instamart_widgets_kit.searchresults.nofilter;

import defpackage.w;
import in.swiggy.android.searchresults.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55048a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f55049c;

    public a(String str, String str2, q qVar) {
        str.getClass();
        str2.getClass();
        this.f55048a = str;
        this.b = str2;
        this.f55049c = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f55048a, aVar.f55048a) && Intrinsics.e(this.b, aVar.b) && this.f55049c == aVar.f55049c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f55049c.hashCode() + w.b(this.f55048a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SearchNoFilterItemsState(title=", this.f55048a, ", subTitle=", this.b, ", parentData=");
        sbW.append(this.f55049c);
        sbW.append(")");
        return sbW.toString();
    }
}
