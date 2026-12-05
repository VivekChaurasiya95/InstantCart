package in.swiggy.android.tejas.feature.menu.outletselector.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantChain;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final List<RestaurantChain> outlets;
    private String requestId;
    private final int seeMoreThreshold;

    @NotNull
    private final String seeMoreTitle;

    @NotNull
    private final String title;
    private String widgetId;

    public a(int i2, String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.outlets = arrayList;
        this.title = str;
        this.seeMoreTitle = str2;
        this.seeMoreThreshold = i2;
        this.requestId = null;
        this.widgetId = null;
    }

    public final List a() {
        return this.outlets;
    }

    public final String b() {
        return this.requestId;
    }

    public final int c() {
        return this.seeMoreThreshold;
    }

    public final String d() {
        return this.seeMoreTitle;
    }

    public final String e() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.outlets, aVar.outlets) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.seeMoreTitle, aVar.seeMoreTitle) && this.seeMoreThreshold == aVar.seeMoreThreshold && Intrinsics.e(this.requestId, aVar.requestId) && Intrinsics.e(this.widgetId, aVar.widgetId);
    }

    public final String f() {
        return this.widgetId;
    }

    public final void g(String str) {
        this.requestId = str;
    }

    public final int hashCode() {
        int iB = l.b(this.seeMoreThreshold, w.b(w.b(this.outlets.hashCode() * 31, 31, this.title), 31, this.seeMoreTitle), 31);
        String str = this.requestId;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.widgetId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        List<RestaurantChain> list = this.outlets;
        String str = this.title;
        String str2 = this.seeMoreTitle;
        int i2 = this.seeMoreThreshold;
        String str3 = this.requestId;
        String str4 = this.widgetId;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("OutletSelectorEntity(outlets=", ", title=", str, list, ", seeMoreTitle=");
        androidx.compose.ui.unit.a.y(sbK, str2, ", seeMoreThreshold=", i2, ", requestId=");
        return l.w(sbK, str3, ", widgetId=", str4, ")");
    }
}
