package in.swiggy.android.dodigitalmenu.model.request;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/dodigitalmenu/model/request/CrossSellRequestBody;", "", CollectionLinkProcessor.QUERY_PARAM_REST_ID, "", "table_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getRestaurant_id$annotations", "()V", "getRestaurant_id", "()Ljava/lang/String;", "getTable_id$annotations", "getTable_id", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CrossSellRequestBody {
    public static final int $stable = 0;

    @NotNull
    private final String restaurant_id;

    @NotNull
    private final String table_id;

    public CrossSellRequestBody(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.restaurant_id = str;
        this.table_id = str2;
    }

    public static /* synthetic */ CrossSellRequestBody copy$default(CrossSellRequestBody crossSellRequestBody, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = crossSellRequestBody.restaurant_id;
        }
        if ((i2 & 2) != 0) {
            str2 = crossSellRequestBody.table_id;
        }
        return crossSellRequestBody.copy(str, str2);
    }

    public static /* synthetic */ void getRestaurant_id$annotations() {
    }

    public static /* synthetic */ void getTable_id$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurant_id() {
        return this.restaurant_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTable_id() {
        return this.table_id;
    }

    @NotNull
    public final CrossSellRequestBody copy(@NotNull String restaurant_id, @NotNull String table_id) {
        restaurant_id.getClass();
        table_id.getClass();
        return new CrossSellRequestBody(restaurant_id, table_id);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrossSellRequestBody)) {
            return false;
        }
        CrossSellRequestBody crossSellRequestBody = (CrossSellRequestBody) other;
        return Intrinsics.e(this.restaurant_id, crossSellRequestBody.restaurant_id) && Intrinsics.e(this.table_id, crossSellRequestBody.table_id);
    }

    @NotNull
    public final String getRestaurant_id() {
        return this.restaurant_id;
    }

    @NotNull
    public final String getTable_id() {
        return this.table_id;
    }

    public int hashCode() {
        return this.table_id.hashCode() + (this.restaurant_id.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return l.q("CrossSellRequestBody(restaurant_id=", this.restaurant_id, ", table_id=", this.table_id, ")");
    }
}
