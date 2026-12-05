package in.swiggy.dls.componentkit.restaurantcard;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.play.core.splitinstall.o;
import com.google.firebase.messaging.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.commonsui.ui.databinding.j;
import in.swiggy.android.discovery.usecases.z0;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.view.dotIndicator.CanvasDotIndicator;
import in.swiggy.dls.componentkit.databinding.a2;
import in.swiggy.dls.componentkit.databinding.q2;
import in.swiggy.dls.componentkit.m;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.DotIndicatorPosition;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.h;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.k;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.l;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.n;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestoNetworkState;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.g0;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.q;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010 J\u000f\u0010'\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010\u001cJ\u000f\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010\u001cJ\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+R\u001b\u0010/\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001cR\u001b\u00102\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010\u001cR\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u00106R\u001b\u0010:\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010-\u001a\u0004\b9\u0010\u001cR\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010-\u001a\u0004\bB\u0010CR\u0017\u0010J\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lin/swiggy/dls/componentkit/restaurantcard/RestaurantCardItem;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/componentkit/restaurantcard/datamodel/l;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/restaurantcard/datamodel/l;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/restaurantcard/datamodel/l;)V", "", "favorite", "setFavorite", "(Z)V", "isPopupShowing", "setCrossIcon", "Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestoNetworkState;", "state", "setRestoLoadingState", "(Lin/swiggy/dls/componentkit/restaurantlist/datamodels/RestoNetworkState;)V", "", "getImageWidth", "()I", "getImageHeight", "size", "setDotIndicatorSize", "(I)V", "", Constants.ScionAnalytics.PARAM_LABEL, "setAccessibilityLabel", "(Ljava/lang/String;)V", "pos", "setItemData", "getXOffsetForTooltip", "getYOffsetForTooltip", "", "getImageAspectRatio", "()F", "k", "Lkotlin/Lazy;", "getOffersIconHeight", "offersIconHeight", "l", "getBadgeIconHeight", "badgeIconHeight", "Landroid/os/Handler;", "m", "getTooltipHandler", "()Landroid/os/Handler;", "tooltipHandler", "n", "getColourBackgroundPrimaryResourceId", "colourBackgroundPrimaryResourceId", "Lin/swiggy/dls/componentkit/databinding/q2;", "p", "getTooltipBinding", "()Lin/swiggy/dls/componentkit/databinding/q2;", "tooltipBinding", "Landroid/widget/PopupWindow;", "q", "getTooltipPopup", "()Landroid/widget/PopupWindow;", "tooltipPopup", "Landroidx/recyclerview/widget/i1;", "r", "Landroidx/recyclerview/widget/i1;", "getScrollListener", "()Landroidx/recyclerview/widget/i1;", "scrollListener", "Landroidx/appcompat/widget/AppCompatImageView;", "getFavImage", "()Landroidx/appcompat/widget/AppCompatImageView;", "favImage", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource"})
public final class RestaurantCardItem extends FrameLayout {
    public static final /* synthetic */ int s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f81747a;
    public final a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LottieAnimationView f81748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.componentkit.util.b f81749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f81750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f81751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.controllerservices.impl.a f81753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public z0 f81754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f81755j;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final Lazy offersIconHeight;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final Lazy badgeIconHeight;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Lazy tooltipHandler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy colourBackgroundPrimaryResourceId;
    public ObjectAnimator o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy tooltipBinding;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy tooltipPopup;
    public final com.github.rubensousa.gravitysnaphelper.a r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantCardItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, RestaurantCardItem$binding$1.b);
        aVarO.getClass();
        a2 a2Var = (a2) aVarO;
        this.b = a2Var;
        this.f81751f = new int[2];
        String string = getResources().getString(in.swiggy.dls.componentkit.l.view_more_text);
        string.getClass();
        this.f81752g = string;
        this.f81755j = new g(this);
        this.offersIconHeight = LazyKt.lazy(new a(this, 0));
        this.badgeIconHeight = LazyKt.lazy(new a(this, 1));
        this.tooltipHandler = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(14));
        this.colourBackgroundPrimaryResourceId = LazyKt.lazy(new z(context, 28));
        this.tooltipBinding = LazyKt.lazy(new z(context, 29));
        this.tooltipPopup = LazyKt.lazy(new a(this, 2));
        setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        a2Var.f80336h.setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp), CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        j jVar = a2Var.n;
        ((DlsTextView) jVar.f32421d).setOnClickListener(new b(this, 0));
        ((AppCompatImageView) jVar.f32422e).setOnClickListener(new b(this, 1));
        this.r = new com.github.rubensousa.gravitysnaphelper.a(7);
    }

    public static PopupWindow a(RestaurantCardItem restaurantCardItem) {
        PopupWindow popupWindow = new PopupWindow(restaurantCardItem.getTooltipBinding().f10142e, -2, -2);
        popupWindow.setFocusable(true);
        popupWindow.setAnimationStyle(m.DlsCkFadeInFadeOutAnimation);
        popupWindow.setOnDismissListener(new in.swiggy.android.commonsui.ui.view.quickfilter.b(restaurantCardItem, 4));
        return popupWindow;
    }

    public static void b(RestaurantCardItem restaurantCardItem) {
        h hVar;
        h hVar2;
        in.swiggy.android.dls.c cVar;
        Function0 function0;
        boolean z = !restaurantCardItem.f81750e;
        l lVar = restaurantCardItem.f81747a;
        if (lVar != null && lVar.f81790j) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(restaurantCardItem.getFavImage(), Haptic.Weak);
            restaurantCardItem.k(z);
            l lVar2 = restaurantCardItem.f81747a;
            if (lVar2 == null || (hVar2 = lVar2.f81789i) == null || (cVar = hVar2.b) == null || (function0 = cVar.b) == null) {
                return;
            }
            function0.invoke();
            return;
        }
        in.swiggy.dls.componentkit.util.b bVar = restaurantCardItem.f81749d;
        if (bVar == null) {
            View viewInflate = restaurantCardItem.b.r.inflate();
            viewInflate.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate;
            bVar = new in.swiggy.dls.componentkit.util.b(lottieAnimationView);
            restaurantCardItem.f81748c = lottieAnimationView;
            restaurantCardItem.f81749d = bVar;
        }
        in.swiggy.dls.componentkit.util.b bVar2 = bVar;
        bVar2.f82233a.setVisibility(0);
        l lVar3 = restaurantCardItem.f81747a;
        bVar2.c(z, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (lVar3 == null || (hVar = lVar3.f81789i) == null) ? null : hVar.b, new a(restaurantCardItem, 3), new a(restaurantCardItem, 4));
    }

    public static void c(RestaurantCardItem restaurantCardItem) {
        restaurantCardItem.getTooltipPopup().dismiss();
        in.swiggy.android.widget.grid.meals.view.di.a.C(restaurantCardItem, Haptic.Weak);
        restaurantCardItem.g();
    }

    public static Unit d(RestaurantCardItem restaurantCardItem) {
        h hVar;
        in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVar2;
        restaurantCardItem.getFavImage().setVisibility(4);
        l lVar = restaurantCardItem.f81747a;
        if (lVar != null && (hVar = lVar.f81789i) != null && (hVar2 = hVar.f81776c) != null) {
            hVar2.f81877d.invoke();
        }
        return Unit.f87273a;
    }

    public static Unit e(RestaurantCardItem restaurantCardItem) {
        LottieAnimationView lottieAnimationView = restaurantCardItem.f81748c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        restaurantCardItem.getFavImage().setVisibility(0);
        restaurantCardItem.k(restaurantCardItem.f81750e);
        return Unit.f87273a;
    }

    private final int getBadgeIconHeight() {
        return ((Number) this.badgeIconHeight.getF87262a()).intValue();
    }

    private final int getColourBackgroundPrimaryResourceId() {
        return ((Number) this.colourBackgroundPrimaryResourceId.getF87262a()).intValue();
    }

    private final AppCompatImageView getFavImage() {
        return this.b.q.f30562c;
    }

    private final float getImageAspectRatio() {
        l lVar = this.f81747a;
        return (lVar == null || !lVar.p) ? 0.4664723f : 0.5131195f;
    }

    private final int getImageHeight() {
        return (int) (getImageWidth() * getImageAspectRatio());
    }

    private final int getImageWidth() {
        Integer num;
        l lVar = this.f81747a;
        int iIntValue = (lVar == null || (num = lVar.w) == null) ? getResources().getDisplayMetrics().widthPixels : num.intValue();
        ViewGroup.LayoutParams layoutParams = this.b.f80336h.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int marginStart = (iIntValue - marginLayoutParams.getMarginStart()) - marginLayoutParams.getMarginEnd();
        if (marginStart < 0) {
            return 0;
        }
        return marginStart;
    }

    private final int getOffersIconHeight() {
        return ((Number) this.offersIconHeight.getF87262a()).intValue();
    }

    private final q2 getTooltipBinding() {
        Object f87262a = this.tooltipBinding.getF87262a();
        f87262a.getClass();
        return (q2) f87262a;
    }

    private final Handler getTooltipHandler() {
        return (Handler) this.tooltipHandler.getF87262a();
    }

    private final PopupWindow getTooltipPopup() {
        return (PopupWindow) this.tooltipPopup.getF87262a();
    }

    private final int getXOffsetForTooltip() {
        return (getResources().getDisplayMetrics().widthPixels - getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium)) - getTooltipBinding().f10142e.getMeasuredWidth();
    }

    private final int getYOffsetForTooltip() {
        int[] iArr = this.f81751f;
        return this.b.p.getMeasuredHeight() + (1 < iArr.length ? iArr[1] : 0);
    }

    public static final float i(TextView textView, String str) {
        return new Paint(textView.getPaint()).measureText(str);
    }

    private final void setAccessibilityLabel(String label) {
        setContentDescription(label);
    }

    private final void setDotIndicatorSize(int size) {
        l lVar = this.f81747a;
        if (lVar == null) {
            return;
        }
        DotIndicatorPosition dotIndicatorPosition = lVar.t;
        DotIndicatorPosition dotIndicatorPosition2 = DotIndicatorPosition.TopCenter;
        a2 a2Var = this.b;
        if (dotIndicatorPosition == dotIndicatorPosition2) {
            a2Var.B.setSize(size);
        } else {
            androidx.work.impl.utils.a.f(a2Var.B, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setItemData(int pos) {
        List list;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.f fVar;
        a2 a2Var = this.b;
        ItemView itemView = a2Var.f80338j;
        l lVar = this.f81747a;
        List list2 = lVar != null ? lVar.s : null;
        itemView.setVisibility((list2 == null || list2.isEmpty()) ? 8 : 0);
        l lVar2 = this.f81747a;
        if (lVar2 == null || (list = lVar2.s) == null || (fVar = (in.swiggy.dls.componentkit.restaurantcard.datamodel.f) CollectionsKt.W(pos, list)) == null) {
            return;
        }
        a2Var.f80338j.setDataModel(fVar);
    }

    public final void g() {
        this.b.z.setVisibility(8);
        ObjectAnimator objectAnimator = this.o;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.o = null;
    }

    @NotNull
    public final i1 getScrollListener() {
        return this.r;
    }

    public final RecyclerView h() {
        Object next;
        kotlin.sequences.f fVar = new kotlin.sequences.f(s.f(q.c(new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(25), getParent()), f.f81799a));
        while (fVar.hasNext()) {
            next = fVar.next();
            d1 layoutManager = ((RecyclerView) next).getLayoutManager();
            if (layoutManager != null && layoutManager.p()) {
                return (RecyclerView) next;
            }
        }
        next = null;
        return (RecyclerView) next;
    }

    public final void j() {
        in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVar;
        l lVar = this.f81747a;
        com.payu.crashlogger.e eVar = lVar != null ? lVar.f81788h : null;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.j jVar = eVar instanceof in.swiggy.dls.componentkit.restaurantcard.datamodel.j ? (in.swiggy.dls.componentkit.restaurantcard.datamodel.j) eVar : null;
        if (jVar == null || (gVar = (in.swiggy.dls.componentkit.restaurantcard.datamodel.g) CollectionsKt.W(2, jVar.f81780a)) == null) {
            return;
        }
        a2 a2Var = this.b;
        j jVar2 = a2Var.n;
        j jVar3 = a2Var.n;
        ((Group) jVar2.f32420c).setVisibility(8);
        ((DlsTextView) jVar3.f32424g).setVisibility(0);
        ((AppCompatImageView) jVar3.f32423f).setVisibility(0);
        in.swiggy.android.dodineoutwidgets.di.a.G((AppCompatImageView) jVar3.f32423f, gVar.f81774a, getOffersIconHeight(), 0, 12);
        ((DlsTextView) jVar3.f32424g).setText(gVar.b);
    }

    public final void k(boolean z) {
        h hVar;
        getFavImage().setImageResource(z ? in.swiggy.dls.componentkit.f.dls_ck_fav_heart_filled : in.swiggy.dls.componentkit.f.dls_ck_fav_heart_unfilled);
        Resources resources = getResources();
        resources.getClass();
        l lVar = this.f81747a;
        in.swiggy.android.dls.c cVar = (lVar == null || (hVar = lVar.f81789i) == null) ? null : hVar.b;
        AppCompatImageView favImage = getFavImage();
        favImage.getClass();
        String string = resources.getString(z ? in.swiggy.dls.componentkit.l.dls_ck_added_as_favourite_description : in.swiggy.dls.componentkit.l.dls_ck_favorite_button_description);
        string.getClass();
        String string2 = resources.getString(z ? in.swiggy.dls.componentkit.l.dls_ck_remove_from_favorites_action : in.swiggy.dls.componentkit.l.dls_ck_add_as_favourite_action);
        string2.getClass();
        if (cVar != null) {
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

    public final void l(g0 g0Var) {
        if (g0Var == null) {
            getTooltipPopup().dismiss();
            g();
            getTooltipHandler().removeCallbacksAndMessages(null);
            return;
        }
        getTooltipBinding().x.setText(g0Var.f81873a);
        getTooltipBinding().f10142e.setContentDescription(g0Var.f81874c.f43904a);
        a2 a2Var = this.b;
        a2Var.u.getLocationOnScreen(this.f81751f);
        getTooltipBinding().f10142e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        PopupWindow tooltipPopup = getTooltipPopup();
        View view = a2Var.f80330a;
        view.getClass();
        o.O(tooltipPopup, view, getXOffsetForTooltip(), getYOffsetForTooltip());
        in.swiggy.android.widget.grid.meals.view.di.a.C(this, Haptic.Weak);
        this.o = in.swiggy.android.restaurantlistingpage.repeatitems.e.t(0.25f, a2Var.z);
        getTooltipHandler().postDelayed(new in.swiggy.android.widget.multisizemxn.item.e(this, 11), g0Var.b.longValue());
    }

    public final void m(boolean z) {
        DotIndicatorPosition dotIndicatorPosition;
        l lVar = this.f81747a;
        if (lVar == null || (dotIndicatorPosition = lVar.t) == null) {
            return;
        }
        int i2 = e.f81798a[dotIndicatorPosition.ordinal()];
        a2 a2Var = this.b;
        if (i2 == 1) {
            a2Var.B.setVisibility(z ? 0 : 8);
        } else if (i2 == 2) {
            androidx.work.impl.utils.a.f(a2Var.B, false);
        } else {
            p.j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        in.swiggy.dls.componentkit.util.b bVar = this.f81749d;
        if (bVar != null) {
            bVar.a();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        l lVar = this.f81747a;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, lVar != null ? lVar.f81793m : null);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        RecyclerView recyclerViewH;
        ViewParent parent;
        List list;
        super.requestDisallowInterceptTouchEvent(z);
        l lVar = this.f81747a;
        if (lVar == null || !lVar.x) {
            return;
        }
        if (((lVar == null || (list = lVar.f81782a) == null) ? 0 : list.size()) <= 1 || (recyclerViewH = h()) == null || (parent = recyclerViewH.getParent()) == null) {
            return;
        }
        parent.requestDisallowInterceptTouchEvent(z);
    }

    public final void setCrossIcon(boolean isPopupShowing) {
        a2 a2Var = this.b;
        if (isPopupShowing) {
            a2Var.u.setVisibility(4);
        } else {
            a2Var.u.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setDataModel(@NotNull l model) {
        final RestaurantCardItem restaurantCardItem;
        a2 a2Var;
        final int i2;
        boolean z;
        l lVar;
        h hVar;
        String str;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.b bVar;
        in.swiggy.dls.componentkit.restaurantcard.datamodel.b bVar2;
        String str2;
        String str3;
        String str4;
        TextColor textColor;
        l lVar2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.widget.rxcards.viewmodels.b bVar3;
        in.swiggy.android.dls.c cVar;
        model.getClass();
        h hVar2 = model.f81789i;
        in.swiggy.dls.componentkit.util.b bVar4 = this.f81749d;
        if (bVar4 != null) {
            bVar4.a();
        }
        LottieAnimationView lottieAnimationView = this.f81748c;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        this.f81747a = model;
        boolean z2 = (hVar2 == null || (cVar = hVar2.b) == null) ? false : cVar.f44036a;
        this.f81750e = z2;
        k(z2);
        getFavImage().setOnClickListener(new b(this, 2));
        int iB = kotlin.math.c.b(in.swiggy.android.menupage.fragment.g.k(getContext(), model.y));
        a2 a2Var2 = this.b;
        CardContainer cardContainer = a2Var2.f80336h;
        final in.swiggy.android.widget_instamart_item.databinding.z zVar = a2Var2.o;
        View view = a2Var2.C;
        DlsTextView dlsTextView = a2Var2.f80341m;
        AppCompatImageView appCompatImageView = a2Var2.f80340l;
        DlsTextView dlsTextView2 = a2Var2.f80339k;
        in.swiggy.android.clusterwidget.databinding.g gVar = a2Var2.E;
        FrameLayout frameLayout = (FrameLayout) gVar.b;
        DlsTextView dlsTextView3 = a2Var2.v;
        DlsTextView dlsTextView4 = a2Var2.f80337i;
        AppCompatImageView appCompatImageView2 = a2Var2.b;
        in.swiggy.android.dls.databinding.e eVar = a2Var2.D;
        DlsTextView dlsTextView5 = (DlsTextView) eVar.f44984c;
        MaterialTextView materialTextView = (MaterialTextView) eVar.f44987f;
        ConstraintLayout constraintLayout = (ConstraintLayout) eVar.b;
        ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(iB);
        marginLayoutParams.setMarginEnd(iB);
        cardContainer.setLayoutParams(marginLayoutParams);
        CanvasDotIndicator canvasDotIndicator = a2Var2.B;
        ViewGroup.LayoutParams layoutParams2 = canvasDotIndicator.getLayoutParams();
        layoutParams2.getClass();
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        eVar2.f9456l = -1;
        eVar2.f9453i = in.swiggy.dls.componentkit.g.image_recycler_view;
        canvasDotIndicator.setLayoutParams(eVar2);
        String str5 = model.f81783c;
        dlsTextView3.setText(str5);
        dlsTextView3.setVisibility(!StringsKt.T(str5) ? 0 : 8);
        List list = model.f81782a;
        ObservableBoolean observableBoolean2 = model.f81791k;
        AutoScrollRecyclerView autoScrollRecyclerView = a2Var2.s;
        g gVar2 = this.f81755j;
        autoScrollRecyclerView.o0(gVar2);
        l lVar3 = this.f81747a;
        if (lVar3 != null && lVar3.x && list.size() > 1) {
            autoScrollRecyclerView.k(gVar2);
        }
        ViewGroup.LayoutParams layoutParams3 = autoScrollRecyclerView.getLayoutParams();
        androidx.constraintlayout.widget.e eVar3 = layoutParams3 instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams3 : null;
        if (eVar3 != null) {
            ((ViewGroup.MarginLayoutParams) eVar3).height = getImageHeight();
        }
        autoScrollRecyclerView.setLayoutParams(eVar3);
        if (list.isEmpty()) {
            m(false);
            androidx.work.impl.utils.a.f(autoScrollRecyclerView, false);
        } else {
            autoScrollRecyclerView.D0();
            float imageAspectRatio = 1.0f / getImageAspectRatio();
            l lVar4 = this.f81747a;
            Integer numValueOf = (lVar4 == null || lVar4.w == null) ? null : Integer.valueOf(getImageWidth());
            l lVar5 = this.f81747a;
            Integer numValueOf2 = (lVar5 == null || lVar5.w == null) ? null : Integer.valueOf(getImageHeight());
            List list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((in.swiggy.dls.componentkit.restaurantcard.datamodel.e) it.next()).f81772a);
            }
            autoScrollRecyclerView.setAdapter(new in.swiggy.dls.componentkit.overflow.adapters.b(arrayList, Float.valueOf(imageAspectRatio), numValueOf, numValueOf2, new a(this, 5)));
            androidx.work.impl.utils.a.q(autoScrollRecyclerView, false);
            int size = list.size();
            setItemData(0);
            l lVar6 = this.f81747a;
            if (lVar6 != null && (bVar3 = lVar6.u) != null) {
                bVar3.invoke(0);
            }
            z0 z0Var = this.f81754i;
            if (z0Var != null) {
                a2Var2.s.p0(z0Var);
            }
            z0 z0Var2 = new z0(autoScrollRecyclerView, size, this, 3);
            this.f81754i = z0Var2;
            autoScrollRecyclerView.l(z0Var2);
            if (list.size() > 1) {
                setDotIndicatorSize(list.size());
                m(true);
            } else {
                autoScrollRecyclerView.E0();
                m(false);
            }
            in.swiggy.android.controllerservices.impl.a aVar = this.f81753h;
            if (aVar != null && (lVar2 = this.f81747a) != null && (observableBoolean = lVar2.f81791k) != null) {
                observableBoolean.y3(aVar);
            }
            in.swiggy.android.controllerservices.impl.a aVar2 = new in.swiggy.android.controllerservices.impl.a(3, observableBoolean2, this, list);
            this.f81753h = aVar2;
            observableBoolean2.z(aVar2);
        }
        l lVar7 = this.f81747a;
        com.github.rubensousa.gravitysnaphelper.a aVar3 = this.r;
        if (lVar7 == null || !lVar7.o) {
            autoScrollRecyclerView.p0(aVar3);
        } else {
            autoScrollRecyclerView.p0(aVar3);
            autoScrollRecyclerView.l(aVar3);
        }
        List list3 = model.b;
        boolean zIsEmpty = list3.isEmpty();
        in.swiggy.android.dls.databinding.e eVar4 = a2Var2.f80331c;
        DlsTextView dlsTextView6 = (DlsTextView) eVar4.f44986e;
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) eVar4.f44984c;
        LinearLayout linearLayout = (LinearLayout) eVar4.b;
        int i3 = 12;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            in.swiggy.dls.componentkit.restaurantcard.datamodel.a aVar4 = (in.swiggy.dls.componentkit.restaurantcard.datamodel.a) CollectionsKt.W(0, list3);
            if (aVar4 != null) {
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView3, aVar4.f81765a, getBadgeIconHeight(), 0, 12);
                dlsTextView6.setText(aVar4.b);
            }
            DlsTextView dlsTextView7 = (DlsTextView) eVar4.f44987f;
            AppCompatImageView appCompatImageView4 = (AppCompatImageView) eVar4.f44985d;
            dlsTextView6.setVisibility((aVar4 == null || StringsKt.T(aVar4.b)) ? 8 : 0);
            appCompatImageView3.setVisibility((aVar4 == null || StringsKt.T(aVar4.f81765a.f45173a)) ? 8 : 0);
            in.swiggy.dls.componentkit.restaurantcard.datamodel.a aVar5 = (in.swiggy.dls.componentkit.restaurantcard.datamodel.a) CollectionsKt.W(1, list3);
            if (aVar5 != null) {
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView4, aVar5.f81765a, getBadgeIconHeight(), 0, 12);
                dlsTextView7.setText(aVar5.b);
            }
            dlsTextView7.setVisibility((aVar5 == null || StringsKt.T(aVar5.b)) ? 8 : 0);
            appCompatImageView4.setVisibility((aVar5 == null || StringsKt.T(aVar5.f81765a.f45173a)) ? 8 : 0);
        }
        in.swiggy.dls.componentkit.restaurantcard.datamodel.b bVar5 = model.f81784d;
        if (bVar5 == null) {
            constraintLayout.setVisibility(8);
            frameLayout.setVisibility(8);
            frameLayout.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            restaurantCardItem = this;
            i3 = 12;
        } else {
            int i4 = bVar5.f81769e;
            in.swiggy.dls.componentkit.restaurantcard.datamodel.m mVar = bVar5.f81766a;
            in.swiggy.android.dovoucher.di.a aVar6 = bVar5.f81767c;
            constraintLayout.setVisibility(0);
            Resources.Theme theme = getContext().getTheme();
            theme.getClass();
            TextColor textColor2 = mVar.b;
            String str6 = mVar.f81794a;
            Integer num = mVar.f81795c;
            int iO = kotlin.jvm.internal.m.O(theme, textColor2.getColorAttr());
            int color = getContext().getColor(iO);
            AppCompatImageView appCompatImageView5 = (AppCompatImageView) eVar.f44986e;
            AppCompatImageView appCompatImageView6 = (AppCompatImageView) eVar.f44985d;
            materialTextView.setText(str6);
            materialTextView.setVisibility(!StringsKt.T(str6) ? 0 : 8);
            materialTextView.setTextColor(color);
            appCompatImageView5.setVisibility(!StringsKt.T(str6) ? 0 : 8);
            appCompatImageView6.setImageDrawable(num != null ? getContext().getDrawable(num.intValue()) : null);
            appCompatImageView6.setColorFilter(getContext().getColor(iO), PorterDuff.Mode.SRC_IN);
            appCompatImageView6.setVisibility(num != null ? 0 : 8);
            in.swiggy.dls.componentkit.restaurantcard.datamodel.d dVar = bVar5.b;
            String str7 = dVar.f81771a;
            TextColor textColor3 = dVar.b;
            dlsTextView5.setText(str7);
            dlsTextView5.setVisibility(!StringsKt.T(str7) ? 0 : 8);
            Resources.Theme theme2 = getContext().getTheme();
            theme2.getClass();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{getContext().getColor(getColourBackgroundPrimaryResourceId()), getContext().getColor(kotlin.jvm.internal.m.O(theme2, textColor3.getColorAttr()))});
            gradientDrawable.setGradientType(0);
            appCompatImageView5.setBackground(gradientDrawable);
            dlsTextView5.setTextColor(textColor3);
            AppCompatImageView appCompatImageView7 = (AppCompatImageView) gVar.f31142d;
            frameLayout.setTranslationY(!StringsKt.T(str6) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : -getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp));
            ((FrameLayout) gVar.f31141c).setBackgroundResource(bVar5.f81768d);
            if (aVar6 instanceof in.swiggy.dls.componentkit.restaurantcard.datamodel.o) {
                constraintLayout.setBackgroundResource(i4);
                constraintLayout.setPadding(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                in.swiggy.android.dls.imageloading.e eVar5 = ((in.swiggy.dls.componentkit.restaurantcard.datamodel.o) aVar6).f81797c;
                frameLayout.setVisibility(!StringsKt.T(eVar5.f45173a) ? 0 : 8);
                restaurantCardItem = this;
                in.swiggy.android.dodineoutwidgets.di.a.F(appCompatImageView7, eVar5, getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp), new in.swiggy.android.widget.menu.filter.badge.compose.b(29, restaurantCardItem, bVar5));
            } else {
                restaurantCardItem = this;
                if (!(aVar6 instanceof n)) {
                    p.j();
                    return;
                }
                constraintLayout.setBackgroundResource(i4);
                constraintLayout.setPadding(restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp), restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp));
                frameLayout.setVisibility(0);
                appCompatImageView7.setImageResource(((n) aVar6).f81796c);
            }
        }
        in.swiggy.dls.componentkit.restaurantcard.datamodel.c cVar2 = model.f81785e;
        dlsTextView2.setText(cVar2.b);
        String str8 = cVar2.b;
        dlsTextView2.setVisibility(!StringsKt.T(str8) ? 0 : 8);
        appCompatImageView.setVisibility(!StringsKt.T(str8) ? 0 : 8);
        appCompatImageView.setBackgroundResource(cVar2.f81770a);
        String str9 = model.f81786f;
        dlsTextView.setText(str9);
        dlsTextView.setVisibility(!StringsKt.T(str9) ? 0 : 8);
        com.payu.crashlogger.e eVar6 = model.f81787g;
        boolean z3 = eVar6 instanceof k;
        dlsTextView4.setVisibility((!z3 || StringsKt.T(((k) eVar6).f81781a)) ? 8 : 0);
        k kVar = z3 ? (k) eVar6 : null;
        dlsTextView4.setText(kVar != null ? kVar.f81781a : null);
        k kVar2 = z3 ? (k) eVar6 : null;
        if (kVar2 != null && (textColor = kVar2.b) != null) {
            dlsTextView4.setTextColor(textColor);
        }
        restaurantCardItem.setAccessibilityLabel(model.f81792l);
        com.payu.crashlogger.e eVar7 = model.f81788h;
        View view2 = a2Var2.f80330a;
        DlsTextView dlsTextView8 = zVar.b;
        ConstraintLayout constraintLayout2 = zVar.f79264d;
        DlsTextView dlsTextView9 = (DlsTextView) zVar.f79271k;
        AppCompatImageView appCompatImageView8 = (AppCompatImageView) zVar.f79268h;
        DlsTextView dlsTextView10 = (DlsTextView) zVar.n;
        AppCompatImageView appCompatImageView9 = (AppCompatImageView) zVar.f79265e;
        DlsTextView dlsTextView11 = (DlsTextView) zVar.f79272l;
        view.setVisibility(8);
        if (!(eVar7 instanceof in.swiggy.dls.componentkit.restaurantcard.datamodel.j) || (lVar = restaurantCardItem.f81747a) == null || (hVar = lVar.f81789i) == null || (str = hVar.f81777d) == null || !StringsKt.T(str)) {
            constraintLayout2.setVisibility(8);
            a2Var = a2Var2;
            a2Var.f80334f.setVisibility(8);
            a2Var.f80335g.setVisibility(8);
        } else {
            ArrayList arrayList2 = ((in.swiggy.dls.componentkit.restaurantcard.datamodel.j) eVar7).f81780a;
            int size2 = arrayList2.size();
            DlsTextView dlsTextView12 = (DlsTextView) zVar.f79273m;
            constraintLayout2.setVisibility(0);
            AppCompatImageView appCompatImageView10 = (AppCompatImageView) zVar.f79266f;
            DlsTextView dlsTextView13 = zVar.f79263c;
            AppCompatImageView appCompatImageView11 = (AppCompatImageView) zVar.f79267g;
            DlsTextView dlsTextView14 = (DlsTextView) zVar.f79270j;
            AppCompatImageView appCompatImageView12 = (AppCompatImageView) zVar.f79269i;
            DlsTextView dlsTextView15 = (DlsTextView) zVar.p;
            View view3 = zVar.o;
            View[] viewArr = new View[13];
            viewArr[0] = appCompatImageView9;
            viewArr[1] = dlsTextView8;
            viewArr[2] = appCompatImageView10;
            viewArr[3] = dlsTextView13;
            int i5 = 4;
            viewArr[4] = appCompatImageView11;
            viewArr[5] = dlsTextView14;
            viewArr[6] = appCompatImageView8;
            viewArr[7] = dlsTextView9;
            viewArr[8] = appCompatImageView12;
            viewArr[9] = dlsTextView11;
            viewArr[10] = dlsTextView15;
            viewArr[11] = view3;
            viewArr[i3] = dlsTextView10;
            Iterator it2 = a0.j(viewArr).iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setVisibility(8);
                it2 = it2;
                i5 = 4;
            }
            dlsTextView12.setVisibility(i5);
            a2Var2.f80334f.setVisibility(arrayList2.isEmpty() ? 8 : 0);
            a2Var2.f80335g.setVisibility(8);
            in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVar3 = (in.swiggy.dls.componentkit.restaurantcard.datamodel.g) CollectionsKt.W(0, arrayList2);
            if (gVar3 != null) {
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView9, gVar3.f81774a, restaurantCardItem.getOffersIconHeight(), 0, i3);
                dlsTextView8.setText(gVar3.b);
                appCompatImageView9.setVisibility(0);
                dlsTextView8.setVisibility(0);
            }
            in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVar4 = (in.swiggy.dls.componentkit.restaurantcard.datamodel.g) CollectionsKt.W(1, arrayList2);
            if (gVar4 != null) {
                String str10 = gVar4.b;
                in.swiggy.android.dodineoutwidgets.di.a.G((AppCompatImageView) zVar.f79266f, gVar4.f81774a, restaurantCardItem.getOffersIconHeight(), 0, 12);
                in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView8, gVar4.f81774a, restaurantCardItem.getOffersIconHeight(), 0, 12);
                zVar.f79263c.setText(str10);
                dlsTextView9.setText(str10);
            }
            in.swiggy.dls.componentkit.restaurantcard.datamodel.g gVar5 = (in.swiggy.dls.componentkit.restaurantcard.datamodel.g) CollectionsKt.W(2, arrayList2);
            if (gVar5 != null) {
                String str11 = gVar5.b;
                in.swiggy.android.dodineoutwidgets.di.a.G((AppCompatImageView) zVar.f79267g, gVar5.f81774a, restaurantCardItem.getOffersIconHeight(), 0, 12);
                ((DlsTextView) zVar.f79270j).setText(str11);
                dlsTextView11.setText(str11);
            }
            int dimensionPixelSize = view2.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_32dp);
            int dimensionPixelSize2 = view2.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_40dp);
            int i6 = view2.getResources().getDisplayMetrics().widthPixels - dimensionPixelSize;
            float fI = (gVar3 == null || (str4 = gVar3.b) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : i(dlsTextView8, str4);
            float fI2 = (gVar4 == null || (str3 = gVar4.b) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : i(dlsTextView9, str3);
            float fI3 = (gVar5 == null || (str2 = gVar5.b) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : i(dlsTextView11, str2);
            float fI4 = i(dlsTextView10, restaurantCardItem.f81752g);
            l lVar8 = restaurantCardItem.f81747a;
            String str12 = (lVar8 == null || (bVar2 = lVar8.f81784d) == null) ? null : bVar2.f81766a.f81794a;
            if (str12 == null) {
                str12 = "";
            }
            float fI5 = i(materialTextView, str12);
            l lVar9 = restaurantCardItem.f81747a;
            String str13 = (lVar9 == null || (bVar = lVar9.f81784d) == null) ? null : bVar.b.f81771a;
            float fI6 = i(dlsTextView5, str13 != null ? str13 : "");
            float f2 = fI3;
            if (size2 != 2) {
                if (size2 == 3) {
                    float f3 = fI + fI2;
                    float f4 = dimensionPixelSize;
                    float f5 = dimensionPixelSize2 * 2;
                    float f6 = f3 + f2 + f4 + f5;
                    float f7 = f3 + fI4 + f4 + f5;
                    float fMax = i6 - Math.max(fI5, fI6);
                    if (f6 < fMax) {
                        appCompatImageView8.setVisibility(0);
                        dlsTextView9.setVisibility(0);
                        ((AppCompatImageView) zVar.f79269i).setVisibility(0);
                        dlsTextView11.setVisibility(0);
                    } else if (f7 < fMax) {
                        appCompatImageView8.setVisibility(0);
                        dlsTextView9.setVisibility(0);
                        dlsTextView10.setVisibility(0);
                        final int i7 = 1;
                        dlsTextView10.setText(restaurantCardItem.getResources().getQuantityString(in.swiggy.dls.componentkit.j.dls_ck_offers_count_v2, 1, 1));
                        dlsTextView10.setOnClickListener(new View.OnClickListener(restaurantCardItem) { // from class: in.swiggy.dls.componentkit.restaurantcard.d
                            public final /* synthetic */ RestaurantCardItem b;

                            {
                                this.b = restaurantCardItem;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                int i8 = i7;
                                in.swiggy.android.widget_instamart_item.databinding.z zVar2 = zVar;
                                RestaurantCardItem restaurantCardItem2 = this.b;
                                switch (i8) {
                                    case 0:
                                        a2 a2Var3 = restaurantCardItem2.b;
                                        a2Var3.f80334f.setVisibility(8);
                                        a2Var3.f80335g.setVisibility(0);
                                        ((DlsTextView) zVar2.f79273m).setVisibility(8);
                                        ((DlsTextView) zVar2.p).setVisibility(0);
                                        zVar2.o.setVisibility(0);
                                        ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                        zVar2.f79263c.setVisibility(0);
                                        break;
                                    case 1:
                                        a2 a2Var4 = restaurantCardItem2.b;
                                        a2Var4.f80334f.setVisibility(8);
                                        a2Var4.f80335g.setVisibility(0);
                                        ((DlsTextView) zVar2.n).setVisibility(4);
                                        ((AppCompatImageView) zVar2.f79268h).setVisibility(4);
                                        ((DlsTextView) zVar2.f79271k).setVisibility(4);
                                        ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                        ((DlsTextView) zVar2.p).setVisibility(0);
                                        zVar2.o.setVisibility(0);
                                        zVar2.f79263c.setVisibility(0);
                                        ((AppCompatImageView) zVar2.f79267g).setVisibility(0);
                                        ((DlsTextView) zVar2.f79270j).setVisibility(0);
                                        break;
                                    default:
                                        a2 a2Var5 = restaurantCardItem2.b;
                                        a2Var5.f80334f.setVisibility(8);
                                        a2Var5.f80335g.setVisibility(0);
                                        ((DlsTextView) zVar2.f79273m).setVisibility(4);
                                        ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                        ((DlsTextView) zVar2.p).setVisibility(0);
                                        zVar2.o.setVisibility(0);
                                        zVar2.f79263c.setVisibility(0);
                                        ((AppCompatImageView) zVar2.f79267g).setVisibility(0);
                                        ((DlsTextView) zVar2.f79270j).setVisibility(0);
                                        break;
                                }
                            }
                        });
                    } else {
                        dlsTextView12.setVisibility(0);
                        final int i8 = 2;
                        dlsTextView12.setText(restaurantCardItem.getResources().getQuantityString(in.swiggy.dls.componentkit.j.dls_ck_offers_count_v2, 2, 2));
                        dlsTextView12.setOnClickListener(new View.OnClickListener(restaurantCardItem) { // from class: in.swiggy.dls.componentkit.restaurantcard.d
                            public final /* synthetic */ RestaurantCardItem b;

                            {
                                this.b = restaurantCardItem;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                int i9 = i8;
                                in.swiggy.android.widget_instamart_item.databinding.z zVar2 = zVar;
                                RestaurantCardItem restaurantCardItem2 = this.b;
                                switch (i9) {
                                    case 0:
                                        a2 a2Var3 = restaurantCardItem2.b;
                                        a2Var3.f80334f.setVisibility(8);
                                        a2Var3.f80335g.setVisibility(0);
                                        ((DlsTextView) zVar2.f79273m).setVisibility(8);
                                        ((DlsTextView) zVar2.p).setVisibility(0);
                                        zVar2.o.setVisibility(0);
                                        ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                        zVar2.f79263c.setVisibility(0);
                                        break;
                                    case 1:
                                        a2 a2Var4 = restaurantCardItem2.b;
                                        a2Var4.f80334f.setVisibility(8);
                                        a2Var4.f80335g.setVisibility(0);
                                        ((DlsTextView) zVar2.n).setVisibility(4);
                                        ((AppCompatImageView) zVar2.f79268h).setVisibility(4);
                                        ((DlsTextView) zVar2.f79271k).setVisibility(4);
                                        ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                        ((DlsTextView) zVar2.p).setVisibility(0);
                                        zVar2.o.setVisibility(0);
                                        zVar2.f79263c.setVisibility(0);
                                        ((AppCompatImageView) zVar2.f79267g).setVisibility(0);
                                        ((DlsTextView) zVar2.f79270j).setVisibility(0);
                                        break;
                                    default:
                                        a2 a2Var5 = restaurantCardItem2.b;
                                        a2Var5.f80334f.setVisibility(8);
                                        a2Var5.f80335g.setVisibility(0);
                                        ((DlsTextView) zVar2.f79273m).setVisibility(4);
                                        ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                        ((DlsTextView) zVar2.p).setVisibility(0);
                                        zVar2.o.setVisibility(0);
                                        zVar2.f79263c.setVisibility(0);
                                        ((AppCompatImageView) zVar2.f79267g).setVisibility(0);
                                        ((DlsTextView) zVar2.f79270j).setVisibility(0);
                                        break;
                                }
                            }
                        });
                    }
                }
            } else if (fI + fI2 + dimensionPixelSize + dimensionPixelSize2 < i6 - Math.max(fI5, fI6)) {
                appCompatImageView8.setVisibility(0);
                dlsTextView9.setVisibility(0);
            } else {
                final int i9 = 0;
                appCompatImageView8.setVisibility(8);
                dlsTextView9.setVisibility(8);
                dlsTextView12.setVisibility(0);
                dlsTextView12.setText(restaurantCardItem.getResources().getQuantityString(in.swiggy.dls.componentkit.j.dls_ck_offers_count_v2, 1, 1));
                dlsTextView12.setOnClickListener(new View.OnClickListener(restaurantCardItem) { // from class: in.swiggy.dls.componentkit.restaurantcard.d
                    public final /* synthetic */ RestaurantCardItem b;

                    {
                        this.b = restaurantCardItem;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        int i10 = i9;
                        in.swiggy.android.widget_instamart_item.databinding.z zVar2 = zVar;
                        RestaurantCardItem restaurantCardItem2 = this.b;
                        switch (i10) {
                            case 0:
                                a2 a2Var3 = restaurantCardItem2.b;
                                a2Var3.f80334f.setVisibility(8);
                                a2Var3.f80335g.setVisibility(0);
                                ((DlsTextView) zVar2.f79273m).setVisibility(8);
                                ((DlsTextView) zVar2.p).setVisibility(0);
                                zVar2.o.setVisibility(0);
                                ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                zVar2.f79263c.setVisibility(0);
                                break;
                            case 1:
                                a2 a2Var4 = restaurantCardItem2.b;
                                a2Var4.f80334f.setVisibility(8);
                                a2Var4.f80335g.setVisibility(0);
                                ((DlsTextView) zVar2.n).setVisibility(4);
                                ((AppCompatImageView) zVar2.f79268h).setVisibility(4);
                                ((DlsTextView) zVar2.f79271k).setVisibility(4);
                                ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                ((DlsTextView) zVar2.p).setVisibility(0);
                                zVar2.o.setVisibility(0);
                                zVar2.f79263c.setVisibility(0);
                                ((AppCompatImageView) zVar2.f79267g).setVisibility(0);
                                ((DlsTextView) zVar2.f79270j).setVisibility(0);
                                break;
                            default:
                                a2 a2Var5 = restaurantCardItem2.b;
                                a2Var5.f80334f.setVisibility(8);
                                a2Var5.f80335g.setVisibility(0);
                                ((DlsTextView) zVar2.f79273m).setVisibility(4);
                                ((AppCompatImageView) zVar2.f79266f).setVisibility(0);
                                ((DlsTextView) zVar2.p).setVisibility(0);
                                zVar2.o.setVisibility(0);
                                zVar2.f79263c.setVisibility(0);
                                ((AppCompatImageView) zVar2.f79267g).setVisibility(0);
                                ((DlsTextView) zVar2.f79270j).setVisibility(0);
                                break;
                        }
                    }
                });
            }
            a2Var = a2Var2;
        }
        FrameLayout frameLayout2 = a2Var.p;
        DlsTextView dlsTextView16 = a2Var.x;
        DlsTextView dlsTextView17 = a2Var.w;
        DlsIcon dlsIcon = a2Var.u;
        boolean z4 = hVar2.f81775a;
        String str14 = hVar2.f81778e;
        String str15 = hVar2.f81777d;
        final in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVar3 = hVar2.f81776c;
        appCompatImageView2.setVisibility(z4 ? 0 : 8);
        boolean zBooleanValue = hVar3 != null ? hVar3.f81875a.booleanValue() : false;
        dlsIcon.setVisibility(hVar3 != null ? 0 : 8);
        restaurantCardItem.getFavImage().setVisibility(zBooleanValue ? 0 : 8);
        dlsTextView17.setText(str15);
        dlsTextView16.setText(str14);
        dlsTextView17.setVisibility(!StringsKt.T(str15) ? 0 : 8);
        dlsTextView16.setVisibility(!StringsKt.T(str14) ? 0 : 8);
        boolean zBooleanValue2 = hVar3 != null ? hVar3.f81875a.booleanValue() : false;
        l lVar10 = restaurantCardItem.f81747a;
        frameLayout2.setVisibility((hVar3 != null && zBooleanValue2 && (lVar10 != null ? lVar10.v : true)) ? 0 : 8);
        ViewGroup.LayoutParams layoutParams4 = appCompatImageView2.getLayoutParams();
        layoutParams4.getClass();
        androidx.constraintlayout.widget.e eVar8 = (androidx.constraintlayout.widget.e) layoutParams4;
        if (zBooleanValue2 || hVar3 != null) {
            eVar8.B = 0;
            appCompatImageView2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            eVar8.B = restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp);
            appCompatImageView2.setTranslationY(restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
        }
        appCompatImageView2.setLayoutParams(eVar8);
        in.swiggy.android.discovery.b.O(dlsIcon, hVar3 != null ? hVar3.b.b : null, null, null, hVar3 != null ? hVar3.b.f43904a : null, null, 94);
        if (hVar3 != null) {
            final int i10 = 0;
            frameLayout2.setOnClickListener(new View.OnClickListener(restaurantCardItem) { // from class: in.swiggy.dls.componentkit.restaurantcard.c
                public final /* synthetic */ RestaurantCardItem b;

                {
                    this.b = restaurantCardItem;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    int i11 = i10;
                    in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVar4 = hVar3;
                    RestaurantCardItem restaurantCardItem2 = this.b;
                    switch (i11) {
                        case 0:
                            a2 a2Var3 = restaurantCardItem2.b;
                            in.swiggy.android.widget.grid.meals.view.di.a.C(a2Var3.p, Haptic.Weak);
                            hVar4.f81876c.invoke(a2Var3.u);
                            break;
                        default:
                            in.swiggy.android.widget.grid.meals.view.di.a.C(restaurantCardItem2.b.u, Haptic.Weak);
                            in.swiggy.android.widget.rxcards.explicitsignals.helper.a aVar7 = hVar4.f81876c;
                            view4.getClass();
                            aVar7.invoke(view4);
                            break;
                    }
                }
            });
            i2 = 1;
            dlsIcon.setOnClickListener(new View.OnClickListener(restaurantCardItem) { // from class: in.swiggy.dls.componentkit.restaurantcard.c
                public final /* synthetic */ RestaurantCardItem b;

                {
                    this.b = restaurantCardItem;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    int i11 = i2;
                    in.swiggy.dls.componentkit.restaurantlist.datamodels.h hVar4 = hVar3;
                    RestaurantCardItem restaurantCardItem2 = this.b;
                    switch (i11) {
                        case 0:
                            a2 a2Var3 = restaurantCardItem2.b;
                            in.swiggy.android.widget.grid.meals.view.di.a.C(a2Var3.p, Haptic.Weak);
                            hVar4.f81876c.invoke(a2Var3.u);
                            break;
                        default:
                            in.swiggy.android.widget.grid.meals.view.di.a.C(restaurantCardItem2.b.u, Haptic.Weak);
                            in.swiggy.android.widget.rxcards.explicitsignals.helper.a aVar7 = hVar4.f81876c;
                            view4.getClass();
                            aVar7.invoke(view4);
                            break;
                    }
                }
            });
        } else {
            i2 = 1;
        }
        int i11 = (appCompatImageView2.getVisibility() == 0 || restaurantCardItem.getFavImage().getVisibility() == 0 || frameLayout2.getVisibility() == 0) ? i2 : 0;
        int i12 = (dlsTextView17.getVisibility() == 0 || dlsTextView16.getVisibility() == 0) ? i2 : 0;
        a2Var.F.setVisibility(i11 != 0 ? 0 : 8);
        a2Var.f80332d.setVisibility((i11 == 0 || i12 != 0) ? 8 : 0);
        a2Var.f80333e.setVisibility(i12 != 0 ? 0 : 8);
        String str16 = model.q;
        in.swiggy.android.dls.imageloading.e eVar9 = model.r;
        int i13 = (str16 == null || StringsKt.T(str16) || eVar9 == null) ? 0 : i2;
        int dimensionPixelSize3 = i13 != 0 ? restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp) : restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_10dp);
        DlsTextView dlsTextView18 = a2Var.t;
        AppCompatImageView appCompatImageView13 = a2Var.y;
        cardContainer.setPadding(cardContainer.getPaddingLeft(), cardContainer.getPaddingTop(), cardContainer.getPaddingRight(), dimensionPixelSize3);
        if (i13 == 0) {
            view.setVisibility(8);
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            if (layoutParams5 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams5.height = restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp);
            view.setLayoutParams(layoutParams5);
            appCompatImageView13.setVisibility(8);
            dlsTextView18.setVisibility(8);
            z = false;
        } else {
            z = false;
            r3.setVisibility(0);
            dlsTextView18.setVisibility(0);
            appCompatImageView13.setVisibility(0);
            eVar9.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.G(appCompatImageView13, eVar9, restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp), restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_14dp), 8);
            dlsTextView18.setText(str16);
            ViewGroup.LayoutParams layoutParams6 = r3.getLayoutParams();
            if (layoutParams6 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams6.height = restaurantCardItem.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp);
                r3.setLayoutParams(layoutParams6);
            }
        }
        model.n.invoke(new in.swiggy.dls.componentkit.restaurantcard.uistate.a(zVar.f79264d.getVisibility() == 0 ? i2 : z, appCompatImageView2.getVisibility() == 0 ? i2 : z));
    }

    public final void setFavorite(boolean favorite) {
        h hVar;
        this.f81750e = favorite;
        LottieAnimationView lottieAnimationView = this.f81748c;
        if (lottieAnimationView == null || !lottieAnimationView.f13953e.l()) {
            k(favorite);
            Resources resources = getResources();
            resources.getClass();
            l lVar = this.f81747a;
            in.swiggy.android.dls.c cVar = (lVar == null || (hVar = lVar.f81789i) == null) ? null : hVar.b;
            AppCompatImageView favImage = getFavImage();
            favImage.getClass();
            if (cVar != null) {
                String string = resources.getString(favorite ? in.swiggy.android.dls.p.added_as_favorite_announcement : in.swiggy.android.dls.p.removed_from_favorites_announcement);
                string.getClass();
                Function0 function0 = cVar.f44038d;
                if (function0 != null) {
                    favImage.announceForAccessibility((CharSequence) function0.invoke());
                } else {
                    favImage.announceForAccessibility(string);
                }
            }
        }
    }

    public final void setRestoLoadingState(@NotNull RestoNetworkState state) {
        state.getClass();
        int i2 = e.b[state.ordinal()];
        a2 a2Var = this.b;
        if (i2 == 1) {
            a2Var.u.setClickable(false);
            getFavImage().setClickable(false);
            a2Var.u.setVisibility(8);
            a2Var.A.setVisibility(0);
            return;
        }
        if (i2 != 2) {
            p.j();
            return;
        }
        a2Var.u.setClickable(true);
        getFavImage().setClickable(true);
        a2Var.A.setVisibility(8);
        a2Var.u.setVisibility(0);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public l m402getDataModel() {
        return this.f81747a;
    }
}
