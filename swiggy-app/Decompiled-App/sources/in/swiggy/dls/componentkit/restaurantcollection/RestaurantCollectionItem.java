package in.swiggy.dls.componentkit.restaurantcollection;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.play.core.splitinstall.o;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.onelabel.OneLabel;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.q;
import in.swiggy.android.dls.u;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.dls.componentkit.databinding.b2;
import in.swiggy.dls.componentkit.i;
import in.swiggy.dls.componentkit.l;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import in.swiggy.dls.componentkit.overlay.j;
import in.swiggy.dls.componentkit.overlay.k;
import in.swiggy.dls.componentkit.overlay.v2.OverlayV2;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b&\u0010 J\u0019\u0010(\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00104R\u0014\u00109\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00104R\u0014\u0010;\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u00104R\u0014\u0010=\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u00104R\u0014\u0010A\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantcollection/RestaurantCollectionItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/restaurantcollection/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/restaurantcollection/e;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/restaurantcollection/e;)V", "", "favorite", "setFavorite", "(Z)V", "setVariantType", "Lin/swiggy/dls/componentkit/restaurantcollection/a;", "offerOverlayDetails", "setOfferDetailsVariant", "(Lin/swiggy/dls/componentkit/restaurantcollection/a;)V", "Lin/swiggy/android/dls/onelabel/f;", Constants.ScionAnalytics.PARAM_LABEL, "setOneLabel", "(Lin/swiggy/android/dls/onelabel/f;)V", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/CharSequence;)V", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/e0;", "value", "setSubtext1", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/e0;)V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "setDescription", "", "setAccessibilityLabel", "(Ljava/lang/String;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "setImageAsset", "(Lin/swiggy/android/dls/imageloading/e;)V", "Lin/swiggy/android/dls/onelabel/OneLabel;", "getOneLabel", "()Lin/swiggy/android/dls/onelabel/OneLabel;", "oneLabel", "Lin/swiggy/android/dls/textview/DlsTextView;", "getHeadingTextView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "headingTextView", "getSubtext1TextView", "subtext1TextView", "getSubtext2TextView", "subtext2TextView", "getDescriptionTextView", "descriptionTextView", "getSubtextSeparatorView", "subtextSeparatorView", "Lin/swiggy/android/dls/imagecard/ImageCard;", "getImageCard", "()Lin/swiggy/android/dls/imagecard/ImageCard;", "imageCard", "Landroid/widget/FrameLayout;", "getFavIconParent", "()Landroid/widget/FrameLayout;", "favIconParent", "Landroidx/appcompat/widget/AppCompatImageView;", "getFavImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "favImage", "Landroid/view/View;", "getFavIconOverlay", "()Landroid/view/View;", "favIconOverlay", "Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponent;", "getListItemRatingLayout", "()Lin/swiggy/dls/componentkit/rating/RestaurantRatingComponent;", "listItemRatingLayout", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class RestaurantCollectionItem extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f81802a;
    public e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f81803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.componentkit.util.b f81804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f81805e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantCollectionItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RestaurantCollectionItem$binding$1.b);
        aVarO.getClass();
        b2 b2Var = (b2) aVarO;
        this.f81802a = b2Var;
        b2Var.f80349a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        getOneLabel().setElevation(getResources().getDimension(h.spacing_xxx_small) + getImageCard().getElevation());
        getFavIconParent().setElevation(getResources().getDimension(h.spacing_xx_small) + getImageCard().getElevation());
        getFavIconOverlay().setElevation(getResources().getDimension(h.spacing_xxx_small) + getImageCard().getElevation());
    }

    private final DlsTextView getDescriptionTextView() {
        return this.f81802a.f80352e;
    }

    private final View getFavIconOverlay() {
        return this.f81802a.f80355h;
    }

    private final FrameLayout getFavIconParent() {
        return this.f81802a.b;
    }

    private final AppCompatImageView getFavImage() {
        return this.f81802a.f80350c.f30562c;
    }

    private final DlsTextView getHeadingTextView() {
        return this.f81802a.f80353f;
    }

    private final ImageCard getImageCard() {
        return this.f81802a.f80354g;
    }

    private final RestaurantRatingComponent getListItemRatingLayout() {
        return this.f81802a.f80356i;
    }

    private final OneLabel getOneLabel() {
        return this.f81802a.f80357j;
    }

    private final DlsTextView getSubtext1TextView() {
        return this.f81802a.f80359l;
    }

    private final DlsTextView getSubtext2TextView() {
        return this.f81802a.f80360m;
    }

    private final DlsTextView getSubtextSeparatorView() {
        return this.f81802a.n;
    }

    public static Unit l(RestaurantCollectionItem restaurantCollectionItem) {
        restaurantCollectionItem.getFavIconOverlay().setClickable(false);
        LottieAnimationView lottieAnimationView = restaurantCollectionItem.f81803c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        restaurantCollectionItem.getFavImage().setVisibility(0);
        restaurantCollectionItem.p(restaurantCollectionItem.f81805e);
        return Unit.f87273a;
    }

    public static Unit m(RestaurantCollectionItem restaurantCollectionItem) {
        restaurantCollectionItem.getFavImage().setVisibility(4);
        restaurantCollectionItem.getFavIconOverlay().setClickable(true);
        restaurantCollectionItem.getFavIconOverlay().setOnClickListener(null);
        return Unit.f87273a;
    }

    public static void n(final RestaurantCollectionItem restaurantCollectionItem) {
        Function0 function0;
        final int i2 = 1;
        boolean z = !restaurantCollectionItem.f81805e;
        e eVar = restaurantCollectionItem.b;
        if (eVar != null && eVar.f81820j) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(restaurantCollectionItem.getFavImage(), Haptic.Weak);
            restaurantCollectionItem.p(z);
            e eVar2 = restaurantCollectionItem.b;
            if (eVar2 == null || (function0 = eVar2.f81819i.b) == null) {
                return;
            }
            function0.invoke();
            return;
        }
        in.swiggy.dls.componentkit.util.b bVar = restaurantCollectionItem.f81804d;
        if (bVar == null) {
            View viewInflate = restaurantCollectionItem.f81802a.f80351d.inflate();
            viewInflate.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate;
            bVar = new in.swiggy.dls.componentkit.util.b(lottieAnimationView);
            restaurantCollectionItem.f81803c = lottieAnimationView;
            restaurantCollectionItem.f81804d = bVar;
        }
        in.swiggy.dls.componentkit.util.b bVar2 = bVar;
        final int i3 = 0;
        bVar2.f82233a.setVisibility(0);
        float elevation = restaurantCollectionItem.getImageCard().getElevation();
        e eVar3 = restaurantCollectionItem.b;
        bVar2.c(z, elevation, eVar3 != null ? eVar3.f81819i : null, new Function0(restaurantCollectionItem) { // from class: in.swiggy.dls.componentkit.restaurantcollection.f
            public final /* synthetic */ RestaurantCollectionItem b;

            {
                this.b = restaurantCollectionItem;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                RestaurantCollectionItem restaurantCollectionItem2 = this.b;
                switch (i4) {
                    case 0:
                        return RestaurantCollectionItem.m(restaurantCollectionItem2);
                    default:
                        return RestaurantCollectionItem.l(restaurantCollectionItem2);
                }
            }
        }, new Function0(restaurantCollectionItem) { // from class: in.swiggy.dls.componentkit.restaurantcollection.f
            public final /* synthetic */ RestaurantCollectionItem b;

            {
                this.b = restaurantCollectionItem;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                RestaurantCollectionItem restaurantCollectionItem2 = this.b;
                switch (i4) {
                    case 0:
                        return RestaurantCollectionItem.m(restaurantCollectionItem2);
                    default:
                        return RestaurantCollectionItem.l(restaurantCollectionItem2);
                }
            }
        });
    }

    private final void setAccessibilityLabel(String label) {
        setContentDescription(label);
    }

    private final void setDescription(CharSequence text) {
        String string;
        getDescriptionTextView().setVisibility(text == null || StringsKt.T(text) ? 8 : 0);
        getDescriptionTextView().setText((text == null || (string = text.toString()) == null) ? null : in.swiggy.android.dodineoutwidgets.di.a.i(string));
    }

    private final void setImageAsset(in.swiggy.android.dls.imageloading.e imageData) {
        if (imageData == null) {
            getImageCard().setDrawable(null);
            return;
        }
        ImageCard imageCard = getImageCard();
        String str = imageData.f45173a;
        in.swiggy.android.dls.imageloading.h hVar = imageData.b;
        in.swiggy.android.dls.imageloading.g gVar = imageData.f45174c;
        hVar.getClass();
        gVar.getClass();
        imageCard.getClass();
        str.getClass();
        o6.w(imageCard, gVar, hVar.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str), imageCard.getImageView$lib_release());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    private final void setOfferDetailsVariant(a offerOverlayDetails) {
        String str;
        OverlayGradient overlayGradient;
        in.swiggy.android.dls.onelabel.f fVar = offerOverlayDetails.f81806a;
        Boolean bool = offerOverlayDetails.f81807c;
        setOneLabel(fVar);
        Map map = offerOverlayDetails.f81808d;
        boolean zE = Intrinsics.e(map.get(XPKeys.USE_OVERLAY2), "true");
        in.swiggy.dls.componentkit.overlay.d dVar = offerOverlayDetails.b;
        in.swiggy.dls.componentkit.overlay.f fVar2 = null;
        in.swiggy.dls.componentkit.overlay.a aVar = in.swiggy.dls.componentkit.overlay.a.f81470a;
        if (!zE) {
            boolean zBooleanValue = bool.booleanValue();
            if (dVar != null || zBooleanValue) {
                fVar2 = dVar != null ? new in.swiggy.dls.componentkit.overlay.f(dVar.f81472a) : new in.swiggy.dls.componentkit.overlay.f(new k(aVar));
            }
            if (fVar2 != null) {
                fVar2.f81475c = map;
            }
            o.v(getImageCard(), fVar2);
            return;
        }
        boolean zBooleanValue2 = bool.booleanValue();
        if (dVar == null && !zBooleanValue2) {
            com.google.common.util.concurrent.c.g(getImageCard(), null);
            return;
        }
        j hVar = (dVar != null ? dVar.f81472a.f81486f : null) instanceof in.swiggy.dls.componentkit.overlay.h ? dVar.f81472a.f81486f : new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(zBooleanValue2), null, false);
        q qVarC = in.swiggy.dls.componentkit.overlay.v2.c.c(dVar != null ? dVar.f81472a.f81487a : null, hVar, zBooleanValue2, false, dVar != null ? dVar.f81472a.f81489d : null, true);
        q qVarB = in.swiggy.dls.componentkit.overlay.v2.c.b(dVar != null ? dVar.f81472a.b : null, hVar);
        if ((dVar != null ? dVar.f81472a : null) != null) {
            j jVar = dVar.f81472a.f81486f;
            if (jVar instanceof in.swiggy.dls.componentkit.overlay.h) {
                str = ((in.swiggy.dls.componentkit.overlay.h) jVar).b;
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        q qVarE = in.swiggy.dls.componentkit.overlay.v2.c.e(str);
        Context context = getContext();
        context.getClass();
        in.swiggy.dls.componentkit.overlay.v2.a aVarA = in.swiggy.dls.componentkit.overlay.v2.c.a(context, dVar != null ? dVar.f81472a.f81488c : null);
        j jVar2 = dVar != null ? hVar : aVar;
        ImageCard imageCard = getImageCard();
        if (dVar == null || (overlayGradient = dVar.f81472a.f81485e) == null) {
            overlayGradient = OverlayGradient.Regular;
        }
        com.google.common.util.concurrent.c.g(imageCard, new in.swiggy.dls.componentkit.overlay.v2.d(qVarE, qVarC, qVarB, aVarA, jVar2, overlayGradient, zBooleanValue2, dVar != null, false, 768));
    }

    private final void setOneLabel(in.swiggy.android.dls.onelabel.f label) {
        getOneLabel().setVisibility(label != null ? 0 : 8);
        if (label != null) {
            getOneLabel().setDataModel(label);
        }
    }

    private final void setSubtext1(e0 value) {
        String str = value.f81862a;
        if (str == null || StringsKt.T(str)) {
            getSubtextSeparatorView().setVisibility(8);
            getSubtext1TextView().setVisibility(8);
            o(value, true);
        } else {
            getSubtextSeparatorView().setVisibility(0);
            getSubtext1TextView().setVisibility(0);
            getSubtext1TextView().setText(value.f81862a);
            getSubtext1TextView().setTextColor(value.b);
            o(value, false);
        }
    }

    private final void setTitle(CharSequence title) {
        getHeadingTextView().setText(title);
    }

    private final void setVariantType(e model) {
        b bVar = model.f81821k;
        if (bVar instanceof c) {
            setOfferDetailsVariant(((c) bVar).f81810a);
            return;
        }
        if (bVar instanceof d) {
            d dVar = (d) bVar;
            Integer num = dVar.f81811a;
            boolean z = dVar.b;
            setOneLabel(null);
            View viewInflate = LayoutInflater.from(getContext()).inflate(i.dls_ck_topx, (ViewGroup) null, false);
            int i2 = in.swiggy.dls.componentkit.g.ad_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.dls.componentkit.g.tvNumber;
                MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(viewInflate, i2);
                if (materialTextView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                    materialTextView.setText(num != null ? String.valueOf(num.intValue()) : null);
                    if (z) {
                        materialTextView.setVisibility(8);
                        appCompatImageView.setVisibility(0);
                    } else {
                        materialTextView.setVisibility(0);
                        appCompatImageView.setVisibility(8);
                    }
                    OverlayGradient overlayGradient = OverlayGradient.Regular;
                    Context context = constraintLayout.getContext();
                    context.getClass();
                    constraintLayout.setBackground(h0.m(overlayGradient, context));
                    constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_overlay_height)));
                    in.swiggy.android.dls.databinding.i iVar = getImageCard().f45168a;
                    LinearLayout linearLayout = iVar.f44998c;
                    linearLayout.removeAllViews();
                    linearLayout.setVisibility(0);
                    iVar.f44999d.setVisibility(8);
                    linearLayout.addView(constraintLayout);
                    return;
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
        }
    }

    public final void o(e0 e0Var, boolean z) {
        getListItemRatingLayout().setDataModel(new in.swiggy.dls.componentkit.rating.b(e0Var.f81863c, e0Var.f81864d, e0Var.f81865e, e0Var.f81862a, in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        if (z) {
            getListItemRatingLayout().setVisibility(8);
        }
        if (g.f81825a[e0Var.f81864d.ordinal()] == 1) {
            getSubtext1TextView().setVisibility(0);
        } else {
            getSubtext1TextView().setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        in.swiggy.dls.componentkit.util.b bVar = this.f81804d;
        if (bVar != null) {
            bVar.a();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        e eVar = this.b;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, eVar != null ? eVar.f81817g : null);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        String str;
        int i4;
        e eVar = this.b;
        RatingAssetBracket ratingAssetBracket = eVar != null ? eVar.f81813c.f81864d : null;
        int i5 = ratingAssetBracket == null ? -1 : g.f81825a[ratingAssetBracket.ordinal()];
        e eVar2 = this.b;
        if (i5 == 1) {
            str = eVar2 != null ? eVar2.b : null;
            i4 = (str == null || StringsKt.T(str)) ? in.swiggy.dls.componentkit.e.dls_ck_restaurant_collection_height_no_desc : in.swiggy.dls.componentkit.e.dls_ck_restaurant_collection_height_with_desc;
        } else {
            str = eVar2 != null ? eVar2.b : null;
            i4 = (str == null || StringsKt.T(str)) ? in.swiggy.dls.componentkit.e.dls_ck_restaurant_collection_height_no_desc_pill_xp : in.swiggy.dls.componentkit.e.dls_ck_restaurant_collection_height_with_desc_pill_xp;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(i4);
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (dimensionPixelSize < suggestedMinimumHeight) {
            dimensionPixelSize = suggestedMinimumHeight;
        }
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + dimensionPixelSize, 1073741824));
    }

    public final void p(boolean z) {
        getFavImage().setImageResource(z ? in.swiggy.dls.componentkit.f.dls_ck_fav_heart_filled : in.swiggy.dls.componentkit.f.dls_ck_fav_heart_unfilled);
        String string = getResources().getString(z ? l.dls_ck_added_as_favourite_description : l.dls_ck_favorite_button_description);
        string.getClass();
        String string2 = getResources().getString(z ? l.dls_ck_remove_from_favorites_action : l.dls_ck_add_as_favourite_action);
        string2.getClass();
        e eVar = this.b;
        if (eVar != null) {
            in.swiggy.android.dls.c cVar = eVar.f81819i;
            AppCompatImageView favImage = getFavImage();
            favImage.getClass();
            Function0 function0 = cVar.f44037c;
            in.swiggy.android.dls.a aVar = function0 != null ? (in.swiggy.android.dls.a) function0.invoke() : null;
            if (aVar != null) {
                favImage.setContentDescription(aVar.f43904a);
                in.swiggy.android.discovery.b.O(favImage, aVar.b, null, null, null, null, 126);
            } else {
                favImage.setContentDescription(string);
                in.swiggy.android.discovery.b.O(favImage, string2, null, null, null, null, 126);
            }
        }
    }

    public void setDataModel(@NotNull e model) {
        boolean zM;
        boolean zL;
        model.getClass();
        in.swiggy.dls.componentkit.util.b bVar = this.f81804d;
        if (bVar != null) {
            bVar.a();
        }
        LottieAnimationView lottieAnimationView = this.f81803c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        this.b = model;
        boolean z = model.f81819i.f44036a;
        this.f81805e = z;
        p(z);
        getFavImage().setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, 29));
        String str = model.f81812a;
        boolean z2 = model.f81823m;
        setTitle(str);
        setSubtext1(model.f81813c);
        u uVar = model.f81814d;
        d0 d0Var = model.f81815e;
        Icon icon = d0Var.f81859a;
        uVar.b(getSubtext2TextView());
        b2 b2Var = this.f81802a;
        DlsIcon dlsIcon = b2Var.f80358k;
        DlsTextView dlsTextView = b2Var.f80352e;
        DlsTextView dlsTextView2 = b2Var.f80360m;
        DlsTextView dlsTextView3 = b2Var.n;
        DlsTextView dlsTextView4 = b2Var.f80359l;
        dlsIcon.setVisibility((getSubtext2TextView().getVisibility() != 0 || icon == null) ? 8 : 0);
        getSubtext2TextView().setTextColor(d0Var.f81860c);
        IconColor iconColor = d0Var.b;
        if (icon != null && iconColor != null) {
            dlsIcon.setIcon(icon);
            dlsIcon.setIconTint(iconColor);
        }
        setDescription(model.b);
        setImageAsset(model.f81818h);
        setAccessibilityLabel(model.f81816f);
        setVariantType(model);
        LinkedHashMap linkedHashMap = model.f81822l;
        XPKeys xPKeys = XPKeys.SLA_FONT_MIGRATION_ENABLED;
        if (linkedHashMap.containsKey(xPKeys)) {
            String str2 = (String) linkedHashMap.get(xPKeys);
            if (Intrinsics.e(str2 != null ? StringsKt.q0(str2) : null, Boolean.TRUE)) {
                LogInstrumentation.d("Balvinder", "Came up here: " + linkedHashMap.get(xPKeys));
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                dlsTextView4.setTextStyleV2(textStyleV2);
                dlsTextView3.setTextStyleV2(textStyleV2);
                dlsTextView2.setTextStyleV2(textStyleV2);
                dlsTextView.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_REGULAR);
            } else {
                LogInstrumentation.d("Balvinder", "Came here: " + linkedHashMap.get(xPKeys));
                TextStyle textStyle = TextStyle.BODY2_MEDIUM;
                dlsTextView4.setTextStyle(textStyle);
                dlsTextView3.setTextStyle(textStyle);
                dlsTextView2.setTextStyle(textStyle);
                dlsTextView.setTextStyle(TextStyle.BODY3_REGULAR);
            }
        }
        e eVar = this.b;
        if (eVar != null) {
            b bVar2 = eVar.f81821k;
            c cVar = bVar2 instanceof c ? (c) bVar2 : null;
            if (cVar != null) {
                a aVar = cVar.f81810a;
                if (!getImageCard().b()) {
                    int childCount = getImageCard().getChildCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            zM = false;
                            break;
                        }
                        View childAt = getImageCard().getChildAt(i2);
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
                } else {
                    zM = false;
                    break;
                }
                boolean z3 = getOneLabel().getVisibility() == 0;
                if (!getImageCard().b()) {
                    int childCount2 = getImageCard().getChildCount();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= childCount2) {
                            zL = false;
                            break;
                        }
                        View childAt2 = getImageCard().getChildAt(i3);
                        if (childAt2 instanceof OverlayV2) {
                            zL = ((OverlayV2) childAt2).l();
                            break;
                        } else {
                            if (childAt2 instanceof Overlay) {
                                zL = ((Overlay) childAt2).m();
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    zL = false;
                    break;
                }
                aVar.f81809e.invoke(new in.swiggy.dls.componentkit.restaurantcollection.uistate.a(zM, z3, zL, true ^ getImageCard().b()));
            }
        }
        getFavImage().setVisibility(z2 ? 0 : 8);
        getFavIconOverlay().setVisibility(z2 ? 0 : 8);
    }

    public final void setFavorite(boolean favorite) {
        this.f81805e = favorite;
        LottieAnimationView lottieAnimationView = this.f81803c;
        if (lottieAnimationView == null || !lottieAnimationView.f13953e.l()) {
            p(favorite);
            e eVar = this.b;
            if (eVar != null) {
                in.swiggy.android.dls.c cVar = eVar.f81819i;
                AppCompatImageView favImage = getFavImage();
                String string = getResources().getString(favorite ? l.dls_ck_added_as_favorite_announcement : l.dls_ck_removed_from_favorites_announcement);
                string.getClass();
                favImage.getClass();
                Function0 function0 = cVar.f44038d;
                if (function0 != null) {
                    favImage.announceForAccessibility((CharSequence) function0.invoke());
                } else {
                    favImage.announceForAccessibility(string);
                }
            }
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m403getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantCollectionItem(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ RestaurantCollectionItem(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
