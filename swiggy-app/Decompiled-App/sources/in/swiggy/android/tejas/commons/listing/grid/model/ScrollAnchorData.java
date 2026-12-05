package in.swiggy.android.tejas.commons.listing.grid.model;

import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JH\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\bHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorData;", "Lin/swiggy/android/tejas/commons/listing/grid/model/IScrollAnchor;", "scrollAnchorId", "", "anchorName", "scrollToAnchorPosition", "", "anchorItemCount", "", "behaviourType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;)V", "getScrollAnchorId", "()Ljava/lang/String;", "setScrollAnchorId", "(Ljava/lang/String;)V", "getAnchorName", "getScrollToAnchorPosition", "()Z", "getAnchorItemCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBehaviourType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;)Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorData;", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ScrollAnchorData implements IScrollAnchor {
    private final Integer anchorItemCount;
    private final String anchorName;
    private final ScrollAnchorBehaviourType behaviourType;
    private String scrollAnchorId;
    private final boolean scrollToAnchorPosition;

    public /* synthetic */ ScrollAnchorData(String str, String str2, boolean z, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : scrollAnchorBehaviourType);
    }

    public static /* synthetic */ ScrollAnchorData copy$default(ScrollAnchorData scrollAnchorData, String str, String str2, boolean z, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scrollAnchorData.scrollAnchorId;
        }
        if ((i2 & 2) != 0) {
            str2 = scrollAnchorData.anchorName;
        }
        if ((i2 & 4) != 0) {
            z = scrollAnchorData.scrollToAnchorPosition;
        }
        if ((i2 & 8) != 0) {
            num = scrollAnchorData.anchorItemCount;
        }
        if ((i2 & 16) != 0) {
            scrollAnchorBehaviourType = scrollAnchorData.behaviourType;
        }
        ScrollAnchorBehaviourType scrollAnchorBehaviourType2 = scrollAnchorBehaviourType;
        boolean z2 = z;
        return scrollAnchorData.copy(str, str2, z2, num, scrollAnchorBehaviourType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnchorName() {
        return this.anchorName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getScrollToAnchorPosition() {
        return this.scrollToAnchorPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAnchorItemCount() {
        return this.anchorItemCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScrollAnchorBehaviourType getBehaviourType() {
        return this.behaviourType;
    }

    @NotNull
    public final ScrollAnchorData copy(String scrollAnchorId, String anchorName, boolean scrollToAnchorPosition, Integer anchorItemCount, ScrollAnchorBehaviourType behaviourType) {
        return new ScrollAnchorData(scrollAnchorId, anchorName, scrollToAnchorPosition, anchorItemCount, behaviourType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollAnchorData)) {
            return false;
        }
        ScrollAnchorData scrollAnchorData = (ScrollAnchorData) other;
        return Intrinsics.e(this.scrollAnchorId, scrollAnchorData.scrollAnchorId) && Intrinsics.e(this.anchorName, scrollAnchorData.anchorName) && this.scrollToAnchorPosition == scrollAnchorData.scrollToAnchorPosition && Intrinsics.e(this.anchorItemCount, scrollAnchorData.anchorItemCount) && this.behaviourType == scrollAnchorData.behaviourType;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public Integer getAnchorItemCount() {
        return this.anchorItemCount;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public String getAnchorName() {
        return this.anchorName;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public ScrollAnchorBehaviourType getBehaviourType() {
        return this.behaviourType;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public String getScrollAnchorId() {
        return this.scrollAnchorId;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public boolean getScrollToAnchorPosition() {
        return this.scrollToAnchorPosition;
    }

    public int hashCode() {
        String str = this.scrollAnchorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.anchorName;
        int iC = w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.scrollToAnchorPosition);
        Integer num = this.anchorItemCount;
        int iHashCode2 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        ScrollAnchorBehaviourType scrollAnchorBehaviourType = this.behaviourType;
        return iHashCode2 + (scrollAnchorBehaviourType != null ? scrollAnchorBehaviourType.hashCode() : 0);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor
    public void setScrollAnchorId(String str) {
        this.scrollAnchorId = str;
    }

    @NotNull
    public String toString() {
        String str = this.scrollAnchorId;
        String str2 = this.anchorName;
        boolean z = this.scrollToAnchorPosition;
        Integer num = this.anchorItemCount;
        ScrollAnchorBehaviourType scrollAnchorBehaviourType = this.behaviourType;
        StringBuilder sbW = w.w("ScrollAnchorData(scrollAnchorId=", str, ", anchorName=", str2, ", scrollToAnchorPosition=");
        sbW.append(z);
        sbW.append(", anchorItemCount=");
        sbW.append(num);
        sbW.append(", behaviourType=");
        sbW.append(scrollAnchorBehaviourType);
        sbW.append(")");
        return sbW.toString();
    }

    public ScrollAnchorData(String str, String str2, boolean z, Integer num, ScrollAnchorBehaviourType scrollAnchorBehaviourType) {
        this.scrollAnchorId = str;
        this.anchorName = str2;
        this.scrollToAnchorPosition = z;
        this.anchorItemCount = num;
        this.behaviourType = scrollAnchorBehaviourType;
    }

    public ScrollAnchorData() {
        this(null, null, false, null, null, 31, null);
    }
}
