package in.swiggy.android.ondevicellm.food;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f61148a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f61149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f61150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DietaryPreference f61151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61154h;

    public j(List list, List list2, List list3, EmptyList emptyList, DietaryPreference dietaryPreference, String str, String str2, String str3) {
        list.getClass();
        list2.getClass();
        emptyList.getClass();
        dietaryPreference.getClass();
        this.f61148a = list;
        this.b = list2;
        this.f61149c = list3;
        this.f61150d = emptyList;
        this.f61151e = dietaryPreference;
        this.f61152f = str;
        this.f61153g = str2;
        this.f61154h = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f61148a, jVar.f61148a) && Intrinsics.e(this.b, jVar.b) && this.f61149c.equals(jVar.f61149c) && Intrinsics.e(this.f61150d, jVar.f61150d) && this.f61151e == jVar.f61151e && Intrinsics.e(this.f61152f, jVar.f61152f) && this.f61153g.equals(jVar.f61153g) && Intrinsics.e(this.f61154h, jVar.f61154h);
    }

    public final int hashCode() {
        int iHashCode = (this.f61151e.hashCode() + l.d(l.d(l.d(this.f61148a.hashCode() * 31, 31, this.b), 31, this.f61149c), 31, this.f61150d)) * 31;
        String str = this.f61152f;
        int iB = w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f61153g);
        String str2 = this.f61154h;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = k.n(this.f61148a, this.b, "UserFoodProfile(recentlyOrdered=", ", favouriteCuisines=", ", favouriteDishes=");
        com.google.android.gms.internal.ads.a.y(sbN, this.f61149c, ", itemsInCart=", this.f61150d, ", dietaryPreference=");
        sbN.append(this.f61151e);
        sbN.append(", spicePreference=");
        sbN.append(this.f61152f);
        sbN.append(", timeOfDay=");
        return l.w(sbN, this.f61153g, ", extraContext=", this.f61154h, ")");
    }
}
