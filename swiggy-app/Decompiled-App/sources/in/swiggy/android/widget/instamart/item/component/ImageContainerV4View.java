package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.PlayerView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.databinding.y5;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.ItemBadgeType;
import in.swiggy.dls.im.componentkit.items.e1;
import in.swiggy.dls.im.componentkit.items.g1;
import in.swiggy.dls.im.componentkit.items.j1;
import in.swiggy.dls.im.componentkit.utils.Corner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\r2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0010H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\r2\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010\u001fR!\u0010.\u001a\b\u0012\u0004\u0012\u00020*0\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0013¨\u0006/"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/ImageContainerV4View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/n0;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "", "Lin/swiggy/dls/im/componentkit/items/tooltip/e;", "getTooltipTargets", "()Ljava/util/List;", "Lin/swiggy/android/widget/instamart/item/component/u0;", "getSwitchItemAnimationController", "()Lin/swiggy/android/widget/instamart/item/component/u0;", "Lin/swiggy/dls/im/componentkit/items/c1;", "vegClassifierData", "setTypeClassifier", "(Lin/swiggy/dls/im/componentkit/items/c1;)V", "setImageContainer", "", "paused", "setSwitchOverlayPlaybackPaused", "(Z)V", "Lin/swiggy/dls/im/componentkit/items/u;", "badges", "setBadge", "(Ljava/util/List;)V", "badge", "setupNewBadgeView", "(Lin/swiggy/dls/im/componentkit/items/u;)V", "setupBadgeIconView", "inStock", "setAvailableTopContainerState", "Lin/swiggy/dls/im/componentkit/items/ItemBadgeType;", "n", "Lkotlin/Lazy;", "getBadgeTooltipCandidates", "badgeTooltipCandidates", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImageContainerV4View extends ConstraintLayout {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PlayerView f73797a;
    public in.swiggy.dls.im.componentkit.utils.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f73798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.n0 f73799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y5 f73800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.items.d f73801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j1 f73802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f73803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f73804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u0 f73805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LottieAnimationView f73806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dinersone.dineoutHalfCard.f f73807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f73808m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy badgeTooltipCandidates;

    /* JADX INFO: renamed from: in.swiggy.android.widget.instamart.item.component.ImageContainerV4View$getSwitchItemAnimationController$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((ImageContainerV4View) this.receiver).setSwitchOverlayPlaybackPaused(((Boolean) obj).booleanValue());
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageContainerV4View(Context context, AttributeSet attributeSet) {
        View viewU;
        View viewU2;
        super(context, attributeSet);
        context.getClass();
        this.f73798c = new ArrayList();
        this.f73808m = 51;
        this.badgeTooltipCandidates = LazyKt.lazy(new in.swiggy.android.widget.dish.compose.kit.q(25));
        View.inflate(context, in.swiggy.android.widget_instamart_item.f.im_ck_open_item_v4_top_container, this);
        int i2 = in.swiggy.android.widget_instamart_item.e.adIcon;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
        if (dlsTextView != null) {
            i2 = in.swiggy.android.widget_instamart_item.e.badge_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
            if (appCompatImageView != null) {
                i2 = in.swiggy.android.widget_instamart_item.e.classifier_img_bottom_space;
                Space space = (Space) com.facebook.appevents.c.u(this, i2);
                if (space != null && (viewU = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.container_stroke))) != null && (viewU2 = com.facebook.appevents.c.u(this, (i2 = in.swiggy.android.widget_instamart_item.e.media_container))) != null) {
                    in.swiggy.android.clusterwidget.databinding.g gVarB = in.swiggy.android.clusterwidget.databinding.g.b(viewU2);
                    i2 = in.swiggy.android.widget_instamart_item.e.new_badge;
                    DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                    if (dlsTextView2 != null) {
                        i2 = in.swiggy.android.widget_instamart_item.e.sold_out_stamp_stub;
                        ViewStub viewStub = (ViewStub) com.facebook.appevents.c.u(this, i2);
                        if (viewStub != null) {
                            i2 = in.swiggy.android.widget_instamart_item.e.switch_item_lottie_stub;
                            ViewStub viewStub2 = (ViewStub) com.facebook.appevents.c.u(this, i2);
                            if (viewStub2 != null) {
                                i2 = in.swiggy.android.widget_instamart_item.e.type_classifier_img;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                if (appCompatImageView2 != null) {
                                    i2 = in.swiggy.android.widget_instamart_item.e.wishlist_icon;
                                    DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(this, i2);
                                    if (dLSLottieAnimationView != null) {
                                        this.f73800e = new y5(this, dlsTextView, appCompatImageView, space, viewU, gVarB, dlsTextView2, viewStub, viewStub2, appCompatImageView2, dLSLottieAnimationView);
                                        in.swiggy.android.dinersone.dineoutHalfCard.f fVar = new in.swiggy.android.dinersone.dineoutHalfCard.f(getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                                        FrameLayout frameLayout = (FrameLayout) gVarB.b;
                                        frameLayout.setOutlineProvider(fVar);
                                        frameLayout.setClipToOutline(true);
                                        this.f73807l = fVar;
                                        viewStub.setOnInflateListener(new in.swiggy.android.discovery.fragmentcallback.a(fVar, 5));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final List<ItemBadgeType> getBadgeTooltipCandidates() {
        return (List) this.badgeTooltipCandidates.getF87262a();
    }

    private final u0 getSwitchItemAnimationController() {
        LottieAnimationView lottieAnimationViewY = this.f73806k;
        if (lottieAnimationViewY == null) {
            y5 y5Var = this.f73800e;
            lottieAnimationViewY = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.y((ViewStub) y5Var.f31339j, (ImageContainerV4View) y5Var.f31332c, new in.swiggy.android.widget.faq.compose.a(this, 17));
            if (lottieAnimationViewY != null) {
                this.f73806k = lottieAnimationViewY;
            } else {
                lottieAnimationViewY = null;
            }
            if (lottieAnimationViewY == null) {
                return null;
            }
        }
        u0 u0Var = this.f73805j;
        if (u0Var != null) {
            return u0Var;
        }
        u0 u0Var2 = new u0(lottieAnimationViewY, new AnonymousClass1(1, this, ImageContainerV4View.class, "setSwitchOverlayPlaybackPaused", "setSwitchOverlayPlaybackPaused(Z)V", 0));
        this.f73805j = u0Var2;
        return u0Var2;
    }

    private final void setAvailableTopContainerState(boolean inStock) {
        y5 y5Var = this.f73800e;
        if (inStock) {
            ((FrameLayout) ((in.swiggy.android.clusterwidget.databinding.g) y5Var.f31336g).b).setAlpha(1.0f);
            ((AppCompatImageView) y5Var.f31340k).setImageAlpha(255);
            y5Var.b.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(in.swiggy.android.widget_instamart_item.b.color_F6F6F9)));
            ((ViewStub) y5Var.f31338i).setVisibility(8);
            return;
        }
        ((FrameLayout) ((in.swiggy.android.clusterwidget.databinding.g) y5Var.f31336g).b).setAlpha(0.5f);
        ((AppCompatImageView) y5Var.f31340k).setImageAlpha(125);
        y5Var.b.setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(in.swiggy.android.widget_instamart_item.b.color_FCFCFD)));
        ((ViewStub) y5Var.f31338i).setVisibility(0);
    }

    private final void setBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        y5 y5Var = this.f73800e;
        ((DlsTextView) y5Var.f31333d).setVisibility(8);
        DlsTextView dlsTextView = (DlsTextView) y5Var.f31337h;
        dlsTextView.setVisibility(8);
        AppCompatImageView appCompatImageView = (AppCompatImageView) y5Var.f31334e;
        appCompatImageView.setVisibility(8);
        if (badges != null) {
            for (in.swiggy.dls.im.componentkit.items.u uVar : badges) {
                ItemBadgeType itemBadgeType = uVar.f84162d;
                if (itemBadgeType != ItemBadgeType.BADGE_TYPE_INVALID) {
                    if (o.f73986a[itemBadgeType.ordinal()] == 1) {
                        ((DlsTextView) y5Var.f31333d).setVisibility(0);
                    } else if (uVar.f84163e == null || uVar.f84164f <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || uVar.f84165g <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        setupNewBadgeView(uVar);
                        appCompatImageView.setVisibility(8);
                    } else {
                        setupBadgeIconView(uVar);
                        dlsTextView.setVisibility(8);
                    }
                    if (getBadgeTooltipCandidates().contains(itemBadgeType)) {
                        Object obj = appCompatImageView.getVisibility() == 0 ? appCompatImageView : dlsTextView;
                        in.swiggy.dls.im.componentkit.items.d dVar = this.f73801f;
                        float f2 = dVar != null ? dVar.f83790a : 0.0f;
                        this.f73798c.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.D(itemBadgeType), f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? new CornerRadius(Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2), Float.valueOf(f2)) : null, null, new in.swiggy.android.commonsui.bindingadapters.b0(obj, 2)));
                    }
                }
            }
        }
    }

    private final void setImageContainer(in.swiggy.dls.im.componentkit.items.n0 model) {
        Function1 function1;
        List list = model.f83915e;
        int i2 = model.p;
        int i3 = model.o;
        in.swiggy.android.dls.imageloading.e eVar = model.f83912a;
        boolean zIsEmpty = list.isEmpty();
        y5 y5Var = this.f73800e;
        if (zIsEmpty) {
            ((FrameLayout) ((in.swiggy.android.clusterwidget.databinding.g) y5Var.f31336g).b).setVisibility(8);
        } else {
            in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) y5Var.f31336g;
            AppCompatImageView appCompatImageView = (AppCompatImageView) gVar.f31142d;
            ((FrameLayout) gVar.b).setVisibility(0);
            int i4 = (int) (i3 * model.q);
            int i5 = (int) (((double) i4) * 1.1743d);
            in.swiggy.dls.im.componentkit.items.f0 f0Var = (in.swiggy.dls.im.componentkit.items.f0) CollectionsKt.firstOrNull(model.f83915e);
            if (f0Var != null) {
                if (f0Var instanceof in.swiggy.dls.im.componentkit.items.d0) {
                    in.swiggy.dls.im.componentkit.items.d0 d0Var = (in.swiggy.dls.im.componentkit.items.d0) f0Var;
                    in.swiggy.android.dls.imageloading.h hVar = eVar.b;
                    in.swiggy.android.dls.imageloading.g gVar2 = eVar.f45174c;
                    PlayerView playerView = this.f73797a;
                    if (playerView != null) {
                        playerView.setVisibility(8);
                    }
                    appCompatImageView.setVisibility(0);
                    String str = d0Var.f83802a;
                    HashMap map = d0Var.f83803c;
                    Integer num = d0Var.b;
                    m(str, map, Integer.valueOf(num != null ? num.intValue() : in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar, gVar2, i4, i5);
                } else {
                    if (!(f0Var instanceof in.swiggy.dls.im.componentkit.items.e0)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    in.swiggy.dls.im.componentkit.items.e0 e0Var = (in.swiggy.dls.im.componentkit.items.e0) f0Var;
                    in.swiggy.android.dls.imageloading.h hVar2 = eVar.b;
                    in.swiggy.android.dls.imageloading.g gVar3 = eVar.f45174c;
                    if (this.f73797a == null) {
                        View viewInflate = ((ViewStub) gVar.f31141c).inflate();
                        this.f73797a = viewInflate instanceof PlayerView ? (PlayerView) viewInflate : null;
                    }
                    PlayerView playerView2 = this.f73797a;
                    if (playerView2 != null) {
                        playerView2.setVisibility(0);
                    }
                    appCompatImageView.setVisibility(0);
                    m(e0Var.f83818d, null, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), hVar2, gVar3, i4, i5);
                    PlayerView playerView3 = this.f73797a;
                    if (playerView3 != null) {
                        j1 j1Var = new j1(playerView3, appCompatImageView, e0Var);
                        this.f73802g = j1Var;
                        if (this.f73803h) {
                            j1Var.c();
                        }
                        if (this.f73804i) {
                            j1Var.e();
                        }
                        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73799d;
                        if (n0Var != null && (function1 = n0Var.v) != null) {
                            function1.invoke(j1Var);
                        }
                    }
                }
                List list2 = model.f83913c;
                GradientDrawable.Orientation orientation = model.f83914d;
                List list3 = list2;
                if (list3 != null && !list3.isEmpty() && orientation != null) {
                    try {
                        List list4 = list2;
                        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list4, 10));
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(in.swiggy.android.widget.grid.rxcards.view.di.b.Z((String) it.next(), 0)));
                        }
                        int[] iArrD0 = CollectionsKt.D0(arrayList);
                        if (iArrD0.length == 1) {
                            appCompatImageView.setBackgroundColor(kotlin.collections.x.w(iArrD0));
                        } else if (iArrD0.length >= 2) {
                            Drawable background = getBackground();
                            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                            Drawable drawableMutate = gradientDrawable != null ? gradientDrawable.mutate() : null;
                            GradientDrawable gradientDrawable2 = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                            if (gradientDrawable2 == null) {
                                gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setShape(0);
                                gradientDrawable2.setAlpha(this.f73808m);
                            }
                            gradientDrawable2.setColors(iArrD0);
                            gradientDrawable2.setOrientation(orientation);
                            appCompatImageView.setBackground(gradientDrawable2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        ImageContainerV4View imageContainerV4View = (ImageContainerV4View) y5Var.f31332c;
        ImageContainerV4View imageContainerV4View2 = (ImageContainerV4View) y5Var.f31332c;
        if (i3 == imageContainerV4View.getWidth() && i2 == imageContainerV4View2.getHeight()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageContainerV4View2.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = i2;
        layoutParams.width = i3;
        imageContainerV4View2.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSwitchOverlayPlaybackPaused(boolean paused) {
        this.f73804i = paused;
        j1 j1Var = this.f73802g;
        if (paused) {
            if (j1Var != null) {
                j1Var.e();
            }
        } else if (j1Var != null) {
            j1Var.f83864l = false;
            j1Var.h();
        }
    }

    private final void setTypeClassifier(in.swiggy.dls.im.componentkit.items.c1 vegClassifierData) {
        y5 y5Var = this.f73800e;
        if (vegClassifierData == null) {
            ((Space) y5Var.f31335f).setVisibility(8);
            ((AppCompatImageView) y5Var.f31340k).setVisibility(8);
            return;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) y5Var.f31340k;
        appCompatImageView.setVisibility(0);
        Space space = (Space) y5Var.f31335f;
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73799d;
        space.setVisibility((n0Var == null || !n0Var.i0) ? 0 : 8);
        appCompatImageView.setBackgroundTintList(ColorStateList.valueOf(vegClassifierData.f83777c));
        appCompatImageView.setImageDrawable(com.bumptech.glide.e.q(getContext(), vegClassifierData.f83776a));
        appCompatImageView.setBackground(com.bumptech.glide.e.q(getContext(), vegClassifierData.b));
        appCompatImageView.setContentDescription(vegClassifierData.f83778d);
    }

    private final void setupBadgeIconView(in.swiggy.dls.im.componentkit.items.u badge) {
        in.swiggy.android.dls.imageloading.e eVar = badge.f84163e;
        if (eVar == null) {
            return;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, badge.f84164f, getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, badge.f84165g, getResources().getDisplayMetrics());
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.f73800e.f31334e;
        appCompatImageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        layoutParams.width = iApplyDimension;
        layoutParams.height = iApplyDimension2;
        appCompatImageView.setLayoutParams(layoutParams);
        eVar.f45174c.a(eVar.b.b(iApplyDimension2 * 2, iApplyDimension * 2, eVar.f45173a), appCompatImageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(18));
    }

    private final void setupNewBadgeView(in.swiggy.dls.im.componentkit.items.u badge) {
        y5 y5Var = this.f73800e;
        DlsTextView dlsTextView = (DlsTextView) y5Var.f31337h;
        ImageContainerV4View imageContainerV4View = (ImageContainerV4View) y5Var.f31332c;
        dlsTextView.setVisibility(0);
        dlsTextView.setText(badge.f84160a);
        TextColor textColor = badge.b;
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
        int iZ = in.swiggy.android.widget.grid.rxcards.view.di.b.Z(badge.f84161c, -65281);
        int iB = -1;
        try {
            iB = androidx.core.graphics.b.b(0.4f, -1, iZ);
        } catch (Exception unused) {
        }
        in.swiggy.dls.im.componentkit.items.d dVar = this.f73801f;
        if (dVar == null) {
            dVar = new in.swiggy.dls.im.componentkit.items.d(imageContainerV4View.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), imageContainerV4View.getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3_5dp), kotlin.collections.x0.b(Corner.BOTTOM_RIGHT));
            this.f73801f = dVar;
        }
        if (dVar.f83792d != iZ) {
            dVar.f83792d = iZ;
            dVar.q.setColor(iZ);
            dVar.invalidateSelf();
        }
        if (dVar.f83793e != iB) {
            dVar.f83793e = iB;
            dVar.p.setColor(iB);
            dVar.invalidateSelf();
        }
        dlsTextView.setBackground(dVar);
    }

    @NotNull
    public final List<in.swiggy.dls.im.componentkit.items.tooltip.e> getTooltipTargets() {
        return this.f73798c;
    }

    public final void m(String str, HashMap map, Integer num, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3) {
        String strA = hVar.a(str, i3, i2, map);
        AppCompatImageView appCompatImageView = (AppCompatImageView) ((in.swiggy.android.clusterwidget.databinding.g) this.f73800e.f31336g).f31142d;
        gVar.a(strA, appCompatImageView, new in.swiggy.android.mxn_common.helpers.b(17));
        appCompatImageView.setBackgroundResource(num.intValue());
    }

    public final boolean n(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        str.getClass();
        u0 switchItemAnimationController = getSwitchItemAnimationController();
        return switchItemAnimationController != null && switchItemAnimationController.c(str, function0, function1, function2, function3);
    }

    public final void o() {
        this.f73803h = false;
        j1 j1Var = this.f73802g;
        if (j1Var != null && Intrinsics.e(j1Var.f83861i, g1.f83840a)) {
            j1Var.f83861i = e1.f83824a;
            j1Var.f83862j = false;
            j1Var.f83865m = false;
        }
        j1 j1Var2 = this.f73802g;
        if (j1Var2 != null) {
            j1Var2.releasePlayer();
        }
        this.f73802g = null;
        ((AppCompatImageView) ((in.swiggy.android.clusterwidget.databinding.g) this.f73800e.f31336g).f31142d).setBackground(null);
        PlayerView playerView = this.f73797a;
        if (playerView != null) {
            playerView.setVisibility(8);
        }
        this.f73798c.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u0 u0Var = this.f73805j;
        if (u0Var != null) {
            u0Var.d();
        }
        in.swiggy.dls.im.componentkit.utils.c cVar = this.b;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        this.f73799d = model;
        y5 y5Var = this.f73800e;
        y5Var.b.setVisibility(model.i0 ? 8 : 0);
        setImageContainer(model);
        setBadge(model.n);
        setTypeClassifier(model.c0);
        setAvailableTopContainerState(model.f83923m);
        in.swiggy.dls.im.componentkit.models.k kVar = model.U;
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) y5Var.f31341l;
        float elevation = ((ImageContainerV4View) y5Var.f31332c).getElevation();
        if (kVar == null || !kVar.b) {
            dLSLottieAnimationView.setVisibility(8);
            return;
        }
        if (this.b == null) {
            in.swiggy.dls.im.componentkit.items.n0 n0Var = this.f73799d;
            this.b = new in.swiggy.dls.im.componentkit.utils.c(dLSLottieAnimationView, n0Var != null && n0Var.i0, 2);
        }
        dLSLottieAnimationView.setVisibility(this.b != null ? 0 : 8);
        in.swiggy.dls.im.componentkit.utils.c cVar = this.b;
        if (cVar != null) {
            cVar.e(elevation, kVar.f84234a);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.im.componentkit.items.n0 m323getDataModel() {
        return this.f73799d;
    }

    public /* synthetic */ ImageContainerV4View(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
