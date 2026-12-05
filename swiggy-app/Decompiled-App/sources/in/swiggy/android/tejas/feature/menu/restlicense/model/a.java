package in.swiggy.android.tejas.feature.menu.restlicense.model;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String disclaimer;
    private final String imageId;
    private final List<String> textList;
    private final String type;

    public a(String str, String str2, String str3, List list) {
        this.type = str;
        this.imageId = str2;
        this.disclaimer = str3;
        this.textList = list;
    }

    public final String a() {
        return this.disclaimer;
    }

    public final String b() {
        return this.imageId;
    }

    public final List c() {
        return this.textList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.type, aVar.type) && Intrinsics.e(this.imageId, aVar.imageId) && Intrinsics.e(this.disclaimer, aVar.disclaimer) && Intrinsics.e(this.textList, aVar.textList);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disclaimer;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.textList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.imageId;
        return h.q(w.w("RestaurantLicenseInfo(type=", str, ", imageId=", str2, ", disclaimer="), this.disclaimer, ", textList=", this.textList, ")");
    }

    public a() {
        this(null, null, null, EmptyList.f87280a);
    }
}
