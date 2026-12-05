package in.swiggy.android.tejas.oldapi.models.locationfeatures;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.feature.edm.model.b;
import in.swiggy.android.tejas.feature.home.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/locationfeatures/a;", "", "<init>", "()V", "Lin/swiggy/android/tejas/oldapi/models/menustory/a;", "swiggyDashAvailabilityData", "Lin/swiggy/android/tejas/oldapi/models/menustory/a;", "getSwiggyDashAvailabilityData", "()Lin/swiggy/android/tejas/oldapi/models/menustory/a;", "Lin/swiggy/android/tejas/feature/home/c;", "homeAvailabilityData", "Lin/swiggy/android/tejas/feature/home/c;", "getHomeAvailabilityData", "()Lin/swiggy/android/tejas/feature/home/c;", "Lin/swiggy/android/tejas/feature/edm/model/b;", "edmFeatureData", "Lin/swiggy/android/tejas/feature/edm/model/b;", "getEdmFeatureData", "()Lin/swiggy/android/tejas/feature/edm/model/b;", "homeNudgeAvailabilityData", "getHomeNudgeAvailabilityData", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @SerializedName("EDM")
    private final b edmFeatureData;

    @SerializedName("HOME_PAGE")
    private final c homeAvailabilityData;

    @SerializedName("HOME_PAGE_NUDGE")
    private final c homeNudgeAvailabilityData;

    @SerializedName("SWIGGY_DASH")
    private final in.swiggy.android.tejas.oldapi.models.menustory.a swiggyDashAvailabilityData;
}
