package in.swiggy.android.instamart.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/instamart/models/a;", "", "", "a", "Z", "b", "()Z", "isConfigActive", "", "J", "()J", "debounceValue", "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("is_config_active")
    private final boolean isConfigActive;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("debounce_value")
    private final long debounceValue;

    public a(int i2) {
        this.isConfigActive = false;
        this.debounceValue = 1500L;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getDebounceValue() {
        return this.debounceValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsConfigActive() {
        return this.isConfigActive;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.isConfigActive == aVar.isConfigActive && this.debounceValue == aVar.debounceValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.debounceValue) + (Boolean.hashCode(this.isConfigActive) * 31);
    }

    public final String toString() {
        return "ClickItemConfig(isConfigActive=" + this.isConfigActive + ", debounceValue=" + this.debounceValue + ")";
    }

    public a() {
        this(0);
    }
}
