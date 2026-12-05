package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferPresentationInfo;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferIcon;", "icon", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferIcon;", "a", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferIcon;", "setIcon", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/OfferIcon;)V", "", "shortDesc", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setShortDesc", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPresentationInfo implements Serializable {

    @SerializedName("icon")
    @NotNull
    private OfferIcon icon;

    @SerializedName("short_description")
    private String shortDesc;

    public OfferPresentationInfo(OfferIcon offerIcon, String str) {
        this.icon = offerIcon;
        this.shortDesc = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final OfferIcon getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getShortDesc() {
        return this.shortDesc;
    }
}
