package in.swiggy.android.tejas.im.headerwidget;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String headerColor;

    @NotNull
    private final String itemHeader;

    @NotNull
    private final List<String> itemSubtitles;
    private final String subtitleColor;
    private final String subtitleIconAssetId;

    public a(String str, String str2, String str3, List list, String str4) {
        str.getClass();
        list.getClass();
        this.itemHeader = str;
        this.headerColor = str2;
        this.itemSubtitles = list;
        this.subtitleColor = str3;
        this.subtitleIconAssetId = str4;
    }

    public final String a() {
        return this.headerColor;
    }

    public final String b() {
        return this.itemHeader;
    }

    public final List c() {
        return this.itemSubtitles;
    }

    public final String d() {
        return this.subtitleColor;
    }

    public final String e() {
        return this.subtitleIconAssetId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.itemHeader, aVar.itemHeader) && Intrinsics.e(this.headerColor, aVar.headerColor) && Intrinsics.e(this.itemSubtitles, aVar.itemSubtitles) && Intrinsics.e(this.subtitleColor, aVar.subtitleColor) && Intrinsics.e(this.subtitleIconAssetId, aVar.subtitleIconAssetId);
    }

    public final int hashCode() {
        int iHashCode = this.itemHeader.hashCode() * 31;
        String str = this.headerColor;
        int iD = l.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.itemSubtitles);
        String str2 = this.subtitleColor;
        int iHashCode2 = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitleIconAssetId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.itemHeader;
        String str2 = this.headerColor;
        List<String> list = this.itemSubtitles;
        String str3 = this.subtitleColor;
        String str4 = this.subtitleIconAssetId;
        StringBuilder sbW = w.w("HeaderWidgetData(itemHeader=", str, ", headerColor=", str2, ", itemSubtitles=");
        androidx.activity.a.B(sbW, list, ", subtitleColor=", str3, ", subtitleIconAssetId=");
        return l.v(sbW, str4, ")");
    }
}
