package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/itemcategory/models/TitleFontItem;", "Ljava/io/Serializable;", "", "fontImageUrl", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleV2", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "a", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TitleFontItem implements Serializable {
    private final ContainerStyleV2 containerStyleV2;

    @NotNull
    private final String fontImageUrl;

    public TitleFontItem(String str, ContainerStyleV2 containerStyleV2) {
        str.getClass();
        this.fontImageUrl = str;
        this.containerStyleV2 = containerStyleV2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ContainerStyleV2 getContainerStyleV2() {
        return this.containerStyleV2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFontImageUrl() {
        return this.fontImageUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TitleFontItem)) {
            return false;
        }
        TitleFontItem titleFontItem = (TitleFontItem) obj;
        return Intrinsics.e(this.fontImageUrl, titleFontItem.fontImageUrl) && Intrinsics.e(this.containerStyleV2, titleFontItem.containerStyleV2);
    }

    public final int hashCode() {
        int iHashCode = this.fontImageUrl.hashCode() * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        return iHashCode + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode());
    }

    public final String toString() {
        return "TitleFontItem(fontImageUrl=" + this.fontImageUrl + ", containerStyleV2=" + this.containerStyleV2 + ")";
    }
}
