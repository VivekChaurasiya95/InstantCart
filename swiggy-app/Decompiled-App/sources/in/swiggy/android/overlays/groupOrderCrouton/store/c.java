package in.swiggy.android.overlays.groupOrderCrouton.store;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61360a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f61364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CTA f61366h;

    public c(String str, String str2, String str3, String str4, String str5, Integer num, String str6, CTA cta) {
        this.f61360a = str;
        this.b = str2;
        this.f61361c = str3;
        this.f61362d = str4;
        this.f61363e = str5;
        this.f61364f = num;
        this.f61365g = str6;
        this.f61366h = cta;
    }

    public final CTA a() {
        return this.f61366h;
    }

    public final String b() {
        return this.f61363e;
    }

    public final String c() {
        return this.f61362d;
    }

    public final Integer d() {
        return this.f61364f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f61360a, cVar.f61360a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f61361c, cVar.f61361c) && Intrinsics.e(this.f61362d, cVar.f61362d) && Intrinsics.e(this.f61363e, cVar.f61363e) && this.f61364f.equals(cVar.f61364f) && Intrinsics.e(this.f61365g, cVar.f61365g) && this.f61366h.equals(cVar.f61366h);
    }

    public final int hashCode() {
        String str = this.f61360a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f61361c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f61362d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f61363e;
        int iD = h.d(this.f61364f, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f61365g;
        return this.f61366h.hashCode() + ((iD + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("GroupOrderCrouton(title=", this.f61360a, ", subtitle=", this.b, ", restaurantImage=");
        androidx.compose.ui.unit.a.z(sbW, this.f61361c, ", restaurantId=", this.f61362d, ", groupCartId=");
        androidx.activity.a.y(this.f61364f, this.f61363e, ", statusCode=", ", statusMessage=", sbW);
        sbW.append(this.f61365g);
        sbW.append(", cta=");
        sbW.append(this.f61366h);
        sbW.append(")");
        return sbW.toString();
    }
}
