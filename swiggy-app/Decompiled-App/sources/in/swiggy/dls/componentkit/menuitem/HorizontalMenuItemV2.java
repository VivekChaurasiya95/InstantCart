package in.swiggy.dls.componentkit.menuitem;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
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
import in.swiggy.dls.componentkit.databinding.t2;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.BadgeViewTypeVariant;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import in.swiggy.dls.toing.componentkit.addButton.AddItemButtonV2ToingVariant;
import in.swiggy.dls.toing.componentkit.unavailableButton.UnavailableItemButtonToingVariant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\r2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\r2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010%H\u0002¢\u0006\u0004\b,\u0010)J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010\u0017J\u0019\u00101\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102R\u0014\u00106\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020;8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010=R\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006Y"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/j;)V", "", "quantity", "setQuantity", "(I)V", "", "isUnLocked", "setOfferUnLockedState", "(Z)V", "setCardContainerDataModel", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "dishTagItemDataModel", "setDishTags", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryIcon", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", "price", "setStruckthroughPrice", "(Ljava/lang/String;)V", "", "Lin/swiggy/dls/componentkit/menuitem/t;", "tags", "setTags", "(Ljava/util/List;)V", "Lin/swiggy/dls/componentkit/menuitem/p;", "offerTags", "setOfferTags", "isCustomizationAvailable", "setBottomGuidelineForAddButton", "Lin/swiggy/dls/componentkit/menuitem/n;", "imageBadge", "setImageBadge", "(Lin/swiggy/dls/componentkit/menuitem/n;)V", "Lin/swiggy/android/dls/cardcontainer/CardContainer;", "getCardContainer", "()Lin/swiggy/android/dls/cardcontainer/CardContainer;", "cardContainer", "Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "getRatingBar", "()Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "ratingBar", "Landroidx/appcompat/widget/AppCompatTextView;", "getRatingText", "()Landroidx/appcompat/widget/AppCompatTextView;", "ratingText", "Lin/swiggy/android/dls/textview/DlsTextView;", "getUserRatingText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "userRatingText", "getRatingDesc", "ratingDesc", "Lin/swiggy/android/dls/addbutton/AddItemButton;", "getAddButton", "()Lin/swiggy/android/dls/addbutton/AddItemButton;", "addButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableButton", "Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "getItemRatingSectionV2", "()Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "itemRatingSectionV2", "Landroid/widget/LinearLayout;", "getItemRatingSection", "()Landroid/widget/LinearLayout;", "itemRatingSection", "Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "getItemRatingSectionV3", "()Lin/swiggy/dls/componentkit/menuitem/rating/MenuItemRating;", "itemRatingSectionV3", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HorizontalMenuItemV2 extends ConstraintLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f80945g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f80946a;
    public final in.swiggy.dls.componentkit.databinding.c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t2 f80947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.b f80948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.dls.componentkit.databinding.d0 f80949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f80950f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMenuItemV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, HorizontalMenuItemV2$binding$1.b);
        aVarO.getClass();
        in.swiggy.dls.componentkit.databinding.c0 c0Var = (in.swiggy.dls.componentkit.databinding.c0) aVarO;
        this.b = c0Var;
        this.f80950f = new ArrayList();
        c0Var.f80373a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, in.swiggy.android.dls.e.scale_down_on_press));
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_card_corner_radius);
        c0Var.b.a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    private final AddItemButton getAddButton() {
        return this.b.f80378g;
    }

    private final CardContainer getCardContainer() {
        return this.b.f80375d;
    }

    private final LinearLayout getItemRatingSection() {
        return this.b.w;
    }

    private final HorizontalMenuItemRating getItemRatingSectionV2() {
        return this.b.x;
    }

    private final MenuItemRating getItemRatingSectionV3() {
        return this.b.y;
    }

    private final SvgRatingBar getRatingBar() {
        return this.b.v;
    }

    private final AppCompatTextView getRatingDesc() {
        return this.b.f80383l;
    }

    private final AppCompatTextView getRatingText() {
        return this.b.f80384m;
    }

    private final UnavailableItemButton getUnavailableButton() {
        return this.b.q;
    }

    private final DlsTextView getUserRatingText() {
        return this.b.A;
    }

    private final void setBottomGuidelineForAddButton(boolean isCustomizationAvailable) {
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        float f2 = 0.62f;
        if (c0Var.f80381j.getVisibility() == 8 && !isCustomizationAvailable) {
            f2 = 0.71f;
        }
        c0Var.f80374c.setGuidelinePercent(f2);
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
        this.b.f80377f.setImageResource(dietaryClassification.getSmallIcon());
    }

    private final void setDishTags(in.swiggy.dls.componentkit.menuitem.dishtagitem.d dishTagItemDataModel) {
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        if (dishTagItemDataModel == null) {
            c0Var.f80376e.setVisibility(8);
        } else {
            c0Var.f80376e.setDataModel(dishTagItemDataModel);
            c0Var.f80376e.setVisibility(0);
        }
    }

    private final void setImageBadge(n imageBadge) {
        String str;
        j jVar = this.f80946a;
        if (jVar == null) {
            return;
        }
        in.swiggy.android.dls.imageloading.d dVar = jVar.t;
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        if (imageBadge == null || (str = jVar.b) == null || str.length() == 0) {
            AppCompatImageView appCompatImageView = c0Var.s;
            appCompatImageView.setTag(appCompatImageView.getId(), null);
            c0Var.s.setVisibility(8);
            return;
        }
        c0Var.s.setVisibility(0);
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.c(dVar.f45172a, dVar.b);
        cVar.a(imageBadge, BadgeViewTypeVariant.Reorder);
        AppCompatImageView appCompatImageView2 = c0Var.s;
        ImageCard imageCard = c0Var.f80381j;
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
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        if (list == null || list.isEmpty()) {
            androidx.work.impl.utils.a.f(c0Var.u, false);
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
            androidx.work.impl.utils.a.f(c0Var.u, false);
        } else {
            androidx.work.impl.utils.a.q(c0Var.u, false);
            c0Var.t.setText(string);
        }
    }

    private final void setStruckthroughPrice(String price) {
        q qVar;
        boolean z = price == null || StringsKt.T(price);
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        DlsStrikethroughTextView dlsStrikethroughTextView = c0Var.n;
        k2 k2Var = c0Var.z;
        DlsStrikethroughTextView dlsStrikethroughTextView2 = c0Var.n;
        dlsStrikethroughTextView.setVisibility(!z ? 0 : 8);
        if (z) {
            k2Var.b.setVisibility(8);
            return;
        }
        dlsStrikethroughTextView2.setText(price);
        c0Var.f80382k.setVisibility(8);
        dlsStrikethroughTextView2.setVisibility(8);
        c0Var.u.setVisibility(8);
        DlsTextView dlsTextView = k2Var.f80565c;
        j jVar = this.f80946a;
        dlsTextView.setText((jVar == null || (qVar = jVar.f81075a) == null) ? null : qVar.b);
        DlsStrikethroughTextView dlsStrikethroughTextView3 = k2Var.f80566d;
        j jVar2 = this.f80946a;
        dlsStrikethroughTextView3.setText(jVar2 != null ? jVar2.f81077d : null);
        k2Var.b.setVisibility(0);
    }

    private final void setTags(List<? extends t> tags) {
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        AppCompatImageView appCompatImageView = c0Var.p;
        AppCompatImageView appCompatImageView2 = c0Var.p;
        appCompatImageView.setTag(appCompatImageView.getId(), null);
        AppCompatImageView appCompatImageView3 = c0Var.o;
        appCompatImageView3.setTag(appCompatImageView3.getId(), null);
        try {
            List<? extends t> list = tags;
            if (list != null && !list.isEmpty()) {
                if (tags.size() == 1) {
                    appCompatImageView2.setVisibility(8);
                    appCompatImageView3.setVisibility(0);
                    p(tags.get(0), appCompatImageView3);
                    return;
                } else {
                    if (tags.size() >= 2) {
                        appCompatImageView3.setVisibility(0);
                        p(tags.get(0), appCompatImageView3);
                        appCompatImageView2.setVisibility(0);
                        p(tags.get(1), appCompatImageView2);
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

    public final void l(a aVar, int i2) {
        in.swiggy.android.dls.addbutton.g gVar = new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.r.f43982c, aVar.f81007a, aVar.b, aVar.f81008c, aVar.f81009d, i2, null, null, null, null, ThemeType.TOING, null, null, null, null, null, null, 260032);
        String str = aVar.f81009d;
        boolean z = !(str == null || str.length() == 0);
        in.swiggy.dls.componentkit.databinding.b bVar = this.f80948d;
        if (bVar != null) {
            AddItemButtonV2ToingVariant addItemButtonV2ToingVariant = bVar.f80343c;
            addItemButtonV2ToingVariant.setVisibility(0);
            addItemButtonV2ToingVariant.setDataModel(gVar);
        }
        setBottomGuidelineForAddButton(z);
    }

    public final void m() {
        getAddButton().setVisibility(8);
        in.swiggy.dls.componentkit.databinding.b bVar = this.f80948d;
        if (bVar != null) {
            bVar.f80343c.setVisibility(8);
        }
    }

    public final void n() {
        getUnavailableButton().setVisibility(8);
        in.swiggy.dls.componentkit.databinding.d0 d0Var = this.f80949e;
        if (d0Var != null) {
            d0Var.f80415c.setVisibility(8);
        }
    }

    public final void o(in.swiggy.dls.componentkit.srp.d dVar, boolean z) {
        int paintFlags;
        t2 t2Var = this.f80947c;
        if (t2Var != null) {
            DlsTextView dlsTextView = t2Var.f80723d;
            DlsTextView dlsTextView2 = t2Var.f80724e;
            AppCompatImageView appCompatImageView = t2Var.f80722c;
            boolean z2 = dVar.f82105h;
            TextColor textColor = dVar.f82099a;
            if (!z2) {
                this.f80950f.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.VALUESAVER, new m(t2Var, 0)));
            }
            appCompatImageView.setVisibility(z ? 8 : 0);
            dlsTextView2.setTextColor(textColor);
            dlsTextView2.setText(dVar.f82102e);
            Context context = getContext();
            context.getClass();
            appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, dVar.b)));
            dlsTextView.setTextColor(textColor);
            dlsTextView.setText(z ? dVar.f82104g : dVar.f82103f);
            int color = getContext().getColor(dVar.f82100c);
            int color2 = getContext().getColor(dVar.f82101d);
            ConstraintLayout constraintLayout = t2Var.f80721a;
            constraintLayout.getClass();
            in.swiggy.android.discovery.services.b0.W(constraintLayout, color, color2, in.swiggy.android.dls.h.corner_radius_fifty_percent);
            in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
            if (z) {
                c0Var.z.f80565c.getPaintFlags();
                paintFlags = c0Var.f80382k.getPaintFlags() | 16;
            } else {
                c0Var.z.f80565c.getPaintFlags();
                paintFlags = c0Var.f80382k.getPaintFlags() & (-17);
            }
            c0Var.z.f80565c.setPaintFlags(paintFlags);
            c0Var.f80382k.setPaintFlags(paintFlags);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0019  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        Resources resources;
        int i4;
        int dimensionPixelSize;
        Integer num;
        j jVar = this.f80946a;
        if (jVar == null) {
            super.onMeasure(i2, i3);
            return;
        }
        if (jVar == null || !jVar.s) {
            if ((jVar != null ? jVar.q : null) != null) {
                resources = getResources();
                i4 = in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_with_tags_height;
            } else {
                resources = getResources();
                i4 = in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_default_height;
            }
        } else {
            resources = getResources();
            i4 = in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_with_tags_height;
        }
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i4);
        j jVar2 = this.f80946a;
        if ((jVar2 != null ? jVar2.o : null) != null) {
            dimensionPixelSize = (jVar2 == null || (num = jVar2.o) == null) ? 0 : num.intValue();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_width);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize2, 1073741824));
    }

    public final void p(t tVar, AppCompatImageView appCompatImageView) {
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

    public final void q(boolean z) {
        in.swiggy.dls.componentkit.srp.d dVar;
        j jVar = this.f80946a;
        if (jVar == null || (dVar = jVar.y) == null) {
            return;
        }
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        c0Var.B.setOnInflateListener(new k(this, dVar, z, 0));
        o(dVar, z);
        c0Var.B.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0216  */
    /* JADX WARN: Code duplicated, block: B:81:0x021c  */
    /* JADX WARN: Code duplicated, block: B:82:0x021f  */
    /* JADX WARN: Multi-variable type inference failed */
    public void setDataModel(@NotNull j model) {
        float f2;
        String str;
        TextColor textColor;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        model.getClass();
        ArrayList arrayList = this.f80950f;
        arrayList.clear();
        this.f80946a = model;
        setCardContainerDataModel(model);
        in.swiggy.android.dls.a aVar = model.f81084k;
        Boolean bool = model.f81086m;
        setContentDescription(aVar.f43904a);
        q qVar = model.f81075a;
        setDietaryIcon(qVar.f81114c);
        setTags(model.f81078e);
        if (Intrinsics.e(model.u, Boolean.FALSE) && Intrinsics.e(model.v, Boolean.TRUE)) {
            setOfferTags(qVar.f81116e);
        }
        String str2 = qVar.f81113a;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        in.swiggy.dls.componentkit.databinding.c0 c0Var = this.b;
        DlsTextView dlsTextView = c0Var.f80380i;
        ViewStub viewStub = c0Var.B;
        ViewStub viewStub2 = c0Var.r;
        ViewStub viewStub3 = c0Var.f80379h;
        DlsTextView dlsTextView2 = c0Var.f80382k;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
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
        z zVar = model.f81080g;
        boolean zBooleanValue3 = bool != null ? bool.booleanValue() : false;
        String str3 = model.p;
        in.swiggy.dls.componentkit.menuitem.rating.e eVar3 = qVar.f81120i;
        boolean z = true;
        boolean z2 = (zVar != null) | (eVar3 != null);
        int i3 = 10;
        if (str3 == null || str3.length() == 0) {
            if (!z2) {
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
            } else if (zVar == null || !zVar.f81175c) {
                getRatingBar().setVisibility(0);
                getRatingText().setVisibility(0);
                getItemRatingSection().setVisibility(0);
                getItemRatingSectionV2().setVisibility(8);
                getItemRatingSectionV3().setVisibility(8);
                getUserRatingText().setVisibility(8);
                if (zVar != null) {
                    float f3 = zVar.f81174a;
                    SvgRatingBar ratingBar = getRatingBar();
                    float f4 = 5.0f;
                    if (f3 <= 5.0f) {
                        int i4 = (int) f3;
                        int i5 = ((int) (f3 * 10.0f)) % 10;
                        if (i5 <= 2) {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f2 = i5 <= 7 ? 0.5f : 1.0f;
                        }
                        f4 = i4 + f2;
                    }
                    ratingBar.setRating(f4);
                    getRatingText().setText(String.valueOf(f3));
                }
                AppCompatTextView ratingDesc = getRatingDesc();
                if (zVar != null || (str = zVar.b) == null) {
                    str = null;
                }
                ratingDesc.setText(str);
                if (zBooleanValue3) {
                    textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                } else {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                Resources.Theme theme = ratingDesc.getContext().getTheme();
                theme.getClass();
                ratingDesc.setTextColor(ratingDesc.getContext().getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr())));
            } else {
                getItemRatingSectionV2().setVisibility(0);
                getItemRatingSectionV3().setVisibility(8);
                getItemRatingSection().setVisibility(8);
                getRatingBar().setVisibility(8);
                getRatingText().setVisibility(8);
                getUserRatingText().setVisibility(8);
                getItemRatingSectionV2().setDataModel(zVar);
            }
            z = true;
            AppCompatTextView ratingDesc2 = getRatingDesc();
            if (zVar != null) {
                str = null;
            } else {
                str = null;
            }
            ratingDesc2.setText(str);
            if (zBooleanValue3) {
                textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            } else {
                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            }
            Resources.Theme theme2 = ratingDesc2.getContext().getTheme();
            theme2.getClass();
            ratingDesc2.setTextColor(ratingDesc2.getContext().getColor(kotlin.jvm.internal.m.O(theme2, textColor.getColorAttr())));
        } else {
            getItemRatingSectionV2().setVisibility(8);
            getItemRatingSection().setVisibility(8);
            getItemRatingSectionV3().setVisibility(8);
            getRatingBar().setVisibility(8);
            getRatingText().setVisibility(8);
            getUserRatingText().setVisibility(0);
            getUserRatingText().setText(str3);
            z = true;
        }
        String str4 = model.b;
        in.swiggy.android.dls.imageloading.d dVar = model.f81076c;
        Function0 function0 = model.f81085l;
        ImageCard imageCard = c0Var.f80381j;
        Guideline guideline = c0Var.f80374c;
        if (str4 == null || dVar == null) {
            marginLayoutParams = null;
            imageCard.setVisibility(8);
            guideline.setGuidelinePercent(0.7f);
        } else {
            imageCard.setVisibility(0);
            guideline.setGuidelinePercent(0.62f);
            com.payu.crashlogger.e.M(imageCard, str4, dVar);
            imageCard.setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
            if (function0 != null) {
                imageCard.setOnClickListener(new f(6, function0));
                imageCard.setOnTouchListener(new l(this, 0));
                marginLayoutParams = null;
            } else {
                androidx.work.impl.utils.a.i(imageCard);
                marginLayoutParams = null;
                imageCard.setOnTouchListener(null);
            }
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = model.f81083j;
        Integer num = model.f81079f;
        if (hVar instanceof a) {
            n();
            a aVar2 = (a) hVar;
            j jVar = this.f80946a;
            if ((jVar != null ? jVar.x : marginLayoutParams) == ThemeType.TOING) {
                viewStub3.setOnInflateListener(new in.swiggy.android.discovery.fragment.f(7, this, aVar2, num));
                l(aVar2, num != null ? num.intValue() : 0);
                n();
                i2 = 0;
                viewStub3.setVisibility(0);
            } else {
                AddItemButton addButton = getAddButton();
                addButton.setVisibility(0);
                String str5 = aVar2.f81009d;
                setBottomGuidelineForAddButton(!((str5 == null || str5.length() == 0) ? z : false));
                addButton.setDataModel(new in.swiggy.android.dls.addbutton.f(aVar2.f81007a, aVar2.b, aVar2.f81008c, aVar2.f81009d, num != null ? num.intValue() : 0, null, 96));
                i2 = 0;
            }
        } else {
            if (!(hVar instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            m();
            b bVar = (b) hVar;
            String str6 = bVar.f81014a;
            j jVar2 = this.f80946a;
            if ((jVar2 != null ? jVar2.x : marginLayoutParams) == ThemeType.TOING) {
                viewStub2.setOnInflateListener(new in.swiggy.android.clusterwidget.e(i3, this, bVar));
                in.swiggy.dls.componentkit.databinding.d0 d0Var = this.f80949e;
                if (d0Var != null) {
                    UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = d0Var.f80415c;
                    i2 = 0;
                    unavailableItemButtonToingVariant.setVisibility(0);
                    unavailableItemButtonToingVariant.setLabel(str6);
                    androidx.work.impl.utils.a.k(unavailableItemButtonToingVariant);
                } else {
                    i2 = 0;
                }
                m();
                viewStub2.setVisibility(i2);
            } else {
                i2 = 0;
                UnavailableItemButton unavailableButton = getUnavailableButton();
                unavailableButton.setVisibility(0);
                unavailableButton.setLabel(str6);
                androidx.work.impl.utils.a.k(unavailableButton);
            }
        }
        setImageBadge(model.r);
        setDishTags(model.q);
        j jVar3 = this.f80946a;
        if (jVar3 != null) {
            jVar3.w.invoke(new in.swiggy.dls.componentkit.menuitem.uistate.a((c0Var.o.getVisibility() == 0 || c0Var.p.getVisibility() == 0) ? z : i2, c0Var.u.getVisibility() == 0 ? z : i2, c0Var.s.getVisibility() == 0 ? z : i2, c0Var.f80376e.getVisibility() == 0 ? z : i2));
        }
        viewStub.setVisibility(8);
        in.swiggy.dls.componentkit.srp.d dVar2 = model.y;
        if (dVar2 != null) {
            q(dVar2.f82105h);
        } else {
            viewStub.setVisibility(8);
        }
        Function1 function1 = model.z;
        if (function1 != null) {
            function1.invoke(arrayList);
        }
        ViewGroup.LayoutParams layoutParams3 = dlsTextView2.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
        int marginStart = marginLayoutParams2.getMarginStart();
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : marginLayoutParams;
        int i6 = marginLayoutParams3 != null ? marginLayoutParams3.topMargin : i2;
        int marginEnd = marginLayoutParams2.getMarginEnd();
        j jVar4 = this.f80946a;
        marginLayoutParams2.setMargins(marginStart, i6, marginEnd, (jVar4 != null ? jVar4.y : marginLayoutParams) != null ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_25dp) : getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
        dlsTextView2.setLayoutParams(marginLayoutParams2);
        ConstraintLayout constraintLayout = c0Var.z.b;
        ViewGroup.LayoutParams layoutParams5 = constraintLayout.getLayoutParams();
        if (layoutParams5 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams5;
        int marginStart2 = marginLayoutParams4.getMarginStart();
        ViewGroup.LayoutParams layoutParams6 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : marginLayoutParams;
        int i7 = marginLayoutParams5 != null ? marginLayoutParams5.topMargin : i2;
        int marginEnd2 = marginLayoutParams4.getMarginEnd();
        j jVar5 = this.f80946a;
        marginLayoutParams4.setMargins(marginStart2, i7, marginEnd2, (jVar5 != null ? jVar5.y : marginLayoutParams) != null ? getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_25dp) : getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
        constraintLayout.setLayoutParams(marginLayoutParams4);
    }

    public final void setOfferUnLockedState(boolean isUnLocked) {
        q(isUnLocked);
    }

    public final void setQuantity(int quantity) {
        this.b.f80378g.o(quantity);
        in.swiggy.dls.componentkit.databinding.b bVar = this.f80948d;
        if (bVar != null) {
            bVar.f80343c.B(quantity);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m372getDataModel() {
        return this.f80946a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HorizontalMenuItemV2(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HorizontalMenuItemV2(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
