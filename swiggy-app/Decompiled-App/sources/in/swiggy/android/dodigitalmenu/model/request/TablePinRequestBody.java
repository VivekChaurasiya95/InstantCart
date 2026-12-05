package in.swiggy.android.dodigitalmenu.model.request;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/request/TablePinRequestBody;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRestaurantId$annotations", "()V", "getRestaurantId", "()Ljava/lang/String;", "getTableId$annotations", "getTableId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class TablePinRequestBody {
    public static final int $stable = 0;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String tableId;

    public TablePinRequestBody(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.restaurantId = str;
        this.tableId = str2;
    }

    public static /* synthetic */ TablePinRequestBody copy$default(TablePinRequestBody tablePinRequestBody, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tablePinRequestBody.restaurantId;
        }
        if ((i2 & 2) != 0) {
            str2 = tablePinRequestBody.tableId;
        }
        return tablePinRequestBody.copy(str, str2);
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
    public final TablePinRequestBody copy(@NotNull String restaurantId, @NotNull String tableId) {
        restaurantId.getClass();
        tableId.getClass();
        return new TablePinRequestBody(restaurantId, tableId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TablePinRequestBody)) {
            return false;
        }
        TablePinRequestBody tablePinRequestBody = (TablePinRequestBody) other;
        return Intrinsics.e(this.restaurantId, tablePinRequestBody.restaurantId) && Intrinsics.e(this.tableId, tablePinRequestBody.tableId);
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
        return this.tableId.hashCode() + (this.restaurantId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return l.q("TablePinRequestBody(restaurantId=", this.restaurantId, ", tableId=", this.tableId, ")");
    }
}
