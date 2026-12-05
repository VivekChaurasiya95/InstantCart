package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/e;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "getLocation", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/k;", "", "contactNumber", "Ljava/lang/String;", "getContactNumber", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "annotation", "Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "getAnnotation", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/a;", "", "Lin/swiggy/android/tejas/oldapi/models/tracknew/f;", "outletMessages", "Ljava/util/List;", "getOutletMessages", "()Ljava/util/List;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "getRestaurantId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class e {

    @SerializedName("annotation")
    private final a annotation;

    @SerializedName("contact_number")
    private final String contactNumber;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private final k location;

    @SerializedName("outlet_messages")
    @NotNull
    private final List<f> outletMessages = new ArrayList();

    @SerializedName("outlet_id")
    private final String restaurantId;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
