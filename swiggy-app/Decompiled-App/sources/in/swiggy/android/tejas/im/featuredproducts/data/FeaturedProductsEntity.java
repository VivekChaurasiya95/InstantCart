package in.swiggy.android.tejas.im.featuredproducts.data;

import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/im/featuredproducts/data/FeaturedProductsEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/im/featuredproducts/data/a;", "", "widgetId", "data", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "dwLeftConfig", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/featuredproducts/data/a;Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;)V", "component1", "()Ljava/lang/String;", "component2", "()Lin/swiggy/android/tejas/im/featuredproducts/data/a;", "component3", "()Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/featuredproducts/data/a;Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;)Lin/swiggy/android/tejas/im/featuredproducts/data/FeaturedProductsEntity;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getWidgetId", "Lin/swiggy/android/tejas/im/featuredproducts/data/a;", "getData", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "getDwLeftConfig", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FeaturedProductsEntity extends ListingCardEntity<a> {

    @NotNull
    private final a data;
    private final DynamicCreativeConfig dwLeftConfig;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedProductsEntity(@NotNull String str, @NotNull a aVar, DynamicCreativeConfig dynamicCreativeConfig) {
        super(null, null, false, null, 15, null);
        str.getClass();
        aVar.getClass();
        this.widgetId = str;
        this.data = aVar;
        this.dwLeftConfig = dynamicCreativeConfig;
    }

    public static /* synthetic */ FeaturedProductsEntity copy$default(FeaturedProductsEntity featuredProductsEntity, String str, a aVar, DynamicCreativeConfig dynamicCreativeConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = featuredProductsEntity.widgetId;
        }
        if ((i2 & 2) != 0) {
            aVar = featuredProductsEntity.data;
        }
        if ((i2 & 4) != 0) {
            dynamicCreativeConfig = featuredProductsEntity.dwLeftConfig;
        }
        return featuredProductsEntity.copy(str, aVar, dynamicCreativeConfig);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final a getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DynamicCreativeConfig getDwLeftConfig() {
        return this.dwLeftConfig;
    }

    @NotNull
    public final FeaturedProductsEntity copy(@NotNull String widgetId, @NotNull a data, DynamicCreativeConfig dwLeftConfig) {
        widgetId.getClass();
        data.getClass();
        return new FeaturedProductsEntity(widgetId, data, dwLeftConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeaturedProductsEntity)) {
            return false;
        }
        FeaturedProductsEntity featuredProductsEntity = (FeaturedProductsEntity) other;
        return Intrinsics.e(this.widgetId, featuredProductsEntity.widgetId) && Intrinsics.e(this.data, featuredProductsEntity.data) && Intrinsics.e(this.dwLeftConfig, featuredProductsEntity.dwLeftConfig);
    }

    public final DynamicCreativeConfig getDwLeftConfig() {
        return this.dwLeftConfig;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = (this.data.hashCode() + (this.widgetId.hashCode() * 31)) * 31;
        DynamicCreativeConfig dynamicCreativeConfig = this.dwLeftConfig;
        return iHashCode + (dynamicCreativeConfig == null ? 0 : dynamicCreativeConfig.hashCode());
    }

    @NotNull
    public String toString() {
        return "FeaturedProductsEntity(widgetId=" + this.widgetId + ", data=" + this.data + ", dwLeftConfig=" + this.dwLeftConfig + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public a getData() {
        return this.data;
    }

    public /* synthetic */ FeaturedProductsEntity(String str, a aVar, DynamicCreativeConfig dynamicCreativeConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "null" : str, aVar, (i2 & 4) != 0 ? null : dynamicCreativeConfig);
    }
}
