package in.swiggy.android.tejas.feature.listing.collection.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final String collectionId;
    private final String imageId;
    private final String subtitle;

    @NotNull
    private final String theme;

    @NotNull
    private final String title;

    @NotNull
    private final String widgetId;

    public e(String str, String str2, String str3, String str4, String str5, String str6) {
        str5.getClass();
        str6.getClass();
        this.title = str;
        this.subtitle = str2;
        this.imageId = str3;
        this.collectionId = str4;
        this.theme = str5;
        this.widgetId = str6;
    }

    public final String a() {
        return this.collectionId;
    }

    public final String b() {
        return this.imageId;
    }

    public final String c() {
        return this.subtitle;
    }

    public final String d() {
        return this.theme;
    }

    public final String e() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.title, eVar.title) && Intrinsics.e(this.subtitle, eVar.subtitle) && Intrinsics.e(this.imageId, eVar.imageId) && Intrinsics.e(this.collectionId, eVar.collectionId) && Intrinsics.e(this.theme, eVar.theme) && Intrinsics.e(this.widgetId, eVar.widgetId);
    }

    public final String f() {
        return this.widgetId;
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.collectionId;
        return this.widgetId.hashCode() + w.b((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.theme);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.imageId;
        String str4 = this.collectionId;
        String str5 = this.theme;
        String str6 = this.widgetId;
        StringBuilder sbW = w.w("RestaurantCollectionHeader(title=", str, ", subtitle=", str2, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", collectionId=", str4, ", theme=");
        return l.w(sbW, str5, ", widgetId=", str6, ")");
    }
}
