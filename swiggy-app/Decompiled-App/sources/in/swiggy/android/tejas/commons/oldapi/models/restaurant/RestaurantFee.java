package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import android.text.SpannableString;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class RestaurantFee implements Serializable {

    @SerializedName("amount")
    public String amount;

    @SerializedName("amountColor")
    public String amountColor;

    @SerializedName("fees")
    public List<FeeDetail> feeDetailsList = new ArrayList(0);
    private SpannableString formattedFeeMessage = null;

    @SerializedName("icon")
    public String icon;

    @SerializedName("message")
    public String message;

    @SerializedName("superUserStrikeOff")
    public String strikeOffText;

    @SerializedName(EntityTileTextContainer.TITLE)
    public String title;

    public final String toString() {
        return m.t().c(this);
    }
}
