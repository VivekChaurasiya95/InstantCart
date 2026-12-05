package in.swiggy.android.tejas.feature.locationbased;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/locationbased/a;", "Lin/swiggy/android/tejas/feature/locationbased/d;", "", "available", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "setAvailable", "(Ljava/lang/Boolean;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class a extends d {

    @SerializedName("available")
    private Boolean available;

    public a(int i2) {
        this.available = Boolean.FALSE;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getAvailable() {
        return this.available;
    }

    public a() {
        this(0);
    }
}
