package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/c;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "deliveryExecLocation", "Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "getDeliveryExecLocation", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "annotation", "Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "getAnnotation", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "", "deliveryExecContactNumber", "Ljava/lang/String;", "getDeliveryExecContactNumber", "()Ljava/lang/String;", "deliveryExecImageUrl", "getDeliveryExecImageUrl", "deliveryExecImageOverlayIcon", "getDeliveryExecImageOverlayIcon", "", "Lin/swiggy/android/tejas/oldapi/models/tracknew/b;", "batchedDestinations", "Ljava/util/List;", "getBatchedDestinations", "()Ljava/util/List;", "batchedOrderMessage", "getBatchedOrderMessage", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class c {

    @SerializedName("annotation")
    private final a annotation;

    @SerializedName("batched_destinations")
    @NotNull
    private final List<b> batchedDestinations = new ArrayList();

    @SerializedName("batched_order_message")
    private final String batchedOrderMessage;

    @SerializedName("delivery_exec_contact_number")
    private final String deliveryExecContactNumber;

    @SerializedName("delivery_exec_image_overlay_icon")
    private final String deliveryExecImageOverlayIcon;

    @SerializedName("delivery_exec_image_url")
    private final String deliveryExecImageUrl;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private final k deliveryExecLocation;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
