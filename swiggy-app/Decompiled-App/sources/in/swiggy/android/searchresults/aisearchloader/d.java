package in.swiggy.android.searchresults.aisearchloader;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/searchresults/aisearchloader/d;", "", "", "", "Lin/swiggy/android/searchresults/aisearchloader/e;", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "imageReplacements", "searchresults"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("image_replacements")
    private final Map<String, e> imageReplacements;

    public d(int i2) {
        this.imageReplacements = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getImageReplacements() {
        return this.imageReplacements;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.imageReplacements, ((d) obj).imageReplacements);
    }

    public final int hashCode() {
        Map<String, e> map = this.imageReplacements;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "AiSearchLoaderConfig(imageReplacements=" + this.imageReplacements + ")";
    }

    public d() {
        this(0);
    }
}
