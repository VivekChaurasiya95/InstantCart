package in.swiggy.android.tejas.im.aisearch;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/im/aisearch/b;", "Lin/swiggy/android/tejas/commons/api/models/b;", "", "Lin/swiggy/android/tejas/im/aisearch/a;", "animationTexts", "Ljava/util/List;", "k", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b extends in.swiggy.android.tejas.commons.api.models.b {

    @SerializedName("animationTexts")
    private final List<a> animationTexts = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.animationTexts, ((b) obj).animationTexts);
    }

    public final int hashCode() {
        List<a> list = this.animationTexts;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final List getAnimationTexts() {
        return this.animationTexts;
    }

    public final String toString() {
        return androidx.activity.a.k("SearchLoadingAnimationResponse(animationTexts=", ")", this.animationTexts);
    }
}
