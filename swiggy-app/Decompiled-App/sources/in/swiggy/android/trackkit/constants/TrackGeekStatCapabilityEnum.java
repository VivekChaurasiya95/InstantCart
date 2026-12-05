package in.swiggy.android.trackkit.constants;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/trackkit/constants/TrackGeekStatCapabilityEnum;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "DE_ICON", "RESTAURANT_ICON", "RESTAURANT_ANNOTATION_ICON", "CUSTOMER_ICON", "EXAMPLE_HUD_MESSAGE", "EXAMPLE_HUD_ICON", "track-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TrackGeekStatCapabilityEnum {
    NONE("Do Not Override"),
    DE_ICON("Delivery Scooter Icon"),
    RESTAURANT_ICON("Restaurant Icon"),
    RESTAURANT_ANNOTATION_ICON("Order Status Icon"),
    CUSTOMER_ICON("Customer Home Icon"),
    EXAMPLE_HUD_MESSAGE("Example Hud Message"),
    EXAMPLE_HUD_ICON("Example Hud Icon");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String value;

    TrackGeekStatCapabilityEnum(String str) {
        this.value = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
