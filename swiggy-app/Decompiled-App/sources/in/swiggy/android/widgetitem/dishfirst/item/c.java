package in.swiggy.android.widgetitem.dishfirst.item;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.addbutton.UnavailableItemButton;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.imshoppinglist.databinding.f;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.dls.common_component_kit.model.l;
import in.swiggy.dls.componentkit.d;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.DishTagItem;
import in.swiggy.dls.componentkit.menuitem.n;
import in.swiggy.dls.componentkit.menuitem.q;
import in.swiggy.dls.componentkit.menuitem.r;
import in.swiggy.dls.componentkit.menuitem.s;
import in.swiggy.dls.componentkit.menuitem.t;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f79485a;
    public c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f79486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f79487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        final int i2 = 0;
        this.f79485a = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.dishfirst.item.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        return cVar.getBaseBinding();
                    default:
                        float dimensionPixelSize = cVar.getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(cVar.getContext().getColor(d.black_6));
                        gradientDrawable.setCornerRadius(dimensionPixelSize);
                        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{cVar.getContext().getColor(d.black_100), cVar.getContext().getColor(d.black_80), cVar.getContext().getColor(d.black_60), 0, 0, 0});
                        gradientDrawable2.setGradientType(0);
                        gradientDrawable2.setCornerRadius(dimensionPixelSize);
                        return new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
                }
            }
        });
        final int i3 = 1;
        this.f79486c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widgetitem.dishfirst.item.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        return cVar.getBaseBinding();
                    default:
                        float dimensionPixelSize = cVar.getResources().getDimensionPixelSize(e.dls_ck_dimen_16dp);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(cVar.getContext().getColor(d.black_6));
                        gradientDrawable.setCornerRadius(dimensionPixelSize);
                        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{cVar.getContext().getColor(d.black_100), cVar.getContext().getColor(d.black_80), cVar.getContext().getColor(d.black_60), 0, 0, 0});
                        gradientDrawable2.setGradientType(0);
                        gradientDrawable2.setCornerRadius(dimensionPixelSize);
                        return new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
                }
            }
        });
    }

    private final AddItemButtonV2 getAddItemButton() {
        return getBinding().f79480h;
    }

    private final b getBinding() {
        return (b) this.f79485a.getF87262a();
    }

    private final ImageView getDietaryIcon() {
        return getBinding().f79479g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getImageBadgeView() {
        return getBinding().f79477e;
    }

    private final ImageCard getImageCard() {
        return getBinding().f79476d;
    }

    private final Drawable getOverlayDrawable() {
        return (Drawable) this.f79486c.getF87262a();
    }

    private final ImageView getTagIcon() {
        return getBinding().f79478f;
    }

    private final TextView getTitle() {
        return getBinding().b;
    }

    private final DishTagItem getTvMetaInfo() {
        return getBinding().f79481i;
    }

    private final UnavailableItemButton getUnavailableItemButton() {
        return getBinding().f79482j;
    }

    private final void setAccessibilityInfo(in.swiggy.android.dls.a aVar) {
        setContentDescription(aVar.f43904a);
    }

    private final void setDietaryClassification(DietaryClassification dietaryClassification) {
        getDietaryIcon().setImageResource(dietaryClassification.getMediumIcon());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    private final void setImageBadge(n nVar) {
        float f2;
        in.swiggy.android.dls.imageloading.d dVar;
        if (nVar == null) {
            getImageBadgeView().setVisibility(8);
            return;
        }
        l lVar = nVar.f81104d;
        float f3 = nVar.b;
        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = 0.24f;
        }
        float f4 = nVar.f81103c;
        if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = 1.0f;
        }
        float f5 = 8.0f;
        if (lVar != null) {
            f2 = lVar.b;
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 8.0f;
            }
        } else {
            f2 = 8.0f;
        }
        if (lVar != null) {
            float f6 = lVar.f79672c;
            if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f5 = f6;
            }
        }
        c0 c0Var = this.b;
        if (c0Var == null || (dVar = c0Var.f81018c) == null) {
            return;
        }
        int i2 = (int) (f3 * getImageCard().getLayoutParams().width);
        int i3 = (int) (f4 * i2);
        ImageView imageBadgeView = getImageBadgeView();
        ViewGroup.LayoutParams layoutParams = imageBadgeView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = i2;
        marginLayoutParams.height = i3;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.topMargin = (int) g.j(f2, imageBadgeView.getContext());
        marginLayoutParams.rightMargin = (int) g.j(f5, imageBadgeView.getContext());
        marginLayoutParams.bottomMargin = 0;
        imageBadgeView.setLayoutParams(marginLayoutParams);
        dVar.b.a(dVar.f45172a.b(i3, i2, nVar.f81102a), getImageBadgeView(), new f(this, 20));
    }

    private final void setMetaInfo(in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVar) {
        List list;
        if (dVar == null || (list = dVar.f81047a) == null || list.isEmpty()) {
            getTvMetaInfo().setVisibility(8);
        } else {
            getTvMetaInfo().setVisibility(0);
            getTvMetaInfo().setDataModel(dVar);
        }
    }

    private final void setTag(t tVar) {
        if (tVar instanceof s) {
            getTagIcon().setVisibility(8);
            getTagIcon().setImageDrawable(null);
            int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_recommended_menu_item_tag_icon_height);
            s sVar = (s) tVar;
            in.swiggy.android.dls.imageloading.e eVar = sVar.f81153a;
            String strB = eVar.b.b(dimensionPixelSize, 0, eVar.f45173a);
            getTagIcon().setTag(getTagIcon().getId(), strB);
            sVar.a(getTagIcon(), strB);
            return;
        }
        if (tVar instanceof r) {
            com.bumptech.glide.c.d(getTagIcon().getContext()).m(getTagIcon());
            getTagIcon().setVisibility(0);
            getTagIcon().setImageDrawable(((r) tVar).f81125a);
            getTagIcon().setTag(getTagIcon().getId(), null);
            return;
        }
        if (tVar != null) {
            p.j();
            return;
        }
        com.bumptech.glide.c.d(getTagIcon().getContext()).m(getTagIcon());
        getTagIcon().setVisibility(8);
        getTagIcon().setImageDrawable(null);
        getTagIcon().setTag(getTagIcon().getId(), null);
    }

    private final void setTitle(String str) {
        getTitle().setText(str);
    }

    @NotNull
    public abstract b getBaseBinding();

    public final c0 getInternalDataModel() {
        return this.b;
    }

    @NotNull
    public final TextView getPriceText() {
        return getBinding().f79483k;
    }

    @NotNull
    public final TextView getStruckThroughPrice() {
        return getBinding().f79484l;
    }

    public final void m(c0 c0Var) {
        Integer num;
        Integer num2;
        c0Var.getClass();
        if (!this.f79487d) {
            this.f79487d = true;
            getBinding().f79474a.setStateListAnimator(AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press));
            androidx.work.impl.utils.a.k(getUnavailableItemButton());
        }
        String str = c0Var.b;
        q qVar = c0Var.f81017a;
        in.swiggy.android.dls.imageloading.d dVar = c0Var.f81018c;
        Function0 function0 = c0Var.f81024i;
        Boolean bool = c0Var.u;
        ImageCard imageCard = getImageCard();
        ViewGroup.LayoutParams layoutParams = imageCard.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_recommended_menu_item_immersive_compact_image_card_width);
        c0 c0Var2 = this.b;
        if ((c0Var2 != null ? c0Var2.s : null) != null && c0Var2 != null && (num2 = c0Var2.s) != null) {
            dimensionPixelSize = num2.intValue();
        }
        ((ViewGroup.MarginLayoutParams) eVar).width = dimensionPixelSize;
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(e.dls_ck_recommended_menu_item_immersive_compact_image_card_height);
        c0 c0Var3 = this.b;
        if ((c0Var3 != null ? c0Var3.t : null) != null && c0Var3 != null && (num = c0Var3.t) != null) {
            dimensionPixelSize2 = num.intValue();
        }
        ((ViewGroup.MarginLayoutParams) eVar).height = dimensionPixelSize2;
        imageCard.setLayoutParams(eVar);
        com.payu.crashlogger.e.M(getImageCard(), str, dVar);
        if (function0 != null) {
            getImageCard().setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(15, function0));
        } else {
            androidx.work.impl.utils.a.i(getImageCard());
        }
        getImageCard().setShouldGrayscale(Intrinsics.e(bool, Boolean.TRUE));
        getBinding().f79475c.setBackground(getOverlayDrawable());
        setMetaInfo(c0Var.n);
        setDietaryClassification(qVar.f81114c);
        setTag(c0Var.f81019d);
        setTitle(qVar.f81113a);
        setPrice(qVar.b);
        setStruckThroughPrice(c0Var.f81025j);
        h hVar = c0Var.f81022g;
        Integer num3 = c0Var.f81021f;
        if (hVar instanceof in.swiggy.dls.componentkit.menuitem.a) {
            in.swiggy.dls.componentkit.menuitem.a aVar = (in.swiggy.dls.componentkit.menuitem.a) hVar;
            int iIntValue = num3 != null ? num3.intValue() : 0;
            getAddItemButton().setVisibility(0);
            getAddItemButton().setDataModel(new in.swiggy.android.dls.addbutton.g(u.f43985c, aVar.f81007a, aVar.b, aVar.f81008c, "", iIntValue, null, null, null, null, aVar.f81010e, null, null, null, null, null, null, 260032));
            getUnavailableItemButton().setVisibility(8);
        } else {
            if (!(hVar instanceof in.swiggy.dls.componentkit.menuitem.b)) {
                p.j();
                return;
            }
            in.swiggy.dls.componentkit.menuitem.b bVar = (in.swiggy.dls.componentkit.menuitem.b) hVar;
            getUnavailableItemButton().setVisibility(0);
            getUnavailableItemButton().setLabel(bVar.f81014a);
            getUnavailableItemButton().setButtonSize(bVar.b);
            getAddItemButton().setVisibility(8);
        }
        setAccessibilityInfo(c0Var.f81023h);
        setImageBadge(c0Var.p);
        n(c0Var);
    }

    public abstract void n(c0 c0Var);

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        in.swiggy.android.dls.a aVar;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        c0 c0Var = this.b;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, (c0Var == null || (aVar = c0Var.f81023h) == null) ? null : aVar.b);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public final void setInternalDataModel(c0 c0Var) {
        this.b = c0Var;
    }

    public void setPrice(Spanned spanned) {
        getPriceText().setText(spanned);
    }

    public final void setQuantity(int i2) {
        getBinding().f79480h.B(i2);
    }

    public void setStruckThroughPrice(String str) {
        getStruckThroughPrice().setText(str);
    }
}
