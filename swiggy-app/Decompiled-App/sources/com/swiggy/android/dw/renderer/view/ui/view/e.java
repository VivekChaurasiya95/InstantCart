package com.swiggy.android.dw.renderer.view.ui.view;

import android.animation.StateListAnimator;
import android.graphics.Rect;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.j0;
import com.airbnb.lottie.z;
import com.swiggy.android.dw.schema.model.v2.e0;
import com.swiggy.android.dw.schema.properties.s4;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingBoldV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import in.swiggy.dls.componentkit.nba.NBAItem;
import in.swiggy.dls.componentkit.tabs.MediaItemView;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25751a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25752c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f25751a = i2;
        this.b = obj;
        this.f25752c = obj2;
    }

    @Override // com.airbnb.lottie.z
    public final void onResult(Object obj) {
        Rect rect;
        int i2 = this.f25751a;
        Object obj2 = this.f25752c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj3;
                s4 s4Var = ((e0) obj2).f26021i;
                fVar.getViewContext().d("", s4Var != null ? fVar.getViewContext().b(s4Var, fVar.getLayoutParams().width, fVar.getLayoutParams().height) : null, fVar);
                break;
            case 1:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) obj3;
                in.swiggy.android.blpathways.datamodel.b bVar = (in.swiggy.android.blpathways.datamodel.b) obj2;
                dLSLottieAnimationView.setImageAssetsFolder("remote_lottie_images/");
                dLSLottieAnimationView.setComposition((com.airbnb.lottie.j) obj);
                dLSLottieAnimationView.setRepeatCount(bVar.f30575e);
                dLSLottieAnimationView.setRepeatMode(bVar.f30576f);
                j0 j0Var = new j0(dLSLottieAnimationView);
                for (Map.Entry entry : bVar.f30574d.entrySet()) {
                    j0Var.a((String) entry.getKey(), (String) entry.getValue());
                }
                dLSLottieAnimationView.setTextDelegate(j0Var);
                break;
            case 2:
                in.swiggy.android.clusterwidget.databinding.f fVar2 = (in.swiggy.android.clusterwidget.databinding.f) obj3;
                ClusterWidget clusterWidget = (ClusterWidget) obj2;
                com.airbnb.lottie.j jVar = (com.airbnb.lottie.j) obj;
                int i3 = ClusterWidget.C;
                fVar2.w.setImageAssetsFolder("remote_lottie_images/");
                fVar2.w.setComposition(jVar);
                if (jVar != null && (rect = jVar.f14299k) != null && clusterWidget.f31086c <= 0 && rect.height() > 0 && rect.width() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    float fWidth = jVar.f14299k.width() / jVar.f14299k.height();
                    FrameLayout frameLayout = fVar2.x;
                    int i4 = clusterWidget.f31087d;
                    frameLayout.setLayoutParams(new androidx.constraintlayout.widget.e(i4, (int) (i4 / fWidth)));
                    break;
                }
                break;
            case 3:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj3;
                String str = (String) obj2;
                com.airbnb.lottie.j jVar2 = (com.airbnb.lottie.j) obj;
                if (Intrinsics.e(lottieAnimationView.getTag(in.swiggy.android.commonapp.h.surgeLottieView), str)) {
                    lottieAnimationView.setComposition(jVar2);
                    lottieAnimationView.setRepeatCount(-1);
                    lottieAnimationView.postDelayed(new in.swiggy.android.imPdp.views.g(12, lottieAnimationView, str), 500L);
                    break;
                }
                break;
            case 4:
                in.swiggy.android.commonsui.utils.f fVar3 = (in.swiggy.android.commonsui.utils.f) obj3;
                String str2 = (String) obj2;
                Throwable th = (Throwable) obj;
                try {
                    kotlin.k kVar = Result.b;
                    if (fVar3 != null) {
                        fVar3.a(AssetType.LOTTIE, str2, new in.swiggy.android.commonsui.utils.c(th));
                    }
                } catch (Throwable th2) {
                    kotlin.k kVar2 = Result.b;
                    new Result.Failure(th2);
                    return;
                }
                break;
            case 5:
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) obj2;
                com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) obj;
                int i5 = HorizontalMenuItem.n;
                if (((HorizontalMenuItem) obj3).o()) {
                    lottieAnimationView2.setComposition(jVar3);
                    lottieAnimationView2.setRepeatCount(0);
                    lottieAnimationView2.j();
                    break;
                }
                break;
            case 6:
                LottieAnimationView lottieAnimationView3 = (LottieAnimationView) obj2;
                com.airbnb.lottie.j jVar4 = (com.airbnb.lottie.j) obj;
                StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                if (((RecommendedDishFirstRevampedItemToingBoldV2) obj3).o()) {
                    lottieAnimationView3.setComposition(jVar4);
                    lottieAnimationView3.setRepeatCount(0);
                    lottieAnimationView3.j();
                    break;
                }
                break;
            case 7:
                LottieAnimationView lottieAnimationView4 = (LottieAnimationView) obj2;
                com.airbnb.lottie.j jVar5 = (com.airbnb.lottie.j) obj;
                int i6 = RecommendedDishFirstRevampedItemToingV2.o;
                if (((RecommendedDishFirstRevampedItemToingV2) obj3).o()) {
                    lottieAnimationView4.setComposition(jVar5);
                    lottieAnimationView4.setRepeatCount(0);
                    lottieAnimationView4.j();
                    break;
                }
                break;
            case 8:
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) obj3;
                in.swiggy.dls.componentkit.lottie.a aVar = (in.swiggy.dls.componentkit.lottie.a) obj2;
                int i7 = NBAItem.f81185d;
                dLSLottieAnimationView2.setComposition((com.airbnb.lottie.j) obj);
                dLSLottieAnimationView2.setVisibility(0);
                dLSLottieAnimationView2.setRepeatCount(aVar.f80912c);
                dLSLottieAnimationView2.setRepeatMode(aVar.b);
                dLSLottieAnimationView2.j();
                break;
            default:
                MediaItemView mediaItemView = (MediaItemView) obj3;
                mediaItemView.a((AppCompatImageView) mediaItemView.f82109a.f44996e, ((in.swiggy.dls.componentkit.tabs.f) obj2).f82137d);
                break;
        }
    }
}
