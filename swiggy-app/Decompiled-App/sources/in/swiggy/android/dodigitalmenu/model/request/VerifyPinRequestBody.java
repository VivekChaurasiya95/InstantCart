package in.swiggy.android.dodigitalmenu.model.request;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/request/VerifyPinRequestBody;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "pin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRestaurantId$annotations", "()V", "getRestaurantId", "()Ljava/lang/String;", "getTableId$annotations", "getTableId", "getPin$annotations", "getPin", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class VerifyPinRequestBody {
    public static final int $stable = 0;

    @NotNull
    private final String pin;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String tableId;

    public VerifyPinRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.restaurantId = str;
        this.tableId = str2;
        this.pin = str3;
    }

    public static /* synthetic */ VerifyPinRequestBody copy$default(VerifyPinRequestBody verifyPinRequestBody, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = verifyPinRequestBody.restaurantId;
        }
        if ((i2 & 2) != 0) {
            str2 = verifyPinRequestBody.tableId;
        }
        if ((i2 & 4) != 0) {
            str3 = verifyPinRequestBody.pin;
        }
        return verifyPinRequestBody.copy(str, str2, str3);
    }

    public static /* synthetic */ void getPin$annotations() {
    }

    public static /* synthetic */ void getRestaurantId$annotations() {
    }

    public static /* synthetic */ void getTableId$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTableId() {
        return this.tableId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPin() {
        return this.pin;
    }

    @NotNull
    public final VerifyPinRequestBody copy(@NotNull String restaurantId, @NotNull String tableId, @NotNull String pin) {
        restaurantId.getClass();
        tableId.getClass();
        pin.getClass();
        return new VerifyPinRequestBody(restaurantId, tableId, pin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyPinRequestBody)) {
            return false;
        }
        VerifyPinRequestBody verifyPinRequestBody = (VerifyPinRequestBody) other;
        return Intrinsics.e(this.restaurantId, verifyPinRequestBody.restaurantId) && Intrinsics.e(this.tableId, verifyPinRequestBody.tableId) && Intrinsics.e(this.pin, verifyPinRequestBody.pin);
    }

    @NotNull
    public final String getPin() {
        return this.pin;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final String getTableId() {
        return this.tableId;
    }

    public int hashCode() {
        return this.pin.hashCode() + w.b(this.restaurantId.hashCode() * 31, 31, this.tableId);
    }

    @NotNull
    public String toString() {
        String str = this.restaurantId;
        String str2 = this.tableId;
        return l.v(w.w("VerifyPinRequestBody(restaurantId=", str, ", tableId=", str2, ", pin="), this.pin, ")");
    }
}
