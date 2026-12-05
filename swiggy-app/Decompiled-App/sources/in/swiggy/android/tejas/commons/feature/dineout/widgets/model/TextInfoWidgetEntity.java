package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B#\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetData;", "Lin/swiggy/android/tejas/commons/listing/grid/model/IScrollAnchor;", "data", "scrollAnchorId", "", "widgetId", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetData;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/TextInfoWidgetData;", "getScrollAnchorId", "()Ljava/lang/String;", "setScrollAnchorId", "(Ljava/lang/String;)V", "getWidgetId", "setWidgetId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextInfoWidgetEntity extends ListingCardEntity<TextInfoWidgetData> implements IScrollAnchor {

    @NotNull
    private final TextInfoWidgetData data;
    private String scrollAnchorId;

    @NotNull
    private String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInfoWidgetEntity(@NotNull TextInfoWidgetData textInfoWidgetData, String str, @NotNull String str2) {
        super(null, null, false, null, 15, null);
        textInfoWidgetData.getClass();
        str2.getClass();
        this.data = textInfoWidgetData;
        this.scrollAnchorId = str;
        this.widgetId = str2;
    }

    public static /* synthetic */ TextInfoWidgetEntity copy$default(TextInfoWidgetEntity textInfoWidgetEntity, TextInfoWidgetData textInfoWidgetData, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoWidgetData = textInfoWidgetEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = textInfoWidgetEntity.scrollAnchorId;
        }
        if ((i2 & 4) != 0) {
            str2 = textInfoWidgetEntity.widgetId;
        }
        return textInfoWidgetEntity.copy(textInfoWidgetData, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoWidgetData getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    public final TextInfoWidgetEntity copy(@NotNull TextInfoWidgetData data, String scrollAnchorId, @NotNull String widgetId) {
        data.getClass();
        widgetId.getClass();
        return new TextInfoWidgetEntity(data, scrollAnchorId, widgetId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInfoWidgetEntity)) {
            return false;
        }
        TextInfoWidgetEntity textInfoWidgetEntity = (TextInfoWidgetEntity) other;
        return Intrinsics.e(this.data, textInfoWidgetEntity.data) && Intrinsics.e(this.scrollAnchorId, textInfoWidgetEntity.scrollAnchorId) && Intrinsics.e(this.widgetId, textInfoWidgetEntity.widgetId);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ Integer getAnchorItemCount() {
        return super.getAnchorItemCount();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ String getAnchorName() {
        return super.getAnchorName();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ ScrollAnchorBehaviourType getBehaviourType() {
        return super.getBehaviourType();
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public /* bridge */ boolean getScrollToAnchorPosition() {
        return super.getScrollToAnchorPosition();
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        String str = this.scrollAnchorId;
        return this.widgetId.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public void setScrollAnchorId(String str) {
        this.scrollAnchorId = str;
    }

    public final void setWidgetId(@NotNull String str) {
        str.getClass();
        this.widgetId = str;
    }

    @NotNull
    public String toString() {
        TextInfoWidgetData textInfoWidgetData = this.data;
        String str = this.scrollAnchorId;
        String str2 = this.widgetId;
        StringBuilder sb = new StringBuilder("TextInfoWidgetEntity(data=");
        sb.append(textInfoWidgetData);
        sb.append(", scrollAnchorId=");
        sb.append(str);
        sb.append(", widgetId=");
        return l.v(sb, str2, ")");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public TextInfoWidgetData getData() {
        return this.data;
    }

    public /* synthetic */ TextInfoWidgetEntity(TextInfoWidgetData textInfoWidgetData, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoWidgetData, str, (i2 & 4) != 0 ? "null" : str2);
    }
}
