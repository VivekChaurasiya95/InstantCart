package in.swiggy.android.tejas.feature.order.history.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/order/history/model/d;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/order/history/model/c;", "button", "Lin/swiggy/android/tejas/feature/order/history/model/c;", "a", "()Lin/swiggy/android/tejas/feature/order/history/model/c;", "", "isRated", "Z", "c", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title = null;

    @SerializedName("button")
    private final c button = null;

    @SerializedName("is_rated")
    private final boolean isRated = false;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsRated() {
        return this.isRated;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.title, dVar.title) && Intrinsics.e(this.button, dVar.button) && this.isRated == dVar.isRated;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        c cVar = this.button;
        return Boolean.hashCode(this.isRated) + ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.title;
        c cVar = this.button;
        boolean z = this.isRated;
        StringBuilder sb = new StringBuilder("IMShareRatingInfo(title=");
        sb.append(str);
        sb.append(", button=");
        sb.append(cVar);
        sb.append(", isRated=");
        return w.q(sb, z, ")");
    }
}
