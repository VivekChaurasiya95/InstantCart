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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/request/QuickActionRequestBody;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "actionId", "actionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRestaurantId$annotations", "()V", "getRestaurantId", "()Ljava/lang/String;", "getTableId$annotations", "getTableId", "getActionId$annotations", "getActionId", "getActionName$annotations", "getActionName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class QuickActionRequestBody {
    public static final int $stable = 0;

    @NotNull
    private final String actionId;

    @NotNull
    private final String actionName;

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String tableId;

    public QuickActionRequestBody(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.restaurantId = str;
        this.tableId = str2;
        this.actionId = str3;
        this.actionName = str4;
    }

    public static /* synthetic */ QuickActionRequestBody copy$default(QuickActionRequestBody quickActionRequestBody, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = quickActionRequestBody.restaurantId;
        }
        if ((i2 & 2) != 0) {
            str2 = quickActionRequestBody.tableId;
        }
        if ((i2 & 4) != 0) {
            str3 = quickActionRequestBody.actionId;
        }
        if ((i2 & 8) != 0) {
            str4 = quickActionRequestBody.actionName;
        }
        return quickActionRequestBody.copy(str, str2, str3, str4);
    }

    public static /* synthetic */ void getActionId$annotations() {
    }

    public static /* synthetic */ void getActionName$annotations() {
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
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    @NotNull
    public final QuickActionRequestBody copy(@NotNull String restaurantId, @NotNull String tableId, @NotNull String actionId, @NotNull String actionName) {
        restaurantId.getClass();
        tableId.getClass();
        actionId.getClass();
        actionName.getClass();
        return new QuickActionRequestBody(restaurantId, tableId, actionId, actionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickActionRequestBody)) {
            return false;
        }
        QuickActionRequestBody quickActionRequestBody = (QuickActionRequestBody) other;
        return Intrinsics.e(this.restaurantId, quickActionRequestBody.restaurantId) && Intrinsics.e(this.tableId, quickActionRequestBody.tableId) && Intrinsics.e(this.actionId, quickActionRequestBody.actionId) && Intrinsics.e(this.actionName, quickActionRequestBody.actionName);
    }

    @NotNull
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    public final String getActionName() {
        return this.actionName;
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
        return this.actionName.hashCode() + w.b(w.b(this.restaurantId.hashCode() * 31, 31, this.tableId), 31, this.actionId);
    }

    @NotNull
    public String toString() {
        String str = this.restaurantId;
        String str2 = this.tableId;
        return l.w(w.w("QuickActionRequestBody(restaurantId=", str, ", tableId=", str2, ", actionId="), this.actionId, ", actionName=", this.actionName, ")");
    }
}
