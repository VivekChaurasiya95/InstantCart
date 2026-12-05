package com.swiggy.android.dw.renderer.view.ui.view;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.j;
import com.airbnb.lottie.z;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.widget.instamart.item.component.u0;
import in.swiggy.dls.componentkit.nba.NBAItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.im.componentkit.items.CreativeImage;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25750a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f25750a = i2;
        this.b = obj;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        int i2 = this.f25750a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                f.q((f) obj2, (com.airbnb.lottie.j) obj);
                break;
            case 1:
                String str = (String) obj2;
                Throwable th = (Throwable) obj;
                if (str == null) {
                    str = "LottieBindingAdapter";
                }
                w.l(str, th);
                break;
            case 2:
                ((Function0) obj2).invoke();
                break;
            case 3:
                ((in.swiggy.android.web.loader.a) obj2).f68591f.f((com.airbnb.lottie.j) obj);
                break;
            case 4:
                ((u0) obj2).b();
                break;
            case 5:
                ((NBAItem) obj2).f81186a.f80419e.setVisibility(8);
                break;
            case 6:
                RestaurantListItem restaurantListItem = (RestaurantListItem) obj2;
                restaurantListItem.f81838a.f80398j.setVisibility(8);
                restaurantListItem.o = null;
                break;
            case 7:
                CreativeImage.c((CreativeImage) obj2, (com.airbnb.lottie.j) obj);
                break;
            default:
                final in.swiggy.dls.im.componentkit.utils.c cVar = (in.swiggy.dls.im.componentkit.utils.c) obj2;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                if (jVar != null) {
                    final LottieAnimationView lottieAnimationView = cVar.f84333a;
                    lottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    final boolean z = cVar.b;
                    lottieAnimationView.d(new a0() { // from class: in.swiggy.dls.im.componentkit.utils.a
                        @Override // com.airbnb.lottie.a0
                        public final void a(j jVar2) {
                            boolean z2 = cVar.f84334c;
                            int i3 = 22;
                            boolean z3 = z;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            if (z3) {
                                com.airbnb.lottie.model.e eVar = new com.airbnb.lottie.model.e("ItemCard_border", "**", "Stroke 1");
                                PointF pointF = b0.f14127a;
                                lottieAnimationView2.e(eVar, 4, new in.swiggy.android.widget.dish.compose.factory.d(i3));
                                lottieAnimationView2.e(new com.airbnb.lottie.model.e("Fill_white", "**", "Fill 1"), 4, new in.swiggy.android.widget.dish.compose.factory.d(i3));
                                return;
                            }
                            com.airbnb.lottie.model.e eVar2 = new com.airbnb.lottie.model.e("PDP_border", "**", "Stroke 1");
                            PointF pointF2 = b0.f14127a;
                            lottieAnimationView2.e(eVar2, 4, new in.swiggy.android.widget.dish.compose.factory.d(i3));
                            Integer numValueOf = z2 ? Integer.valueOf(Color.argb(102, 0, 0, 0)) : null;
                            if (z2) {
                                lottieAnimationView2.e(new com.airbnb.lottie.model.e("Fill_white", "Group 1", "Fill 1"), 1, new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(numValueOf, 17));
                            }
                        }
                    });
                    lottieAnimationView.setComposition(jVar);
                }
                break;
        }
    }
}
