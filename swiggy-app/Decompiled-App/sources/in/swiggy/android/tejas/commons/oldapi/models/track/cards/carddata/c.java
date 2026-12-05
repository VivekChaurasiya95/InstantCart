package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/c;", "", "<init>", "()V", "", "isEnabled", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "", "durationInSec", "Ljava/lang/Integer;", "getDurationInSec", "()Ljava/lang/Integer;", "resetDurationInSec", "getResetDurationInSec", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class c {

    @SerializedName("autoScrollDuration")
    private final Integer durationInSec;

    @SerializedName("isScrollEnabled")
    private final Boolean isEnabled;

    @SerializedName("autoScrollResetDuration")
    private final Integer resetDurationInSec;
}
