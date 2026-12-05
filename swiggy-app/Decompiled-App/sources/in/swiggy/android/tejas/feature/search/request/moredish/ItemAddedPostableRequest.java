package in.swiggy.android.tejas.feature.search.request.moredish;

import android.annotation.SuppressLint;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.feature.search.request.srp.SRPPostableRequest;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/moredish/ItemAddedPostableRequest;", "Lin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;", "", "itemAddedId", "Ljava/lang/String;", "getItemAddedId", "()Ljava/lang/String;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ParcelCreator"})
public final class ItemAddedPostableRequest extends SRPPostableRequest {

    @SerializedName("itemAdded")
    @NotNull
    private final String itemAddedId;

    @SerializedName("restaurantIdOfAddedItem")
    @NotNull
    private final String restaurantId;
}
