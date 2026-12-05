package in.swiggy.android.tejas.feature.menu.vegfilter.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final String icon;
    private final String text;
    private final String title;

    public e(String str, String str2, String str3) {
        this.icon = str;
        this.title = str2;
        this.text = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.icon, eVar.icon) && Intrinsics.e(this.title, eVar.title) && Intrinsics.e(this.text, eVar.text);
    }

    public final int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.icon;
        String str2 = this.title;
        return l.v(w.w("RestaurantAttributeDescription(icon=", str, ", title=", str2, ", text="), this.text, ")");
    }
}
