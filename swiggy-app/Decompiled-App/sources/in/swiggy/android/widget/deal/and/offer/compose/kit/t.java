package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70155a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f70156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f70157d;

    public t(String str, String str2, ArrayList arrayList, o oVar) {
        str.getClass();
        str2.getClass();
        this.f70155a = str;
        this.b = str2;
        this.f70156c = arrayList;
        this.f70157d = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f70155a, tVar.f70155a) && Intrinsics.e(this.b, tVar.b) && this.f70156c.equals(tVar.f70156c) && Intrinsics.e(this.f70157d, tVar.f70157d);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f70156c, w.b(this.f70155a.hashCode() * 31, 31, this.b), 31);
        o oVar = this.f70157d;
        return iC + (oVar == null ? 0 : oVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("OfferTabUi(id=", this.f70155a, ", title=", this.b, ", offers=");
        sbW.append(this.f70156c);
        sbW.append(", dotIndicator=");
        sbW.append(this.f70157d);
        sbW.append(")");
        return sbW.toString();
    }
}
