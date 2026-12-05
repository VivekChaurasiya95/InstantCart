package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoDistance;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "dlsIcon", "", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getDlsIcon", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantInfoDistance {
    private final String dlsIcon;

    @NotNull
    private final TextInfoV2 text;

    public RestaurantInfoDistance(@NotNull TextInfoV2 textInfoV2, String str) {
        textInfoV2.getClass();
        this.text = textInfoV2;
        this.dlsIcon = str;
    }

    public static /* synthetic */ RestaurantInfoDistance copy$default(RestaurantInfoDistance restaurantInfoDistance, TextInfoV2 textInfoV2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = restaurantInfoDistance.text;
        }
        if ((i2 & 2) != 0) {
            str = restaurantInfoDistance.dlsIcon;
        }
        return restaurantInfoDistance.copy(textInfoV2, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDlsIcon() {
        return this.dlsIcon;
    }

    @NotNull
    public final RestaurantInfoDistance copy(@NotNull TextInfoV2 text, String dlsIcon) {
        text.getClass();
        return new RestaurantInfoDistance(text, dlsIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantInfoDistance)) {
            return false;
        }
        RestaurantInfoDistance restaurantInfoDistance = (RestaurantInfoDistance) other;
        return Intrinsics.e(this.text, restaurantInfoDistance.text) && Intrinsics.e(this.dlsIcon, restaurantInfoDistance.dlsIcon);
    }

    public final String getDlsIcon() {
        return this.dlsIcon;
    }

    @NotNull
    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.dlsIcon;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "RestaurantInfoDistance(text=" + this.text + ", dlsIcon=" + this.dlsIcon + ")";
    }
}
