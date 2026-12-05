package in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker;

import in.juspay.airborne.ota.Constants;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/address/smartNudges/latLngCorrection/mapMarker/LatLngCorrectionMarkerState;", "", "<init>", "(Ljava/lang/String;I)V", MastheadContactSynWidget.COLLAPSED, "HIDDEN", MastheadContactSynWidget.EXPANDED, Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LatLngCorrectionMarkerState {
    COLLAPSED,
    HIDDEN,
    EXPANDED;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
