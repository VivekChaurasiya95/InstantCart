package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/InActiveMeta;", "Ljava/io/Serializable;", "", "inactiveTitle", "Ljava/lang/String;", "inactiveSubtitle", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InActiveMeta implements Serializable {

    @SerializedName("subtitle")
    public final String inactiveSubtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    public final String inactiveTitle;

    public InActiveMeta(String str, String str2) {
        this.inactiveTitle = str;
        this.inactiveSubtitle = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InActiveMeta)) {
            return false;
        }
        InActiveMeta inActiveMeta = (InActiveMeta) obj;
        return Intrinsics.e(this.inactiveTitle, inActiveMeta.inactiveTitle) && Intrinsics.e(this.inactiveSubtitle, inActiveMeta.inactiveSubtitle);
    }

    public final int hashCode() {
        String str = this.inactiveTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.inactiveSubtitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("InActiveMeta(inactiveTitle=", this.inactiveTitle, ", inactiveSubtitle=", this.inactiveSubtitle, ")");
    }

    public InActiveMeta() {
        this(null, null);
    }
}
