package in.swiggy.dls.componentkit.menuitem;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.databinding.k2;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.BadgeViewTypeVariant;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import in.swiggy.dls.toing.componentkit.unavailableButton.UnavailableItemButtonToingVariant;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\r2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\r2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010%H\u0002¢\u0006\u0004\b,\u0010)J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010\u0017J\u0019\u00101\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010=R\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/j;)V", "", "quantity", "setQuantity", "(I)V", "", "play", "setPlayPriceComparisonStrip", "(Z)V", "setCardContainerDataModel", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "dishTagItemDataModel", "setDishTags", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryIcon", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", "price", "setStruckthroughPrice", "(Ljava/lang/String;)V", "", "Lin/swiggy/dls/componentkit/menuitem/t;", "tags", "setTags", "(Ljava/util/List;)V", "Lin/swiggy/dls/componentkit/menuitem/p;", "offerTags", "setOfferTags", "isCustomizationAvailable", "setBottomGuidelineForAddButton", "Lin/swiggy/dls/componentkit/menuitem/n;", "imageBadge", "setImageBadge", "(Lin/swiggy/dls/componentkit/menuitem/n;)V", "Lin/swiggy/android/dls/cardcontainer/CardContainer;", "getCardContainer", "()Lin/swiggy/android/dls/cardcontainer/CardContainer;", "cardContainer", "Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "getRatingBar", "()Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "ratingBar", "Landroidx/appcompat/widget/AppCompatTextView;", "getRatingText", "()Landroidx/appcompat/widget/AppCompatTextView;", "ratingText", "Lin/swiggy/android/dls/textview/DlsTextView;", "getUserRatingText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "userRatingText", "getRatingDesc", "ratingDesc", "Lin/swiggy/android/dls/addbutton/AddItemButton;", "getAddButton", "()Lin/swiggy/android/dls/addbutton/AddItemButton;", "addButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableButton", "Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "getItemRatingSectionV2", "()Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "itemRatingSectionV2", "Landroid/widget/LinearLayout;", "getItemRatingSection", "()Landroid/widget/LinearLayout;", "itemRatingSection", "Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "getItemRatingSectionV3", "()Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "itemRatingSectionV3", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HorizontalMenuItem extends ConstraintLayout {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.blpathways.databinding.h f80930a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.databinding.z f80931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.b f80932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.d0 f80933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f80934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f80935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f80936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f80937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f80938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f80939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f80940l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.material.snackbar.g f80941m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMenuItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, HorizontalMenuItem$binding$1.b);
        aVarO.getClass();
        in.swiggy.dls.componentkit.databinding.z zVar = (in.swiggy.dls.componentkit.databinding.z) aVarO;
        this.f80931c = zVar;
        this.f80934f = new Handler(Looper.getMainLooper());
        this.f80935g = EmptyList.f87280a;
        this.f80938j = true;
        this.f80941m = new com.google.android.material.snackbar.g(this, 13);
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_card_corner_radius);
        zVar.b.a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    private final AddItemButton getAddButton() {
        return this.f80931c.f80822g;
    }

    private final CardContainer getCardContainer() {
        return this.f80931c.f80819d;
    }

    private final LinearLayout getItemRatingSection() {
        return this.f80931c.z;
    }

    private final HorizontalMenuItemRating getItemRatingSectionV2() {
        return this.f80931c.A;
    }

    private final MenuItemRating getItemRatingSectionV3() {
        return this.f80931c.B;
    }

    private final SvgRatingBar getRatingBar() {
        return this.f80931c.y;
    }

    private final AppCompatTextView getRatingDesc() {
        return this.f80931c.n;
    }

    private final AppCompatTextView getRatingText() {
        return this.f80931c.o;
    }

    private final UnavailableItemButton getUnavailableButton() {
        return this.f80931c.s;
    }

    private final DlsTextView getUserRatingText() {
        return this.f80931c.F;
    }

    private final void setBottomGuidelineForAddButton(boolean isCustomizationAvailable) {
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        float f2 = 0.62f;
        if (zVar.f80825j.getVisibility() == 8 && !isCustomizationAvailable) {
            f2 = 0.71f;
        }
        zVar.f80818c.setGuidelinePercent(f2);
    }

    private final void setCardContainerDataModel(j model) {
        in.swiggy.android.dls.cardcontainer.f fVar = in.swiggy.android.dls.cardcontainer.f.f44051l;
        in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar = model.n;
        boolean z = aVar instanceof f0;
        in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
        if (z) {
            getCardContainer().setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, fVar, hVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        } else if (aVar instanceof g0) {
            getCardContainer().setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.n.b, fVar, hVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    private final void setDietaryIcon(DietaryClassification dietaryClassification) {
        this.f80931c.f80821f.setImageResource(dietaryClassification.getSmallIcon());
    }

    private final void setDishTags(in.swiggy.dls.componentkit.menuitem.dishtagitem.d dishTagItemDataModel) {
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        if (dishTagItemDataModel == null) {
            zVar.f80820e.setVisibility(8);
        } else {
            zVar.f80820e.setDataModel(dishTagItemDataModel);
            zVar.f80820e.setVisibility(0);
        }
    }

    private final void setImageBadge(n imageBadge) {
        String str;
        j jVar = this.b;
        if (jVar == null) {
            return;
        }
        in.swiggy.android.dls.imageloading.d dVar = jVar.t;
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        if (imageBadge == null || (str = jVar.b) == null || str.length() == 0) {
            AppCompatImageView appCompatImageView = zVar.u;
            appCompatImageView.setTag(appCompatImageView.getId(), null);
            zVar.u.setVisibility(8);
            return;
        }
        zVar.u.setVisibility(0);
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.c(dVar.f45172a, dVar.b);
        cVar.a(imageBadge, BadgeViewTypeVariant.Reorder);
        AppCompatImageView appCompatImageView2 = zVar.u;
        ImageCard imageCard = zVar.f80825j;
        Float f2 = (Float) cVar.f81042c.b;
        float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
        Float f3 = (Float) cVar.f81043d.b;
        float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
        in.swiggy.dls.common_component_kit.model.l lVar = (in.swiggy.dls.common_component_kit.model.l) cVar.f81045f.b;
        if (lVar == null) {
            lVar = new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15);
        }
        in.swiggy.android.swiggylynx.utils.f.z(fFloatValue, fFloatValue2, imageCard, appCompatImageView2, dVar.b, dVar.f45172a, lVar, imageBadge.f81102a);
    }

    private final void setOfferTags(List<p> offerTags) {
        String str;
        String str2;
        List<p> list = offerTags;
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        if (list == null || list.isEmpty()) {
            androidx.work.impl.utils.a.f(zVar.w, false);
            return;
        }
        p pVar = (p) CollectionsKt.firstOrNull(offerTags);
        String str3 = "";
        if (pVar == null || (str = pVar.b) == null) {
            str = "";
        }
        p pVar2 = (p) CollectionsKt.firstOrNull(offerTags);
        if (pVar2 != null && (str2 = pVar2.f81107c) != null) {
            str3 = str2;
        }
        String string = StringsKt.u0(str + " " + str3).toString();
        if (string.length() == 0) {
            androidx.work.impl.utils.a.f(zVar.w, false);
        } else {
            androidx.work.impl.utils.a.q(zVar.w, false);
            zVar.v.setText(string);
        }
    }

    private final void setStruckthroughPrice(String price) {
        q qVar;
        q qVar2;
        Spanned spanned;
        boolean z = price == null || StringsKt.T(price);
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        DlsStrikethroughTextView dlsStrikethroughTextView = zVar.p;
        k2 k2Var = zVar.E;
        DlsStrikethroughTextView dlsStrikethroughTextView2 = zVar.p;
        dlsStrikethroughTextView.setVisibility(!z ? 0 : 8);
        if (z) {
            k2Var.b.setVisibility(8);
            zVar.D.setVisibility(8);
            return;
        }
        dlsStrikethroughTextView2.setText(price);
        DlsTextView dlsTextView = zVar.f80828m;
        ViewStub viewStub = zVar.C;
        ConstraintLayout constraintLayout = k2Var.b;
        dlsTextView.setVisibility(8);
        dlsStrikethroughTextView2.setVisibility(8);
        zVar.w.setVisibility(8);
        j jVar = this.b;
        String string = null;
        if ((jVar != null ? jVar.x : null) != ThemeType.TOING) {
            in.swiggy.android.discovery.services.b0.r(k2Var.f80565c, (jVar == null || (qVar = jVar.f81075a) == null) ? null : qVar.b);
            DlsStrikethroughTextView dlsStrikethroughTextView3 = k2Var.f80566d;
            j jVar2 = this.b;
            dlsStrikethroughTextView3.setText(jVar2 != null ? jVar2.f81077d : null);
            constraintLayout.setVisibility(0);
            viewStub.setVisibility(8);
            return;
        }
        String str = jVar != null ? jVar.f81077d : null;
        if (str == null) {
            str = "";
        }
        if (jVar != null && (qVar2 = jVar.f81075a) != null && (spanned = qVar2.b) != null) {
            string = spanned.toString();
        }
        viewStub.setOnInflateListener(new in.swiggy.android.discovery.fragment.f(6, this, str, string != null ? string : ""));
        viewStub.setVisibility(0);
        constraintLayout.setVisibility(8);
    }

    private final void setTags(List<? extends t> tags) {
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        AppCompatImageView appCompatImageView = zVar.r;
        AppCompatImageView appCompatImageView2 = zVar.r;
        appCompatImageView.setTag(appCompatImageView.getId(), null);
        AppCompatImageView appCompatImageView3 = zVar.q;
        appCompatImageView3.setTag(appCompatImageView3.getId(), null);
        try {
            List<? extends t> list = tags;
            if (list != null && !list.isEmpty()) {
                if (tags.size() == 1) {
                    appCompatImageView2.setVisibility(8);
                    appCompatImageView3.setVisibility(0);
                    t(tags.get(0), appCompatImageView3);
                    return;
                } else {
                    if (tags.size() >= 2) {
                        appCompatImageView3.setVisibility(0);
                        t(tags.get(0), appCompatImageView3);
                        appCompatImageView2.setVisibility(0);
                        t(tags.get(1), appCompatImageView2);
                        return;
                    }
                    return;
                }
            }
            appCompatImageView3.setVisibility(8);
            appCompatImageView3.setImageDrawable(null);
            com.bumptech.glide.c.d(appCompatImageView3.getContext()).m(appCompatImageView3);
            appCompatImageView2.setVisibility(8);
            appCompatImageView2.setImageDrawable(null);
            com.bumptech.glide.c.d(appCompatImageView2.getContext()).m(appCompatImageView2);
        } catch (Exception unused) {
        }
    }

    public final void l() {
        if (!this.f80936h || this.f80935g.size() < 2) {
            p();
            return;
        }
        if (!this.f80938j) {
            p();
            return;
        }
        Handler handler = this.f80934f;
        com.google.android.material.snackbar.g gVar = this.f80941m;
        handler.removeCallbacks(gVar);
        this.f80940l = 0;
        handler.postDelayed(gVar, 400L);
    }

    public final void m(u uVar, in.swiggy.android.dls.imageloading.d dVar) {
        Object failure;
        FrameLayout frameLayoutU = u();
        View viewFindViewById = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_text);
        viewFindViewById.getClass();
        DlsTextView dlsTextView = (DlsTextView) viewFindViewById;
        String str = uVar.f81155c;
        String str2 = uVar.f81154a;
        dlsTextView.setText(str);
        dlsTextView.setMaxLines(uVar.f81159g);
        dlsTextView.setTextStyleV2(uVar.f81158f);
        dlsTextView.setTextColor(uVar.f81157e);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_20dp);
        try {
            kotlin.k kVar = Result.b;
            failure = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = str2;
        if (Result.a(failure) == null) {
            obj = failure;
        }
        String str3 = (String) obj;
        in.swiggy.android.dls.imageloading.h hVar = dVar.f45172a;
        str3.getClass();
        String strB = hVar.b(dimensionPixelSize, 0, str3);
        if (!o()) {
            View viewFindViewById2 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
            viewFindViewById2.getClass();
            ((ImageView) viewFindViewById2).setVisibility(8);
            View viewFindViewById3 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById3.getClass();
            ((LottieAnimationView) viewFindViewById3).f();
            View viewFindViewById4 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById4.getClass();
            ((LottieAnimationView) viewFindViewById4).setVisibility(8);
            return;
        }
        if (!uVar.b) {
            View viewFindViewById5 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById5.getClass();
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewById5;
            View viewFindViewById6 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
            viewFindViewById6.getClass();
            ImageView imageView = (ImageView) viewFindViewById6;
            lottieAnimationView.f();
            lottieAnimationView.setVisibility(8);
            imageView.setVisibility(0);
            dVar.b.a(strB, imageView, new e(1));
            return;
        }
        View viewFindViewById7 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
        viewFindViewById7.getClass();
        ImageView imageView2 = (ImageView) viewFindViewById7;
        View viewFindViewById8 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
        viewFindViewById8.getClass();
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) viewFindViewById8;
        imageView2.setVisibility(8);
        lottieAnimationView2.setVisibility(0);
        com.bumptech.glide.c.e(imageView2).m(imageView2);
        com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(getContext(), strB);
        d0VarK.b(new com.swiggy.android.dw.renderer.view.ui.view.e(5, this, lottieAnimationView2));
        d0VarK.a(new g(lottieAnimationView2, 0));
    }

    public final void n(u uVar) {
        FrameLayout frameLayoutU = u();
        View viewFindViewById = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_text);
        viewFindViewById.getClass();
        DlsTextView dlsTextView = (DlsTextView) viewFindViewById;
        dlsTextView.setText(uVar.f81155c);
        dlsTextView.setMaxLines(uVar.f81159g);
        dlsTextView.setTextStyleV2(uVar.f81158f);
        dlsTextView.setTextColor(uVar.f81157e);
        View viewFindViewById2 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_image);
        viewFindViewById2.getClass();
        ((ImageView) viewFindViewById2).setVisibility(8);
        View viewFindViewById3 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
        viewFindViewById3.getClass();
        ((LottieAnimationView) viewFindViewById3).f();
        View viewFindViewById4 = frameLayoutU.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
        viewFindViewById4.getClass();
        ((LottieAnimationView) viewFindViewById4).setVisibility(8);
    }

    public final boolean o() {
        Context context = getContext();
        context.getClass();
        Activity activityC = androidx.work.impl.utils.a.c(context);
        if (activityC == null) {
            return true;
        }
        return (activityC.isFinishing() || activityC.isDestroyed()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        p();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        Integer num;
        v vVar;
        j jVar = this.b;
        if (jVar == null) {
            super.onMeasure(i2, i3);
            return;
        }
        q qVar = jVar.f81075a;
        if (qVar != null && (vVar = qVar.n) != null && (!vVar.f81167a.isEmpty())) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_width), 1073741824), i3);
            return;
        }
        j jVar2 = this.b;
        if (jVar2 == null || !jVar2.s) {
            if ((jVar2 != null ? jVar2.q : null) != null) {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_with_tags_height);
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_default_height);
            }
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_with_tags_height);
        }
        j jVar3 = this.b;
        if ((jVar3 != null ? jVar3.o : null) != null) {
            dimensionPixelSize2 = (jVar3 == null || (num = jVar3.o) == null) ? 0 : num.intValue();
        } else {
            dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_width);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(dimensionPixelSize2, 1073741824), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824));
    }

    public final void p() {
        this.f80934f.removeCallbacks(this.f80941m);
        View viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (viewFindViewById != null) {
            View viewFindViewById2 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById2.getClass();
            ((LottieAnimationView) viewFindViewById2).f();
            View viewFindViewById3 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_lottie);
            viewFindViewById3.getClass();
            ((LottieAnimationView) viewFindViewById3).setProgress(1.0f);
            View viewFindViewById4 = viewFindViewById.findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
            viewFindViewById4.getClass();
            ((LinearLayout) viewFindViewById4).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void q(a aVar, int i2) {
        in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.r.f43982c, aVar.f81007a, aVar.b, aVar.f81008c, aVar.f81009d, i2, null, null, null, null, ThemeType.TOING, null, null, null, null, null, null, 260032);
        in.swiggy.dls.componentkit.databinding.b bVar = this.f80932d;
        if (bVar != null) {
            AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = bVar.f80343c;
            addItemButtonV2ToingVariant.setVisibility(0);
            addItemButtonV2ToingVariant.setDataModel(gVar);
        }
    }

    public final void r() {
        getAddButton().setVisibility(8);
        in.swiggy.dls.componentkit.databinding.b bVar = this.f80932d;
        if (bVar != null) {
            bVar.f80343c.setVisibility(8);
        }
    }

    public final void s() {
        getUnavailableButton().setVisibility(8);
        in.swiggy.dls.componentkit.databinding.d0 d0Var = this.f80933e;
        if (d0Var != null) {
            d0Var.f80415c.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0392  */
    /* JADX WARN: Code duplicated, block: B:166:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0405  */
    /* JADX WARN: Multi-variable type inference failed */
    public void setDataModel(@NotNull j model) {
        float f2;
        String str;
        int i2;
        boolean z;
        View viewFindViewById;
        int i3;
        Resources resources;
        int i4;
        int i5;
        model.getClass();
        this.b = model;
        setCardContainerDataModel(model);
        in.swiggy.android.dls.a aVar = model.f81084k;
        in.swiggy.android.dls.imageloading.d dVar = model.f81076c;
        Boolean bool = model.f81086m;
        q qVar = model.f81075a;
        setContentDescription(aVar.f43904a);
        o oVar = model.f81081h;
        boolean z2 = oVar != null;
        setDietaryIcon(qVar.f81114c);
        setTags(model.f81078e);
        if (Intrinsics.e(model.u, Boolean.FALSE) && Intrinsics.e(model.v, Boolean.TRUE)) {
            setOfferTags(qVar.f81116e);
        }
        String str2 = qVar.f81113a;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        in.swiggy.dls.componentkit.databinding.z zVar = this.f80931c;
        DlsTextView dlsTextView = zVar.f80824i;
        ViewStub viewStub = zVar.x;
        ViewStub viewStub2 = zVar.t;
        ViewStub viewStub3 = zVar.f80823h;
        DlsTextView dlsTextView2 = zVar.f80828m;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        boolean z3 = z2;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        dlsTextView.setLayoutParams(eVar);
        dlsTextView.setText(str2);
        dlsTextView.setTextColor(zBooleanValue ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        Spanned spanned = qVar.b;
        Spanned spanned2 = qVar.f81115d;
        boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
        ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar2).height = -2;
        ((ViewGroup.MarginLayoutParams) eVar2).width = -2;
        dlsTextView2.setLayoutParams(eVar2);
        if (spanned2 != null && !StringsKt.T(spanned2)) {
            spanned = spanned2;
        }
        dlsTextView2.setText(spanned);
        dlsTextView2.setVisibility(0);
        dlsTextView2.setTextColor(zBooleanValue2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        setStruckthroughPrice(model.f81077d);
        z zVar2 = model.f81080g;
        boolean zBooleanValue3 = bool != null ? bool.booleanValue() : false;
        String str3 = model.p;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar3 = qVar.f81120i;
        boolean z4 = (zVar2 != null) | (eVar3 != null);
        boolean z5 = zBooleanValue3;
        if (str3 == null || str3.length() == 0) {
            if (!z4) {
                getRatingBar().setVisibility(8);
                getRatingText().setVisibility(8);
                getItemRatingSection().setVisibility(8);
                getItemRatingSectionV2().setVisibility(8);
                getItemRatingSectionV3().setVisibility(8);
                getUserRatingText().setVisibility(8);
            } else if (eVar3 != null) {
                getItemRatingSectionV2().setVisibility(8);
                getItemRatingSectionV3().setVisibility(0);
                getItemRatingSection().setVisibility(8);
                getRatingBar().setVisibility(8);
                getRatingText().setVisibility(8);
                getUserRatingText().setVisibility(8);
                getItemRatingSectionV3().setDataModel(eVar3);
            } else if (zVar2 == null || !zVar2.f81175c) {
                getRatingBar().setVisibility(0);
                getRatingText().setVisibility(0);
                getItemRatingSection().setVisibility(0);
                getItemRatingSectionV2().setVisibility(8);
                getItemRatingSectionV3().setVisibility(8);
                getUserRatingText().setVisibility(8);
                if (zVar2 != null) {
                    float f3 = zVar2.f81174a;
                    SvgRatingBar ratingBar = getRatingBar();
                    float f4 = 5.0f;
                    if (f3 <= 5.0f) {
                        int i6 = (int) f3;
                        int i7 = ((int) (f3 * 10.0f)) % 10;
                        if (i7 <= 2) {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f2 = i7 <= 7 ? 0.5f : 1.0f;
                        }
                        f4 = i6 + f2;
                    }
                    ratingBar.setRating(f4);
                    getRatingText().setText(String.valueOf(f3));
                }
            } else {
                getItemRatingSectionV2().setVisibility(0);
                getItemRatingSectionV3().setVisibility(8);
                getItemRatingSection().setVisibility(8);
                getRatingBar().setVisibility(8);
                getRatingText().setVisibility(8);
                getUserRatingText().setVisibility(8);
                getItemRatingSectionV2().setDataModel(zVar2);
            }
            AppCompatTextView ratingDesc = getRatingDesc();
            if (zVar2 == null || (str = zVar2.b) == null) {
                str = null;
            }
            ratingDesc.setText(str);
            TextColor textColor = z5 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            Resources.Theme theme = ratingDesc.getContext().getTheme();
            theme.getClass();
            ratingDesc.setTextColor(ratingDesc.getContext().getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr())));
        } else {
            getItemRatingSectionV2().setVisibility(8);
            getItemRatingSection().setVisibility(8);
            getItemRatingSectionV3().setVisibility(8);
            getRatingBar().setVisibility(8);
            getRatingText().setVisibility(8);
            getUserRatingText().setVisibility(0);
            getUserRatingText().setText(str3);
        }
        Function0 function0 = model.f81082i;
        if (oVar != null) {
            zVar.f80827l.setText(oVar.f81105a);
        }
        LinearLayout linearLayout = zVar.f80826k;
        linearLayout.setVisibility(z3 ? 0 : 8);
        if (function0 != null) {
            linearLayout.setOnClickListener(new f(2, function0));
        } else {
            androidx.work.impl.utils.a.i(linearLayout);
        }
        String str4 = model.b;
        Function0 function1 = model.f81085l;
        ImageCard imageCard = zVar.f80825j;
        Guideline guideline = zVar.f80818c;
        if (str4 == null || dVar == null) {
            imageCard.setVisibility(8);
            guideline.setGuidelinePercent(0.7f);
        } else {
            imageCard.setVisibility(0);
            guideline.setGuidelinePercent(0.62f);
            com.payu.crashlogger.e.M(imageCard, str4, dVar);
            imageCard.setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
            if (function1 != null) {
                imageCard.setOnClickListener(new f(3, function1));
            } else {
                androidx.work.impl.utils.a.i(imageCard);
            }
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = model.f81083j;
        Integer num = model.f81079f;
        if (hVar instanceof a) {
            s();
            a aVar2 = (a) hVar;
            j jVar = this.b;
            if ((jVar != null ? jVar.x : null) == ThemeType.TOING) {
                viewStub3.setOnInflateListener(new in.swiggy.android.discovery.fragment.f(5, this, aVar2, num));
                q(aVar2, num != null ? num.intValue() : 0);
                s();
                viewStub3.setVisibility(0);
            } else {
                AddItemButton addButton = getAddButton();
                addButton.setVisibility(0);
                String str5 = aVar2.f81009d;
                setBottomGuidelineForAddButton(!(str5 == null || str5.length() == 0));
                addButton.setDataModel(new in.swiggy.android.dls.addbutton.f(aVar2.f81007a, aVar2.b, aVar2.f81008c, aVar2.f81009d, num != null ? num.intValue() : 0, null, 96));
            }
        } else {
            if (!(hVar instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            r();
            b bVar = (b) hVar;
            String str6 = bVar.f81014a;
            j jVar2 = this.b;
            if ((jVar2 != null ? jVar2.x : null) == ThemeType.TOING) {
                viewStub2.setOnInflateListener(new in.swiggy.android.clusterwidget.e(9, this, bVar));
                in.swiggy.dls.componentkit.databinding.d0 d0Var = this.f80933e;
                if (d0Var != null) {
                    UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = d0Var.f80415c;
                    i2 = 0;
                    unavailableItemButtonToingVariant.setVisibility(0);
                    unavailableItemButtonToingVariant.setLabel(str6);
                    androidx.work.impl.utils.a.k(unavailableItemButtonToingVariant);
                } else {
                    i2 = 0;
                }
                r();
                viewStub2.setVisibility(i2);
            } else {
                UnavailableItemButton unavailableButton = getUnavailableButton();
                unavailableButton.setVisibility(0);
                unavailableButton.setLabel(str6);
                androidx.work.impl.utils.a.k(unavailableButton);
            }
        }
        setImageBadge(model.r);
        setDishTags(model.q);
        v vVar = qVar.n;
        int i8 = qVar.o;
        p();
        if (vVar != null) {
            ArrayList arrayList = vVar.f81167a;
            if (arrayList.isEmpty()) {
                z = true;
                viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (viewStub.getParent() != null) {
                    viewStub.setVisibility(8);
                }
                this.f80935g = EmptyList.f87280a;
                i3 = 0;
                this.f80936h = false;
                this.f80939k = 0;
                this.f80940l = 0;
            } else {
                if (viewStub.getParent() != null) {
                    i5 = 0;
                    viewStub.setVisibility(0);
                } else {
                    i5 = 0;
                }
                FrameLayout frameLayoutU = u();
                frameLayoutU.setVisibility(i5);
                z = true;
                frameLayoutU.setClipChildren(true);
                frameLayoutU.setClipToPadding(true);
                frameLayoutU.setOutlineProvider(ViewOutlineProvider.BOUNDS);
                frameLayoutU.setClipToOutline(true);
                this.f80935g = arrayList;
                this.f80936h = vVar.b;
                this.f80937i = i5;
                if (i8 < 0) {
                    i8 = i5;
                }
                this.f80939k = i8;
                this.f80940l = i5;
                View viewFindViewById2 = u().findViewById(in.swiggy.dls.componentkit.g.price_comparison_root);
                viewFindViewById2.getClass();
                ((LinearLayout) viewFindViewById2).setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (dVar != null) {
                    m((u) arrayList.get(i5), dVar);
                } else {
                    n((u) arrayList.get(i5));
                }
                l();
                i3 = 0;
            }
        } else {
            z = true;
            viewFindViewById = findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            if (viewStub.getParent() != null) {
                viewStub.setVisibility(8);
            }
            this.f80935g = EmptyList.f87280a;
            i3 = 0;
            this.f80936h = false;
            this.f80939k = 0;
            this.f80940l = 0;
        }
        ViewGroup.LayoutParams layoutParams3 = dlsTextView2.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        int marginStart = marginLayoutParams.getMarginStart();
        j jVar3 = this.b;
        if (jVar3 == null || jVar3.s) {
            resources = getResources();
            i4 = in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp;
        } else {
            resources = getResources();
            i4 = in.swiggy.android.dls.h.spacing_x_small;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(i4);
        int marginEnd = marginLayoutParams.getMarginEnd();
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        marginLayoutParams.setMargins(marginStart, dimensionPixelSize, marginEnd, marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : i3);
        dlsTextView2.setLayoutParams(marginLayoutParams);
        j jVar4 = this.b;
        if (jVar4 == null) {
            return;
        }
        jVar4.w.invoke(new in.swiggy.dls.componentkit.menuitem.uistate.a((zVar.q.getVisibility() == 0 || zVar.r.getVisibility() == 0) ? z : i3, zVar.w.getVisibility() == 0 ? z : i3, zVar.u.getVisibility() == 0 ? z : i3, zVar.f80820e.getVisibility() == 0 ? z : i3));
    }

    public final void setPlayPriceComparisonStrip(boolean play) {
        if (this.f80938j == play) {
            return;
        }
        this.f80938j = play;
        l();
    }

    public final void setQuantity(int quantity) {
        this.f80931c.f80822g.o(quantity);
        in.swiggy.dls.componentkit.databinding.b bVar = this.f80932d;
        if (bVar != null) {
            bVar.f80343c.B(quantity);
        }
    }

    public final void t(t tVar, AppCompatImageView appCompatImageView) {
        if (tVar instanceof r) {
            com.bumptech.glide.c.d(appCompatImageView.getContext()).m(appCompatImageView);
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageDrawable(((r) tVar).f81125a);
            appCompatImageView.setTag(appCompatImageView.getId(), null);
            return;
        }
        if (!(tVar instanceof s)) {
            androidx.work.impl.model.p.j();
            return;
        }
        appCompatImageView.setVisibility(8);
        appCompatImageView.setImageDrawable(null);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small);
        s sVar = (s) tVar;
        in.swiggy.android.dls.imageloading.e eVar = sVar.f81153a;
        String strB = eVar.b.b(dimensionPixelSize, 0, eVar.f45173a);
        appCompatImageView.setTag(appCompatImageView.getId(), strB);
        sVar.a(appCompatImageView, strB);
    }

    public final FrameLayout u() {
        ViewStub viewStub = this.f80931c.x;
        FrameLayout frameLayout = (FrameLayout) findViewById(in.swiggy.dls.componentkit.g.price_comparison_viewport);
        if (frameLayout != null) {
            return frameLayout;
        }
        View viewInflate = viewStub.inflate();
        viewInflate.getClass();
        return (FrameLayout) viewInflate;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m369getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HorizontalMenuItem(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HorizontalMenuItem(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
