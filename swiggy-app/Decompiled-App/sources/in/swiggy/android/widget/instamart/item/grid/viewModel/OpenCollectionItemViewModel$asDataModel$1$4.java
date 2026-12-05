package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.content.SharedPreferences;
import android.graphics.Color;
import com.facebook.shimmer.ScreenIdleAndInViewportShimmerFrameLayout;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OpenCollectionItemViewModel$asDataModel$1$4 extends FunctionReferenceImpl implements Function2<androidx.viewbinding.a, ItemBadgeType, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.viewbinding.a aVar = (androidx.viewbinding.a) obj;
        ItemBadgeType itemBadgeType = (ItemBadgeType) obj2;
        aVar.getClass();
        w1 w1Var = (w1) this.receiver;
        w1Var.getClass();
        if ((aVar instanceof in.swiggy.android.widget_instamart_item.databinding.j ? (in.swiggy.android.widget_instamart_item.databinding.j) aVar : null) != null) {
            boolean z = false;
            if (w1Var.R || !w1Var.N1().getInStock()) {
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(((in.swiggy.android.widget_instamart_item.databinding.j) aVar).f79132d, 8, false);
            } else {
                w1Var.R = true;
                ScreenIdleAndInViewportShimmerFrameLayout screenIdleAndInViewportShimmerFrameLayout = ((in.swiggy.android.widget_instamart_item.databinding.j) aVar).f79132d;
                in.swiggy.android.widget.rxcards.viewmodels.rdg.h.y(screenIdleAndInViewportShimmerFrameLayout, 0, false);
                Lazy lazy = in.swiggy.dls.im.componentkit.utils.e.f84340a;
                screenIdleAndInViewportShimmerFrameLayout.setBackgroundColor((itemBadgeType == null ? -1 : in.swiggy.dls.im.componentkit.utils.d.f84339a[itemBadgeType.ordinal()]) == 1 ? Color.parseColor("#BFFDD671") : Color.parseColor("#BFFF8AC4"));
                SharedPreferences sharedPreferences = w1Var.T0().f74131i;
                sharedPreferences.getClass();
                if (!in.swiggy.dls.im.componentkit.utils.f.b(sharedPreferences, "HANDPICKED_SESSION_KEY") && sharedPreferences.getInt("NUMBER_OF_HANDPICKED_ANIMATION_PLAYED_IN_SESSION_KEY", 0) < 2) {
                    screenIdleAndInViewportShimmerFrameLayout.setVisibility(0);
                    screenIdleAndInViewportShimmerFrameLayout.setCallBackInterface(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(sharedPreferences, screenIdleAndInViewportShimmerFrameLayout, z, 25));
                    screenIdleAndInViewportShimmerFrameLayout.runIfInViewportShimmerAnimation();
                }
            }
        }
        return Unit.f87273a;
    }
}
