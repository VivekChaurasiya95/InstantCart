package in.swiggy.address.v5.analytics;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/address/v5/analytics/GpsState;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/address/v5/analytics/h", "ALL_GRANTED", "LOCATION_PERMISSION_REQUIRED", "PRECISE_LOCATION_PERMISSION_REQUIRED", "GPS_ENABLE_REQUIRED", "address"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public enum GpsState {
    ALL_GRANTED,
    LOCATION_PERMISSION_REQUIRED,
    PRECISE_LOCATION_PERMISSION_REQUIRED,
    GPS_ENABLE_REQUIRED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final h Companion = new h();

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.address.searchLocation.ui.addressComponent.e(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return j1.c("in.swiggy.address.v5.analytics.GpsState", values(), new String[]{"all_granted", "location_permission_required", "precise_location_permission_required", "gps_enable_required"}, new Annotation[][]{null, null, null, null});
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
