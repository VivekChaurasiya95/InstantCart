package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0002HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardData;", "data", "widgetId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardData;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedCarouselCardData;", "getWidgetId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AnimatedCarouselCardEntity extends ListingCardEntity<AnimatedCarouselCardData> {

    @NotNull
    private final AnimatedCarouselCardData data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedCarouselCardEntity(@NotNull AnimatedCarouselCardData animatedCarouselCardData, @NotNull String str) {
        super(null, null, false, null, 15, null);
        animatedCarouselCardData.getClass();
        str.getClass();
        this.data = animatedCarouselCardData;
        this.widgetId = str;
    }

    public static /* synthetic */ AnimatedCarouselCardEntity copy$default(AnimatedCarouselCardEntity animatedCarouselCardEntity, AnimatedCarouselCardData animatedCarouselCardData, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            animatedCarouselCardData = animatedCarouselCardEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = animatedCarouselCardEntity.widgetId;
        }
        return animatedCarouselCardEntity.copy(animatedCarouselCardData, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AnimatedCarouselCardData getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final AnimatedCarouselCardEntity copy(@NotNull AnimatedCarouselCardData data, @NotNull String widgetId) {
        data.getClass();
        widgetId.getClass();
        return new AnimatedCarouselCardEntity(data, widgetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimatedCarouselCardEntity)) {
            return false;
        }
        AnimatedCarouselCardEntity animatedCarouselCardEntity = (AnimatedCarouselCardEntity) other;
        return Intrinsics.e(this.data, animatedCarouselCardEntity.data) && Intrinsics.e(this.widgetId, animatedCarouselCardEntity.widgetId);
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
        return "AnimatedCarouselCardEntity(data=" + this.data + ", widgetId=" + this.widgetId + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public AnimatedCarouselCardData getData() {
        return this.data;
    }

    public /* synthetic */ AnimatedCarouselCardEntity(AnimatedCarouselCardData animatedCarouselCardData, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(animatedCarouselCardData, (i2 & 2) != 0 ? "null" : str);
    }
}
