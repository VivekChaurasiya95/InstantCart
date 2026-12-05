package in.swiggy.android.tejas.oldapi.models.tracknew;

import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/oldapi/models/tracknew/i;", "", "<init>", "()V", "", "showEta", "Z", "getShowEta", "()Z", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "etaText", "getEtaText", "Lin/swiggy/android/tejas/oldapi/models/tracknew/j;", Constants.ScionAnalytics.PARAM_LABEL, "Lin/swiggy/android/tejas/oldapi/models/tracknew/j;", "getLabel", "()Lin/swiggy/android/tejas/oldapi/models/tracknew/j;", "", "changeInEta", "Ljava/lang/Long;", "getChangeInEta", "()Ljava/lang/Long;", "etaInt", "getEtaInt", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class i {

    @SerializedName("change_in_eta")
    private final Long changeInEta;

    @SerializedName("eta_int")
    private final String etaInt;

    @SerializedName("eta_text")
    private final String etaText;

    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    private final j label;

    @SerializedName("show_eta")
    private final boolean showEta;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public final String toString() {
        String strC = kotlin.jvm.internal.m.t().c(this);
        strC.getClass();
        return strC;
    }
}
