package in.swiggy.android.tejas.commons.oldapi.models.listing.cards;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/listing/cards/CTAData;", "Landroid/os/Parcelable;", "<init>", "()V", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "link", "getLink", "buttonText", "getButtonText", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CTAData implements Parcelable {

    @NotNull
    public static final String TYPE_CALL = "call";

    @NotNull
    public static final String TYPE_COLLECTION = "collection";

    @NotNull
    public static final String TYPE_DEEP_LINK = "deeplink";

    @NotNull
    public static final String TYPE_DIALER = "dialer";

    @NotNull
    public static final String TYPE_DISCOVERY_CART = "discovery_cart";

    @NotNull
    public static final String TYPE_FAVORITES = "favourites";

    @NotNull
    public static final String TYPE_HIDDEN = "dislike";

    @NotNull
    public static final String TYPE_INTERNAL = "internal";

    @NotNull
    public static final String TYPE_LOGIN = "login";

    @NotNull
    public static final String TYPE_MAPS_DIRECTION = "maps_direction";

    @NotNull
    public static final String TYPE_MENU = "menu";

    @NotNull
    public static final String TYPE_OFFERS = "offers";

    @NotNull
    public static final String TYPE_PN_RESUB = "pn_resub";

    @NotNull
    public static final String TYPE_POP = "pop";

    @NotNull
    public static final String TYPE_PREORDER = "preorder";

    @NotNull
    public static final String TYPE_REFERRAL = "referral";

    @NotNull
    public static final String TYPE_REFRESH = "refresh_collection";

    @NotNull
    public static final String TYPE_REFRESH_MENU_AND_RESET_OFFER_EXPIRY = "refresh_menu_and_reset_offer_expiry";

    @NotNull
    public static final String TYPE_RESTAURANT_COLLECTION_V2 = "restaurant_collection_v2";

    @NotNull
    public static final String TYPE_SHOPPING_LIST = "shopping_list";

    @NotNull
    public static final String TYPE_SWIGGY_SUPER = "swiggy_super";

    @NotNull
    public static final String TYPE_TRANSITION = "transition";

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String buttonText;

    @SerializedName("link")
    private final String link;

    @SerializedName("type")
    private final String type;

    @NotNull
    public static final Parcelable.Creator<CTAData> CREATOR = new b();

    public static final class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            parcel.readInt();
            return new CTAData();
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CTAData[i2];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
