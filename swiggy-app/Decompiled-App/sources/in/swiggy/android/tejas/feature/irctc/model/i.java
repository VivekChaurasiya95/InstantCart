package in.swiggy.android.tejas.feature.irctc.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/model/i;", "", "", "isServiceable", "Z", "c", "()Z", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "subtitle", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("is_serviceable")
    private final boolean isServiceable;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public i(boolean z, String str, String str2) {
        this.isServiceable = z;
        this.title = str;
        this.subtitle = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsServiceable() {
        return this.isServiceable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.isServiceable == iVar.isServiceable && Intrinsics.e(this.title, iVar.title) && Intrinsics.e(this.subtitle, iVar.subtitle);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isServiceable) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subtitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.isServiceable;
        String str = this.title;
        return l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("IrctcStationServiceability(isServiceable=", ", title=", str, z, ", subtitle="), this.subtitle, ")");
    }
}
