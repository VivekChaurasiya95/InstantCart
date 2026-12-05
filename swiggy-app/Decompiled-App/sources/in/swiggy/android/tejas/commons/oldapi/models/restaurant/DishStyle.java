package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DishStyle;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/SocialMarkerStyle;", "socialMarkerStyle", "Ljava/util/List;", "a", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DishStyle implements Serializable {

    @SerializedName("social_marker_style")
    private final List<SocialMarkerStyle> socialMarkerStyle;

    public DishStyle(List list) {
        this.socialMarkerStyle = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getSocialMarkerStyle() {
        return this.socialMarkerStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DishStyle) && Intrinsics.e(this.socialMarkerStyle, ((DishStyle) obj).socialMarkerStyle);
    }

    public final int hashCode() {
        List<SocialMarkerStyle> list = this.socialMarkerStyle;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DishStyle(socialMarkerStyle=", ")", this.socialMarkerStyle);
    }

    public DishStyle() {
        this(null);
    }
}
