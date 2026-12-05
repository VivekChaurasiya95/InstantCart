package in.swiggy.android.tejas.commons.feature.listing.restaurant.model;

import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantFooterInfoDto;", "Ljava/io/Serializable;", "iconId", "", "footerText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getIconId$annotations", "()V", "getIconId", "()Ljava/lang/String;", "getFooterText$annotations", "getFooterText", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantFooterInfoDto implements Serializable {
    private final String footerText;
    private final String iconId;

    public RestaurantFooterInfoDto(String str, String str2) {
        this.iconId = str;
        this.footerText = str2;
    }

    public static /* synthetic */ void getFooterText$annotations() {
    }

    public static /* synthetic */ void getIconId$annotations() {
    }

    public final String getFooterText() {
        return this.footerText;
    }

    public final String getIconId() {
        return this.iconId;
    }
}
