package in.swiggy.android.searchlandingkit.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f63794a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f63797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Date f63798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f63799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f63800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f63801i;

    public a(Integer num, String str, String str2, String str3, String str4, Date date, String str5, Integer num2, String str6, int i2) {
        num = (i2 & 1) != 0 ? null : num;
        str5 = (i2 & 64) != 0 ? null : str5;
        num2 = (i2 & 128) != 0 ? null : num2;
        str6 = (i2 & 256) != 0 ? null : str6;
        str.getClass();
        str2.getClass();
        str3.getClass();
        date.getClass();
        this.f63794a = num;
        this.b = str;
        this.f63795c = str2;
        this.f63796d = str3;
        this.f63797e = str4;
        this.f63798f = date;
        this.f63799g = str5;
        this.f63800h = num2;
        this.f63801i = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f63794a, aVar.f63794a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f63795c, aVar.f63795c) && Intrinsics.e(this.f63796d, aVar.f63796d) && Intrinsics.e(this.f63797e, aVar.f63797e) && Intrinsics.e(this.f63798f, aVar.f63798f) && Intrinsics.e(this.f63799g, aVar.f63799g) && Intrinsics.e(this.f63800h, aVar.f63800h) && Intrinsics.e(this.f63801i, aVar.f63801i);
    }

    public final int hashCode() {
        Integer num = this.f63794a;
        int iB = w.b(w.b(w.b((num == null ? 0 : num.hashCode()) * 31, 31, this.b), 31, this.f63795c), 31, this.f63796d);
        String str = this.f63797e;
        int iHashCode = (this.f63798f.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.f63799g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f63800h;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.f63801i;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecentSearchItem(id=");
        sb.append(this.f63794a);
        sb.append(", queryString=");
        sb.append(this.b);
        sb.append(", restaurantId=");
        androidx.compose.ui.unit.a.z(sb, this.f63795c, ", businessLineId=", this.f63796d, ", deeplink=");
        sb.append(this.f63797e);
        sb.append(", modifiedAt=");
        sb.append(this.f63798f);
        sb.append(", iconId=");
        androidx.activity.a.y(this.f63800h, this.f63799g, ", maxCharLimit=", ", imageId=", sb);
        return l.v(sb, this.f63801i, ")");
    }
}
