package in.swiggy.android.tejas.feature.restaurant.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/restaurant/model/h;", "", "", "tab", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "mode", "a", "deeplink", "getDeeplink", "lastSelectedTab", "getLastSelectedTab", "lastSelectedDeeplink", "getLastSelectedDeeplink", "lastSelectedTabType", "getLastSelectedTabType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("deeplink")
    @NotNull
    private final String deeplink;

    @SerializedName("lastSelectedDeeplink")
    private final String lastSelectedDeeplink;

    @SerializedName("lastSelectedTab")
    private final String lastSelectedTab;

    @SerializedName("lastSelectedTabType")
    private final String lastSelectedTabType;

    @SerializedName("mode")
    @NotNull
    private final String mode;

    @SerializedName("tab")
    @NotNull
    private final String tab;

    public h(String str, String str2, String str3, String str4, String str5, String str6) {
        str2.getClass();
        this.tab = str;
        this.mode = str2;
        this.deeplink = str3;
        this.lastSelectedTab = str4;
        this.lastSelectedDeeplink = str5;
        this.lastSelectedTabType = str6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTab() {
        return this.tab;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.tab, hVar.tab) && Intrinsics.e(this.mode, hVar.mode) && Intrinsics.e(this.deeplink, hVar.deeplink) && Intrinsics.e(this.lastSelectedTab, hVar.lastSelectedTab) && Intrinsics.e(this.lastSelectedDeeplink, hVar.lastSelectedDeeplink) && Intrinsics.e(this.lastSelectedTabType, hVar.lastSelectedTabType);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.tab.hashCode() * 31, 31, this.mode), 31, this.deeplink);
        String str = this.lastSelectedTab;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastSelectedDeeplink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastSelectedTabType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.tab;
        String str2 = this.mode;
        String str3 = this.deeplink;
        String str4 = this.lastSelectedTab;
        String str5 = this.lastSelectedDeeplink;
        String str6 = this.lastSelectedTabType;
        StringBuilder sbW = w.w("SelectedBlPathwaysRequestBody(tab=", str, ", mode=", str2, ", deeplink=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", lastSelectedTab=", str4, ", lastSelectedDeeplink=");
        return androidx.camera.camera2.internal.l.w(sbW, str5, ", lastSelectedTabType=", str6, ")");
    }
}
