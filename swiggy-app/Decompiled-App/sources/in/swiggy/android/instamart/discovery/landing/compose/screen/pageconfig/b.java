package in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig;

import in.swiggy.android.tejas.im.configs.i;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f53856a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f53858d;

    public b(a aVar, i iVar, String str, ArrayList arrayList) {
        this.f53856a = aVar;
        this.b = iVar;
        this.f53857c = str;
        this.f53858d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f53856a, bVar.f53856a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f53857c, bVar.f53857c) && this.f53858d.equals(bVar.f53858d);
    }

    public final int hashCode() {
        a aVar = this.f53856a;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        i iVar = this.b;
        int iHashCode2 = (iHashCode + (iVar == null ? 0 : iVar.hashCode())) * 31;
        String str = this.f53857c;
        return this.f53858d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "InstamartDiscoveryLandingPageConfig(header=" + this.f53856a + ", instamartPageConfig=" + this.b + ", themeBackgroundColor=" + this.f53857c + ", additionalConfigs=" + this.f53858d + ")";
    }
}
