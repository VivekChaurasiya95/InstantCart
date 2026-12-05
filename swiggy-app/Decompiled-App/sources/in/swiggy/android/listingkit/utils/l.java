package in.swiggy.android.listingkit.utils;

import defpackage.w;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55486a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55488d;

    public l(String str, String str2, String str3, String str4) {
        this.f55486a = str;
        this.b = str2;
        this.f55487c = str3;
        this.f55488d = str4;
    }

    public final MapBuilder a() {
        MapBuilder mapBuilder = new MapBuilder();
        String str = this.f55486a;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                if (str.equals("null")) {
                    str = "-";
                }
                mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str);
            }
        }
        String str2 = this.b;
        if (str2 != null) {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                if (str2.equals("null")) {
                    str2 = "-";
                }
                mapBuilder.put("collection_id", str2);
            }
        }
        String str3 = this.f55487c;
        if (str3 != null) {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                if (str3.equals("null")) {
                    str3 = "-";
                }
                mapBuilder.put("screen_name", str3);
            }
        }
        String str4 = this.f55488d;
        if (str4 != null) {
            String str5 = StringsKt.T(str4) ? null : str4;
            if (str5 != null) {
                mapBuilder.put("layout_id", str5.equals("null") ? "-" : str5);
            }
        }
        return mapBuilder.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f55486a, lVar.f55486a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f55487c, lVar.f55487c) && Intrinsics.e(this.f55488d, lVar.f55488d);
    }

    public final int hashCode() {
        String str = this.f55486a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f55487c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f55488d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(w.w("WidgetAlertContext(widgetId=", this.f55486a, ", collectionId=", this.b, ", screenName="), this.f55487c, ", layoutId=", this.f55488d, ")");
    }
}
