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
import in.swiggy.android.dls.addbutton.AddItemButton;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\r2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00100R\u0014\u0010;\u001a\u0002088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemCompact;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/menuitem/j;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/menuitem/j;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/menuitem/j;)V", "", "quantity", "setQuantity", "(I)V", "setCardContainerDataModel", "Lkotlin/Function0;", "onClickInfoButton", "setContainerCardClick", "(Lkotlin/jvm/functions/Function0;)V", "Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "dietaryClassification", "setDietaryIcon", "(Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;)V", "", "price", "setStruckthroughPrice", "(Ljava/lang/String;)V", "", "Lin/swiggy/dls/componentkit/menuitem/t;", "tags", "setTags", "(Ljava/util/List;)V", "Lin/swiggy/android/dls/cardcontainer/CardContainer;", "getCardContainer", "()Lin/swiggy/android/dls/cardcontainer/CardContainer;", "cardContainer", "Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "getRatingBar", "()Lin/swiggy/dls/componentkit/menuitem/SvgRatingBar;", "ratingBar", "Landroidx/appcompat/widget/AppCompatTextView;", "getRatingText", "()Landroidx/appcompat/widget/AppCompatTextView;", "ratingText", "Lin/swiggy/android/dls/textview/DlsTextView;", "getUserRatingText", "()Lin/swiggy/android/dls/textview/DlsTextView;", "userRatingText", "getRatingDesc", "ratingDesc", "Lin/swiggy/android/dls/addbutton/AddItemButton;", "getAddButton", "()Lin/swiggy/android/dls/addbutton/AddItemButton;", "addButton", "Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "getUnavailableButton", "()Lin/swiggy/android/dls/addbutton/UnavailableItemButton;", "unavailableButton", "Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "getItemRatingSectionV2", "()Lin/swiggy/dls/componentkit/menuitem/HorizontalMenuItemRating;", "itemRatingSectionV2", "Landroid/widget/LinearLayout;", "getItemRatingSection", "()Landroid/widget/LinearLayout;", "itemRatingSection", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HorizontalMenuItemCompact extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f80942c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f80943a;
    public final in.swiggy.dls.componentkit.databinding.a0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMenuItemCompact(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, HorizontalMenuItemCompact$binding$1.b);
        aVarO.getClass();
        this.b = (in.swiggy.dls.componentkit.databinding.a0) aVarO;
    }

    private final AddItemButton getAddButton() {
        return this.b.f80320d;
    }

    private final CardContainer getCardContainer() {
        return this.b.b;
    }

    private final LinearLayout getItemRatingSection() {
        return this.b.n;
    }

    private final HorizontalMenuItemRating getItemRatingSectionV2() {
        return this.b.o;
    }

    private final SvgRatingBar getRatingBar() {
        return this.b.f80329m;
    }

    private final AppCompatTextView getRatingDesc() {
        return this.b.f80324h;
    }

    private final AppCompatTextView getRatingText() {
        return this.b.f80325i;
    }

    private final UnavailableItemButton getUnavailableButton() {
        return this.b.f80328l;
    }

    private final DlsTextView getUserRatingText() {
        return this.b.p;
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
            cardContainer.setOnClickListener(new f(4, onClickInfoButton));
        } else {
            androidx.work.impl.utils.a.i(cardContainer);
        }
    }

    private final void setDietaryIcon(DietaryClassification dietaryClassification) {
        this.b.f80319c.setImageResource(dietaryClassification.getSmallIcon());
    }

    private final void setStruckthroughPrice(String price) {
        in.swiggy.dls.componentkit.databinding.a0 a0Var = this.b;
        a0Var.f80326j.setVisibility(price != null ? 0 : 8);
        a0Var.f80326j.setText(price);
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
        in.swiggy.dls.componentkit.databinding.a0 a0Var = this.b;
        if (list == null || list.isEmpty()) {
            a0Var.f80327k.setVisibility(8);
            return;
        }
        if (tags.size() == 1) {
            t tVar = tags.get(0);
            AppCompatImageView appCompatImageView = a0Var.f80327k;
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

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int dimensionPixelSize;
        Integer num;
        if (this.f80943a == null) {
            super.onMeasure(i2, i3);
            return;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_compact_default_height);
        j jVar = this.f80943a;
        if ((jVar != null ? jVar.o : null) != null) {
            dimensionPixelSize = (jVar == null || (num = jVar.o) == null) ? 0 : num.intValue();
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_horizontal_menu_item_compact_default_width);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize2, 1073741824));
    }

    public void setDataModel(@NotNull j model) {
        float f2;
        String str;
        model.getClass();
        this.f80943a = model;
        setCardContainerDataModel(model);
        setContentDescription(model.f81084k.f43904a);
        q qVar = model.f81075a;
        setDietaryIcon(qVar.f81114c);
        setTags(model.f81078e);
        String str2 = qVar.f81113a;
        Boolean bool = model.f81086m;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        in.swiggy.dls.componentkit.databinding.a0 a0Var = this.b;
        DlsTextView dlsTextView = a0Var.f80321e;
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
        DlsTextView dlsTextView2 = a0Var.f80323g;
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
                getItemRatingSection().setVisibility(8);
                getItemRatingSectionV2().setVisibility(8);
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
        ImageCard imageCard = a0Var.f80322f;
        if (str4 == null || dVar == null) {
            imageCard.setVisibility(8);
        } else {
            imageCard.setVisibility(0);
            com.payu.crashlogger.e.M(imageCard, str4, dVar);
            imageCard.setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
            if (function0 != null) {
                imageCard.setOnClickListener(new f(5, function0));
            } else {
                androidx.work.impl.utils.a.i(imageCard);
            }
        }
        setContainerCardClick(model.f81082i);
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = model.f81083j;
        Integer num = model.f81079f;
        if (hVar instanceof a) {
            getUnavailableButton().setVisibility(8);
            a aVar = (a) hVar;
            AddItemButton addButton = getAddButton();
            addButton.setVisibility(0);
            addButton.setDataModel(new in.swiggy.android.dls.addbutton.f(aVar.f81007a, aVar.b, aVar.f81008c, "", num != null ? num.intValue() : 0, null, 96));
            return;
        }
        if (!(hVar instanceof b)) {
            androidx.work.impl.model.p.j();
            return;
        }
        getAddButton().setVisibility(8);
        UnavailableItemButton unavailableButton = getUnavailableButton();
        unavailableButton.setVisibility(0);
        unavailableButton.setLabel(((b) hVar).f81014a);
        androidx.work.impl.utils.a.k(unavailableButton);
    }

    public final void setQuantity(int quantity) {
        this.b.f80320d.o(quantity);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public j m370getDataModel() {
        return this.f80943a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HorizontalMenuItemCompact(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ HorizontalMenuItemCompact(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
