package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/Timer;", "", "isTimerEnabled", "", "expiryInSeconds", "", "prefixText", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExpiryInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPrefixText", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/listing/grid/model/Timer;", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Timer {

    @SerializedName("expiryInSeconds")
    private final Long expiryInSeconds;

    @SerializedName("isTimerEnabled")
    private final Boolean isTimerEnabled;

    @SerializedName("prefixText")
    private final String prefixText;

    public Timer(Boolean bool, Long l2, String str) {
        this.isTimerEnabled = bool;
        this.expiryInSeconds = l2;
        this.prefixText = str;
    }

    public static /* synthetic */ Timer copy$default(Timer timer, Boolean bool, Long l2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = timer.isTimerEnabled;
        }
        if ((i2 & 2) != 0) {
            l2 = timer.expiryInSeconds;
        }
        if ((i2 & 4) != 0) {
            str = timer.prefixText;
        }
        return timer.copy(bool, l2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsTimerEnabled() {
        return this.isTimerEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getExpiryInSeconds() {
        return this.expiryInSeconds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrefixText() {
        return this.prefixText;
    }

    @NotNull
    public final Timer copy(Boolean isTimerEnabled, Long expiryInSeconds, String prefixText) {
        return new Timer(isTimerEnabled, expiryInSeconds, prefixText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timer)) {
            return false;
        }
        Timer timer = (Timer) other;
        return Intrinsics.e(this.isTimerEnabled, timer.isTimerEnabled) && Intrinsics.e(this.expiryInSeconds, timer.expiryInSeconds) && Intrinsics.e(this.prefixText, timer.prefixText);
    }

    public final Long getExpiryInSeconds() {
        return this.expiryInSeconds;
    }

    public final String getPrefixText() {
        return this.prefixText;
    }

    public int hashCode() {
        Boolean bool = this.isTimerEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l2 = this.expiryInSeconds;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.prefixText;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isTimerEnabled() {
        return this.isTimerEnabled;
    }

    @NotNull
    public String toString() {
        Boolean bool = this.isTimerEnabled;
        Long l2 = this.expiryInSeconds;
        String str = this.prefixText;
        StringBuilder sb = new StringBuilder("Timer(isTimerEnabled=");
        sb.append(bool);
        sb.append(", expiryInSeconds=");
        sb.append(l2);
        sb.append(", prefixText=");
        return l.v(sb, str, ")");
    }
}
