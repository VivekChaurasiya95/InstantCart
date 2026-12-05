package in.swiggy.android.track.v4.data.trackactions.model;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66753a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f66755d;

    public a(ArrayList arrayList, String str, String str2, c cVar) {
        this.f66753a = arrayList;
        this.b = str;
        this.f66754c = str2;
        this.f66755d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f66753a.equals(aVar.f66753a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66754c, aVar.f66754c) && Intrinsics.e(this.f66755d, aVar.f66755d);
    }

    public final int hashCode() {
        int iHashCode = this.f66753a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66754c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        c cVar = this.f66755d;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "BillingDetailsData(lineItems=" + this.f66753a + ", footerText=" + this.b + ", footerTextColor=" + this.f66754c + ", footerGradient=" + this.f66755d + ")";
    }
}
