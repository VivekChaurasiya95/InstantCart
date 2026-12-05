package in.swiggy.android.imPdp.giftcard;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.compose.foundation.text.contextmenu.internal.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.dls.common_component_kit.model.l;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52761a;
    public final /* synthetic */ GiftCardCustomizationHybridFragment b;

    public /* synthetic */ h(GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment, int i2) {
        this.f52761a = i2;
        this.b = giftCardCustomizationHybridFragment;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        switch (this.f52761a) {
            case 0:
                in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e eVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.e) obj;
                boolean z = eVar instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.d;
                final GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = this.b;
                if (z && giftCardCustomizationHybridFragment.A0 == null) {
                    AsyncViewStub asyncViewStub = ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).D;
                    asyncViewStub.getClass();
                    asyncViewStub.a(new androidx.asynclayoutinflater.view.e() { // from class: in.swiggy.android.imPdp.giftcard.g
                        @Override // androidx.asynclayoutinflater.view.e
                        public final void b(int i2, View view, ViewGroup viewGroup) {
                            int i3 = GiftCardCustomizationHybridFragment.c1;
                            view.getClass();
                            giftCardCustomizationHybridFragment.A0 = view;
                            view.setVisibility(0);
                            ShimmerFrameLayout shimmerFrameLayout = view instanceof ShimmerFrameLayout ? (ShimmerFrameLayout) view : null;
                            if (shimmerFrameLayout != null) {
                                shimmerFrameLayout.startShimmer();
                            }
                        }
                    });
                }
                ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).C.setVisibility(z ? 0 : 8);
                if (!z) {
                    View view = giftCardCustomizationHybridFragment.A0;
                    ShimmerFrameLayout shimmerFrameLayout = view instanceof ShimmerFrameLayout ? (ShimmerFrameLayout) view : null;
                    if (shimmerFrameLayout != null) {
                        shimmerFrameLayout.stopShimmer();
                    }
                }
                boolean z2 = eVar instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.c;
                ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).F.setVisibility(z2 ? 8 : 0);
                ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).A.setVisibility(z2 ? 8 : 0);
                if (z2) {
                    GiftCardCustomizationHybridFragment.A1(giftCardCustomizationHybridFragment);
                }
                if (eVar instanceof in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) {
                    in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b bVar = (in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.b) eVar;
                    if (bVar.r != null) {
                        FrameLayout frameLayout = ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).y;
                        String string = giftCardCustomizationHybridFragment.getString(in.swiggy.android.compose.instamart.giftcard.customization.c.gift_card_customization_save_error);
                        string.getClass();
                        new j(frameLayout, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(string);
                    }
                    ImageView imageView = ((in.swiggy.android.imPdp.databinding.a) giftCardCustomizationHybridFragment.t1()).z;
                    imageView.getClass();
                    z.E(imageView, n.s(bVar), new GiftCardCustomizationHybridFragment$observeImage$1$1$1$2(0, giftCardCustomizationHybridFragment, GiftCardCustomizationHybridFragment.class, "startEnterWhenReady", "startEnterWhenReady()V", 0), new GiftCardCustomizationHybridFragment$observeImage$1$1$1$3(0, giftCardCustomizationHybridFragment, GiftCardCustomizationHybridFragment.class, "startEnterWhenReady", "startEnterWhenReady()V", 0));
                }
                break;
            default:
                if (((in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.a) obj) != null) {
                    int i2 = GiftCardCustomizationHybridFragment.c1;
                    this.b.C1();
                }
                break;
        }
        return Unit.f87273a;
    }
}
