package in.swiggy.android.ondevicellm.food;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61130a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f61132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f61133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f61135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f61136h;

    public f(String str, Boolean bool, Integer num, String str2, String str3, Integer num2, String str4, List list) {
        list.getClass();
        this.f61130a = str;
        this.b = str2;
        this.f61131c = str3;
        this.f61132d = bool;
        this.f61133e = num;
        this.f61134f = str4;
        this.f61135g = list;
        this.f61136h = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f61130a.equals(fVar.f61130a) && this.b.equals(fVar.b) && Intrinsics.e(this.f61131c, fVar.f61131c) && Intrinsics.e(this.f61132d, fVar.f61132d) && Intrinsics.e(this.f61133e, fVar.f61133e) && Intrinsics.e(this.f61134f, fVar.f61134f) && Intrinsics.e(this.f61135g, fVar.f61135g) && Intrinsics.e(this.f61136h, fVar.f61136h);
    }

    public final int hashCode() {
        int iB = w.b(this.f61130a.hashCode() * 31, 31, this.b);
        String str = this.f61131c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f61132d;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f61133e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f61134f;
        int iD = l.d((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f61135g);
        Integer num2 = this.f61136h;
        return iD + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MenuItemCandidate(id=", this.f61130a, ", name=", this.b, ", category=");
        k.B(sbW, this.f61131c, ", isVeg=", this.f61132d, ", priceInRupees=");
        a1.y(this.f61133e, ", imageAssetId=", this.f61134f, ", tags=", sbW);
        sbW.append(this.f61135g);
        sbW.append(", popularityRank=");
        sbW.append(this.f61136h);
        sbW.append(")");
        return sbW.toString();
    }
}
