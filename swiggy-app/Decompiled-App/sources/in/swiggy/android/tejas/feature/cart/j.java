package in.swiggy.android.tejas.feature.cart;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\"\u0010\"\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001a\u0010&\u001a\u00020%8\u0006X\u0087D¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001a\u0010)\u001a\u00020\u00188\u0006X\u0087D¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010\u001cR$\u0010+\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\b\"\u0004\b-\u0010\nR\"\u0010.\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010'\u001a\u0004\b/\u0010(\"\u0004\b0\u00101R$\u00102\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0006\u001a\u0004\b3\u0010\b\"\u0004\b4\u0010\n¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/feature/cart/j;", "", "<init>", "()V", "", "mMenuItemId", "Ljava/lang/String;", "getMMenuItemId", "()Ljava/lang/String;", "setMMenuItemId", "(Ljava/lang/String;)V", "mName", "getMName", "setMName", "", "mBasePrice", "D", "getMBasePrice", "()D", "setMBasePrice", "(D)V", "mFinalPrice", "getMFinalPrice", "setMFinalPrice", "", "mQuantity", "I", "getMQuantity", "()I", "setMQuantity", "(I)V", "mSubtotal", "getMSubtotal", "setMSubtotal", "mPackagingCharge", "getMPackagingCharge", "setMPackagingCharge", "", "isInStock", "Z", "()Z", "inventory", "getInventory", "mRewardType", "getMRewardType", "setMRewardType", "mIsVeg", "getMIsVeg", "setMIsVeg", "(Z)V", "mImagePath", "getMImagePath", "setMImagePath", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class j {

    @SerializedName("inventory")
    private final int inventory;

    @SerializedName("in_stock")
    private final boolean isInStock;

    @SerializedName("base_price")
    private double mBasePrice;

    @SerializedName("final_price")
    private double mFinalPrice;

    @SerializedName("cloudinaryImageId")
    private String mImagePath;

    @SerializedName("isVeg")
    private boolean mIsVeg;

    @SerializedName("menu_item_id")
    private String mMenuItemId;

    @SerializedName("name")
    private String mName;

    @SerializedName("packing_charge")
    private double mPackagingCharge;

    @SerializedName("quantity")
    private int mQuantity;

    @SerializedName("rewardType")
    private String mRewardType;

    @SerializedName("subtotal")
    private double mSubtotal;
}
