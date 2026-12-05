package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TrainOrderDetailsData;", "Ljava/io/Serializable;", "", "iconId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "c", "subtitle", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TrainOrderDetailsData implements Serializable {

    @SerializedName("icon_id")
    @NotNull
    private final String iconId;

    @SerializedName("subtitle")
    @NotNull
    private final String subtitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public TrainOrderDetailsData(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.iconId = str;
        this.title = str2;
        this.subtitle = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getIconId() {
        return this.iconId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrainOrderDetailsData)) {
            return false;
        }
        TrainOrderDetailsData trainOrderDetailsData = (TrainOrderDetailsData) obj;
        return Intrinsics.e(this.iconId, trainOrderDetailsData.iconId) && Intrinsics.e(this.title, trainOrderDetailsData.title) && Intrinsics.e(this.subtitle, trainOrderDetailsData.subtitle);
    }

    public final int hashCode() {
        return this.subtitle.hashCode() + w.b(this.iconId.hashCode() * 31, 31, this.title);
    }

    public final String toString() {
        String str = this.iconId;
        String str2 = this.title;
        return androidx.camera.camera2.internal.l.v(w.w("TrainOrderDetailsData(iconId=", str, ", title=", str2, ", subtitle="), this.subtitle, ")");
    }
}
