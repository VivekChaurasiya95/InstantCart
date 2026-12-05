package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Widget;", "", "container", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer;)V", "getContainer", "()Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer;", "setContainer", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Widget {

    @SerializedName("data")
    private CardContainer container;

    public /* synthetic */ Widget(CardContainer cardContainer, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cardContainer);
    }

    public static /* synthetic */ Widget copy$default(Widget widget, CardContainer cardContainer, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cardContainer = widget.container;
        }
        return widget.copy(cardContainer);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CardContainer getContainer() {
        return this.container;
    }

    @NotNull
    public final Widget copy(CardContainer container) {
        return new Widget(container);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Widget) && Intrinsics.e(this.container, ((Widget) other).container);
    }

    public final CardContainer getContainer() {
        return this.container;
    }

    public int hashCode() {
        CardContainer cardContainer = this.container;
        if (cardContainer == null) {
            return 0;
        }
        return cardContainer.hashCode();
    }

    public final void setContainer(CardContainer cardContainer) {
        this.container = cardContainer;
    }

    @NotNull
    public String toString() {
        return "Widget(container=" + this.container + ")";
    }

    public Widget(CardContainer cardContainer) {
        this.container = cardContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Widget() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
