package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferIcon;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconSource;", "iconId", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconSource;", "getIconId", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconSource;", "setIconId", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconSource;)V", "", "relativeUrl", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setRelativeUrl", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferIcon implements Serializable {

    @SerializedName("source")
    @NotNull
    private IconSource iconId;

    @SerializedName("relative_url")
    @NotNull
    private String relativeUrl;

    public OfferIcon(IconSource iconSource, String str) {
        str.getClass();
        this.iconId = iconSource;
        this.relativeUrl = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRelativeUrl() {
        return this.relativeUrl;
    }
}
