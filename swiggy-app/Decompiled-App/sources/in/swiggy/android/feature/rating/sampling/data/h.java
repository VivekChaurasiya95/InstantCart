package in.swiggy.android.feature.rating.sampling.data;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/feature/rating/sampling/data/h;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "heading", "getDescription", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "Lin/swiggy/android/feature/rating/sampling/data/b;", "c", "Ljava/util/List;", "()Ljava/util/List;", "entities", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("heading")
    private final String heading = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"item_rating_details"}, value = "itemRatingDetails")
    private final List<b> entities = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getEntities() {
        return this.entities;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.heading, hVar.heading) && Intrinsics.e(this.description, hVar.description) && Intrinsics.e(this.entities, hVar.entities);
    }

    public final int hashCode() {
        String str = this.heading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<b> list = this.entities;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.heading;
        String str2 = this.description;
        return a1.m(w.w("RatingSampleSection(heading=", str, ", description=", str2, ", entities="), this.entities, ")");
    }
}
