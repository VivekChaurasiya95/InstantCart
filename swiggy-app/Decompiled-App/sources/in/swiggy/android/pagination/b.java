package in.swiggy.android.pagination;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f61601a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61603d;

    public b(String str, String str2, String str3, Integer num) {
        this.f61601a = num;
        this.b = str;
        this.f61602c = str2;
        this.f61603d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61601a.equals(bVar.f61601a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f61602c, bVar.f61602c) && Intrinsics.e(this.f61603d, bVar.f61603d);
    }

    public final int hashCode() {
        int iHashCode = this.f61601a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61602c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f61603d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstamartPaginationParams(layoutId=");
        sb.append(this.f61601a);
        sb.append(", primaryStoreId=");
        sb.append(this.b);
        sb.append(", secondaryStoreId=");
        return l.w(sb, this.f61602c, ", metaInfo=", this.f61603d, ")");
    }
}
