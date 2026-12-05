package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedMediaCardsSection;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridWidgetItem;", "cards", "", "", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "animationConfig", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;)V", "getCards", "()Ljava/util/List;", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "getAnimationConfig", "()Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "getItemsCount", "", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AnimatedMediaCardsSection extends GridWidgetItem {
    private final ContainerAnimation animationConfig;
    private final List<Object> cards;

    @NotNull
    private final FavouriteItemStyle style;

    public AnimatedMediaCardsSection(List<? extends Object> list, @NotNull FavouriteItemStyle favouriteItemStyle, ContainerAnimation containerAnimation) {
        favouriteItemStyle.getClass();
        this.cards = list;
        this.style = favouriteItemStyle;
        this.animationConfig = containerAnimation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnimatedMediaCardsSection copy$default(AnimatedMediaCardsSection animatedMediaCardsSection, List list, FavouriteItemStyle favouriteItemStyle, ContainerAnimation containerAnimation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = animatedMediaCardsSection.cards;
        }
        if ((i2 & 2) != 0) {
            favouriteItemStyle = animatedMediaCardsSection.style;
        }
        if ((i2 & 4) != 0) {
            containerAnimation = animatedMediaCardsSection.animationConfig;
        }
        return animatedMediaCardsSection.copy(list, favouriteItemStyle, containerAnimation);
    }

    public final List<Object> component1() {
        return this.cards;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    @NotNull
    public final AnimatedMediaCardsSection copy(List<? extends Object> cards, @NotNull FavouriteItemStyle style, ContainerAnimation animationConfig) {
        style.getClass();
        return new AnimatedMediaCardsSection(cards, style, animationConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimatedMediaCardsSection)) {
            return false;
        }
        AnimatedMediaCardsSection animatedMediaCardsSection = (AnimatedMediaCardsSection) other;
        return Intrinsics.e(this.cards, animatedMediaCardsSection.cards) && Intrinsics.e(this.style, animatedMediaCardsSection.style) && Intrinsics.e(this.animationConfig, animatedMediaCardsSection.animationConfig);
    }

    public final ContainerAnimation getAnimationConfig() {
        return this.animationConfig;
    }

    public final List<Object> getCards() {
        return this.cards;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public int getItemsCount() {
        List<Object> list = this.cards;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @NotNull
    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        List<Object> list = this.cards;
        int iHashCode = (this.style.hashCode() + ((list == null ? 0 : list.hashCode()) * 31)) * 31;
        ContainerAnimation containerAnimation = this.animationConfig;
        return iHashCode + (containerAnimation != null ? containerAnimation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AnimatedMediaCardsSection(cards=" + this.cards + ", style=" + this.style + ", animationConfig=" + this.animationConfig + ")";
    }

    public /* synthetic */ AnimatedMediaCardsSection(List list, FavouriteItemStyle favouriteItemStyle, ContainerAnimation containerAnimation, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, favouriteItemStyle, (i2 & 4) != 0 ? null : containerAnimation);
    }
}
