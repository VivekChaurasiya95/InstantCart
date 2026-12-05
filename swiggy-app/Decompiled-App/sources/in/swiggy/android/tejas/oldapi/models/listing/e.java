package in.swiggy.android.tejas.oldapi.models.listing;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001a\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/listing/e;", "", "", PayU3DS2Constants.KEY, "Ljava/lang/String;", "f", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "g", "", "mSelected", "I", "getMSelected", "()I", "j", "(I)V", "mVisible", "getMVisible", "", "defaultSelection", "Z", "e", "()Z", "openSort", "getOpenSort", "openSortLabel", "getOpenSortLabel", "icon", "getIcon", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {
    private static final int INVISIBLE = 0;
    private static final int UNSELECTED = 0;

    @SerializedName("defaultSelection")
    private final boolean defaultSelection;

    @SerializedName("icon")
    @NotNull
    private final String icon;

    @SerializedName(PayU3DS2Constants.KEY)
    @NotNull
    private final String key;

    @SerializedName("selected")
    private int mSelected;

    @SerializedName("visible")
    private final int mVisible;

    @SerializedName("openSort")
    private final boolean openSort;

    @SerializedName("openSortLabel")
    @NotNull
    private final String openSortLabel;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);
    private static final int SELECTED = 1;
    private static final int VISIBLE = 1;

    public e(String str, String str2, String str3, boolean z, String str4, int i2, int i3, boolean z2) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.key = str;
        this.title = str2;
        this.mSelected = i2;
        this.mVisible = i3;
        this.defaultSelection = z;
        this.openSort = z2;
        this.openSortLabel = str3;
        this.icon = str4;
    }

    public static e d(e eVar) {
        String str = eVar.key;
        String str2 = eVar.title;
        int i2 = eVar.mSelected;
        int i3 = eVar.mVisible;
        boolean z = eVar.defaultSelection;
        boolean z2 = eVar.openSort;
        String str3 = eVar.openSortLabel;
        String str4 = eVar.icon;
        eVar.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new e(str, str2, str3, z, str4, i2, i3, z2);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getDefaultSelection() {
        return this.defaultSelection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.key, eVar.key) && Intrinsics.e(this.title, eVar.title) && this.mSelected == eVar.mSelected && this.mVisible == eVar.mVisible && this.defaultSelection == eVar.defaultSelection && this.openSort == eVar.openSort && Intrinsics.e(this.openSortLabel, eVar.openSortLabel) && Intrinsics.e(this.icon, eVar.icon);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean h() {
        return this.mSelected == SELECTED;
    }

    public final int hashCode() {
        return this.icon.hashCode() + w.b(w.c(w.c(l.b(this.mVisible, l.b(this.mSelected, w.b(this.key.hashCode() * 31, 31, this.title), 31), 31), 31, this.defaultSelection), 31, this.openSort), 31, this.openSortLabel);
    }

    public final boolean i() {
        return this.mVisible == VISIBLE;
    }

    public final void j(int i2) {
        this.mSelected = i2;
    }

    public final String toString() {
        String str = this.key;
        String str2 = this.title;
        int i2 = this.mSelected;
        int i3 = this.mVisible;
        boolean z = this.defaultSelection;
        boolean z2 = this.openSort;
        String str3 = this.openSortLabel;
        String str4 = this.icon;
        StringBuilder sbW = w.w("SortOption(key=", str, ", title=", str2, ", mSelected=");
        l.B(i2, i3, ", mVisible=", ", defaultSelection=", sbW);
        com.airbnb.lottie.compose.a.A(sbW, z, ", openSort=", z2, ", openSortLabel=");
        return l.w(sbW, str3, ", icon=", str4, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.oldapi.models.listing.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
