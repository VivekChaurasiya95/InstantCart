package in.swiggy.dls.componentkit.menuitem;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.BadgeViewTypeVariant;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\r2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020\r2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010<R\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/HorizontalDishItemCompact;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/j;)V", "", "quantity", "setQuantity", "(I)V", "setCardContainerDataModel", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;", "dishTagItemDataModel", "setDishTags", "(Lin/swiggy/dls/componentkit/menuitem/dishtagitem/d;)V", "Lkotlin/Function0;", "onClickInfoButton", "setContainerCardClick", "(Lkotlin/jvm/functions/Function0;)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryIcon", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", "price", "setStruckthroughPrice", "(Ljava/lang/String;)V", "", "Lin/swiggy/dls/componentkit/menuitem/t;", "tags", "setTags", "(Ljava/util/List;)V", "Lin/swiggy/dls/componentkit/menuitem/n;", "imageBadge", "setImageBadge", "(Lin/swiggy/dls/componentkit/menuitem/n;)V", "Lin/swiggy/android/dls/cardcontainer/CardContainer;", "getCardContainer", "()Lin/swiggy/android/dls/cardcontainer/CardContainer;", "cardContainer", "Lin/swiggy/dls/componentkit/menuitem/dishtagitem/DishTagItem;", "getDishTags", "()Lin/swiggy/dls/componentkit/menuitem/dishtagitem/DishTagItem;", "dishTags", "Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "getRatingBar", "()Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "ratingBar", "Landroidx/appcompat/widget/AppCompatTextView;", "getRatingText", "()Landroidx/appcompat/widget/AppCompatTextView;", "ratingText", "Lin/swiggy/android/dls/textview/DlsTextView;", "getUserRatingText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "userRatingText", "getRatingDesc", "ratingDesc", "Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton;", "getAddButton", "()Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton;", "addButton", "Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "getItemRatingSectionV2", "()Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "itemRatingSectionV2", "Landroid/widget/LinearLayout;", "getItemRatingSection", "()Landroid/widget/LinearLayout;", "itemRatingSection", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HorizontalDishItemCompact extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f80928c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f80929a;
    public final in.swiggy.dls.componentkit.databinding.w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalDishItemCompact(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, HorizontalDishItemCompact$binding$1.b);
        aVarO.getClass();
        in.swiggy.dls.componentkit.databinding.w wVar = (in.swiggy.dls.componentkit.databinding.w) aVarO;
        this.b = wVar;
        float dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_card_corner_radius);
        wVar.b.a(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    private final CustomAddItemButton getAddButton() {
        return this.b.f80766d;
    }

    private final CardContainer getCardContainer() {
        return this.b.f80765c;
    }

    private final DishTagItem getDishTags() {
        return this.b.f80767e;
    }

    private final LinearLayout getItemRatingSection() {
        return this.b.p;
    }

    private final HorizontalMenuItemRating getItemRatingSectionV2() {
        return this.b.q;
    }

    private final SvgRatingBar getRatingBar() {
        return this.b.o;
    }

    private final AppCompatTextView getRatingDesc() {
        return this.b.f80772j;
    }

    private final AppCompatTextView getRatingText() {
        return this.b.f80773k;
    }

    private final DlsTextView getUserRatingText() {
        return this.b.r;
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

    private final void setContainerCardClick(Function0<Unit> onClickInfoButton) {
        CardContainer cardContainer = getCardContainer();
        if (onClickInfoButton != null) {
            cardContainer.setOnClickListener(new f(1, onClickInfoButton));
        } else {
            androidx.work.impl.utils.a.i(cardContainer);
        }
    }

    private final void setDietaryIcon(DietaryClassification dietaryClassification) {
        this.b.f80768f.setImageResource(dietaryClassification.getSmallIcon());
    }

    private final void setDishTags(in.swiggy.dls.componentkit.menuitem.dishtagitem.d dishTagItemDataModel) {
        Resources resources;
        int i2;
        getDishTags().setVisibility((dishTagItemDataModel == null || dishTagItemDataModel.f81047a.isEmpty()) ? 8 : 0);
        if (dishTagItemDataModel != null) {
            getDishTags().setDataModel(dishTagItemDataModel);
        }
        DlsTextView dlsTextView = this.b.f80771i;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int marginStart = marginLayoutParams.getMarginStart();
        j jVar = this.f80929a;
        if (jVar == null || jVar.s) {
            resources = getResources();
            i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp;
        } else {
            resources = getResources();
            i2 = in.swiggy.android.dls.h.spacing_x_small;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(i2);
        int marginEnd = marginLayoutParams.getMarginEnd();
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        marginLayoutParams.setMargins(marginStart, dimensionPixelSize, marginEnd, marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
        dlsTextView.setLayoutParams(marginLayoutParams);
    }

    private final void setImageBadge(n imageBadge) {
        String str;
        j jVar = this.f80929a;
        if (jVar == null) {
            return;
        }
        in.swiggy.android.dls.imageloading.d dVar = jVar.t;
        in.swiggy.dls.componentkit.databinding.w wVar = this.b;
        if (imageBadge == null || (str = jVar.b) == null || str.length() == 0) {
            AppCompatImageView appCompatImageView = wVar.n;
            appCompatImageView.setTag(appCompatImageView.getId(), null);
            wVar.n.setVisibility(8);
            return;
        }
        wVar.n.setVisibility(0);
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar = new in.swiggy.dls.componentkit.menuitem.dishtagitem.c(dVar.f45172a, dVar.b);
        cVar.a(imageBadge, BadgeViewTypeVariant.Srp);
        AppCompatImageView appCompatImageView2 = wVar.n;
        ImageCard imageCard = wVar.f80770h;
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

    private final void setStruckthroughPrice(String price) {
        in.swiggy.dls.componentkit.databinding.w wVar = this.b;
        wVar.f80774l.setVisibility(price != null ? 0 : 8);
        wVar.f80774l.setText(price);
    }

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
    private final void setTags(List<? extends t> tags) {
        List<? extends t> list = tags;
        in.swiggy.dls.componentkit.databinding.w wVar = this.b;
        if (list == null || list.isEmpty()) {
            wVar.f80775m.setVisibility(8);
            return;
        }
        if (tags.size() == 1) {
            t tVar = tags.get(0);
            AppCompatImageView appCompatImageView = wVar.f80775m;
            if (tVar instanceof r) {
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageDrawable(((r) tVar).f81125a);
                appCompatImageView.setTag(appCompatImageView.getId(), null);
            } else {
                if (!(tVar instanceof s)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small);
                s sVar = (s) tVar;
                in.swiggy.android.dls.imageloading.e eVar = sVar.f81153a;
                String strB = eVar.b.b(dimensionPixelSize, 0, eVar.f45173a);
                appCompatImageView.setTag(appCompatImageView.getId(), strB);
                sVar.a(appCompatImageView, strB);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001f  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        int dimensionPixelSize;
        Integer num;
        if (this.f80929a == null) {
            super.onMeasure(i2, i3);
            return;
        }
        Resources resources = getResources();
        j jVar = this.f80929a;
        if (jVar == null || !jVar.s) {
            if ((jVar != null ? jVar.q : null) != null) {
                i4 = in.swiggy.dls.componentkit.e.dls_ck_horizontal_dish_item_compact_default_height_with_tags;
            } else {
                i4 = in.swiggy.dls.componentkit.e.dls_ck_horizontal_dish_item_compact_default_height;
            }
        } else {
            i4 = in.swiggy.dls.componentkit.e.dls_ck_horizontal_dish_item_compact_default_height_with_tags;
        }
        int dimensionPixelSize2 = resources.getDimensionPixelSize(i4);
        j jVar2 = this.f80929a;
        if ((jVar2 != null ? jVar2.o : null) != null) {
            dimensionPixelSize = (jVar2 == null || (num = jVar2.o) == null) ? 0 : num.intValue();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_dish_item_compact_width);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize2, 1073741824));
    }

    public void setDataModel(@NotNull j model) {
        float f2;
        String str;
        model.getClass();
        this.f80929a = model;
        setCardContainerDataModel(model);
        setContentDescription(model.f81084k.f43904a);
        q qVar = model.f81075a;
        setDietaryIcon(qVar.f81114c);
        setTags(model.f81078e);
        String str2 = qVar.f81113a;
        Boolean bool = model.f81086m;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        in.swiggy.dls.componentkit.databinding.w wVar = this.b;
        DlsTextView dlsTextView = wVar.f80769g;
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
        boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
        DlsTextView dlsTextView2 = wVar.f80771i;
        ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams2;
        ((ViewGroup.MarginLayoutParams) eVar2).height = -2;
        ((ViewGroup.MarginLayoutParams) eVar2).width = -2;
        dlsTextView2.setLayoutParams(eVar2);
        dlsTextView2.setText(spanned);
        dlsTextView2.setTextColor(zBooleanValue2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        setStruckthroughPrice(model.f81077d);
        z zVar = model.f81080g;
        boolean zBooleanValue3 = bool != null ? bool.booleanValue() : false;
        String str3 = model.p;
        boolean z = zVar != null;
        if (str3 == null || str3.length() == 0) {
            if (!z) {
                getRatingBar().setVisibility(8);
                getRatingText().setVisibility(8);
                getItemRatingSectionV2().setVisibility(8);
                getItemRatingSection().setVisibility(8);
                getUserRatingText().setVisibility(8);
            } else if (zVar == null || !zVar.f81175c) {
                getRatingBar().setVisibility(0);
                getRatingText().setVisibility(0);
                getItemRatingSection().setVisibility(0);
                getItemRatingSectionV2().setVisibility(8);
                getUserRatingText().setVisibility(8);
                if (zVar != null) {
                    float f3 = zVar.f81174a;
                    SvgRatingBar ratingBar = getRatingBar();
                    float f4 = 5.0f;
                    if (f3 <= 5.0f) {
                        int i2 = (int) f3;
                        int i3 = ((int) (10.0f * f3)) % 10;
                        if (i3 <= 2) {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f2 = i3 <= 7 ? 0.5f : 1.0f;
                        }
                        f4 = i2 + f2;
                    }
                    ratingBar.setRating(f4);
                    getRatingText().setText(String.valueOf(f3));
                }
            } else {
                getItemRatingSectionV2().setVisibility(0);
                getItemRatingSection().setVisibility(8);
                getRatingBar().setVisibility(8);
                getRatingText().setVisibility(8);
                getUserRatingText().setVisibility(8);
                getItemRatingSectionV2().setDataModel(zVar);
            }
            AppCompatTextView ratingDesc = getRatingDesc();
            if (zVar == null || (str = zVar.b) == null) {
                str = null;
            }
            ratingDesc.setText(str);
            TextColor textColor = zBooleanValue3 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            Resources.Theme theme = ratingDesc.getContext().getTheme();
            theme.getClass();
            ratingDesc.setTextColor(ratingDesc.getContext().getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr())));
        } else {
            getItemRatingSectionV2().setVisibility(8);
            getItemRatingSection().setVisibility(8);
            getRatingBar().setVisibility(8);
            getRatingText().setVisibility(8);
            getUserRatingText().setVisibility(0);
            getUserRatingText().setText(str3);
        }
        String str4 = model.b;
        in.swiggy.android.dls.imageloading.d dVar = model.f81076c;
        Function0 function0 = model.f81085l;
        ImageCard imageCard = wVar.f80770h;
        if (str4 == null || dVar == null) {
            imageCard.setVisibility(8);
        } else {
            imageCard.setVisibility(0);
            com.payu.crashlogger.e.M(imageCard, str4, dVar);
            imageCard.setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
            if (function0 != null) {
                imageCard.setOnClickListener(new f(0, function0));
            } else {
                androidx.work.impl.utils.a.i(imageCard);
            }
        }
        setContainerCardClick(model.f81082i);
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = model.f81083j;
        Integer num = model.f81079f;
        if (hVar instanceof a) {
            a aVar = (a) hVar;
            CustomAddItemButton addButton = getAddButton();
            addButton.setVisibility(0);
            addButton.setDataModel(new in.swiggy.android.dls.addbutton.f(aVar.f81007a, aVar.b, aVar.f81008c, "", num != null ? num.intValue() : 0, null, 96));
        } else {
            if (!(hVar instanceof b)) {
                androidx.work.impl.model.p.j();
                return;
            }
            getAddButton().setVisibility(8);
        }
        setDishTags(model.q);
        setImageBadge(model.r);
    }

    public final void setQuantity(int quantity) {
        this.b.f80766d.l(new i0(quantity, true));
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m368getDataModel() {
        return this.f80929a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HorizontalDishItemCompact(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HorizontalDishItemCompact(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
