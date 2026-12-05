package in.swiggy.android.tejas.im.feedback.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/im/feedback/data/IMFeedbackEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/im/feedback/data/IMFeedback;", "widgetId", "", "data", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feedback/data/IMFeedback;)V", "getWidgetId", "()Ljava/lang/String;", "getData", "()Lin/swiggy/android/tejas/im/feedback/data/IMFeedback;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IMFeedbackEntity extends ListingCardEntity<IMFeedback> {

    @NotNull
    private final IMFeedback data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMFeedbackEntity(@NotNull String str, @NotNull IMFeedback iMFeedback) {
        super(null, null, false, null, 15, null);
        str.getClass();
        iMFeedback.getClass();
        this.widgetId = str;
        this.data = iMFeedback;
    }

    public static /* synthetic */ IMFeedbackEntity copy$default(IMFeedbackEntity iMFeedbackEntity, String str, IMFeedback iMFeedback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = iMFeedbackEntity.widgetId;
        }
        if ((i2 & 2) != 0) {
            iMFeedback = iMFeedbackEntity.data;
        }
        return iMFeedbackEntity.copy(str, iMFeedback);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IMFeedback getData() {
        return this.data;
    }

    @NotNull
    public final IMFeedbackEntity copy(@NotNull String widgetId, @NotNull IMFeedback data) {
        widgetId.getClass();
        data.getClass();
        return new IMFeedbackEntity(widgetId, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IMFeedbackEntity)) {
            return false;
        }
        IMFeedbackEntity iMFeedbackEntity = (IMFeedbackEntity) other;
        return Intrinsics.e(this.widgetId, iMFeedbackEntity.widgetId) && Intrinsics.e(this.data, iMFeedbackEntity.data);
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.widgetId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "IMFeedbackEntity(widgetId=" + this.widgetId + ", data=" + this.data + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public IMFeedback getData() {
        return this.data;
    }

    public /* synthetic */ IMFeedbackEntity(String str, IMFeedback iMFeedback, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "null" : str, iMFeedback);
    }
}
