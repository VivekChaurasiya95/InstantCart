package in.swiggy.dls.giftstore_component_kit.product_item.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.track.views.c;
import in.swiggy.dls.componentkit.menuitem.rating.MenuItemRating;
import in.swiggy.dls.componentkit.view.dashedline.ui.DlsCkDashedLineView;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ImageAspectRatio;
import in.swiggy.dls.giftstore_component_kit.product_item.model.SpacingElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.TextElement;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ThemeConfig;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;
import in.swiggy.dls.giftstore_component_kit.product_item.model.d;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class HamperCardView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f83392a;
    public final CardContainer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f83393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f83394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageCard f83395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f83396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MenuItemRating f83397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f83398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f83399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f83400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DlsCkDashedLineView f83401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsStrikethroughTextView f83402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f83403m;
    public final AddItemButtonV2 n;
    public final ConstraintLayout o;
    public c p;
    public d q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HamperCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        LayoutInflater.from(context).inflate(in.swiggy.dls.giftstore_component_kit.d.layout_hamper_item_card, this);
        int i2 = in.swiggy.dls.giftstore_component_kit.c.add_button;
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) com.facebook.appevents.c.u(this, i2);
        if (addItemButtonV2 != null) {
            i2 = in.swiggy.dls.giftstore_component_kit.c.brand_name_textview;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsTextView != null) {
                i2 = in.swiggy.dls.giftstore_component_kit.c.dash_line_view;
                DlsCkDashedLineView dlsCkDashedLineView = (DlsCkDashedLineView) com.facebook.appevents.c.u(this, i2);
                if (dlsCkDashedLineView != null) {
                    i2 = in.swiggy.dls.giftstore_component_kit.c.express_delivery_icon_imageview;
                    ImageCard imageCard = (ImageCard) com.facebook.appevents.c.u(this, i2);
                    if (imageCard != null) {
                        i2 = in.swiggy.dls.giftstore_component_kit.c.final_price_textview;
                        DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                        if (dlsTextView2 != null) {
                            i2 = in.swiggy.dls.giftstore_component_kit.c.image_container;
                            CardContainer cardContainer = (CardContainer) com.facebook.appevents.c.u(this, i2);
                            if (cardContainer != null) {
                                i2 = in.swiggy.dls.giftstore_component_kit.c.initial_price_textview;
                                DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(this, i2);
                                if (dlsStrikethroughTextView != null) {
                                    i2 = in.swiggy.dls.giftstore_component_kit.c.item_tag_image;
                                    ImageView imageView = (ImageView) com.facebook.appevents.c.u(this, i2);
                                    if (imageView != null) {
                                        i2 = in.swiggy.dls.giftstore_component_kit.c.offer_textview;
                                        DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                        if (dlsTextView3 != null) {
                                            i2 = in.swiggy.dls.giftstore_component_kit.c.overlayText;
                                            DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                            if (dlsTextView4 != null) {
                                                i2 = in.swiggy.dls.giftstore_component_kit.c.product_imageview;
                                                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
                                                if (appCompatImageView != null) {
                                                    i2 = in.swiggy.dls.giftstore_component_kit.c.product_info_container;
                                                    if (((LinearLayoutCompat) com.facebook.appevents.c.u(this, i2)) != null) {
                                                        i2 = in.swiggy.dls.giftstore_component_kit.c.product_name_textview;
                                                        DlsTextView dlsTextView5 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                        if (dlsTextView5 != null) {
                                                            i2 = in.swiggy.dls.giftstore_component_kit.c.rating;
                                                            MenuItemRating menuItemRating = (MenuItemRating) com.facebook.appevents.c.u(this, i2);
                                                            if (menuItemRating != null) {
                                                                i2 = in.swiggy.dls.giftstore_component_kit.c.root_card_container;
                                                                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(this, i2);
                                                                if (constraintLayout != null) {
                                                                    i2 = in.swiggy.dls.giftstore_component_kit.c.slaContainer;
                                                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) com.facebook.appevents.c.u(this, i2);
                                                                    if (linearLayoutCompat != null) {
                                                                        i2 = in.swiggy.dls.giftstore_component_kit.c.sla_textview;
                                                                        DlsTextView dlsTextView6 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                                                                        if (dlsTextView6 != null) {
                                                                            this.f83392a = new h(this, addItemButtonV2, dlsTextView, dlsCkDashedLineView, imageCard, dlsTextView2, cardContainer, dlsStrikethroughTextView, imageView, dlsTextView3, dlsTextView4, appCompatImageView, dlsTextView5, menuItemRating, constraintLayout, linearLayoutCompat, dlsTextView6);
                                                                            this.b = cardContainer;
                                                                            this.f83393c = imageView;
                                                                            this.f83394d = appCompatImageView;
                                                                            this.f83395e = imageCard;
                                                                            this.f83396f = dlsTextView6;
                                                                            this.f83397g = menuItemRating;
                                                                            this.f83398h = dlsTextView5;
                                                                            this.f83399i = dlsTextView;
                                                                            this.f83400j = dlsTextView3;
                                                                            this.f83401k = dlsCkDashedLineView;
                                                                            this.f83402l = dlsStrikethroughTextView;
                                                                            this.f83403m = dlsTextView2;
                                                                            this.n = addItemButtonV2;
                                                                            this.o = constraintLayout;
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    @NotNull
    public final View getEntryView() {
        return (HamperCardView) this.f83392a.f44995d;
    }

    public final void l(q qVar, SpacingElement spacingElement, Integer[] numArr) {
        c cVar = this.p;
        if (cVar == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        int iC = cVar.c(spacingElement);
        for (Integer num : numArr) {
            qVar.w(num.intValue(), 3, iC);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0171  */
    public final void setDataModel(@NotNull d dVar) {
        int i2;
        String string;
        int nonVegIcon;
        dVar.getClass();
        this.q = dVar;
        ThemeConfig themeConfig = dVar.o;
        ViewTypeConfig viewTypeConfig = dVar.n;
        Resources resources = getContext().getResources();
        resources.getClass();
        this.p = new c(themeConfig, viewTypeConfig, resources);
        d dVar2 = this.q;
        if (dVar2 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        String str = dVar2.f83367c.b;
        ImageView imageView = this.f83393c;
        imageView.setContentDescription(str);
        d dVar3 = this.q;
        if (dVar3 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        e eVar = dVar3.f83367c.f83361a;
        String str2 = eVar.f45173a;
        if (StringsKt.T(str2)) {
            androidx.work.impl.utils.a.f(imageView, false);
        } else {
            eVar.f45174c.a(eVar.b.b(-1, -1, str2), imageView, new in.swiggy.dls.componentkit.snackbar.helpers.c(5));
            androidx.work.impl.utils.a.q(imageView, false);
        }
        d dVar4 = this.q;
        if (dVar4 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        float ratio = dVar4.n.isSmallView() ? ImageAspectRatio.SMALL_VIEW.getRatio() : ImageAspectRatio.LARGE_VIEW.getRatio();
        d dVar5 = this.q;
        if (dVar5 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        int i3 = dVar5.f83368d;
        int i4 = (int) (i3 * ratio);
        h hVar = this.f83392a;
        CardContainer cardContainer = (CardContainer) hVar.f44996e;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = i4;
        layoutParams.width = i3;
        cardContainer.setLayoutParams(layoutParams);
        d dVar6 = this.q;
        if (dVar6 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        String str3 = dVar6.f83370f;
        AppCompatImageView appCompatImageView = this.f83394d;
        appCompatImageView.setContentDescription(str3);
        d dVar7 = this.q;
        if (dVar7 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        e eVar2 = dVar7.f83371g;
        String strB = eVar2.b.b(i4, i3, eVar2.f45173a);
        d dVar8 = this.q;
        if (dVar8 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        dVar8.f83371g.f45174c.a(strB, appCompatImageView, new in.swiggy.dls.componentkit.view.recycler.c(5));
        HamperCardView hamperCardView = (HamperCardView) hVar.f44995d;
        ViewGroup.LayoutParams layoutParams2 = hamperCardView.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams2.height = -2;
        d dVar9 = this.q;
        if (dVar9 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        layoutParams2.width = dVar9.f83368d;
        hamperCardView.setLayoutParams(layoutParams2);
        in.swiggy.android.dls.cardcontainer.a aVar = new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.CONTAINER_BORDER_TERTIARY, 2.0f), f.f44051l, in.swiggy.android.dls.cardcontainer.h.f44054a, null, b.DEFAULT_ASPECT_RATIO, false, 40);
        CardContainer cardContainer2 = this.b;
        cardContainer2.setDataModel(aVar);
        d dVar10 = this.q;
        if (dVar10 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        cardContainer2.setBackground(dVar10.f83369e.a());
        d dVar11 = this.q;
        if (dVar11 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        boolean zT = StringsKt.T(dVar11.f83375k.f83364a);
        d dVar12 = this.q;
        if (dVar12 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        ((LinearLayoutCompat) hVar.f44994c).setVisibility((!zT || (dVar12.f83376l != null)) ? 0 : 8);
        c cVar = this.p;
        if (cVar == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        TextElement textElement = TextElement.SLA;
        TextColor textColorD = cVar.d(textElement);
        DlsTextView dlsTextView2 = this.f83396f;
        dlsTextView2.setTextColor(textColorD);
        c cVar2 = this.p;
        if (cVar2 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        dlsTextView2.setTextStyleV2(cVar2.e(textElement));
        d dVar13 = this.q;
        if (dVar13 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        String upperCase = dVar13.f83375k.f83364a.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        dlsTextView2.setText(upperCase);
        dlsTextView2.setVisibility(!zT ? 0 : 8);
        if (zT) {
            i2 = 8;
        } else {
            d dVar14 = this.q;
            if (dVar14 == null) {
                Intrinsics.l("productDataModel");
                throw null;
            }
            if (dVar14.f83375k.f83365c) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        }
        ImageCard imageCard = this.f83395e;
        imageCard.setVisibility(i2);
        d dVar15 = this.q;
        if (dVar15 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        e eVar3 = dVar15.f83375k.b;
        if (eVar3 != null) {
            String str4 = eVar3.f45173a;
            if (!StringsKt.T(str4)) {
                in.swiggy.android.dls.imageloading.h hVar2 = eVar3.b;
                g gVar = eVar3.f45174c;
                hVar2.getClass();
                gVar.getClass();
                o6.w(imageCard, gVar, hVar2.b(imageCard.getLayoutParams().height, imageCard.getLayoutParams().width, str4), imageCard.getImageView$lib_release());
            }
        }
        q qVar = new q();
        ConstraintLayout constraintLayout = this.o;
        qVar.g(constraintLayout);
        MenuItemRating menuItemRating = this.f83397g;
        if (zT) {
            qVar.e(menuItemRating.getId(), 7);
            qVar.e(menuItemRating.getId(), 6);
            qVar.i(menuItemRating.getId(), 6, constraintLayout.getId(), 6, 0);
        } else {
            qVar.e(menuItemRating.getId(), 6);
            qVar.i(menuItemRating.getId(), 7, constraintLayout.getId(), 7, 0);
        }
        qVar.b(constraintLayout);
        d dVar16 = this.q;
        if (dVar16 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        menuItemRating.setDataModel(dVar16.f83376l);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        d dVar17 = this.q;
        if (dVar17 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        Boolean bool = dVar17.f83373i;
        if (bool != null) {
            boolean zEquals = bool.equals(Boolean.TRUE);
            d dVar18 = this.q;
            if (zEquals) {
                if (dVar18 == null) {
                    Intrinsics.l("productDataModel");
                    throw null;
                }
                nonVegIcon = dVar18.n.getVegIcon();
            } else {
                if (dVar18 == null) {
                    Intrinsics.l("productDataModel");
                    throw null;
                }
                nonVegIcon = dVar18.n.getNonVegIcon();
            }
            Drawable drawable = getContext().getDrawable(nonVegIcon);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            } else {
                drawable = null;
            }
            if (drawable != null) {
                ImageSpan imageSpan = new ImageSpan(drawable, Build.VERSION.SDK_INT >= 29 ? 2 : 1);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(imageSpan, length, spannableStringBuilder.length(), 17);
            }
            spannableStringBuilder.append((CharSequence) " ");
            d dVar19 = this.q;
            if (dVar19 == null) {
                Intrinsics.l("productDataModel");
                throw null;
            }
            spannableStringBuilder.append((CharSequence) dVar19.f83370f);
        } else {
            spannableStringBuilder.append((CharSequence) dVar17.f83370f);
        }
        SpannedString spannedString = new SpannedString(spannableStringBuilder);
        DlsTextView dlsTextView3 = this.f83398h;
        dlsTextView3.setText(spannedString);
        c cVar3 = this.p;
        if (cVar3 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        TextElement textElement2 = TextElement.PRODUCT_NAME;
        dlsTextView3.setTextColor(cVar3.d(textElement2));
        c cVar4 = this.p;
        if (cVar4 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        dlsTextView3.setTextStyleV2(cVar4.e(textElement2));
        c cVar5 = this.p;
        if (cVar5 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        TextElement textElement3 = TextElement.BRAND_NAME;
        TextColor textColorD2 = cVar5.d(textElement3);
        DlsTextView dlsTextView4 = this.f83399i;
        dlsTextView4.setTextColor(textColorD2);
        c cVar6 = this.p;
        if (cVar6 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        dlsTextView4.setTextStyleV2(cVar6.e(textElement3));
        d dVar20 = this.q;
        if (dVar20 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        dlsTextView4.setText(dVar20.f83372h);
        d dVar21 = this.q;
        if (dVar21 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        boolean zT2 = StringsKt.T(dVar21.f83374j.f83362a);
        c cVar7 = this.p;
        if (cVar7 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        TextElement textElement4 = TextElement.OFFER_TEXT;
        TextColor textColorD3 = cVar7.d(textElement4);
        DlsTextView dlsTextView5 = this.f83400j;
        dlsTextView5.setTextColor(textColorD3);
        c cVar8 = this.p;
        if (cVar8 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        dlsTextView5.setTextStyleV2(cVar8.e(textElement4));
        d dVar22 = this.q;
        if (dVar22 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        dlsTextView5.setText(dVar22.f83374j.f83362a);
        dlsTextView5.setVisibility(zT2 ? 4 : 0);
        TextColor textColor = TextColor.DIVIDER_COLOR;
        DlsCkDashedLineView dlsCkDashedLineView = this.f83401k;
        dlsCkDashedLineView.setLineColor(textColor);
        ViewGroup.LayoutParams layoutParams3 = dlsCkDashedLineView.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
        if (zT2) {
            marginLayoutParams.setMarginStart(0);
            dlsTextView5.setVisibility(8);
            dlsCkDashedLineView.setVisibility(8);
        } else {
            marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small));
            dlsTextView5.setVisibility(0);
            dlsCkDashedLineView.setVisibility(0);
        }
        dlsCkDashedLineView.setLayoutParams(marginLayoutParams);
        d dVar23 = this.q;
        if (dVar23 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar = dVar23.f83374j;
        String str5 = bVar.b;
        String str6 = bVar.f83363c;
        boolean zEquals2 = str5.equals("₹0");
        DlsTextView dlsTextView6 = this.f83403m;
        DlsStrikethroughTextView dlsStrikethroughTextView = this.f83402l;
        if (zEquals2) {
            dlsTextView6.setText(str6);
            dlsTextView6.setVisibility(0);
            dlsStrikethroughTextView.setVisibility(4);
        } else {
            dlsTextView6.setText(str5);
            dlsStrikethroughTextView.setText(str6);
            dlsTextView6.setVisibility(0);
            dlsStrikethroughTextView.setVisibility(0);
        }
        c cVar9 = this.p;
        if (cVar9 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        TextElement textElement5 = TextElement.FINAL_PRICE;
        dlsTextView6.setTextColor(cVar9.d(textElement5));
        c cVar10 = this.p;
        if (cVar10 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        dlsTextView6.setTextStyleV2(cVar10.e(textElement5));
        c cVar11 = this.p;
        if (cVar11 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        TextElement textElement6 = TextElement.INITIAL_PRICE;
        dlsStrikethroughTextView.setTextColor(cVar11.d(textElement6));
        c cVar12 = this.p;
        if (cVar12 == null) {
            Intrinsics.l("uiStyleProvider");
            throw null;
        }
        dlsStrikethroughTextView.setTextStyleV2(cVar12.e(textElement6));
        d dVar24 = this.q;
        if (dVar24 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        in.swiggy.android.dls.addbutton.g gVar2 = dVar24.f83377m;
        AddItemButtonV2 addItemButtonV2 = this.n;
        addItemButtonV2.setDataModel(gVar2);
        q qVar2 = new q();
        qVar2.g(constraintLayout);
        l(qVar2, SpacingElement.PRODUCT_INFO_ROW_MARGIN_TOP, new Integer[]{Integer.valueOf(dlsTextView3.getId())});
        l(qVar2, SpacingElement.BRAND_ROW_MARGIN_TOP, new Integer[]{Integer.valueOf(dlsTextView4.getId())});
        l(qVar2, SpacingElement.OFFER_ROW_MARGIN_TOP, new Integer[]{Integer.valueOf(dlsTextView5.getId())});
        l(qVar2, SpacingElement.PRICE_BUTTON_ROW_MARGIN_TOP, new Integer[]{Integer.valueOf(addItemButtonV2.getId())});
        qVar2.b(constraintLayout);
        Context context = getContext();
        int i5 = in.swiggy.dls.giftstore_component_kit.e.accessibility_add_to_cart;
        d dVar25 = this.q;
        if (dVar25 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        addItemButtonV2.setContentDescription(context.getString(i5, dVar25.f83370f));
        d dVar26 = this.q;
        if (dVar26 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        if (StringsKt.T(dVar26.f83374j.f83363c)) {
            Context context2 = getContext();
            int i6 = in.swiggy.dls.giftstore_component_kit.e.accessibility_price;
            d dVar27 = this.q;
            if (dVar27 == null) {
                Intrinsics.l("productDataModel");
                throw null;
            }
            string = context2.getString(i6, dVar27.f83374j.b);
        } else {
            Context context3 = getContext();
            int i7 = in.swiggy.dls.giftstore_component_kit.e.accessibility_price_with_discount;
            d dVar28 = this.q;
            if (dVar28 == null) {
                Intrinsics.l("productDataModel");
                throw null;
            }
            in.swiggy.dls.giftstore_component_kit.product_item.model.b bVar2 = dVar28.f83374j;
            string = context3.getString(i7, bVar2.f83363c, bVar2.b);
        }
        string.getClass();
        dlsTextView6.setContentDescription(string);
        d dVar29 = this.q;
        if (dVar29 == null) {
            Intrinsics.l("productDataModel");
            throw null;
        }
        boolean z = dVar29.b;
        boolean z2 = z && dVar29.p;
        dlsTextView.setText(!z ? getResources().getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out) : getResources().getString(in.swiggy.dls.giftstore_component_kit.e.gift_store_ck_currently_unavailable));
        cardContainer2.setAlpha(z2 ? 1.0f : 0.3f);
        dlsTextView.setVisibility(z2 ? 8 : 0);
        d dVar30 = this.q;
        if (dVar30 != null) {
            addItemButtonV2.setVisibility(dVar30.b ? 0 : 8);
        } else {
            Intrinsics.l("productDataModel");
            throw null;
        }
    }

    public final void setQuantity(int i2) {
        AddItemButtonV2 addItemButtonV2 = this.n;
        addItemButtonV2.B(0);
        addItemButtonV2.B(i2);
    }
}
