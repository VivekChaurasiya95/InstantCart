package in.swiggy.android.network.interceptors;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"in/swiggy/android/network/interceptors/InstamartLatLngQueryInterceptor$LatLngMode", "", "Lin/swiggy/android/network/interceptors/InstamartLatLngQueryInterceptor$LatLngMode;", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/network/interceptors/m", "SHORT", "FULL", "BOTH", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum InstamartLatLngQueryInterceptor$LatLngMode {
    SHORT,
    FULL,
    BOTH;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final m Companion = new m();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
