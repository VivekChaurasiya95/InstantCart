package in.swiggy.android.tejas.im.stackedDiscovery.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/im/stackedDiscovery/data/StackedDiscoveryWidgetEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/im/stackedDiscovery/data/b;", "data", "", "widgetId", "<init>", "(Lin/swiggy/android/tejas/im/stackedDiscovery/data/b;Ljava/lang/String;)V", "component1", "()Lin/swiggy/android/tejas/im/stackedDiscovery/data/b;", "component2", "()Ljava/lang/String;", "copy", "(Lin/swiggy/android/tejas/im/stackedDiscovery/data/b;Ljava/lang/String;)Lin/swiggy/android/tejas/im/stackedDiscovery/data/StackedDiscoveryWidgetEntity;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/stackedDiscovery/data/b;", "getData", "Ljava/lang/String;", "getWidgetId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class StackedDiscoveryWidgetEntity extends ListingCardEntity<b> {

    @NotNull
    private final b data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedDiscoveryWidgetEntity(@NotNull b bVar, @NotNull String str) {
        super(null, null, false, null, 15, null);
        bVar.getClass();
        str.getClass();
        this.data = bVar;
        this.widgetId = str;
    }

    public static /* synthetic */ StackedDiscoveryWidgetEntity copy$default(StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity, b bVar, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bVar = stackedDiscoveryWidgetEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = stackedDiscoveryWidgetEntity.widgetId;
        }
        return stackedDiscoveryWidgetEntity.copy(bVar, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final b getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final StackedDiscoveryWidgetEntity copy(@NotNull b data, @NotNull String widgetId) {
        data.getClass();
        widgetId.getClass();
        return new StackedDiscoveryWidgetEntity(data, widgetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StackedDiscoveryWidgetEntity)) {
            return false;
        }
        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity = (StackedDiscoveryWidgetEntity) other;
        return Intrinsics.e(this.data, stackedDiscoveryWidgetEntity.data) && Intrinsics.e(this.widgetId, stackedDiscoveryWidgetEntity.widgetId);
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        return this.widgetId.hashCode() + (this.data.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "StackedDiscoveryWidgetEntity(data=" + this.data + ", widgetId=" + this.widgetId + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public b getData() {
        return this.data;
    }

    public /* synthetic */ StackedDiscoveryWidgetEntity(b bVar, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i2 & 2) != 0 ? "null" : str);
    }
}
