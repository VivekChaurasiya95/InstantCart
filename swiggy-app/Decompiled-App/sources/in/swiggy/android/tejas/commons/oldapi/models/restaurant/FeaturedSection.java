package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/FeaturedSection;", "Ljava/io/Serializable;", "", "featured", "Ljava/lang/Boolean;", "getFeatured", "()Ljava/lang/Boolean;", "", "sectionTitle", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FeaturedSection implements Serializable {

    @SerializedName("featured")
    private final Boolean featured;

    @SerializedName("section_title")
    private final String sectionTitle;

    public FeaturedSection(Boolean bool, String str) {
        this.featured = bool;
        this.sectionTitle = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeaturedSection)) {
            return false;
        }
        FeaturedSection featuredSection = (FeaturedSection) obj;
        return Intrinsics.e(this.featured, featuredSection.featured) && Intrinsics.e(this.sectionTitle, featuredSection.sectionTitle);
    }

    public final int hashCode() {
        Boolean bool = this.featured;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.sectionTitle;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "FeaturedSection(featured=" + this.featured + ", sectionTitle=" + this.sectionTitle + ")";
    }
}
