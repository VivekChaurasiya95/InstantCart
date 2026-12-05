package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

import android.animation.AnimatorInflater;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneBanner;
import in.swiggy.android.dls.p;
import in.swiggy.android.dls.textview.q;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.databinding.l0;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.i;
import in.swiggy.dls.componentkit.overlay.j;
import in.swiggy.dls.componentkit.overlay.k;
import in.swiggy.dls.componentkit.overlay.l;
import in.swiggy.dls.componentkit.overlay.n;
import in.swiggy.dls.componentkit.overlay.o;
import in.swiggy.dls.componentkit.overlay.v2.OverlayV2;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lin/swiggy/dls/componentkit/nuggets/imagechicletcard/ImageChicletCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/nuggets/imagechicletcard/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/nuggets/imagechicletcard/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/nuggets/imagechicletcard/e;)V", "", "favorite", "setFavorite", "(Z)V", "showSecondaryAd", "setSecondaryAdTag", "Lin/swiggy/android/dls/onelabel/e;", "oneBannerInfo", "setOneBannerData", "(Lin/swiggy/android/dls/onelabel/e;)V", "Landroid/view/View;", "getFavoriteView", "()Landroid/view/View;", "favoriteView", "Lin/swiggy/android/dls/onelabel/OneBanner;", "getOneBanner", "()Lin/swiggy/android/dls/onelabel/OneBanner;", "oneBanner", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getChicletImage", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "chicletImage", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageChicletCard extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f81205a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f81206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AppCompatImageView f81207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.componentkit.util.b f81208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f81209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageChicletCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ImageChicletCard$binding$1.b);
        aVarO.getClass();
        l0 l0Var = (l0) aVarO;
        this.f81205a = l0Var;
        l0Var.f80567a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        OneBanner oneBanner = l0Var.f80571f;
        float elevation = getChicletImage().getElevation();
        Resources resources = getResources();
        resources.getClass();
        oneBanner.setTranslationZ(elevation + resources.getDimensionPixelSize(h.spacing_xxx_small));
    }

    private final ImageCard getChicletImage() {
        return this.f81205a.f80568c;
    }

    private final View getFavoriteView() {
        LottieAnimationView lottieAnimationView = this.f81206c;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        AppCompatImageView appCompatImageView = this.f81207d;
        if (appCompatImageView != null) {
            return appCompatImageView;
        }
        defpackage.e.f("Favorite icon has not been inflated");
        return null;
    }

    private final OneBanner getOneBanner() {
        return this.f81205a.f80571f;
    }

    public static void l(final ImageChicletCard imageChicletCard) {
        in.swiggy.android.dls.c cVar;
        Function0 function0;
        final int i2 = 1;
        boolean z = !imageChicletCard.f81209f;
        e eVar = imageChicletCard.b;
        if (eVar != null && eVar.f81225j) {
            imageChicletCard.m(z);
            e eVar2 = imageChicletCard.b;
            if (eVar2 == null || (cVar = eVar2.f81224i) == null || (function0 = cVar.b) == null) {
                return;
            }
            function0.invoke();
            return;
        }
        LottieAnimationView lottieAnimationView = imageChicletCard.f81206c;
        if (lottieAnimationView == null) {
            View viewInflate = imageChicletCard.f81205a.f80570e.inflate();
            viewInflate.getClass();
            lottieAnimationView = (LottieAnimationView) viewInflate;
            imageChicletCard.f81206c = lottieAnimationView;
            imageChicletCard.f81208e = new in.swiggy.dls.componentkit.util.b(lottieAnimationView);
        }
        final int i3 = 0;
        lottieAnimationView.setVisibility(0);
        in.swiggy.dls.componentkit.util.b bVar = imageChicletCard.f81208e;
        if (bVar != null) {
            float elevation = imageChicletCard.getChicletImage().getElevation();
            e eVar3 = imageChicletCard.b;
            bVar.c(z, elevation, eVar3 != null ? eVar3.f81224i : null, new Function0(imageChicletCard) { // from class: in.swiggy.dls.componentkit.nuggets.imagechicletcard.d
                public final /* synthetic */ ImageChicletCard b;

                {
                    this.b = imageChicletCard;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    ImageChicletCard imageChicletCard2 = this.b;
                    switch (i4) {
                        case 0:
                            AppCompatImageView appCompatImageView = imageChicletCard2.f81207d;
                            if (appCompatImageView != null) {
                                appCompatImageView.setVisibility(4);
                            }
                            break;
                        default:
                            imageChicletCard2.m(imageChicletCard2.f81209f);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0(imageChicletCard) { // from class: in.swiggy.dls.componentkit.nuggets.imagechicletcard.d
                public final /* synthetic */ ImageChicletCard b;

                {
                    this.b = imageChicletCard;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    ImageChicletCard imageChicletCard2 = this.b;
                    switch (i4) {
                        case 0:
                            AppCompatImageView appCompatImageView = imageChicletCard2.f81207d;
                            if (appCompatImageView != null) {
                                appCompatImageView.setVisibility(4);
                            }
                            break;
                        default:
                            imageChicletCard2.m(imageChicletCard2.f81209f);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
        }
    }

    private final void setOneBannerData(in.swiggy.android.dls.onelabel.e oneBannerInfo) {
        getOneBanner().setVisibility(oneBannerInfo != null ? 0 : 8);
        if (oneBannerInfo instanceof in.swiggy.android.dls.onelabel.b) {
            getOneBanner().setDataModel((in.swiggy.android.dls.onelabel.e) new in.swiggy.android.dls.onelabel.b(((in.swiggy.android.dls.onelabel.b) oneBannerInfo).f45179a));
            OneBanner oneBanner = getOneBanner();
            ViewGroup.LayoutParams layoutParams = oneBanner.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            int i2 = in.swiggy.dls.componentkit.g.chiclet_image_card;
            eVar.v = i2;
            eVar.t = i2;
            eVar.f9453i = getId();
            eVar.setMargins(0, 0, 0, 0);
            oneBanner.setLayoutParams(eVar);
            ImageCard chicletImage = getChicletImage();
            ViewGroup.LayoutParams layoutParams2 = chicletImage.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
            eVar2.setMargins(0, getResources().getDimensionPixelSize(h.spacing_xxx_small), 0, 0);
            chicletImage.setLayoutParams(eVar2);
            return;
        }
        if (oneBannerInfo instanceof in.swiggy.android.dls.onelabel.d) {
            in.swiggy.android.dls.onelabel.d dVar = (in.swiggy.android.dls.onelabel.d) oneBannerInfo;
            getOneBanner().setDataModel((in.swiggy.android.dls.onelabel.e) new in.swiggy.android.dls.onelabel.d(dVar.f45181a, dVar.b));
            OneBanner oneBanner2 = getOneBanner();
            ViewGroup.LayoutParams layoutParams3 = oneBanner2.getLayoutParams();
            if (layoutParams3 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams3;
            int i3 = in.swiggy.dls.componentkit.g.chiclet_image_card;
            eVar3.v = i3;
            eVar3.t = i3;
            eVar3.f9453i = getId();
            eVar3.setMargins(0, 0, 0, 0);
            oneBanner2.setLayoutParams(eVar3);
            ImageCard chicletImage2 = getChicletImage();
            ViewGroup.LayoutParams layoutParams4 = chicletImage2.getLayoutParams();
            if (layoutParams4 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar4 = (androidx.constraintlayout.widget.e) layoutParams4;
            eVar4.setMargins(0, getResources().getDimensionPixelSize(h.spacing_xxx_small), 0, 0);
            chicletImage2.setLayoutParams(eVar4);
            return;
        }
        if (oneBannerInfo instanceof in.swiggy.android.dls.onelabel.a) {
            getOneBanner().setDataModel((in.swiggy.android.dls.onelabel.e) in.swiggy.android.dls.onelabel.a.f45178a);
            OneBanner oneBanner3 = getOneBanner();
            ViewGroup.LayoutParams layoutParams5 = oneBanner3.getLayoutParams();
            if (layoutParams5 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar5 = (androidx.constraintlayout.widget.e) layoutParams5;
            eVar5.v = -1;
            eVar5.t = in.swiggy.dls.componentkit.g.chiclet_image_card;
            eVar5.f9453i = getId();
            eVar5.setMargins(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
            oneBanner3.setLayoutParams(eVar5);
            ImageCard chicletImage3 = getChicletImage();
            ViewGroup.LayoutParams layoutParams6 = chicletImage3.getLayoutParams();
            if (layoutParams6 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar6 = (androidx.constraintlayout.widget.e) layoutParams6;
            eVar6.setMargins(0, 0, 0, 0);
            chicletImage3.setLayoutParams(eVar6);
            return;
        }
        if (oneBannerInfo instanceof in.swiggy.android.dls.onelabel.c) {
            OneBanner oneBanner4 = getOneBanner();
            String str = ((in.swiggy.android.dls.onelabel.c) oneBannerInfo).f45180a;
            oneBanner4.setDataModel((in.swiggy.android.dls.onelabel.e) new in.swiggy.android.dls.onelabel.c(str));
            OneBanner oneBanner5 = getOneBanner();
            ViewGroup.LayoutParams layoutParams7 = oneBanner5.getLayoutParams();
            if (layoutParams7 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar7 = (androidx.constraintlayout.widget.e) layoutParams7;
            eVar7.v = -1;
            eVar7.t = in.swiggy.dls.componentkit.g.chiclet_image_card;
            eVar7.f9453i = getId();
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_7dp);
            if (str.equals("BLACK")) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
                dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp);
            }
            eVar7.setMargins(dimensionPixelSize2, dimensionPixelSize, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
            oneBanner5.setLayoutParams(eVar7);
            ImageCard chicletImage4 = getChicletImage();
            ViewGroup.LayoutParams layoutParams8 = chicletImage4.getLayoutParams();
            if (layoutParams8 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar8 = (androidx.constraintlayout.widget.e) layoutParams8;
            eVar8.setMargins(0, 0, 0, 0);
            chicletImage4.setLayoutParams(eVar8);
        }
    }

    private final void setSecondaryAdTag(boolean showSecondaryAd) {
        l0 l0Var = this.f81205a;
        if (showSecondaryAd) {
            androidx.work.impl.utils.a.q(l0Var.b, false);
        } else {
            androidx.work.impl.utils.a.f(l0Var.b, false);
        }
    }

    public final void m(boolean z) {
        AppCompatImageView appCompatImageView = this.f81207d;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(z ? in.swiggy.dls.componentkit.f.dls_ck_fav_heart_filled : in.swiggy.dls.componentkit.f.dls_ck_fav_heart_unfilled);
        }
        AppCompatImageView appCompatImageView2 = this.f81207d;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.f81206c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
    }

    public final float n(float f2, float f3, int i2) {
        float f4 = i2;
        float f5 = ((f4 * f3) - f4) / 2.0f;
        float fC = r.c(f2, -f5, f5);
        ImageView imageView = getChicletImage().f45168a.b;
        imageView.setScaleX(f3);
        imageView.setScaleY(f3);
        imageView.setTranslationX(fC);
        return fC;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.componentkit.util.b bVar = this.f81208e;
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0380  */
    public void setDataModel(@NotNull e model) {
        StateListAnimator stateListAnimator;
        in.swiggy.dls.componentkit.overlay.f fVar;
        int iO;
        boolean zM;
        boolean zL;
        j hVar;
        String str;
        q qVarB;
        model.getClass();
        this.b = model;
        in.swiggy.android.dls.c cVar = model.f81224i;
        boolean z = cVar != null && cVar.f44036a;
        this.f81209f = z;
        l0 l0Var = this.f81205a;
        this.f81207d = l0Var.f80569d.f30562c;
        m(z);
        AppCompatImageView appCompatImageView = this.f81207d;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 25));
        }
        in.swiggy.android.dls.onelabel.e eVar = model.b;
        in.swiggy.android.widget.grid.meals.view.di.a aVar = model.f81223h;
        c cVar2 = model.f81218c;
        f fVar2 = model.f81220e;
        Boolean bool = model.f81219d;
        Map map = model.f81226k;
        PromotedPosition promotedPosition = model.n;
        setOneBannerData(eVar);
        Boolean bool2 = model.f81221f;
        Boolean bool3 = Boolean.TRUE;
        boolean z2 = Intrinsics.e(bool2, bool3) && promotedPosition == PromotedPosition.DEFAULT;
        boolean z3 = Intrinsics.e(bool2, bool3) && promotedPosition == PromotedPosition.TOP;
        if (Intrinsics.e(map.get(XPKeys.USE_OVERLAY2), "true")) {
            String str2 = fVar2 != null ? fVar2.f81229a : null;
            String str3 = fVar2 != null ? fVar2.b : null;
            if (promotedPosition == null) {
                promotedPosition = PromotedPosition.DEFAULT;
            }
            boolean z4 = (!Intrinsics.e(bool, bool3) || str2 == null || StringsKt.T(str2)) ? false : true;
            boolean z5 = aVar instanceof a ? ((a) aVar).f81210e : false;
            if (z4) {
                hVar = aVar instanceof b ? new i(Boolean.FALSE) : new in.swiggy.dls.componentkit.overlay.h(Boolean.FALSE, null, z5);
            } else if (aVar instanceof b) {
                hVar = new i(Boolean.valueOf(z2 && promotedPosition == PromotedPosition.DEFAULT));
            } else {
                hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z2), null, z5);
            }
            j jVar = hVar;
            if (!z4) {
                String str4 = cVar2 != null ? cVar2.f81212a : null;
                if (str4 == null) {
                    str4 = "";
                }
                str2 = str4.length() > 0 ? cVar2 != null ? cVar2.f81212a : null : "";
            }
            stateListAnimator = null;
            q qVarD = in.swiggy.dls.componentkit.overlay.v2.c.d(str2, jVar, z2, true, null, true, 16);
            q qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e((z4 || cVar2 == null) ? null : cVar2.f81213c);
            if (z4) {
                str = str3;
            } else {
                String str5 = cVar2 != null ? cVar2.b : null;
                if (str5 == null) {
                    str5 = "";
                }
                str = str5.length() > 0 ? cVar2 != null ? cVar2.b : null : "";
            }
            if (z4) {
                qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(str, jVar);
            } else {
                String str6 = cVar2 != null ? cVar2.b : null;
                if ((str6 != null ? str6 : "").length() > 0) {
                    qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(str, jVar);
                } else {
                    qVarB = null;
                }
            }
            OverlayGradient overlayGradient = z4 ? OverlayGradient.Inactive : OverlayGradient.Regular;
            Context context = getContext();
            context.getClass();
            in.swiggy.dls.componentkit.overlay.v2.a aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context, cVar2 != null ? cVar2.f81215e : null);
            boolean z6 = cVar2 != null || z4 || z2;
            com.google.common.util.concurrent.c.g(getChicletImage(), z6 ? new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarD, qVarB, aVarA, jVar, overlayGradient, z2 && !z4, true, false, 512) : null);
        } else {
            stateListAnimator = null;
            String str7 = fVar2 != null ? fVar2.f81229a : null;
            String str8 = fVar2 != null ? fVar2.b : null;
            Boolean bool4 = model.f81222g;
            boolean zBooleanValue = bool4 != null ? bool4.booleanValue() : false;
            if (promotedPosition == null) {
                promotedPosition = PromotedPosition.DEFAULT;
            }
            boolean z7 = (!Intrinsics.e(bool, bool3) || str7 == null || StringsKt.T(str7)) ? false : true;
            boolean z8 = aVar instanceof a ? ((a) aVar).f81210e : false;
            if (z7) {
                j iVar = aVar instanceof b ? new i(Boolean.FALSE) : new in.swiggy.dls.componentkit.overlay.h(Boolean.FALSE, null, z8);
                str7.getClass();
                fVar = new in.swiggy.dls.componentkit.overlay.f(new n(iVar, str7, str8));
            } else if (cVar2 != null) {
                String str9 = cVar2.f81213c;
                fVar = new in.swiggy.dls.componentkit.overlay.f(new o(aVar instanceof b ? new i(Boolean.valueOf(z2 && promotedPosition == PromotedPosition.DEFAULT)) : !StringsKt.T(str9) ? new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z2), str9, z8) : new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(z2), null, z8), cVar2.f81212a, cVar2.b, cVar2.f81215e, cVar2.f81214d, 32));
            } else {
                fVar = null;
            }
            boolean z9 = fVar != null || z2;
            in.swiggy.dls.componentkit.overlay.c cVar3 = aVar instanceof b ? in.swiggy.dls.componentkit.overlay.b.f81471a : in.swiggy.dls.componentkit.overlay.a.f81470a;
            if (!z9) {
                fVar = null;
            } else if (fVar == null) {
                fVar = new in.swiggy.dls.componentkit.overlay.f(zBooleanValue ? new l(cVar3) : new k(cVar3));
            }
            if (fVar != null) {
                fVar.f81475c = map;
            }
            com.google.android.play.core.splitinstall.o.v(getChicletImage(), fVar);
        }
        in.swiggy.dls.componentkit.nuggets.a aVar2 = model.f81217a;
        boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
        ImageCard chicletImage = getChicletImage();
        Context context2 = chicletImage.getContext();
        context2.getClass();
        if (m.s0(context2) == ThemeColorMode.Light) {
            iO = in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small;
        } else {
            Context context3 = chicletImage.getContext();
            context3.getClass();
            if (m.s0(context3) == ThemeColorMode.Dark) {
                iO = in.swiggy.dls.componentkit.f.dls_ck_ic_place_light_small_dark;
            } else {
                Resources.Theme theme = chicletImage.getContext().getTheme();
                theme.getClass();
                iO = m.O(theme, in.swiggy.android.dls.f.imageCardDefaultPlaceholder);
            }
        }
        chicletImage.setPlaceholder(com.bumptech.glide.e.q(chicletImage.getContext(), iO));
        if (aVar2 != null) {
            ImageCard chicletImage2 = getChicletImage();
            in.swiggy.android.dls.imageloading.e eVar2 = aVar2.f81204a;
            String str10 = eVar2.f45173a;
            in.swiggy.android.dls.imageloading.h hVar2 = eVar2.b;
            in.swiggy.android.dls.imageloading.g gVar = eVar2.f45174c;
            hVar2.getClass();
            gVar.getClass();
            chicletImage2.getClass();
            str10.getClass();
            o6.w(chicletImage2, gVar, hVar2.b(chicletImage2.getLayoutParams().height, chicletImage2.getLayoutParams().width, str10), chicletImage2.getImageView$lib_release());
        }
        getChicletImage().setShouldGrayscale(zBooleanValue2);
        getFavoriteView().setVisibility(model.f81227l ? 0 : 8);
        boolean z10 = model.f81228m;
        View view = l0Var.f80567a;
        if (z10) {
            view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
        } else {
            view.setStateListAnimator(stateListAnimator);
        }
        setSecondaryAdTag(z3);
        e eVar3 = this.b;
        if (eVar3 == null) {
            return;
        }
        if (getChicletImage().b()) {
            zM = false;
            break;
        }
        int childCount = getChicletImage().getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                zM = false;
                break;
            }
            View childAt = getChicletImage().getChildAt(i2);
            if (childAt instanceof OverlayV2) {
                zM = ((OverlayV2) childAt).m();
                break;
            } else {
                if (childAt instanceof Overlay) {
                    zM = ((Overlay) childAt).n();
                    break;
                }
                i2++;
            }
        }
        boolean z11 = l0Var.f80571f.getVisibility() == 0;
        if (getChicletImage().b()) {
            zL = false;
        } else {
            int childCount2 = getChicletImage().getChildCount();
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt2 = getChicletImage().getChildAt(i3);
                if (childAt2 instanceof OverlayV2) {
                    zL = ((OverlayV2) childAt2).l();
                } else if (childAt2 instanceof Overlay) {
                    zL = ((Overlay) childAt2).m();
                }
            }
            if (l0Var.b.getVisibility() == 0) {
                zL = true;
            } else {
                zL = false;
            }
        }
        eVar3.o.invoke(new in.swiggy.dls.componentkit.nuggets.imagechicletcard.uistate.a(zM, z11, zL, !getChicletImage().b()));
    }

    public final void setFavorite(boolean favorite) {
        this.f81209f = favorite;
        LottieAnimationView lottieAnimationView = this.f81206c;
        if (lottieAnimationView == null || !lottieAnimationView.f13953e.l()) {
            m(favorite);
            AppCompatImageView appCompatImageView = this.f81207d;
            if (appCompatImageView != null) {
                e eVar = this.b;
                in.swiggy.android.dls.c cVar = eVar != null ? eVar.f81224i : null;
                Resources resources = getResources();
                resources.getClass();
                if (cVar != null) {
                    String string = resources.getString(favorite ? p.added_as_favorite_announcement : p.removed_from_favorites_announcement);
                    string.getClass();
                    Function0 function0 = cVar.f44038d;
                    if (function0 != null) {
                        appCompatImageView.announceForAccessibility((CharSequence) function0.invoke());
                    } else {
                        appCompatImageView.announceForAccessibility(string);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m385getDataModel() {
        return this.b;
    }
}
