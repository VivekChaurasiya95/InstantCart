package in.swiggy.android.tejas.commons.container.model;

import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0013\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fHÆ\u0003Ja\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\b\u0002\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lin/swiggy/android/tejas/commons/container/model/ContainerData;", "", "id", "", "containerHeader", "Lin/swiggy/android/tejas/commons/container/model/ContainerHeader;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;", "animation", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "containerStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "listingCardEntity", "", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/container/model/ContainerHeader;Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getContainerHeader", "()Lin/swiggy/android/tejas/commons/container/model/ContainerHeader;", "getBackground", "()Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;", "getAnimation", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getListingCardEntity", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerData {
    private final ContainerAnimation animation;
    private final ContainerBackground background;

    @NotNull
    private final ContainerHeader containerHeader;
    private final ItemStyle containerStyle;

    @NotNull
    private final String id;

    @NotNull
    private final List<ListingCardEntity<?>> listingCardEntity;
    private final ContainerStyle style;

    /* JADX WARN: Multi-variable type inference failed */
    public ContainerData(@NotNull String str, @NotNull ContainerHeader containerHeader, ContainerBackground containerBackground, ContainerAnimation containerAnimation, ContainerStyle containerStyle, ItemStyle itemStyle, @NotNull List<? extends ListingCardEntity<?>> list) {
        str.getClass();
        containerHeader.getClass();
        list.getClass();
        this.id = str;
        this.containerHeader = containerHeader;
        this.background = containerBackground;
        this.animation = containerAnimation;
        this.style = containerStyle;
        this.containerStyle = itemStyle;
        this.listingCardEntity = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContainerData copy$default(ContainerData containerData, String str, ContainerHeader containerHeader, ContainerBackground containerBackground, ContainerAnimation containerAnimation, ContainerStyle containerStyle, ItemStyle itemStyle, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerData.id;
        }
        if ((i2 & 2) != 0) {
            containerHeader = containerData.containerHeader;
        }
        if ((i2 & 4) != 0) {
            containerBackground = containerData.background;
        }
        if ((i2 & 8) != 0) {
            containerAnimation = containerData.animation;
        }
        if ((i2 & 16) != 0) {
            containerStyle = containerData.style;
        }
        if ((i2 & 32) != 0) {
            itemStyle = containerData.containerStyle;
        }
        if ((i2 & 64) != 0) {
            list = containerData.listingCardEntity;
        }
        ItemStyle itemStyle2 = itemStyle;
        List list2 = list;
        ContainerStyle containerStyle2 = containerStyle;
        ContainerBackground containerBackground2 = containerBackground;
        return containerData.copy(str, containerHeader, containerBackground2, containerAnimation, containerStyle2, itemStyle2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerHeader getContainerHeader() {
        return this.containerHeader;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerBackground getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerAnimation getAnimation() {
        return this.animation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContainerStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ItemStyle getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final List<ListingCardEntity<?>> component7() {
        return this.listingCardEntity;
    }

    @NotNull
    public final ContainerData copy(@NotNull String id, @NotNull ContainerHeader containerHeader, ContainerBackground background, ContainerAnimation animation, ContainerStyle style, ItemStyle containerStyle, @NotNull List<? extends ListingCardEntity<?>> listingCardEntity) {
        id.getClass();
        containerHeader.getClass();
        listingCardEntity.getClass();
        return new ContainerData(id, containerHeader, background, animation, style, containerStyle, listingCardEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerData)) {
            return false;
        }
        ContainerData containerData = (ContainerData) other;
        return Intrinsics.e(this.id, containerData.id) && Intrinsics.e(this.containerHeader, containerData.containerHeader) && Intrinsics.e(this.background, containerData.background) && Intrinsics.e(this.animation, containerData.animation) && Intrinsics.e(this.style, containerData.style) && Intrinsics.e(this.containerStyle, containerData.containerStyle) && Intrinsics.e(this.listingCardEntity, containerData.listingCardEntity);
    }

    public final ContainerAnimation getAnimation() {
        return this.animation;
    }

    public final ContainerBackground getBackground() {
        return this.background;
    }

    @NotNull
    public final ContainerHeader getContainerHeader() {
        return this.containerHeader;
    }

    public final ItemStyle getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<ListingCardEntity<?>> getListingCardEntity() {
        return this.listingCardEntity;
    }

    public final ContainerStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        int iHashCode = (this.containerHeader.hashCode() + (this.id.hashCode() * 31)) * 31;
        ContainerBackground containerBackground = this.background;
        int iHashCode2 = (iHashCode + (containerBackground == null ? 0 : containerBackground.hashCode())) * 31;
        ContainerAnimation containerAnimation = this.animation;
        int iHashCode3 = (iHashCode2 + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31;
        ContainerStyle containerStyle = this.style;
        int iHashCode4 = (iHashCode3 + (containerStyle == null ? 0 : containerStyle.hashCode())) * 31;
        ItemStyle itemStyle = this.containerStyle;
        return this.listingCardEntity.hashCode() + ((iHashCode4 + (itemStyle != null ? itemStyle.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        ContainerHeader containerHeader = this.containerHeader;
        ContainerBackground containerBackground = this.background;
        ContainerAnimation containerAnimation = this.animation;
        ContainerStyle containerStyle = this.style;
        ItemStyle itemStyle = this.containerStyle;
        List<ListingCardEntity<?>> list = this.listingCardEntity;
        StringBuilder sb = new StringBuilder("ContainerData(id=");
        sb.append(str);
        sb.append(", containerHeader=");
        sb.append(containerHeader);
        sb.append(", background=");
        sb.append(containerBackground);
        sb.append(", animation=");
        sb.append(containerAnimation);
        sb.append(", style=");
        sb.append(containerStyle);
        sb.append(", containerStyle=");
        sb.append(itemStyle);
        sb.append(", listingCardEntity=");
        return a1.m(sb, list, ")");
    }
}
