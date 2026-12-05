package in.swiggy.android.tejas.commons.listing.navigation.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/navigation/model/TabBadge;", "", "iconUrl", "", "selectedBgColor", "unselectedBgColor", "selectedIconColor", "unselectedIconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "getSelectedBgColor", "getUnselectedBgColor", "getSelectedIconColor", "getUnselectedIconColor", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TabBadge {
    private final String iconUrl;
    private final String selectedBgColor;
    private final String selectedIconColor;
    private final String unselectedBgColor;
    private final String unselectedIconColor;

    public /* synthetic */ TabBadge(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ TabBadge copy$default(TabBadge tabBadge, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tabBadge.iconUrl;
        }
        if ((i2 & 2) != 0) {
            str2 = tabBadge.selectedBgColor;
        }
        if ((i2 & 4) != 0) {
            str3 = tabBadge.unselectedBgColor;
        }
        if ((i2 & 8) != 0) {
            str4 = tabBadge.selectedIconColor;
        }
        if ((i2 & 16) != 0) {
            str5 = tabBadge.unselectedIconColor;
        }
        String str6 = str5;
        String str7 = str3;
        return tabBadge.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelectedBgColor() {
        return this.selectedBgColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUnselectedBgColor() {
        return this.unselectedBgColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectedIconColor() {
        return this.selectedIconColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnselectedIconColor() {
        return this.unselectedIconColor;
    }

    @NotNull
    public final TabBadge copy(String iconUrl, String selectedBgColor, String unselectedBgColor, String selectedIconColor, String unselectedIconColor) {
        return new TabBadge(iconUrl, selectedBgColor, unselectedBgColor, selectedIconColor, unselectedIconColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabBadge)) {
            return false;
        }
        TabBadge tabBadge = (TabBadge) other;
        return Intrinsics.e(this.iconUrl, tabBadge.iconUrl) && Intrinsics.e(this.selectedBgColor, tabBadge.selectedBgColor) && Intrinsics.e(this.unselectedBgColor, tabBadge.unselectedBgColor) && Intrinsics.e(this.selectedIconColor, tabBadge.selectedIconColor) && Intrinsics.e(this.unselectedIconColor, tabBadge.unselectedIconColor);
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getSelectedBgColor() {
        return this.selectedBgColor;
    }

    public final String getSelectedIconColor() {
        return this.selectedIconColor;
    }

    public final String getUnselectedBgColor() {
        return this.unselectedBgColor;
    }

    public final String getUnselectedIconColor() {
        return this.unselectedIconColor;
    }

    public int hashCode() {
        String str = this.iconUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectedBgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unselectedBgColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectedIconColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.unselectedIconColor;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.iconUrl;
        String str2 = this.selectedBgColor;
        String str3 = this.unselectedBgColor;
        String str4 = this.selectedIconColor;
        String str5 = this.unselectedIconColor;
        StringBuilder sbW = w.w("TabBadge(iconUrl=", str, ", selectedBgColor=", str2, ", unselectedBgColor=");
        a.z(sbW, str3, ", selectedIconColor=", str4, ", unselectedIconColor=");
        return l.v(sbW, str5, ")");
    }

    public TabBadge(String str, String str2, String str3, String str4, String str5) {
        this.iconUrl = str;
        this.selectedBgColor = str2;
        this.unselectedBgColor = str3;
        this.selectedIconColor = str4;
        this.unselectedIconColor = str5;
    }

    public TabBadge() {
        this(null, null, null, null, null, 31, null);
    }
}
