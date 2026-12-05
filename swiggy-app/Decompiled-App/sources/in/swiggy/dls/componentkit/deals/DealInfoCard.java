package in.swiggy.dls.componentkit.deals;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.e;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.nudgecallout.ui.NudgeCallOutView;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.componentkit.databinding.k;
import in.swiggy.dls.componentkit.deals.datamodels.CtaType;
import in.swiggy.dls.componentkit.deals.datamodels.c;
import in.swiggy.dls.componentkit.deals.datamodels.d;
import in.swiggy.dls.componentkit.deals.datamodels.f;
import in.swiggy.dls.componentkit.deals.datamodels.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/deals/DealInfoCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/deals/datamodels/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "visibility", "", "setOfferVisibility", "(I)V", "getDataModel", "()Lin/swiggy/dls/componentkit/deals/datamodels/b;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/deals/datamodels/b;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealInfoCard extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f80834a;
    public in.swiggy.dls.componentkit.deals.datamodels.b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealInfoCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DealInfoCard$binding$1.b);
        aVarO.getClass();
        k kVar = (k) aVarO;
        this.f80834a = kVar;
        m();
        final int i2 = 0;
        kVar.f80541e.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.deals.a
            public final /* synthetic */ DealInfoCard b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.dls.componentkit.deals.datamodels.a aVar;
                in.swiggy.dls.componentkit.deals.datamodels.a aVar2;
                int i3 = i2;
                DealInfoCard dealInfoCard = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar = dealInfoCard.b;
                        if (bVar != null && (aVar = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(0, bVar.f80848g)) != null) {
                            aVar.f80842d.invoke();
                            break;
                        }
                        break;
                    case 1:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar2 = dealInfoCard.b;
                        if (bVar2 != null && (aVar2 = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(1, bVar2.f80848g)) != null) {
                            aVar2.f80842d.invoke();
                            break;
                        }
                        break;
                    case 2:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar3 = dealInfoCard.b;
                        if (bVar3 != null) {
                            bVar3.f80853l.invoke();
                        }
                        break;
                    default:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar4 = dealInfoCard.b;
                        if (bVar4 != null) {
                            bVar4.f80846e.f80868d.invoke();
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        kVar.f80542f.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.deals.a
            public final /* synthetic */ DealInfoCard b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.dls.componentkit.deals.datamodels.a aVar;
                in.swiggy.dls.componentkit.deals.datamodels.a aVar2;
                int i4 = i3;
                DealInfoCard dealInfoCard = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar = dealInfoCard.b;
                        if (bVar != null && (aVar = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(0, bVar.f80848g)) != null) {
                            aVar.f80842d.invoke();
                            break;
                        }
                        break;
                    case 1:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar2 = dealInfoCard.b;
                        if (bVar2 != null && (aVar2 = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(1, bVar2.f80848g)) != null) {
                            aVar2.f80842d.invoke();
                            break;
                        }
                        break;
                    case 2:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar3 = dealInfoCard.b;
                        if (bVar3 != null) {
                            bVar3.f80853l.invoke();
                        }
                        break;
                    default:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar4 = dealInfoCard.b;
                        if (bVar4 != null) {
                            bVar4.f80846e.f80868d.invoke();
                        }
                        break;
                }
            }
        });
        ImageView imageView = kVar.s;
        final int i4 = 2;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.deals.a
            public final /* synthetic */ DealInfoCard b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.dls.componentkit.deals.datamodels.a aVar;
                in.swiggy.dls.componentkit.deals.datamodels.a aVar2;
                int i5 = i4;
                DealInfoCard dealInfoCard = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar = dealInfoCard.b;
                        if (bVar != null && (aVar = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(0, bVar.f80848g)) != null) {
                            aVar.f80842d.invoke();
                            break;
                        }
                        break;
                    case 1:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar2 = dealInfoCard.b;
                        if (bVar2 != null && (aVar2 = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(1, bVar2.f80848g)) != null) {
                            aVar2.f80842d.invoke();
                            break;
                        }
                        break;
                    case 2:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar3 = dealInfoCard.b;
                        if (bVar3 != null) {
                            bVar3.f80853l.invoke();
                        }
                        break;
                    default:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar4 = dealInfoCard.b;
                        if (bVar4 != null) {
                            bVar4.f80846e.f80868d.invoke();
                        }
                        break;
                }
            }
        });
        imageView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, e.scale_down_on_press));
        ImageView imageView2 = kVar.b;
        final int i5 = 3;
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.componentkit.deals.a
            public final /* synthetic */ DealInfoCard b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.dls.componentkit.deals.datamodels.a aVar;
                in.swiggy.dls.componentkit.deals.datamodels.a aVar2;
                int i6 = i5;
                DealInfoCard dealInfoCard = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar = dealInfoCard.b;
                        if (bVar != null && (aVar = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(0, bVar.f80848g)) != null) {
                            aVar.f80842d.invoke();
                            break;
                        }
                        break;
                    case 1:
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar2 = dealInfoCard.b;
                        if (bVar2 != null && (aVar2 = (in.swiggy.dls.componentkit.deals.datamodels.a) CollectionsKt.W(1, bVar2.f80848g)) != null) {
                            aVar2.f80842d.invoke();
                            break;
                        }
                        break;
                    case 2:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar3 = dealInfoCard.b;
                        if (bVar3 != null) {
                            bVar3.f80853l.invoke();
                        }
                        break;
                    default:
                        in.swiggy.android.widget.grid.meals.view.di.a.C(dealInfoCard.f80834a.b, Haptic.Weak);
                        in.swiggy.dls.componentkit.deals.datamodels.b bVar4 = dealInfoCard.b;
                        if (bVar4 != null) {
                            bVar4.f80846e.f80868d.invoke();
                        }
                        break;
                }
            }
        });
        imageView2.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, e.scale_down_on_press));
    }

    public static void l(NormalButton normalButton, CtaType ctaType) {
        ButtonType buttonType;
        ctaType.getClass();
        int i2 = b.f80839a[ctaType.ordinal()];
        if (i2 == 1) {
            buttonType = ButtonType.Primary;
        } else {
            if (i2 != 2 && i2 != 3) {
                p.j();
                return;
            }
            buttonType = ButtonType.Secondary;
        }
        normalButton.setButtonType(buttonType);
        normalButton.setEnabled(ctaType != CtaType.Disabled);
    }

    private final void setOfferVisibility(int visibility) {
        this.f80834a.v.setVisibility(visibility);
    }

    public final void m() {
        boolean z;
        int i2;
        String str;
        NudgeCallOutView nudgeCallOutView;
        in.swiggy.dls.common_component_kit.model.k kVar;
        TextColor textColor;
        in.swiggy.dls.componentkit.deals.datamodels.b bVar = this.b;
        if (bVar == null) {
            return;
        }
        f fVar = bVar.b;
        g gVar = bVar.f80846e;
        c cVar = bVar.f80843a;
        k kVar2 = this.f80834a;
        DlsTextView dlsTextView = kVar2.o;
        View view = kVar2.C;
        GradientStrokedView gradientStrokedView = kVar2.p;
        ImageView imageView = kVar2.w;
        FrameLayout frameLayout = kVar2.u;
        DlsTextView dlsTextView2 = kVar2.y;
        DlsTextView dlsTextView3 = kVar2.z;
        DlsTextView dlsTextView4 = kVar2.f80545i;
        NormalButton normalButton = kVar2.f80541e;
        NormalButton normalButton2 = kVar2.f80542f;
        NudgeCallOutView nudgeCallOutView2 = kVar2.t;
        SemiCircleBackgroundView semiCircleBackgroundView = kVar2.f80540d;
        DlsTextView dlsTextView5 = kVar2.f80539c;
        dlsTextView.setText(cVar.f80855a);
        kVar2.o.setTextColor(cVar.b);
        ArrayList arrayList = bVar.f80848g;
        int size = arrayList.size();
        if (size == 1) {
            normalButton2.setVisibility(8);
            normalButton.setText(((in.swiggy.dls.componentkit.deals.datamodels.a) arrayList.get(0)).f80840a);
            l(normalButton, ((in.swiggy.dls.componentkit.deals.datamodels.a) arrayList.get(0)).f80841c);
        } else if (size != 2) {
            normalButton.setVisibility(8);
            normalButton2.setVisibility(8);
        } else {
            normalButton.setVisibility(0);
            normalButton2.setVisibility(0);
            normalButton.setText(((in.swiggy.dls.componentkit.deals.datamodels.a) arrayList.get(0)).f80840a);
            l(normalButton, ((in.swiggy.dls.componentkit.deals.datamodels.a) arrayList.get(0)).f80841c);
            normalButton2.setText(((in.swiggy.dls.componentkit.deals.datamodels.a) arrayList.get(1)).f80840a);
            l(normalButton2, ((in.swiggy.dls.componentkit.deals.datamodels.a) arrayList.get(1)).f80841c);
        }
        kVar2.A.setText(gVar.f80866a);
        kVar2.B.setText(gVar.b);
        kVar2.b.setVisibility(gVar.f80867c ? 0 : 8);
        DlsTextView dlsTextView6 = kVar2.f80546j;
        dlsTextView4.setText(fVar.f80863a);
        dlsTextView6.setText(fVar.b);
        TextStyleV2 textStyleV2 = fVar.f80864c;
        if (textStyleV2 == null) {
            textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
        }
        dlsTextView4.setTextStyleV2(textStyleV2);
        TextStyle textStyle = fVar.f80865d;
        if (textStyle == null) {
            textStyle = TextStyle.BODY2_MEDIUM;
        }
        dlsTextView6.setTextStyle(textStyle);
        f fVar2 = bVar.f80844c;
        String str2 = fVar2.b;
        String str3 = fVar2.f80863a;
        boolean z2 = str3.length() > 0 || str2.length() > 0;
        Group group = kVar2.f80544h;
        DlsTextView dlsTextView7 = kVar2.f80548l;
        DlsTextView dlsTextView8 = kVar2.f80547k;
        group.setVisibility(z2 ? 0 : 8);
        dlsTextView8.setText(str3);
        dlsTextView7.setText(str2);
        TextStyleV2 textStyleV3 = fVar2.f80864c;
        if (textStyleV3 == null) {
            textStyleV3 = TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
        }
        dlsTextView8.setTextStyleV2(textStyleV3);
        TextStyle textStyle2 = fVar2.f80865d;
        if (textStyle2 == null) {
            textStyle2 = TextStyle.BODY2_MEDIUM;
        }
        dlsTextView7.setTextStyle(textStyle2);
        f fVar3 = bVar.f80845d;
        String str4 = fVar3.b;
        String str5 = fVar3.f80863a;
        boolean z3 = str5.length() > 0 || str4.length() > 0;
        Group group2 = kVar2.q;
        DlsTextView dlsTextView9 = kVar2.n;
        DlsTextView dlsTextView10 = kVar2.f80549m;
        group2.setVisibility(z3 ? 0 : 8);
        dlsTextView10.setText(str5);
        dlsTextView9.setText(str4);
        TextStyleV2 textStyleV4 = fVar3.f80864c;
        if (textStyleV4 == null) {
            textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
        }
        dlsTextView10.setTextStyleV2(textStyleV4);
        TextStyle textStyle3 = fVar3.f80865d;
        if (textStyle3 == null) {
            textStyle3 = TextStyle.BODY2_MEDIUM;
        }
        dlsTextView9.setTextStyle(textStyle3);
        in.swiggy.dls.componentkit.deals.datamodels.e eVar = bVar.f80847f;
        String str6 = eVar.b;
        if (str6.length() > 0) {
            setOfferVisibility(0);
            boolean z4 = eVar.f80862f;
            List list = eVar.f80860d;
            if (z4) {
                dlsTextView3.setText(str6);
                z = true;
                in.swiggy.android.menupage.fragment.g.z(dlsTextView2, eVar.f80861e, true);
                androidx.work.impl.utils.a.q(dlsTextView3, false);
                androidx.work.impl.utils.a.q(dlsTextView2, false);
                androidx.work.impl.utils.a.f(frameLayout, false);
                androidx.work.impl.utils.a.f(imageView, false);
            } else {
                z = true;
                DlsTextView dlsTextView11 = kVar2.x;
                androidx.work.impl.utils.a.f(dlsTextView3, false);
                androidx.work.impl.utils.a.f(dlsTextView2, false);
                androidx.work.impl.utils.a.q(frameLayout, false);
                androidx.work.impl.utils.a.q(imageView, false);
                dlsTextView11.setText(str6);
                dlsTextView11.setTextColor(eVar.f80859c);
                in.swiggy.android.dls.imageloading.e eVar2 = eVar.f80858a;
                eVar2.f45174c.a(eVar2.b.b(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp), 0, eVar2.f45173a), imageView, new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 14));
                if (list.isEmpty()) {
                    androidx.work.impl.utils.a.f(gradientStrokedView, false);
                } else {
                    androidx.work.impl.utils.a.q(gradientStrokedView, false);
                    List list2 = list;
                    ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), -16777216)));
                    }
                    gradientStrokedView.setDataModel(new d(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_12dp), getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp), CollectionsKt.D0(arrayList2)));
                }
            }
            i2 = 8;
        } else {
            z = true;
            i2 = 8;
            setOfferVisibility(8);
        }
        semiCircleBackgroundView.post(new in.swiggy.android.widget.multisizemxn.item.e(this, i2));
        in.swiggy.dls.componentkit.deals.datamodels.b bVar2 = this.b;
        if (bVar2 == null || (str = bVar2.f80849h) == null) {
            str = "";
        }
        dlsTextView5.setText(str);
        in.swiggy.dls.componentkit.deals.datamodels.b bVar3 = this.b;
        String str7 = bVar3 != null ? bVar3.f80849h : null;
        if (str7 != null && str7.length() != 0) {
            i2 = 0;
        }
        dlsTextView5.setVisibility(i2);
        in.swiggy.dls.componentkit.deals.datamodels.b bVar4 = this.b;
        if (bVar4 != null && (textColor = bVar4.f80850i) != null) {
            dlsTextView5.setTextColor(textColor);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i3 = marginLayoutParams2 != null ? marginLayoutParams2.leftMargin : 0;
        int dimensionPixelSize = dlsTextView5.getVisibility() == 0 ? 0 : getResources().getDimensionPixelSize(h.spacing_xx_small);
        int marginEnd = marginLayoutParams.getMarginEnd();
        ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        marginLayoutParams.setMargins(i3, dimensionPixelSize, marginEnd, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
        view.setLayoutParams(marginLayoutParams);
        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_DISABLED;
        float dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_2dp) / 2.0f;
        semiCircleBackgroundView.a(cardThemeColor, dimensionPixelSize2);
        in.swiggy.dls.componentkit.deals.datamodels.b bVar5 = this.b;
        if (bVar5 != null) {
            in.swiggy.dls.common_component_kit.model.b bVar6 = bVar5.f80852k;
            CardThemeColor cardThemeColor2 = bVar6.f79611a;
            float f2 = bVar6.b;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                semiCircleBackgroundView.a(cardThemeColor2, f2);
            } else {
                semiCircleBackgroundView.a(cardThemeColor2, dimensionPixelSize2);
            }
        }
        in.swiggy.dls.componentkit.deals.datamodels.b bVar7 = this.b;
        if ((bVar7 != null ? bVar7.f80854m : null) == null) {
            z = false;
        }
        if (z) {
            if (bVar7 == null || (kVar = bVar7.f80854m) == null) {
                nudgeCallOutView = nudgeCallOutView2;
            } else {
                nudgeCallOutView = nudgeCallOutView2;
                nudgeCallOutView.setDataModel(kVar);
            }
            androidx.work.impl.utils.a.q(nudgeCallOutView, false);
            androidx.work.impl.utils.a.f(dlsTextView5, false);
        } else {
            nudgeCallOutView = nudgeCallOutView2;
            androidx.work.impl.utils.a.f(nudgeCallOutView, false);
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if (layoutParams4 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams4;
        ViewGroup.LayoutParams layoutParams5 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        int i4 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1_5dp);
        ViewGroup.LayoutParams layoutParams6 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        int i5 = marginLayoutParams5 != null ? marginLayoutParams5.rightMargin : 0;
        ViewGroup.LayoutParams layoutParams7 = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
        eVar3.setMargins(i4, dimensionPixelSize3, i5, marginLayoutParams6 != null ? marginLayoutParams6.bottomMargin : 0);
        ((ViewGroup.MarginLayoutParams) eVar3).height = z ? 0 : getResources().getDimensionPixelSize(h.dimen_16dp);
        eVar3.f9454j = (z ? nudgeCallOutView : dlsTextView5).getId();
        view.setLayoutParams(eVar3);
        semiCircleBackgroundView.setContentDescription(bVar.f80851j);
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.deals.datamodels.b model) {
        model.getClass();
        this.b = model;
        m();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.deals.datamodels.b m362getDataModel() {
        return this.b;
    }
}
