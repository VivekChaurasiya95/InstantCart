package in.swiggy.android.tejas.im.feature.listing.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItemEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "data", "widgetId", "", "<init>", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuItem;", "getWidgetId", "()Ljava/lang/String;", "isLastItem", "", "()Z", "setLastItem", "(Z)V", "isCustomizable", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MartMenuItemEntity extends ListingCardEntity<MartMenuItem> {

    @NotNull
    private final MartMenuItem data;
    private final boolean isCustomizable;
    private boolean isLastItem;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MartMenuItemEntity(@NotNull MartMenuItem martMenuItem, @NotNull String str) {
        super(null, null, false, null, 15, null);
        martMenuItem.getClass();
        str.getClass();
        this.data = martMenuItem;
        this.widgetId = str;
        this.isCustomizable = getData().getVariations().size() > 1;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: isCustomizable, reason: from getter */
    public final boolean getIsCustomizable() {
        return this.isCustomizable;
    }

    /* JADX INFO: renamed from: isLastItem, reason: from getter */
    public final boolean getIsLastItem() {
        return this.isLastItem;
    }

    public final void setLastItem(boolean z) {
        this.isLastItem = z;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public MartMenuItem getData() {
        return this.data;
    }

    public /* synthetic */ MartMenuItemEntity(MartMenuItem martMenuItem, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(martMenuItem, (i2 & 2) != 0 ? "null" : str);
    }
}
