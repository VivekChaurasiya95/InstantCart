package in.swiggy.android.tejas.commons.feature.home.model.pageconfig;

import com.swiggy.gandalf.widgets.v2.CartCroutonWidget;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/HomeCartCroutonWidget;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/HomeConfig;", "widget", "Lcom/swiggy/gandalf/widgets/v2/CartCroutonWidget;", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/CartCroutonWidget;)V", "getWidget", "()Lcom/swiggy/gandalf/widgets/v2/CartCroutonWidget;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HomeCartCroutonWidget extends HomeConfig {

    @NotNull
    private final CartCroutonWidget widget;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeCartCroutonWidget(@NotNull CartCroutonWidget cartCroutonWidget) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        cartCroutonWidget.getClass();
        this.widget = cartCroutonWidget;
    }

    public static /* synthetic */ HomeCartCroutonWidget copy$default(HomeCartCroutonWidget homeCartCroutonWidget, CartCroutonWidget cartCroutonWidget, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cartCroutonWidget = homeCartCroutonWidget.widget;
        }
        return homeCartCroutonWidget.copy(cartCroutonWidget);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CartCroutonWidget getWidget() {
        return this.widget;
    }

    @NotNull
    public final HomeCartCroutonWidget copy(@NotNull CartCroutonWidget widget) {
        widget.getClass();
        return new HomeCartCroutonWidget(widget);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HomeCartCroutonWidget) && Intrinsics.e(this.widget, ((HomeCartCroutonWidget) other).widget);
    }

    @NotNull
    public final CartCroutonWidget getWidget() {
        return this.widget;
    }

    public int hashCode() {
        return this.widget.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeCartCroutonWidget(widget=" + this.widget + ")";
    }
}
