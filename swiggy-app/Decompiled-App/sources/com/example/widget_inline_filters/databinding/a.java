package com.example.widget_inline_filters.databinding;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.google.android.play.core.splitinstall.l;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.databinding.o7;
import in.swiggy.android.commonapp.f;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.composer.feature.referral.ui.toing.q;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dash.orderdetails.viewmodels.a0;
import in.swiggy.android.dash.orderdetails.viewmodels.n;
import in.swiggy.android.dash.tracking.cards.viewmodels.j;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.facets.s;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_widgets.featuredproducts.o;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menu.i;
import in.swiggy.android.mxn.bindingadapters.c0;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.searchlanding.p;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.MediaCollectionCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.facets.model.e;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.view.CustomEllipsisTextView;
import in.swiggy.android.view.FlowLayout;
import in.swiggy.android.view.SwiggyRecyclerView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.SwiggyVegToggle;
import in.swiggy.dls.componentkit.progresswheel.DlsCkProgressWheel;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferPanelV1;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.DigitalMenuOfferPanelV3;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.im.componentkit.items.offerPanel.OfferPanelFullWidthItemComponent;
import in.swiggy.dls.im.componentkit.items.offerPanel.OfferPanelItemComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends z implements in.swiggy.android.instamart_widgets.generated.callback.a {
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ int w;
    public Object x;
    public long y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        int i3 = 6;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView = (DlsTextView) objArrX[1];
                View view2 = (View) objArrX[2];
                super(3, view, gVar);
                this.z = dlsTextView;
                this.x = view2;
                this.y = -1L;
                dlsTextView.setTag(null);
                view2.setTag(null);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
                this.B = constraintLayout;
                constraintLayout.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = z.x(gVar, view, 4, null, null);
                View view3 = (View) objArrX2[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX2[0];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX2[3];
                View view4 = (View) objArrX2[2];
                super(5, view, gVar);
                this.x = view3;
                this.z = constraintLayout2;
                this.A = dlsTextView2;
                this.B = view4;
                this.y = -1L;
                view3.setTag(null);
                constraintLayout2.setTag(null);
                dlsTextView2.setTag(null);
                view4.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = z.x(gVar, view, 4, null, null);
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX3[2];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX3[3];
                DlsIcon dlsIcon = (DlsIcon) objArrX3[1];
                super(5, view, gVar);
                this.x = swiggyTextView;
                this.z = swiggyTextView2;
                this.A = dlsIcon;
                this.y = -1L;
                swiggyTextView.setTag(null);
                swiggyTextView2.setTag(null);
                dlsIcon.setTag(null);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX3[0];
                this.C = constraintLayout3;
                constraintLayout3.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = z.x(gVar, view, 5, null, null);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX4[0];
                SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX4[4];
                SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX4[3];
                SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX4[2];
                SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX4[1];
                super(9, view, gVar);
                this.x = swiggyRecyclerView;
                this.z = swiggyTextView3;
                this.A = swiggyTextView4;
                this.B = swiggyTextView5;
                this.y = -1L;
                constraintLayout4.setTag(null);
                swiggyRecyclerView.setTag(null);
                swiggyTextView3.setTag(null);
                swiggyTextView4.setTag(null);
                swiggyTextView5.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = z.x(gVar, view, 4, null, null);
                LinearLayout linearLayout = (LinearLayout) objArrX5[0];
                ImageView imageView = (ImageView) objArrX5[1];
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX5[2];
                DlsTextView dlsTextView3 = (DlsTextView) objArrX5[3];
                super(6, view, gVar);
                this.x = linearLayout;
                this.z = imageView;
                this.A = appCompatImageView;
                this.B = dlsTextView3;
                this.y = -1L;
                linearLayout.setTag(null);
                imageView.setTag(null);
                appCompatImageView.setTag(null);
                dlsTextView3.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = z.x(gVar, view, 4, null, null);
                LinearLayout linearLayout2 = (LinearLayout) objArrX6[0];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX6[1];
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX6[2];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX6[3];
                super(6, view, gVar);
                this.x = linearLayout2;
                this.z = appCompatImageView2;
                this.A = appCompatImageView3;
                this.B = dlsTextView4;
                this.y = -1L;
                linearLayout2.setTag(null);
                appCompatImageView2.setTag(null);
                appCompatImageView3.setTag(null);
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = z.x(gVar, view, 4, null, null);
                LinearLayout linearLayout3 = (LinearLayout) objArrX7[0];
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX7[1];
                AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX7[2];
                DlsTextView dlsTextView5 = (DlsTextView) objArrX7[3];
                super(4, view, gVar);
                this.x = linearLayout3;
                this.z = appCompatImageView4;
                this.A = appCompatImageView5;
                this.B = dlsTextView5;
                this.y = -1L;
                linearLayout3.setTag(null);
                appCompatImageView4.setTag(null);
                appCompatImageView5.setTag(null);
                dlsTextView5.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = z.x(gVar, view, 3, null, null);
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrX8[1];
                DlsTextView dlsTextView6 = (DlsTextView) objArrX8[2];
                super(4, view, gVar);
                this.x = appCompatImageView6;
                this.z = dlsTextView6;
                this.y = -1L;
                LinearLayout linearLayout4 = (LinearLayout) objArrX8[0];
                this.B = linearLayout4;
                linearLayout4.setTag(null);
                appCompatImageView6.setTag(null);
                dlsTextView6.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX9 = z.x(gVar, view, 2, null, null);
                super(5, view, gVar);
                this.y = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrX9[0];
                this.z = frameLayout;
                frameLayout.setTag(null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX9[1];
                this.A = dLSLottieAnimationView;
                dLSLottieAnimationView.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX10 = z.x(gVar, view, 5, null, null);
                RelativeLayout relativeLayout = (RelativeLayout) objArrX10[1];
                ImageView imageView2 = (ImageView) objArrX10[2];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX10[4];
                super(2, view, gVar);
                this.x = relativeLayout;
                this.z = imageView2;
                this.A = dlsTextView7;
                this.y = -1L;
                ((LinearLayout) objArrX10[0]).setTag(null);
                DlsCkProgressWheel dlsCkProgressWheel = (DlsCkProgressWheel) objArrX10[3];
                this.C = dlsCkProgressWheel;
                dlsCkProgressWheel.setTag(null);
                relativeLayout.setTag(null);
                imageView2.setTag(null);
                dlsTextView7.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX11 = z.x(gVar, view, 5, null, null);
                DlsTextView dlsTextView8 = (DlsTextView) objArrX11[2];
                DlsTextView dlsTextView9 = (DlsTextView) objArrX11[3];
                super(1, view, gVar);
                this.x = dlsTextView8;
                this.z = dlsTextView9;
                this.y = -1L;
                ((LinearLayout) objArrX11[0]).setTag(null);
                LinearLayout linearLayout5 = (LinearLayout) objArrX11[1];
                this.B = linearLayout5;
                linearLayout5.setTag(null);
                DlsCkProgressWheel dlsCkProgressWheel2 = (DlsCkProgressWheel) objArrX11[4];
                this.C = dlsCkProgressWheel2;
                dlsCkProgressWheel2.setTag(null);
                dlsTextView8.setTag(null);
                dlsTextView9.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX12 = z.x(gVar, view, 3, null, null);
                super(3, view, gVar);
                this.y = -1L;
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX12[0];
                this.z = constraintLayout5;
                constraintLayout5.setTag(null);
                ImageView imageView3 = (ImageView) objArrX12[1];
                this.A = imageView3;
                imageView3.setTag(null);
                ImageView imageView4 = (ImageView) objArrX12[2];
                this.B = imageView4;
                imageView4.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX13 = z.x(gVar, view, 3, null, null);
                IconTextView iconTextView = (IconTextView) objArrX13[2];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX13[1];
                super(1, view, gVar);
                this.x = iconTextView;
                this.z = dlsTextView10;
                this.y = -1L;
                iconTextView.setTag(null);
                dlsTextView10.setTag(null);
                RelativeLayout relativeLayout2 = (RelativeLayout) objArrX13[0];
                this.B = relativeLayout2;
                relativeLayout2.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX14 = z.x(gVar, view, 5, null, null);
                ImageView imageView5 = (ImageView) objArrX14[1];
                RecyclerView recyclerView = (RecyclerView) objArrX14[4];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX14[3];
                DlsTextView dlsTextView12 = (DlsTextView) objArrX14[2];
                super(1, view, gVar);
                this.x = imageView5;
                this.z = recyclerView;
                this.A = dlsTextView11;
                this.B = dlsTextView12;
                this.y = -1L;
                imageView5.setTag(null);
                ((ConstraintLayout) objArrX14[0]).setTag(null);
                recyclerView.setTag(null);
                dlsTextView11.setTag(null);
                dlsTextView12.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX15 = z.x(gVar, view, 5, null, null);
                DlsTextView dlsTextView13 = (DlsTextView) objArrX15[1];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX15[3];
                DlsTextView dlsTextView15 = (DlsTextView) objArrX15[2];
                super(1, view, gVar);
                this.x = dlsTextView13;
                this.z = dlsTextView14;
                this.A = dlsTextView15;
                this.y = -1L;
                ((ConstraintLayout) objArrX15[0]).setTag(null);
                DlsTextView dlsTextView16 = (DlsTextView) objArrX15[4];
                this.C = dlsTextView16;
                dlsTextView16.setTag(null);
                dlsTextView13.setTag(null);
                dlsTextView14.setTag(null);
                dlsTextView15.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX16 = z.x(gVar, view, 6, null, null);
                DlsIcon dlsIcon2 = (DlsIcon) objArrX16[1];
                DlsTextView dlsTextView17 = (DlsTextView) objArrX16[3];
                DlsTextView dlsTextView18 = (DlsTextView) objArrX16[2];
                NormalButton normalButton = (NormalButton) objArrX16[5];
                NormalButton normalButton2 = (NormalButton) objArrX16[4];
                super(0, view, gVar);
                this.x = dlsIcon2;
                this.z = dlsTextView17;
                this.A = dlsTextView18;
                this.B = normalButton;
                this.C = normalButton2;
                this.y = -1L;
                dlsIcon2.setTag(null);
                dlsTextView17.setTag(null);
                dlsTextView18.setTag(null);
                ((CardView) objArrX16[0]).setTag(null);
                normalButton.setTag(null);
                normalButton2.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX17 = z.x(gVar, view, 4, null, null);
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX17[0];
                AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrX17[1];
                AppCompatImageView appCompatImageView8 = (AppCompatImageView) objArrX17[3];
                SwiggyTextView swiggyTextView6 = (SwiggyTextView) objArrX17[2];
                super(2, view, gVar);
                this.x = constraintLayout6;
                this.z = appCompatImageView7;
                this.A = appCompatImageView8;
                this.B = swiggyTextView6;
                this.y = -1L;
                constraintLayout6.setTag(null);
                appCompatImageView7.setTag(null);
                appCompatImageView8.setTag(null);
                swiggyTextView6.setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX18 = z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView9 = (AppCompatImageView) objArrX18[2];
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX18[0];
                DlsTextView dlsTextView19 = (DlsTextView) objArrX18[3];
                TextView textView = (TextView) objArrX18[1];
                super(0, view, gVar);
                this.x = appCompatImageView9;
                this.z = constraintLayout7;
                this.A = dlsTextView19;
                this.B = textView;
                this.y = -1L;
                appCompatImageView9.setTag(null);
                constraintLayout7.setTag(null);
                dlsTextView19.setTag(null);
                textView.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX19 = z.x(gVar, view, 4, null, null);
                View view5 = (View) objArrX19[3];
                FlowLayout flowLayout = (FlowLayout) objArrX19[2];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX19[0];
                DlsTextView dlsTextView20 = (DlsTextView) objArrX19[1];
                super(4, view, gVar);
                this.x = view5;
                this.z = flowLayout;
                this.A = constraintLayout8;
                this.B = dlsTextView20;
                this.y = -1L;
                view5.setTag(null);
                flowLayout.setTag(null);
                constraintLayout8.setTag(null);
                dlsTextView20.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX20 = z.x(gVar, view, 5, null, null);
                AppCompatImageView appCompatImageView10 = (AppCompatImageView) objArrX20[3];
                LinearLayout linearLayout6 = (LinearLayout) objArrX20[2];
                AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX20[4];
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX20[1];
                RelativeLayout relativeLayout3 = (RelativeLayout) objArrX20[0];
                super(0, view, gVar);
                this.x = appCompatImageView10;
                this.z = linearLayout6;
                this.A = appCompatTextView;
                this.B = appCompatTextView2;
                this.C = relativeLayout3;
                this.y = -1L;
                appCompatImageView10.setTag(null);
                linearLayout6.setTag(null);
                appCompatTextView.setTag(null);
                appCompatTextView2.setTag(null);
                relativeLayout3.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX21 = z.x(gVar, view, 5, null, null);
                super(3, view, gVar);
                this.y = -1L;
                ((LinearLayout) objArrX21[0]).setTag(null);
                DigitalMenuOfferPanelV3 digitalMenuOfferPanelV3 = (DigitalMenuOfferPanelV3) objArrX21[1];
                this.z = digitalMenuOfferPanelV3;
                digitalMenuOfferPanelV3.setTag(null);
                OfferPanelV3 offerPanelV3 = (OfferPanelV3) objArrX21[2];
                this.A = offerPanelV3;
                offerPanelV3.setTag(null);
                OfferPanelV2 offerPanelV2 = (OfferPanelV2) objArrX21[3];
                this.B = offerPanelV2;
                offerPanelV2.setTag(null);
                OfferPanelV1 offerPanelV1 = (OfferPanelV1) objArrX21[4];
                this.C = offerPanelV1;
                offerPanelV1.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX22 = z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView11 = (AppCompatImageView) objArrX22[3];
                View view6 = (View) objArrX22[2];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrX22[0];
                SwiggyVegToggle swiggyVegToggle = (SwiggyVegToggle) objArrX22[1];
                super(2, view, gVar);
                this.z = appCompatImageView11;
                this.x = view6;
                this.A = constraintLayout9;
                this.B = swiggyVegToggle;
                this.y = -1L;
                appCompatImageView11.setTag(null);
                view6.setTag(null);
                constraintLayout9.setTag(null);
                swiggyVegToggle.setTag(null);
                K(view);
                t();
                break;
            case 23:
                Object[] objArrX23 = z.x(gVar, view, 4, null, null);
                View view7 = (View) objArrX23[2];
                MaterialCardView materialCardView = (MaterialCardView) objArrX23[0];
                DlsTextView dlsTextView21 = (DlsTextView) objArrX23[3];
                super(0, view, gVar);
                this.x = view7;
                this.z = materialCardView;
                this.A = dlsTextView21;
                this.y = -1L;
                view7.setTag(null);
                materialCardView.setTag(null);
                AppCompatImageView appCompatImageView12 = (AppCompatImageView) objArrX23[1];
                this.C = appCompatImageView12;
                appCompatImageView12.setTag(null);
                dlsTextView21.setTag(null);
                K(view);
                t();
                break;
            case 24:
                Object[] objArrX24 = z.x(gVar, view, 4, null, null);
                OfferPanelItemComponent offerPanelItemComponent = (OfferPanelItemComponent) objArrX24[1];
                super(3, view, gVar);
                this.z = offerPanelItemComponent;
                this.y = -1L;
                ConstraintLayout constraintLayout10 = (ConstraintLayout) objArrX24[0];
                this.B = constraintLayout10;
                constraintLayout10.setTag(null);
                View view8 = (View) objArrX24[2];
                this.x = view8;
                view8.setTag(null);
                OfferPanelFullWidthItemComponent offerPanelFullWidthItemComponent = (OfferPanelFullWidthItemComponent) objArrX24[3];
                this.C = offerPanelFullWidthItemComponent;
                offerPanelFullWidthItemComponent.setTag(null);
                offerPanelItemComponent.setTag(null);
                K(view);
                t();
                break;
            case 25:
                Object[] objArrX25 = z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView22 = (DlsTextView) objArrX25[2];
                DlsTextView dlsTextView23 = (DlsTextView) objArrX25[1];
                super(0, view, gVar);
                this.x = dlsTextView22;
                this.z = dlsTextView23;
                this.y = -1L;
                LinearLayout linearLayout7 = (LinearLayout) objArrX25[0];
                this.B = linearLayout7;
                linearLayout7.setTag(null);
                dlsTextView22.setTag(null);
                dlsTextView23.setTag(null);
                K(view);
                this.C = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i3);
                t();
                break;
            case 26:
                Object[] objArrX26 = z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView13 = (AppCompatImageView) objArrX26[1];
                DlsTextView dlsTextView24 = (DlsTextView) objArrX26[2];
                DlsTextView dlsTextView25 = (DlsTextView) objArrX26[3];
                super(0, view, gVar);
                this.x = appCompatImageView13;
                this.z = dlsTextView24;
                this.A = dlsTextView25;
                this.y = -1L;
                appCompatImageView13.setTag(null);
                dlsTextView24.setTag(null);
                dlsTextView25.setTag(null);
                LinearLayout linearLayout8 = (LinearLayout) objArrX26[0];
                this.C = linearLayout8;
                linearLayout8.setTag(null);
                K(view);
                t();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object[] objArrX27 = z.x(gVar, view, 5, null, null);
                NormalButton normalButton3 = (NormalButton) objArrX27[4];
                ImageView imageView6 = (ImageView) objArrX27[1];
                LinearLayout linearLayout9 = (LinearLayout) objArrX27[0];
                DlsTextView dlsTextView26 = (DlsTextView) objArrX27[3];
                DlsTextView dlsTextView27 = (DlsTextView) objArrX27[2];
                super(0, view, gVar);
                this.x = normalButton3;
                this.z = imageView6;
                this.A = dlsTextView26;
                this.B = dlsTextView27;
                this.y = -1L;
                normalButton3.setTag(null);
                imageView6.setTag(null);
                linearLayout9.setTag(null);
                dlsTextView26.setTag(null);
                dlsTextView27.setTag(null);
                K(view);
                t();
                break;
            case 28:
                Object[] objArrX28 = z.x(gVar, view, 3, null, null);
                View view9 = (View) objArrX28[2];
                CustomEllipsisTextView customEllipsisTextView = (CustomEllipsisTextView) objArrX28[1];
                super(7, view, gVar);
                this.x = view9;
                this.z = customEllipsisTextView;
                this.y = -1L;
                view9.setTag(null);
                ConstraintLayout constraintLayout11 = (ConstraintLayout) objArrX28[0];
                this.B = constraintLayout11;
                constraintLayout11.setTag(null);
                customEllipsisTextView.setTag(null);
                K(view);
                t();
                break;
            case 29:
                Object[] objArrX29 = z.x(gVar, view, 4, null, null);
                View view10 = (View) objArrX29[3];
                ConstraintLayout constraintLayout12 = (ConstraintLayout) objArrX29[0];
                DlsIcon dlsIcon3 = (DlsIcon) objArrX29[2];
                DlsTextView dlsTextView28 = (DlsTextView) objArrX29[1];
                super(6, view, gVar);
                this.x = view10;
                this.z = constraintLayout12;
                this.A = dlsIcon3;
                this.B = dlsTextView28;
                this.y = -1L;
                view10.setTag(null);
                constraintLayout12.setTag(null);
                dlsIcon3.setTag(null);
                dlsTextView28.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX30 = z.x(gVar, view, 2, null, null);
                View view11 = (View) objArrX30[1];
                this.x = view11;
                this.y = -1L;
                view11.setTag(null);
                ((FrameLayout) objArrX30[0]).setTag(null);
                K(view);
                t();
                break;
        }
    }

    private final void A0() {
        long j2;
        TextStyleV2 textStyleV2;
        String str;
        TextColor textColor;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        CTA cta;
        in.swiggy.android.mxn.grid.nativemxn.b bVar;
        boolean zBooleanValue;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.inlinebanner.d dVar = (in.swiggy.android.instamart_widgets.inlinebanner.d) this.A;
        long j3 = 3 & j2;
        String str2 = null;
        int i5 = 0;
        if (j3 != 0) {
            if (dVar != null) {
                cta = (CTA) dVar.I.getF87262a();
                bVar = (in.swiggy.android.mxn.grid.nativemxn.b) dVar.H.getF87262a();
                zBooleanValue = ((Boolean) dVar.J.getF87262a()).booleanValue();
            } else {
                cta = null;
                bVar = null;
                zBooleanValue = false;
            }
            String text = cta != null ? cta.getText() : null;
            boolean z3 = cta != null;
            if (bVar != null) {
                i5 = bVar.f59433d;
                int i6 = bVar.f59435f;
                textStyleV2 = bVar.b;
                str = bVar.f59431a;
                textColor = bVar.f59432c;
                i4 = bVar.f59434e;
                i3 = bVar.f59436g;
                boolean z4 = z3;
                z = zBooleanValue;
                i2 = i6;
                str2 = text;
                z2 = z4;
            } else {
                textStyleV2 = null;
                str = null;
                textColor = null;
                i3 = 0;
                i4 = 0;
                str2 = text;
                z2 = z3;
                z = zBooleanValue;
                i2 = 0;
            }
        } else {
            textStyleV2 = null;
            str = null;
            textColor = null;
            i2 = 0;
            z = false;
            i3 = 0;
            z2 = false;
            i4 = 0;
        }
        if (j3 != 0) {
            v.E((LinearLayout) this.B, i5);
            v.F((LinearLayout) this.B, i4);
            v.B((LinearLayout) this.B, i2);
            v.A((LinearLayout) this.B, i3);
            com.facebook.appevents.c.z0((LinearLayout) this.B, z);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
            com.facebook.appevents.c.z0((DlsTextView) this.x, z2);
            com.bumptech.glide.d.y0((DlsTextView) this.z, str);
            com.facebook.appevents.c.e0((DlsTextView) this.z, textColor);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.z, textStyleV2);
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.C);
        }
    }

    private final void B0() {
        long j2;
        long j3;
        float dimension;
        String str;
        int color;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Resources resources;
        int i4;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        o oVar = (o) this.B;
        long j4 = j2 & 3;
        String str2 = null;
        int i5 = 0;
        if (j4 != 0) {
            if (oVar != null) {
                String str3 = oVar.f54578a;
                try {
                    String str4 = oVar.b;
                    if (str4 == null) {
                        str4 = "#666666";
                    }
                    color = Color.parseColor(str4);
                } catch (Exception unused) {
                    color = Color.parseColor("#666666");
                }
                z3 = oVar.f54579c;
                z4 = oVar.f54580d;
                str2 = oVar.f54581e;
                str = str3;
            } else {
                str = null;
                color = 0;
                z3 = false;
                z4 = false;
            }
            if (j4 != 0) {
                j2 |= z3 ? 512L : 256L;
            }
            if ((j2 & 3) != j3) {
                j2 |= z4 ? 136L : 68L;
            }
            LinearLayout linearLayout = (LinearLayout) this.C;
            if (z3) {
                resources = linearLayout.getResources();
                i4 = in.swiggy.android.commonsui.ui.g.dimen_6dp;
            } else {
                resources = linearLayout.getResources();
                i4 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
            }
            dimension = resources.getDimension(i4);
            i2 = z4 ? 8 : 0;
            i3 = z4 ? 0 : 8;
            z = str2 != null;
            if ((j2 & 3) != j3) {
                j2 = z ? j2 | 2048 : j2 | FileUtils.ONE_KB;
            }
        } else {
            j3 = 0;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            str = null;
            color = 0;
            i2 = 0;
            i3 = 0;
            z = false;
        }
        if ((2048 & j2) != j3) {
            z2 = !(str2 != null ? str2.isEmpty() : false);
        } else {
            z2 = false;
        }
        long j5 = j2 & 3;
        if (j5 != j3) {
            if (!z) {
                z2 = false;
            }
            if (j5 != j3) {
                j2 |= z2 ? 32L : 16L;
            }
            i5 = z2 ? 0 : 8;
        }
        if ((j2 & 3) != j3) {
            m.d((AppCompatImageView) this.x, i5);
            l.K((AppCompatImageView) this.x, str2, BucketKey$BucketKeyValue.MODERATE_LOW);
            com.bumptech.glide.d.y0((DlsTextView) this.z, str);
            m.d((DlsTextView) this.z, i3);
            ((DlsTextView) this.z).setTextColor(color);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
            m.d((DlsTextView) this.A, i2);
            ((DlsTextView) this.A).setTextColor(color);
            m.j0((LinearLayout) this.C, dimension);
        }
    }

    private final void G0() {
        long j2;
        String str;
        Drawable drawable;
        String str2;
        String str3;
        String str4;
        Function0 function0;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.itemcollection.quicks.datamodel.a aVar = (in.swiggy.android.itemcollection.quicks.datamodel.a) this.C;
        long j3 = 3 & j2;
        if (j3 == 0 || aVar == null) {
            str = null;
            drawable = null;
            str2 = null;
            str3 = null;
            str4 = null;
            function0 = null;
        } else {
            str = aVar.f55337f;
            str2 = aVar.f55335d;
            str3 = aVar.f55338g;
            str4 = aVar.f55336e;
            function0 = aVar.f55340i;
            drawable = aVar.f55339h;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0((NormalButton) this.x, function0);
            com.bumptech.glide.d.y0((NormalButton) this.x, str);
            l.J((ImageView) this.z, str3, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str4);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
        }
        if ((j2 & 2) != 0) {
            ((NormalButton) this.x).setButtonSize(NormalButtonSize.Small);
            ((NormalButton) this.x).setButtonType(ButtonType.Tertiary);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v10 */
    /* JADX WARN: Type inference failed for: r33v12 */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r33v8 */
    /* JADX WARN: Type inference failed for: r39v0, types: [androidx.databinding.z, com.example.widget_inline_filters.databinding.a] */
    private final void I0() {
        long j2;
        int i2;
        long j3;
        long j4;
        long j5;
        float f2;
        float dimension;
        float dimension2;
        float dimension3;
        float dimension4;
        float dimension5;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        ?? r33;
        String str;
        String str2;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        long j6;
        int i4;
        String str3;
        ?? r34;
        long j7;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        Resources resources;
        int i5;
        boolean z4;
        boolean z5;
        Resources resources2;
        int i6;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.menu.tabsection.a aVar = (in.swiggy.android.menu.tabsection.a) this.A;
        boolean z6 = false;
        i = 0;
        int i7 = 0;
        if ((511 & j2) != 0) {
            long j8 = j2 & 384;
            j3 = 392;
            if (j8 != 0) {
                if (aVar != null) {
                    str3 = aVar.f56026e;
                    z4 = aVar.u;
                    j4 = 388;
                    z5 = aVar.f56034m;
                    str2 = aVar.f56027f;
                    j5 = 498;
                    gVar = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.C;
                    if (gVar == null) {
                        gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(9);
                        this.C = gVar;
                    }
                    gVar.b = aVar;
                } else {
                    j4 = 388;
                    j5 = 498;
                    z4 = false;
                    z5 = false;
                    str3 = null;
                    str2 = null;
                    gVar = null;
                }
                if (j8 != 0) {
                    j2 |= z4 ? 262144L : 131072L;
                }
                if ((j2 & 384) != 0) {
                    j2 |= z5 ? 1052672L : 526336L;
                }
                dimension2 = ((CustomEllipsisTextView) this.z).getResources().getDimension(z4 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : h.spacing_xx_small);
                dimension3 = ((View) this.x).getResources().getDimension(z5 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : h.spacing_small);
                CustomEllipsisTextView customEllipsisTextView = (CustomEllipsisTextView) this.z;
                if (z5) {
                    resources2 = customEllipsisTextView.getResources();
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    resources2 = customEllipsisTextView.getResources();
                    i6 = in.swiggy.android.commonsui.ui.g.dimen_28dp;
                }
                dimension4 = resources2.getDimension(i6);
            } else {
                j4 = 388;
                j5 = 498;
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                str3 = null;
                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                dimension4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                str2 = null;
                gVar = null;
            }
            long j9 = j2 & 385;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (j9 != 0) {
                ObservableBoolean observableBoolean5 = aVar != null ? aVar.t : null;
                R(0, observableBoolean5);
                boolean z7 = observableBoolean5 != null ? observableBoolean5.b : false;
                if (j9 != 0) {
                    j2 |= z7 ? FileUtils.ONE_KB : 512L;
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) this.B;
                if (z7) {
                    resources = constraintLayout.getResources();
                    i5 = in.swiggy.android.commonsui.ui.g.dimen_110dp;
                } else {
                    resources = constraintLayout.getResources();
                    i5 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                dimension = resources.getDimension(i5);
            } else {
                dimension = 0.0f;
            }
            if ((j2 & j5) != 0) {
                if (aVar != null) {
                    observableBoolean4 = aVar.q;
                    observableBoolean = aVar.s;
                    observableBoolean2 = aVar.n;
                    observableBoolean3 = aVar.r;
                } else {
                    observableBoolean = null;
                    observableBoolean2 = null;
                    observableBoolean3 = null;
                    observableBoolean4 = null;
                }
                R(1, observableBoolean4);
                i2 = 1;
                R(4, observableBoolean);
                R(5, observableBoolean2);
                R(6, observableBoolean3);
                z2 = observableBoolean4 != null ? observableBoolean4.b : z6;
                z6 = observableBoolean != null ? observableBoolean.b : z6;
                z = observableBoolean2 != null ? observableBoolean2.b : z6;
                z3 = observableBoolean3 != null ? observableBoolean3.b : z6;
            } else {
                i7 = 0;
                i2 = 1;
                z = false;
                z2 = false;
                z3 = false;
            }
            long j10 = j2 & j4;
            long j11 = j2;
            if (j10 != 0) {
                ObservableBoolean observableBoolean6 = aVar != null ? aVar.o : null;
                R(2, observableBoolean6);
                ?? r2 = observableBoolean6 != null ? observableBoolean6.b : i7;
                if (j10 != 0) {
                    j11 |= r2 != 0 ? 81920L : 40960L;
                }
                dimension5 = ((CustomEllipsisTextView) this.z).getResources().getDimension(r2 != 0 ? in.swiggy.android.commonsui.ui.g.dimen_6dp : in.swiggy.android.commonsui.ui.g.dimen_8dp);
                long j12 = j11;
                r34 = r2;
                j2 = j12;
            } else {
                dimension5 = 0.0f;
                r34 = i7;
            }
            if ((j2 & 392) != 0) {
                ObservableInt observableInt = aVar != null ? aVar.p : null;
                j7 = j2;
                R(3, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                    str = str3;
                }
                j2 = j7;
                r33 = r34;
            } else {
                j7 = j2;
            }
            str = str3;
            i3 = i7;
            j2 = j7;
            r33 = r34;
        } else {
            i7 = 0;
            i2 = 1;
            j3 = 392;
            j4 = 388;
            j5 = 498;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dimension = 0.0f;
            dimension2 = 0.0f;
            dimension3 = 0.0f;
            dimension4 = 0.0f;
            dimension5 = 0.0f;
            i3 = 0;
            z = false;
            z2 = false;
            z6 = false;
            z3 = false;
            r33 = 0;
            str = null;
            str2 = null;
            gVar = null;
        }
        int i8 = (j2 & 32768) != 0 ? i.MenuSideBarCategory : i7;
        int i9 = (j2 & 65536) != 0 ? i.MenuSideBarCategory_Selected : i7;
        long j13 = j2 & j4;
        if (j13 != 0) {
            if (r33 == 0) {
                i9 = i8;
            }
            long j14 = j2;
            i4 = i9;
            j6 = j14;
        } else {
            j6 = j2;
            i4 = i7;
        }
        if ((j6 & 384) != 0) {
            v.A((View) this.x, dimension3);
            com.bumptech.glide.d.y0((CustomEllipsisTextView) this.z, str);
            com.facebook.appevents.c.o0((CustomEllipsisTextView) this.z, gVar);
            m.j0((CustomEllipsisTextView) this.z, dimension2);
            m.e0((CustomEllipsisTextView) this.z, dimension4);
            ((CustomEllipsisTextView) this.z).setCountString(str2);
        }
        if ((j6 & j5) != 0) {
            View view = (View) this.x;
            PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
            view.getClass();
            if (!z6) {
                view.setTranslationY(f2);
                if (z) {
                    view.setVisibility(0);
                } else {
                    view.setVisibility(4);
                }
            } else if (z) {
                if (z3) {
                    view.setTranslationY(view.getHeight());
                    Property property = View.TRANSLATION_Y;
                    float[] fArr = new float[2];
                    fArr[i7] = view.getHeight();
                    fArr[i2] = f2;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.setStartDelay(120L);
                    objectAnimatorOfFloat.addListener(new in.swiggy.android.menu.adapter.g(view, i7));
                    objectAnimatorOfFloat.start();
                } else {
                    view.setTranslationY(-view.getHeight());
                    Property property2 = View.TRANSLATION_Y;
                    float[] fArr2 = new float[2];
                    fArr2[0] = -view.getHeight();
                    fArr2[i2] = f2;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
                    objectAnimatorOfFloat2.setDuration(300L);
                    objectAnimatorOfFloat2.setStartDelay(120L);
                    objectAnimatorOfFloat2.addListener(new in.swiggy.android.menu.adapter.g(view, i2));
                    objectAnimatorOfFloat2.start();
                }
            } else if (z2) {
                if (z3) {
                    float f3 = f2;
                    view.setTranslationY(f3);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f3, -view.getHeight());
                    objectAnimatorOfFloat3.setDuration(300L);
                    objectAnimatorOfFloat3.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 14));
                    objectAnimatorOfFloat3.start();
                } else {
                    float f4 = f2;
                    view.setTranslationY(f4);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f4, view.getHeight());
                    objectAnimatorOfFloat4.setDuration(300L);
                    objectAnimatorOfFloat4.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 15));
                    objectAnimatorOfFloat4.start();
                }
            }
        }
        if ((j6 & 385) != 0) {
            v.A((ConstraintLayout) this.B, dimension);
        }
        if ((j6 & 416) != 0) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) this.B;
            int i10 = w.f58362a;
            constraintLayout2.getClass();
            if (z) {
                constraintLayout2.performHapticFeedback(1);
            }
        }
        if (j13 != 0) {
            if (z.p >= 23) {
                ((CustomEllipsisTextView) this.z).setTextAppearance(i4);
            }
            v.B((CustomEllipsisTextView) this.z, dimension5);
        }
        if ((j6 & j3) != 0) {
            m.X((CustomEllipsisTextView) this.z, i3);
        }
    }

    private final boolean J0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 4;
        }
        return true;
    }

    private final boolean K0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 2;
        }
        return true;
    }

    private final boolean L0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 4;
        }
        return true;
    }

    private final boolean M0(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00da  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        boolean z;
        int i2;
        String str;
        boolean z2;
        String str2;
        int i3;
        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar;
        String str3;
        int i4;
        String str4;
        String str5;
        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar2;
        String str6;
        int iF;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableField observableField;
        Integer num;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.search.presearchquery.h hVar = (in.swiggy.android.feature.search.presearchquery.h) this.C;
        long j5 = 200;
        if ((255 & j2) != 0) {
            if ((j2 & 193) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean2 = hVar != null ? hVar.C : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 192) == 0 || hVar == null) {
                j3 = 224;
                str4 = null;
                str5 = null;
                aVar2 = null;
            } else {
                str4 = hVar.F;
                str5 = hVar.z;
                j3 = 224;
                aVar2 = hVar.E;
            }
            if ((j2 & 194) != 0) {
                ObservableInt observableInt2 = hVar != null ? hVar.u : null;
                j4 = 208;
                R(1, observableInt2);
                i3 = observableInt2 != null ? observableInt2.b : 0;
                if ((j2 & 196) == 0) {
                    str6 = null;
                } else {
                    if (hVar != null) {
                        observableField2 = hVar.B;
                    } else {
                        observableField2 = null;
                    }
                    R(2, observableField2);
                    if (observableField2 != null) {
                        str6 = (String) observableField2.e();
                    } else {
                        str6 = null;
                    }
                }
                if ((j2 & 200) != 0) {
                    if (hVar != null) {
                        observableField = hVar.v;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    iF = z.F(num);
                } else {
                    iF = 0;
                }
                if ((j2 & j4) == 0) {
                    i4 = 0;
                } else {
                    if (hVar != null) {
                        observableInt = hVar.x;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j3) == 0) {
                    String str7 = str5;
                    str = str4;
                    i2 = iF;
                    str3 = str6;
                    aVar = aVar2;
                    str2 = str7;
                    z = false;
                } else {
                    if (hVar != null) {
                        observableBoolean = hVar.y;
                    } else {
                        observableBoolean = null;
                    }
                    R(5, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                        String str8 = str5;
                        str = str4;
                        i2 = iF;
                        str3 = str6;
                        aVar = aVar2;
                        str2 = str8;
                    } else {
                        String str9 = str5;
                        str = str4;
                        i2 = iF;
                        str3 = str6;
                        aVar = aVar2;
                        str2 = str9;
                        z = false;
                    }
                }
            } else {
                j4 = 208;
            }
            if ((j2 & 196) == 0) {
                str6 = null;
            } else {
                if (hVar != null) {
                    observableField2 = hVar.B;
                } else {
                    observableField2 = null;
                }
                R(2, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 200) != 0) {
                if (hVar != null) {
                    observableField = hVar.v;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                } else {
                    num = null;
                }
                iF = z.F(num);
            } else {
                iF = 0;
            }
            if ((j2 & j4) == 0) {
                i4 = 0;
            } else {
                if (hVar != null) {
                    observableInt = hVar.x;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j3) == 0) {
                String str10 = str5;
                str = str4;
                i2 = iF;
                str3 = str6;
                aVar = aVar2;
                str2 = str10;
                z = false;
            } else {
                if (hVar != null) {
                    observableBoolean = hVar.y;
                } else {
                    observableBoolean = null;
                }
                R(5, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                    String str11 = str5;
                    str = str4;
                    i2 = iF;
                    str3 = str6;
                    aVar = aVar2;
                    str2 = str11;
                } else {
                    String str12 = str5;
                    str = str4;
                    i2 = iF;
                    str3 = str6;
                    aVar = aVar2;
                    str2 = str12;
                    z = false;
                }
            }
        } else {
            j5 = 200;
            j3 = 224;
            j4 = 208;
            z = false;
            i2 = 0;
            str = null;
            z2 = false;
            str2 = null;
            i3 = 0;
            aVar = null;
            str3 = null;
            i4 = 0;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.Z((LinearLayout) this.x, i2);
        }
        if ((j2 & 192) != 0) {
            if (z.p >= 4) {
                ((LinearLayout) this.x).setContentDescription(str);
            }
            androidx.transition.h.S((LinearLayout) this.x, Haptic.Weak, aVar);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
        }
        if ((128 & j2) != 0) {
            LinearLayout linearLayout = (LinearLayout) this.x;
            com.facebook.appevents.c.W(linearLayout, linearLayout.getResources().getString(p.action_search_again_content_description), null, null, null, "android.widget.Button");
        }
        if ((j2 & j4) != 0) {
            ((AppCompatImageView) this.z).setImageResource(i4);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.z, z);
        }
        if ((j2 & 194) != 0) {
            in.swiggy.android.widget.clustercard.di.a.G((AppCompatImageView) this.z, i3);
        }
        if ((j2 & 193) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.A, z2);
        }
        if ((j2 & 196) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D((AppCompatImageView) this.A, str3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    private final void a0() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        Drawable drawable;
        String str3;
        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar;
        String str4;
        float f2;
        int i2;
        float f3;
        boolean z;
        float dimension;
        float dimension2;
        long j5;
        String str5;
        Drawable drawable2;
        float dimension3;
        float f4;
        int i3;
        boolean zBooleanValue;
        Resources resources;
        int i4;
        Resources resources2;
        int i5;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.widgetviewmodels.search.presearchquery.d dVar = (in.swiggy.android.widgetviewmodels.search.presearchquery.d) this.C;
        long j6 = 48;
        long j7 = 50;
        String str6 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = dVar != null ? dVar.C : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 50) != 0) {
                if (dVar != null) {
                    str5 = (String) dVar.L.getF87262a();
                    observableField = (ObservableField) dVar.M.getF87262a();
                } else {
                    str5 = null;
                    observableField = null;
                }
                j3 = 56;
                R(1, observableField);
                drawable2 = observableField != null ? (Drawable) observableField.e() : null;
            } else {
                j3 = 56;
                str5 = null;
                drawable2 = null;
            }
            long j8 = j2 & 48;
            if (j8 != 0) {
                if (dVar != null) {
                    str2 = dVar.N;
                    j4 = 52;
                    zBooleanValue = ((Boolean) dVar.K.getF87262a()).booleanValue();
                    str3 = dVar.z;
                    aVar = dVar.E;
                } else {
                    j4 = 52;
                    str2 = null;
                    str3 = null;
                    aVar = null;
                    zBooleanValue = false;
                }
                if (j8 != 0) {
                    j2 |= zBooleanValue ? 10880L : 5440L;
                }
                float dimension4 = ((AppCompatImageView) this.z).getResources().getDimension(zBooleanValue ? in.swiggy.android.commonsui.ui.g.dimen_20dp : in.swiggy.android.mxn.i.dimen_16dp);
                AppCompatImageView appCompatImageView = (AppCompatImageView) this.z;
                if (zBooleanValue) {
                    resources = appCompatImageView.getResources();
                    i4 = in.swiggy.android.searchresults.h.dimen_4dp;
                } else {
                    resources = appCompatImageView.getResources();
                    i4 = f.dimen_10dp;
                }
                dimension = resources.getDimension(i4);
                dimension2 = ((DlsTextView) this.B).getResources().getDimension(zBooleanValue ? in.swiggy.android.searchresults.h.dimen_4dp : in.swiggy.android.commonsui.ui.g.dimen_8dp);
                LinearLayout linearLayout = (LinearLayout) this.x;
                if (zBooleanValue) {
                    resources2 = linearLayout.getResources();
                    i5 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
                } else {
                    resources2 = linearLayout.getResources();
                    i5 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                }
                dimension3 = resources2.getDimension(i5);
                f4 = dimension4;
            } else {
                j6 = 48;
                j7 = 50;
                j4 = 52;
                str2 = null;
                str3 = null;
                aVar = null;
                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & j4) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt = dVar != null ? dVar.J : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & j3) != 0) {
                ObservableField observableField2 = dVar != null ? dVar.B : null;
                R(3, observableField2);
                if (observableField2 != null) {
                    str6 = (String) observableField2.e();
                }
            }
            float f5 = dimension3;
            drawable = drawable2;
            f3 = f5;
            str = str5;
            str4 = str6;
            i2 = i3;
            f2 = f4;
        } else {
            j6 = 48;
            j7 = 50;
            j3 = 56;
            j4 = 52;
            str = null;
            str2 = null;
            drawable = null;
            str3 = null;
            aVar = null;
            str4 = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        if ((j2 & j6) != 0) {
            j5 = 49;
            com.facebook.appevents.c.o0((LinearLayout) this.x, aVar);
            v.E((LinearLayout) this.x, f3);
            v.B((LinearLayout) this.x, f3);
            androidx.compose.foundation.text.contextmenu.internal.z.k((AppCompatImageView) this.z, f2);
            m.j0((AppCompatImageView) this.z, dimension);
            m.e0((AppCompatImageView) this.z, dimension);
            m.i0((DlsTextView) this.B, dimension2);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str3);
            if (z.p >= 4) {
                ((LinearLayout) this.x).setContentDescription(str2);
            }
        } else {
            j5 = 49;
        }
        if ((32 & j2) != 0) {
            LinearLayout linearLayout2 = (LinearLayout) this.x;
            com.facebook.appevents.c.W(linearLayout2, linearLayout2.getResources().getString(p.action_search_again_content_description), null, null, null, "android.widget.Button");
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.l0((AppCompatImageView) this.z, i2);
        }
        if ((j2 & j7) != 0) {
            l.J((AppCompatImageView) this.z, str, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & j3) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D((AppCompatImageView) this.A, str4);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.A, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    private final void c0() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        Drawable drawable;
        b bVar;
        String str;
        TextStyleV2 textStyleV2;
        String str2;
        int i4;
        b bVar2;
        String str3;
        Drawable drawable2;
        TextStyleV2 textStyleV3;
        ObservableInt observableInt;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.discovery.splitpage.o oVar = (in.swiggy.android.discovery.splitpage.o) this.A;
        if ((63 & j2) != 0) {
            if ((j2 & 48) == 0 || oVar == null) {
                j3 = 56;
                i4 = 0;
                bVar2 = null;
                str3 = null;
            } else {
                str3 = oVar.f42584m;
                bVar2 = (b) this.C;
                if (bVar2 == null) {
                    j3 = 56;
                    bVar2 = new b(18);
                    this.C = bVar2;
                } else {
                    j3 = 56;
                }
                bVar2.b = oVar;
                i4 = oVar.f42579h;
            }
            if ((j2 & 49) == 0) {
                drawable2 = null;
            } else {
                ObservableField observableField2 = oVar != null ? oVar.o : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    drawable2 = (Drawable) observableField2.e();
                } else {
                    drawable2 = null;
                }
            }
            if ((j2 & 50) != 0) {
                ObservableField observableField3 = oVar != null ? oVar.r : null;
                j4 = 52;
                R(1, observableField3);
                textStyleV3 = observableField3 != null ? (TextStyleV2) observableField3.e() : null;
                if ((j2 & j4) == 0) {
                    str2 = null;
                } else {
                    if (oVar != null) {
                        observableField = oVar.q;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        str2 = (String) observableField.e();
                    } else {
                        str2 = null;
                    }
                }
                if ((j2 & j3) == 0) {
                    Drawable drawable3 = drawable2;
                    textStyleV2 = textStyleV3;
                    i3 = i4;
                    str = str3;
                    bVar = bVar2;
                    drawable = drawable3;
                    i2 = 0;
                } else {
                    if (oVar != null) {
                        observableInt = oVar.p;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        Drawable drawable4 = drawable2;
                        textStyleV2 = textStyleV3;
                        i3 = i4;
                        str = str3;
                        bVar = bVar2;
                        drawable = drawable4;
                    } else {
                        Drawable drawable5 = drawable2;
                        textStyleV2 = textStyleV3;
                        i3 = i4;
                        str = str3;
                        bVar = bVar2;
                        drawable = drawable5;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 52;
            }
            if ((j2 & j4) == 0) {
                str2 = null;
            } else {
                if (oVar != null) {
                    observableField = oVar.q;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j3) == 0) {
                Drawable drawable6 = drawable2;
                textStyleV2 = textStyleV3;
                i3 = i4;
                str = str3;
                bVar = bVar2;
                drawable = drawable6;
                i2 = 0;
            } else {
                if (oVar != null) {
                    observableInt = oVar.p;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    Drawable drawable7 = drawable2;
                    textStyleV2 = textStyleV3;
                    i3 = i4;
                    str = str3;
                    bVar = bVar2;
                    drawable = drawable7;
                } else {
                    Drawable drawable8 = drawable2;
                    textStyleV2 = textStyleV3;
                    i3 = i4;
                    str = str3;
                    bVar = bVar2;
                    drawable = drawable8;
                    i2 = 0;
                }
            }
        } else {
            j3 = 56;
            j4 = 52;
            i2 = 0;
            i3 = 0;
            drawable = null;
            bVar = null;
            str = null;
            textStyleV2 = null;
            str2 = null;
        }
        if ((49 & j2) != 0) {
            ((LinearLayout) this.B).setBackground(drawable);
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.l0((LinearLayout) this.B, i3);
            com.facebook.appevents.c.o0((LinearLayout) this.B, bVar);
            com.bumptech.glide.d.y0((DlsTextView) this.z, str);
        }
        if ((j2 & j4) != 0) {
            l.N((AppCompatImageView) this.x, str2, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & j3) != 0) {
            ((DlsTextView) this.z).setTextColor(i2);
        }
        if ((j2 & 50) != 0) {
            u.p((DlsTextView) this.z, textStyleV2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:70:0x0101  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    private final void d0() {
        long j2;
        long j3;
        int i2;
        boolean z;
        o7 o7Var;
        Map map;
        o7 o7Var2;
        String str;
        boolean z2;
        o7 o7Var3;
        Map map2;
        String str2;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) this.x;
        long j4 = 44;
        if ((63 & j2) != 0) {
            if ((j2 & 41) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = wVar != null ? wVar.w2 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 62) != 0) {
                in.swiggy.android.feature.featureFlags.v2.usecase.b bVar = wVar != null ? (in.swiggy.android.feature.featureFlags.v2.usecase.b) wVar.y2.getF87262a() : null;
                if ((j2 & 40) == 0 || bVar == null) {
                    j3 = 56;
                    o7Var3 = null;
                    o7Var2 = null;
                } else {
                    j3 = 56;
                    o7Var3 = (o7) this.B;
                    if (o7Var3 == null) {
                        o7Var3 = new o7(1);
                        this.B = o7Var3;
                    }
                    o7Var3.b = bVar;
                    o7Var2 = (o7) this.C;
                    if (o7Var2 == null) {
                        o7Var2 = new o7(0);
                        this.C = o7Var2;
                    }
                    o7Var2.b = bVar;
                }
                if ((j2 & 42) == 0) {
                    map2 = null;
                } else {
                    ObservableField observableField = bVar != null ? bVar.f48751l : null;
                    R(1, observableField);
                    if (observableField != null) {
                        map2 = (Map) observableField.e();
                    } else {
                        map2 = null;
                    }
                }
                if ((j2 & 44) != 0) {
                    ObservableField observableField2 = bVar != null ? bVar.f48749j : null;
                    j4 = 44;
                    R(2, observableField2);
                    str2 = observableField2 != null ? (String) observableField2.e() : null;
                    if ((j2 & j3) == 0) {
                        boolean z3 = z2;
                        map = map2;
                        z = z3;
                        str = str2;
                        o7Var = o7Var3;
                        i2 = 0;
                    } else {
                        if (bVar != null) {
                            observableInt = bVar.f48750k;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            boolean z4 = z2;
                            map = map2;
                            z = z4;
                            str = str2;
                            o7Var = o7Var3;
                        } else {
                            boolean z5 = z2;
                            map = map2;
                            z = z5;
                            str = str2;
                            o7Var = o7Var3;
                            i2 = 0;
                        }
                    }
                } else {
                    j4 = 44;
                }
                if ((j2 & j3) == 0) {
                    boolean z6 = z2;
                    map = map2;
                    z = z6;
                    str = str2;
                    o7Var = o7Var3;
                    i2 = 0;
                } else {
                    if (bVar != null) {
                        observableInt = bVar.f48750k;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        boolean z7 = z2;
                        map = map2;
                        z = z7;
                        str = str2;
                        o7Var = o7Var3;
                    } else {
                        boolean z8 = z2;
                        map = map2;
                        z = z8;
                        str = str2;
                        o7Var = o7Var3;
                        i2 = 0;
                    }
                }
            } else {
                j3 = 56;
                z = z2;
                i2 = 0;
            }
            if ((j2 & 40) != 0) {
                com.facebook.appevents.c.o0((FrameLayout) this.z, o7Var);
                com.facebook.appevents.c.o0((DLSLottieAnimationView) this.A, o7Var2);
            }
            if ((j2 & 41) != 0) {
                com.facebook.appevents.c.z0((FrameLayout) this.z, z);
            }
            if ((j2 & j3) != 0) {
                com.facebook.appevents.c.k0((DLSLottieAnimationView) this.A, i2);
            }
            if ((j2 & 42) != 0) {
                u.x((DLSLottieAnimationView) this.A, map);
            }
            if ((j2 & j4) != 0) {
                u.v((DLSLottieAnimationView) this.A, str, 0, 0, null, null, null, null, null, null, null, null);
            }
        }
        j3 = 56;
        i2 = 0;
        z = false;
        o7Var = null;
        map = null;
        o7Var2 = null;
        str = null;
        if ((j2 & 40) != 0) {
            com.facebook.appevents.c.o0((FrameLayout) this.z, o7Var);
            com.facebook.appevents.c.o0((DLSLottieAnimationView) this.A, o7Var2);
        }
        if ((j2 & 41) != 0) {
            com.facebook.appevents.c.z0((FrameLayout) this.z, z);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.k0((DLSLottieAnimationView) this.A, i2);
        }
        if ((j2 & 42) != 0) {
            u.x((DLSLottieAnimationView) this.A, map);
        }
        if ((j2 & j4) != 0) {
            u.v((DLSLottieAnimationView) this.A, str, 0, 0, null, null, null, null, null, null, null, null);
        }
    }

    private final void e0() {
        long j2;
        long j3;
        boolean z;
        ThemeType themeType;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        a0 a0Var = (a0) this.B;
        boolean z2 = false;
        Function0 function0 = null;
        themeType = null;
        ThemeType themeType2 = null;
        if ((15 & j2) != 0) {
            Function0 function1 = ((j2 & 12) == 0 || a0Var == null) ? null : a0Var.f40882a;
            if ((j2 & 13) != 0) {
                ObservableBoolean observableBoolean = a0Var != null ? a0Var.b : null;
                R(0, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                z = !z2;
            } else {
                z = false;
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField = a0Var != null ? a0Var.f40883c : null;
                j3 = 0;
                R(1, observableField);
                if (observableField != null) {
                    themeType2 = (ThemeType) observableField.e();
                }
            } else {
                j3 = 0;
            }
            themeType = themeType2;
            function0 = function1;
        } else {
            j3 = 0;
            z = false;
            themeType = null;
        }
        if ((j2 & 13) != j3) {
            com.google.android.gms.common.wrappers.b.e((DlsCkProgressWheel) this.C, z2);
            com.google.android.gms.common.wrappers.b.e((ImageView) this.z, z);
            com.google.android.gms.common.wrappers.b.e((DlsTextView) this.A, z);
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0((RelativeLayout) this.x, function0);
        }
        if ((j2 & 14) != j3) {
            com.facebook.appevents.cloudbridge.c.b0((DlsTextView) this.A, themeType);
        }
    }

    private final void f0() {
        long j2;
        Function0 function0;
        boolean z;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.orderdetails.viewmodels.z zVar = (in.swiggy.android.dash.orderdetails.viewmodels.z) this.A;
        long j3 = 7 & j2;
        String str = null;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = zVar != null ? zVar.f40932c : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            z = !z2;
            if ((j2 & 6) == 0 || zVar == null) {
                function0 = null;
            } else {
                str = zVar.f40931a;
                function0 = zVar.b;
            }
        } else {
            function0 = null;
            z = false;
        }
        if (j3 != 0) {
            com.google.android.gms.common.wrappers.b.e((LinearLayout) this.B, z2);
            com.google.android.gms.common.wrappers.b.e((DlsCkProgressWheel) this.C, z);
        }
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, str);
            com.facebook.appevents.c.o0((DlsTextView) this.z, function0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    private final void i0() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        String str;
        q qVar;
        int i4;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.h hVar = (in.swiggy.android.dash.timeline.list.viewModel.component.h) this.x;
        int i5 = 0;
        if ((31 & j2) != 0) {
            j3 = 0;
            if ((j2 & 24) == 0) {
                qVar = null;
            } else {
                Function0 function0 = hVar != null ? hVar.f41050i : null;
                if (function0 != null) {
                    qVar = (q) this.C;
                    if (qVar == null) {
                        qVar = new q(2);
                        this.C = qVar;
                    }
                    qVar.b = function0;
                } else {
                    qVar = null;
                }
            }
            if ((j2 & 25) == 0) {
                str = null;
            } else {
                ObservableField observableField = hVar != null ? hVar.f41046e : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 26) != 0) {
                j4 = 28;
                ObservableInt observableInt2 = hVar != null ? hVar.f41049h : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                }
                if ((j2 & j4) != 0) {
                    if (hVar != null) {
                        i4 = hVar.f41048g;
                        observableInt = hVar.f41047f;
                    } else {
                        i4 = 0;
                        observableInt = null;
                    }
                    R(2, observableInt);
                    i2 = observableInt != null ? observableInt.b : 0;
                    i5 = i4;
                } else {
                    i2 = 0;
                }
            } else {
                j4 = 28;
            }
            i3 = 0;
            if ((j2 & j4) != 0) {
                if (hVar != null) {
                    i4 = hVar.f41048g;
                    observableInt = hVar.f41047f;
                } else {
                    i4 = 0;
                    observableInt = null;
                }
                R(2, observableInt);
                i2 = observableInt != null ? observableInt.b : 0;
                i5 = i4;
            } else {
                i2 = 0;
            }
        } else {
            j3 = 0;
            j4 = 28;
            i2 = 0;
            i3 = 0;
            str = null;
            qVar = null;
        }
        if ((j2 & j4) != j3) {
            androidx.camera.core.impl.utils.executor.i.Y((ConstraintLayout) this.z, i5, i2);
        }
        if ((j2 & 26) != j3) {
            com.facebook.appevents.c.k0((ImageView) this.A, i3);
        }
        if ((j2 & 25) != j3) {
            androidx.camera.core.impl.utils.executor.i.H((ImageView) this.A, str);
        }
        if ((j2 & 24) != j3) {
            com.facebook.appevents.c.o0((ImageView) this.B, qVar);
        }
    }

    private final void j0() {
        long j2;
        h1 h1Var;
        String str;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.feedback.viewmodels.a aVar = (in.swiggy.android.dash.feedback.viewmodels.a) this.A;
        long j3 = j2 & 7;
        int iN = 0;
        String str2 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || aVar == null) {
                h1Var = null;
                str = null;
            } else {
                h1Var = (h1) this.C;
                if (h1Var == null) {
                    h1Var = new h1(1);
                    this.C = h1Var;
                }
                h1Var.b = aVar;
                str = aVar.b;
            }
            ObservableBoolean observableBoolean = aVar != null ? aVar.f40803c : null;
            R(0, observableBoolean);
            boolean z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 |= z ? 16L : 8L;
            }
            iN = z.n((IconTextView) this.x, z ? in.swiggy.dls.componentkit.d.rating_fill_color : in.swiggy.android.commonsui.ui.f.blackGrape40);
            str2 = str;
        } else {
            h1Var = null;
        }
        if ((7 & j2) != 0) {
            ((IconTextView) this.x).setTextColor(iN);
        }
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.z, str2);
            com.facebook.appevents.c.o0((RelativeLayout) this.B, h1Var);
        }
    }

    private final void l0() {
        long j2;
        ObservableArrayList observableArrayList;
        String str;
        String subtitle;
        in.swiggy.android.dash.tracking.m mVar;
        in.swiggy.android.dash.tracking.cards.viewmodels.i iVar;
        String title;
        MediaCollectionCard mediaCollectionCard;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        j jVar = (j) this.C;
        long j3 = 7 & j2;
        if (j3 != 0) {
            if ((j2 & 6) != 0) {
                if (jVar != null) {
                    str = jVar.f41254l;
                    mediaCollectionCard = jVar.f41247e;
                    mVar = jVar.q;
                    iVar = jVar.n;
                } else {
                    str = null;
                    mediaCollectionCard = null;
                    mVar = null;
                    iVar = null;
                }
                if (mediaCollectionCard != null) {
                    title = mediaCollectionCard.getTitle();
                    subtitle = mediaCollectionCard.getSubtitle();
                } else {
                    subtitle = null;
                    title = null;
                }
            } else {
                str = null;
                subtitle = null;
                mVar = null;
                iVar = null;
                title = null;
            }
            observableArrayList = jVar != null ? jVar.f41255m : null;
            T(0, observableArrayList);
        } else {
            observableArrayList = null;
            str = null;
            subtitle = null;
            mVar = null;
            iVar = null;
            title = null;
        }
        long j4 = j2 & 4;
        HashMap map = j4 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40775k.getF87262a() : null;
        if ((j2 & 6) != 0) {
            l.K((ImageView) this.x, str, BucketKey$BucketKeyValue.PASSIVE);
            in.swiggy.android.commonsui.bindingadapters.g.o0((RecyclerView) this.z, iVar);
            RecyclerView recyclerView = (RecyclerView) this.z;
            recyclerView.getClass();
            mVar.getClass();
            recyclerView.l(new androidx.recyclerview.widget.u(mVar, 3));
            com.bumptech.glide.d.y0((DlsTextView) this.A, subtitle);
            com.bumptech.glide.d.y0((DlsTextView) this.B, title);
        }
        if (j4 != 0) {
            androidx.camera.core.impl.utils.executor.i.W((RecyclerView) this.z, map);
            androidx.camera.core.impl.utils.executor.i.d0((RecyclerView) this.z, false);
        }
        if (j3 != 0) {
            androidx.camera.core.impl.utils.executor.i.c0((RecyclerView) this.z, observableArrayList);
        }
    }

    private final void m0() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        SpannableString spannableString;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z4;
        String str;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        n nVar = (n) this.B;
        long j4 = 7 & j2;
        long j5 = 6;
        boolean z5 = false;
        String str2 = null;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || nVar == null) {
                z = false;
                z2 = false;
                z4 = false;
                z3 = false;
                spannableString = null;
                spannableString2 = null;
                spannableString3 = null;
                str = null;
            } else {
                spannableString3 = nVar.f40902g;
                z4 = nVar.f40901f;
                str = nVar.f40899d;
                z3 = nVar.f40905j;
                spannableString = nVar.f40900e;
                z = nVar.f40903h;
                z2 = nVar.f40904i;
                spannableString2 = nVar.f40898c;
            }
            ObservableFloat observableFloat = nVar != null ? nVar.f40906k : null;
            R(0, observableFloat);
            if (observableFloat != null) {
                f2 = observableFloat.b;
            }
            z5 = z4;
            str2 = str;
        } else {
            j3 = 0;
            j5 = 6;
            z = false;
            z2 = false;
            z3 = false;
            spannableString = null;
            spannableString2 = null;
            spannableString3 = null;
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0((DlsTextView) this.C, str2);
            com.google.android.gms.common.wrappers.b.e((DlsTextView) this.C, z5);
            com.bumptech.glide.d.y0((DlsTextView) this.x, spannableString2);
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.x, z3);
            com.bumptech.glide.d.y0((DlsTextView) this.z, spannableString3);
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.z, z);
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.A, z2);
            com.bumptech.glide.d.y0((DlsTextView) this.A, spannableString);
        }
        if (j4 != 0) {
            m.f0((DlsTextView) this.z, f2);
        }
    }

    private final void n0() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        if ((2 & j2) != 0) {
            in.swiggy.android.mvvm.bindingadapters.d.d((DlsIcon) this.x, Icon.GENERIC_DELETE_FILLED_24_DP);
            com.bumptech.glide.d.y0((DlsTextView) this.A, "Proceed to delete this address?");
            com.bumptech.glide.d.y0((NormalButton) this.B, "No, skip for now");
            ((NormalButton) this.B).setButtonType(ButtonType.Secondary);
            com.bumptech.glide.d.y0((NormalButton) this.C, "Yes, delete");
            ((NormalButton) this.C).setButtonType(ButtonType.Primary);
        }
        if ((j2 & 3) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.z, null);
            com.facebook.appevents.c.o0((NormalButton) this.B, null);
            com.facebook.appevents.c.o0((NormalButton) this.C, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:61:0x010e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:78:0x0180  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    private final void p0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        in.swiggy.android.feature.search.facets.q qVar;
        in.swiggy.android.listingkit.model.a aVar;
        Font font;
        boolean z;
        boolean z2;
        int iIntValue;
        int iIntValue2;
        boolean z3;
        boolean z4;
        String str2;
        String str3;
        long j7;
        String str4;
        AppCompatImageView appCompatImageView;
        int i2;
        ConstraintLayout constraintLayout;
        boolean z5;
        String strI;
        String strP;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        s sVar = (s) this.C;
        String str5 = null;
        if ((15 & j2) != 0) {
            long j8 = j2 & 12;
            j3 = 14;
            if (j8 != 0) {
                if (sVar != null) {
                    str = sVar.f50359h;
                    qVar = new in.swiggy.android.feature.search.facets.q(sVar, 0);
                    j4 = 13;
                    aVar = (in.swiggy.android.listingkit.model.a) sVar.r.getF87262a();
                    z5 = sVar.f50360i;
                    j5 = 16;
                    iIntValue = ((Number) sVar.p.getF87262a()).intValue();
                    iIntValue2 = ((Number) sVar.q.getF87262a()).intValue();
                    j6 = 32;
                    boolean z6 = sVar.f50360i;
                    e eVar = sVar.f50353a;
                    z3 = !z6 ? (strI = eVar.i()) == null || StringsKt.T(strI) : (strP = eVar.p()) == null || strP.length() == 0;
                    font = sVar.o;
                } else {
                    j4 = 13;
                    j5 = 16;
                    j6 = 32;
                    z5 = false;
                    iIntValue = 0;
                    iIntValue2 = 0;
                    z3 = false;
                    str = null;
                    qVar = null;
                    aVar = null;
                    font = null;
                }
                if (j8 != 0) {
                    j2 = z5 ? j2 | j6 : j2 | j5;
                }
            } else {
                j4 = 13;
                j5 = 16;
                j6 = 32;
                z5 = false;
                iIntValue = 0;
                iIntValue2 = 0;
                z3 = false;
                str = null;
                qVar = null;
                aVar = null;
                font = null;
            }
            if ((j2 & j4) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = sVar != null ? sVar.f50361j : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableBoolean observableBoolean2 = sVar != null ? sVar.f50362k : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z4 = observableBoolean2.b;
                    z = z5;
                }
                if ((j2 & j5) != 0 || sVar == null) {
                    str2 = null;
                } else {
                    str2 = (String) sVar.f50364m.getF87262a();
                }
                if ((j2 & j6) != 0 || sVar == null) {
                    str3 = null;
                } else {
                    str3 = (String) sVar.n.getF87262a();
                }
                j7 = 12 & j2;
                if (j7 != 0) {
                    if (z) {
                        str5 = str3;
                    } else {
                        str5 = str2;
                    }
                }
                str4 = str5;
                if ((j2 & j3) != 0) {
                    constraintLayout = (ConstraintLayout) this.x;
                    constraintLayout.getClass();
                    if (z4) {
                        constraintLayout.callOnClick();
                    }
                }
                if (j7 != 0) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) this.x;
                    constraintLayout2.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(11, qVar, constraintLayout2));
                    w.s((ConstraintLayout) this.x, aVar);
                    com.facebook.appevents.c.z0((AppCompatImageView) this.z, z3);
                    l.K((AppCompatImageView) this.z, str4, BucketKey$BucketKeyValue.PASSIVE);
                    com.bumptech.glide.d.y0((SwiggyTextView) this.B, str);
                    androidx.compose.foundation.text.contextmenu.internal.z.Q((SwiggyTextView) this.B, font);
                    ((SwiggyTextView) this.B).setTextColor(iIntValue);
                    i2 = z.p;
                    if (i2 >= 21) {
                        ((AppCompatImageView) this.A).setImageTintList(ColorStateList.valueOf(iIntValue2));
                    }
                    if (i2 >= 4) {
                        ((SwiggyTextView) this.B).setContentDescription(str);
                    }
                }
                if ((j2 & j4) != 0) {
                    appCompatImageView = (AppCompatImageView) this.A;
                    appCompatImageView.animate().cancel();
                    if (z2) {
                        RotateAnimation rotateAnimation = new RotateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
                        rotateAnimation.setDuration(350L);
                        rotateAnimation.setFillAfter(true);
                        rotateAnimation.setInterpolator(new DecelerateInterpolator());
                        appCompatImageView.startAnimation(rotateAnimation);
                        return;
                    }
                    RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                    rotateAnimation2.setDuration(350L);
                    rotateAnimation2.setFillAfter(true);
                    rotateAnimation2.setInterpolator(new DecelerateInterpolator());
                    appCompatImageView.startAnimation(rotateAnimation2);
                }
            }
            z = z5;
        } else {
            j3 = 14;
            j4 = 13;
            j5 = 16;
            j6 = 32;
            str = null;
            qVar = null;
            aVar = null;
            font = null;
            z = false;
            z2 = false;
            iIntValue = 0;
            iIntValue2 = 0;
            z3 = false;
        }
        z4 = false;
        if ((j2 & j5) != 0) {
            str2 = null;
        } else {
            str2 = null;
        }
        if ((j2 & j6) != 0) {
            str3 = null;
        } else {
            str3 = null;
        }
        j7 = 12 & j2;
        if (j7 != 0) {
            if (z) {
                str5 = str3;
            } else {
                str5 = str2;
            }
        }
        str4 = str5;
        if ((j2 & j3) != 0) {
            constraintLayout = (ConstraintLayout) this.x;
            constraintLayout.getClass();
            if (z4) {
                constraintLayout.callOnClick();
            }
        }
        if (j7 != 0) {
            ConstraintLayout constraintLayout3 = (ConstraintLayout) this.x;
            constraintLayout3.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(11, qVar, constraintLayout3));
            w.s((ConstraintLayout) this.x, aVar);
            com.facebook.appevents.c.z0((AppCompatImageView) this.z, z3);
            l.K((AppCompatImageView) this.z, str4, BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0((SwiggyTextView) this.B, str);
            androidx.compose.foundation.text.contextmenu.internal.z.Q((SwiggyTextView) this.B, font);
            ((SwiggyTextView) this.B).setTextColor(iIntValue);
            i2 = z.p;
            if (i2 >= 21) {
                ((AppCompatImageView) this.A).setImageTintList(ColorStateList.valueOf(iIntValue2));
            }
            if (i2 >= 4) {
                ((SwiggyTextView) this.B).setContentDescription(str);
            }
        }
        if ((j2 & j4) != 0) {
            appCompatImageView = (AppCompatImageView) this.A;
            appCompatImageView.animate().cancel();
            if (z2) {
                RotateAnimation rotateAnimation3 = new RotateAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation3.setDuration(350L);
                rotateAnimation3.setFillAfter(true);
                rotateAnimation3.setInterpolator(new DecelerateInterpolator());
                appCompatImageView.startAnimation(rotateAnimation3);
                return;
            }
            RotateAnimation rotateAnimation4 = new RotateAnimation(180.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation4.setDuration(350L);
            rotateAnimation4.setFillAfter(true);
            rotateAnimation4.setInterpolator(new DecelerateInterpolator());
            appCompatImageView.startAnimation(rotateAnimation4);
        }
    }

    private final void q0() {
        long j2;
        int iIntValue;
        String str;
        in.swiggy.android.listingkit.model.a aVar;
        Font font;
        String str2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.search.facets.m mVar = (in.swiggy.android.feature.search.facets.m) this.C;
        long j3 = j2 & 3;
        if (j3 == 0 || mVar == null) {
            iIntValue = 0;
            str = null;
            aVar = null;
            font = null;
            str2 = null;
            z = false;
            z2 = false;
        } else {
            str = mVar.f50320c;
            aVar = (in.swiggy.android.listingkit.model.a) mVar.f50326i.getF87262a();
            iIntValue = ((Number) mVar.f50325h.getF87262a()).intValue();
            z2 = mVar.f50323f;
            font = mVar.f50324g;
            str2 = mVar.f50321d;
            z = mVar.f50322e;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.x, z2);
            w.s((ConstraintLayout) this.z, aVar);
            com.facebook.appevents.c.z0((DlsTextView) this.A, z);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
            com.bumptech.glide.d.y0((TextView) this.B, str);
            androidx.compose.foundation.text.contextmenu.internal.z.Q((TextView) this.B, font);
            ((TextView) this.B).setTextColor(iIntValue);
            if (z.p >= 4) {
                ((TextView) this.B).setContentDescription(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    private final void t0() {
        long j2;
        long j3;
        ObservableArrayList observableArrayList;
        boolean z;
        String str;
        int iF;
        ThemeType themeType;
        boolean z2;
        ObservableArrayList observableArrayList2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.search.presearchquery.d dVar = (in.swiggy.android.feature.search.presearchquery.d) this.C;
        long j4 = 50 & j2;
        HashMap mapB = j4 != 0 ? in.swiggy.android.commonapp.a.b() : null;
        if ((63 & j2) != 0) {
            if ((j2 & 48) == 0 || dVar == null) {
                str = null;
                themeType = null;
            } else {
                str = dVar.t;
                themeType = dVar.f50482m;
            }
            if ((j2 & 49) != 0) {
                ObservableField observableField = dVar != null ? dVar.u : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if (j4 != 0) {
                observableArrayList2 = dVar != null ? dVar.s : null;
                j3 = 56;
                T(1, observableArrayList2);
            } else {
                j3 = 56;
                observableArrayList2 = null;
            }
            if ((j2 & 52) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = dVar != null ? dVar.r : null;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j3) == 0) {
                observableArrayList = observableArrayList2;
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = dVar != null ? dVar.w : null;
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    ObservableArrayList observableArrayList3 = observableArrayList2;
                    z = observableBoolean2.b;
                    observableArrayList = observableArrayList3;
                } else {
                    observableArrayList = observableArrayList2;
                    z = false;
                }
            }
        } else {
            j3 = 56;
            observableArrayList = null;
            z = false;
            str = null;
            iF = 0;
            themeType = null;
            z2 = false;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((View) this.x, z);
        }
        if ((49 & j2) != 0) {
            FlowLayout flowLayout = (FlowLayout) this.z;
            flowLayout.getClass();
            flowLayout.setMaxLines(iF);
        }
        if (j4 != 0) {
            in.swiggy.android.menu.adapter.h.a((FlowLayout) this.z, mapB, observableArrayList);
        }
        if ((j2 & 52) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.m0((ConstraintLayout) this.A, z2);
        }
        if ((j2 & 48) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.B, str);
            com.facebook.appevents.cloudbridge.c.b0((DlsTextView) this.B, themeType);
        }
    }

    private final void v0() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        if ((j2 & 3) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.x, false);
            androidx.compose.foundation.text.contextmenu.internal.z.P((AppCompatImageView) this.x, null, 0);
            com.facebook.appevents.c.z0((LinearLayout) this.z, false);
            androidx.compose.foundation.text.contextmenu.internal.z.Q((AppCompatTextView) this.A, null);
            com.bumptech.glide.d.y0((AppCompatTextView) this.A, null);
            ((AppCompatTextView) this.A).setTextColor(0);
            ((AppCompatTextView) this.A).setTextSize(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            com.facebook.appevents.c.z0((AppCompatTextView) this.A, false);
            androidx.compose.foundation.text.contextmenu.internal.z.Q((AppCompatTextView) this.B, null);
            com.bumptech.glide.d.y0((AppCompatTextView) this.B, null);
            ((AppCompatTextView) this.B).setTextColor(0);
            ((AppCompatTextView) this.B).setTextSize(0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            com.facebook.appevents.c.z0((AppCompatTextView) this.B, false);
            com.facebook.appevents.c.z0((RelativeLayout) this.C, false);
            ((RelativeLayout) this.C).getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    private final void w0() throws Throwable {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVarA;
        boolean z6;
        long j5;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) this.x;
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = null;
        boolean z7 = false;
        if ((31 & j2) != 0) {
            long j6 = j2 & 24;
            if (j6 != 0) {
                z5 = dVar != null;
                if (j6 != 0) {
                    j2 |= z5 ? 1280L : 640L;
                }
                if (dVar != null) {
                    eVarA = dVar.a();
                }
                j5 = j2 & 25;
                j4 = 28;
                if (j5 != 0) {
                    if (dVar != null) {
                        z2 = dVar.f46818d;
                    } else {
                        z2 = false;
                    }
                    z3 = !z2;
                    if (j5 != 0) {
                        if (z2) {
                            j2 |= 32;
                        } else {
                            j2 |= 64;
                        }
                    }
                } else {
                    z2 = false;
                    z3 = false;
                }
                j3 = 26;
                if ((j2 & 26) == 0) {
                    z = false;
                } else {
                    if (dVar != null) {
                        observableBoolean2 = dVar.v;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z = observableBoolean2.b;
                    } else {
                        z = false;
                    }
                }
                if ((j2 & 28) == 0) {
                    z4 = false;
                } else {
                    if (dVar != null) {
                        observableBoolean = dVar.w;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                }
            } else {
                z5 = false;
            }
            eVarA = null;
            j5 = j2 & 25;
            j4 = 28;
            if (j5 != 0) {
                if (dVar != null) {
                    z2 = dVar.f46818d;
                } else {
                    z2 = false;
                }
                z3 = !z2;
                if (j5 != 0) {
                    if (z2) {
                        j2 |= 64;
                    } else {
                        j2 |= 32;
                    }
                }
            } else {
                z2 = false;
                z3 = false;
            }
            j3 = 26;
            if ((j2 & 26) == 0) {
                z = false;
            } else {
                if (dVar != null) {
                    observableBoolean2 = dVar.v;
                } else {
                    observableBoolean2 = null;
                }
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 28) == 0) {
                z4 = false;
            } else {
                if (dVar != null) {
                    observableBoolean = dVar.w;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
            }
        } else {
            j3 = 26;
            j4 = 28;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            eVarA = null;
        }
        if ((j2 & 64) == 0) {
            z6 = false;
        } else {
            ObservableBoolean observableBoolean3 = dVar != null ? dVar.x : null;
            R(0, observableBoolean3);
            if (observableBoolean3 != null) {
                z6 = observableBoolean3.b;
            } else {
                z6 = false;
            }
        }
        long j7 = j2 & 24;
        if (j7 != 0) {
            if (!z5) {
                z2 = false;
            }
            if (z5) {
                eVar = eVarA;
            }
        } else {
            z2 = false;
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = eVar;
        long j8 = j2 & 25;
        if (j8 != 0 && z3) {
            z7 = z6;
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0((DigitalMenuOfferPanelV3) this.z, z2);
            ((DigitalMenuOfferPanelV3) this.z).setDataModel(eVar2);
            ((OfferPanelV3) this.A).setDataModel(eVarA);
            ((OfferPanelV2) this.B).setDataModel(eVarA);
            ((OfferPanelV1) this.C).setDataModel(eVarA);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0((OfferPanelV3) this.A, z7);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0((OfferPanelV2) this.B, z4);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((OfferPanelV1) this.C, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    private final void x0() {
        long j2;
        long j3;
        boolean z;
        int iF;
        int i2;
        boolean z2;
        int i3;
        String str;
        com.google.android.material.snackbar.e eVar;
        Drawable drawable;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.view.filtergroup.q qVar = (in.swiggy.android.view.filtergroup.q) this.C;
        long j4 = 12;
        long j5 = 32;
        if ((15 & j2) != 0) {
            long j6 = j2 & 13;
            if (j6 != 0) {
                if (qVar != null) {
                    observableField = qVar.b;
                    j3 = 14;
                    i2 = qVar.f68252e;
                } else {
                    j3 = 14;
                    i2 = 0;
                    observableField = null;
                }
                R(0, observableField);
                Integer num = observableField != null ? (Integer) observableField.e() : null;
                z2 = i2 == 0;
                if (j6 != 0) {
                    j2 = z2 ? j2 | 32 : j2 | 16;
                }
                iF = z.F(num);
            } else {
                j3 = 14;
                iF = 0;
                i2 = 0;
                z2 = false;
            }
            if ((j2 & 12) == 0 || qVar == null) {
                i3 = 0;
                str = null;
                eVar = null;
                drawable = null;
            } else {
                str = qVar.f68249a;
                eVar = qVar.f68250c;
                drawable = qVar.f68254g;
                i3 = qVar.f68253f;
            }
            if ((j2 & j3) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = qVar != null ? qVar.f68251d : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
        } else {
            j4 = 12;
            j5 = 32;
            j3 = 14;
            z = false;
            iF = 0;
            i2 = 0;
            z2 = false;
            i3 = 0;
            str = null;
            eVar = null;
            drawable = null;
        }
        boolean z3 = (j2 & j5) != 0 && iF == 1;
        long j7 = j2 & 13;
        if (j7 == 0 || !z2) {
            z3 = false;
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.z, z3);
            com.facebook.appevents.c.z0((View) this.x, z3);
            SwiggyVegToggle swiggyVegToggle = (SwiggyVegToggle) this.B;
            WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
            swiggyVegToggle.getClass();
            swiggyVegToggle.setState(iF);
        }
        if ((j2 & j4) != 0) {
            m.c0(i3, (ConstraintLayout) this.A);
            ((ConstraintLayout) this.A).setBackground(drawable);
            SwiggyVegToggle swiggyVegToggle2 = (SwiggyVegToggle) this.B;
            WeakHashMap weakHashMap2 = in.swiggy.android.g.f51602a;
            swiggyVegToggle2.getClass();
            swiggyVegToggle2.setStateChangeListener(eVar);
            ((SwiggyVegToggle) this.B).setType(i2);
            if (z.p >= 4) {
                ((ConstraintLayout) this.A).setContentDescription(str);
            }
        }
        if ((j2 & j3) != 0) {
            SwiggyVegToggle swiggyVegToggle3 = (SwiggyVegToggle) this.B;
            WeakHashMap weakHashMap3 = in.swiggy.android.g.f51602a;
            swiggyVegToggle3.getClass();
            if (z) {
                swiggyVegToggle3.f68186j = false;
                swiggyVegToggle3.onClick(swiggyVegToggle3);
            }
        }
    }

    private final void y0() {
        long j2;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        int i2;
        int i3;
        String str;
        int iIntValue;
        boolean zBooleanValue;
        boolean z;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.c cVar = (in.swiggy.android.imPdp.viewmodels.c) this.B;
        long j3 = j2 & 3;
        String str2 = null;
        int i4 = 0;
        if (j3 != 0) {
            if (cVar != null) {
                iIntValue = ((Number) cVar.s.getF87262a()).intValue();
                gVar = (in.swiggy.android.dls.imageloading.g) cVar.w.getF87262a();
                hVar = (in.swiggy.android.dls.imageloading.h) cVar.r.getF87262a();
                zBooleanValue = ((Boolean) cVar.x.getF87262a()).booleanValue();
                z = cVar.f52845l;
                str = cVar.f52837d;
            } else {
                str = null;
                gVar = null;
                hVar = null;
                iIntValue = 0;
                zBooleanValue = false;
                z = false;
            }
            if (j3 != 0) {
                j2 |= zBooleanValue ? 32L : 16L;
            }
            if ((j2 & 3) != 0) {
                j2 |= z ? 8L : 4L;
            }
            int i5 = zBooleanValue ? 0 : 4;
            i3 = iIntValue;
            str2 = str;
            i2 = z ? 4 : 0;
            i4 = i5;
        } else {
            gVar = null;
            hVar = null;
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & 3) != 0) {
            m.d((View) this.x, i4);
            m.d((MaterialCardView) this.z, i2);
            m.l0((AppCompatImageView) this.C, i3);
            androidx.transition.o.B((AppCompatImageView) this.C, str2, hVar, gVar);
            m.d((DlsTextView) this.A, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    private final void z0() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        in.swiggy.dls.im.componentkit.items.offerPanel.a aVar;
        boolean z3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.offerpanel.g gVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.g) this.A;
        in.swiggy.dls.im.componentkit.items.offerPanel.a aVar2 = null;
        boolean z4 = false;
        if ((31 & j2) != 0) {
            if ((j2 & 25) == 0) {
                aVar = null;
            } else {
                ObservableField observableField = gVar != null ? gVar.f54805l : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.dls.im.componentkit.items.offerPanel.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            j3 = 0;
            if ((j2 & 26) != 0) {
                ObservableBoolean observableBoolean = gVar != null ? gVar.f54806m : null;
                R(1, observableBoolean);
                z3 = observableBoolean != null ? observableBoolean.b : false;
                z2 = !z3;
            } else {
                z3 = false;
                z2 = false;
            }
            if ((j2 & 28) != 0) {
                ObservableBoolean observableBoolean2 = gVar != null ? gVar.n : null;
                R(2, observableBoolean2);
                z4 = !(observableBoolean2 != null ? observableBoolean2.b : false);
            }
            aVar2 = aVar;
            z = z4;
            z4 = z3;
        } else {
            j3 = 0;
            z = false;
            z2 = false;
        }
        if ((j2 & 26) != j3) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.B;
            constraintLayout.getClass();
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = z4 ? -1 : -2;
            constraintLayout.setLayoutParams(layoutParams);
            com.facebook.appevents.c.z0((OfferPanelFullWidthItemComponent) this.C, z4);
            com.facebook.appevents.c.z0((OfferPanelItemComponent) this.z, z2);
        }
        if ((j2 & 28) != j3) {
            com.facebook.appevents.c.z0((View) this.x, z);
        }
        if ((j2 & 25) != j3) {
            ((OfferPanelFullWidthItemComponent) this.C).setDataModel(aVar2);
            ((OfferPanelItemComponent) this.z).setDataModel(aVar2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 3:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 8:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 256;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 32;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 6:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 32;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 8:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 9:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 12:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 13:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 14:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 15:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 16:
                return false;
            case 17:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 18:
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 20:
                return false;
            case 21:
                return J0(i2, i3, obj);
            case 22:
                return K0(i2, i3, obj);
            case 23:
                return false;
            case 24:
                return L0(i2, i3, obj);
            case 25:
                return false;
            case 26:
                return false;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return false;
            case 28:
                return M0(i2, i3, obj);
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.y |= 32;
                            break;
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (70 == i2) {
                    this.C = (Drawable) obj;
                    synchronized (this) {
                        this.y |= 1;
                        break;
                    }
                    c(70);
                    C();
                    return true;
                }
                if (71 == i2) {
                    this.B = (Integer) obj;
                    synchronized (this) {
                        this.y |= 2;
                        break;
                    }
                    c(71);
                    C();
                    return true;
                }
                if (73 == i2) {
                    this.A = (Integer) obj;
                    synchronized (this) {
                        this.y |= 4;
                        break;
                    }
                    c(73);
                    C();
                    return true;
                }
                if (72 != i2) {
                    return false;
                }
                this.z = (Integer) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(72);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.widget.inlineFilters.viewmodels.a) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.feature.filters.viewmodel.d dVar = (in.swiggy.android.feature.filters.viewmodel.d) obj;
                R(3, dVar);
                this.C = dVar;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.locationhalfcard.viewmodels.b) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.mvvm.viewmodels.account.b bVar = (in.swiggy.android.mvvm.viewmodels.account.b) obj;
                R(5, bVar);
                this.C = bVar;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.widgetviewmodels.search.presearchquery.b) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.feature.search.presearchquery.h) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.widgetviewmodels.search.presearchquery.d) obj;
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.discovery.splitpage.o) obj;
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
                R(3, wVar);
                this.x = wVar;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.B = (a0) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dash.orderdetails.viewmodels.z) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.dash.timeline.list.viewModel.component.h) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dash.feedback.viewmodels.a) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.C = (j) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.B = (n) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.C = (s) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.feature.search.facets.m) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.feature.search.presearchquery.d) obj;
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.y |= 1;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.view.filtergroup.q) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.imPdp.viewmodels.c) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.instamart_widgets.pdp.offerpanel.g) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.instamart_widgets.inlinebanner.d) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 26:
                if (114 != i2) {
                    return false;
                }
                this.B = (o) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(Ed448PrivateKeyParameters.SIGNATURE_SIZE);
                C();
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.itemcollection.quicks.datamodel.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 28:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.menu.tabsection.a) obj;
                synchronized (this) {
                    this.y |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.menu.category.m) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public Unit a() {
        String screenName;
        GridItemOrdering itemOrdering;
        in.swiggy.android.instamart_widgets.inlinebanner.d dVar = (in.swiggy.android.instamart_widgets.inlinebanner.d) this.A;
        if (dVar != null) {
            in.swiggy.android.tejas.im.inlinebanner.data.a aVar = dVar.z;
            CTA cta = (CTA) dVar.I.getF87262a();
            if (cta != null) {
                dagger.a aVar2 = dVar.q;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                k kVar = (k) aVar2.get();
                String type = cta.getType();
                if (StringsKt.T(type)) {
                    type = "deeplink";
                }
                String link = cta.getLink();
                HashMap mapE = p0.e(new Pair("oos_similar_items", "T"));
                in.swiggy.android.instamart_widgets.inlinebanner.b bVarM = dVar.S3().m();
                if (bVarM != null) {
                    mapE.put("parent_item_id", bVarM.f54631a);
                }
                dagger.a aVar3 = dVar.s;
                if (aVar3 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
                if (strF != null) {
                    mapE.put("storeId", strF);
                }
                mapE.put("IM", "IM");
                AnalyticsData analyticsData = dVar.f54642h;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "";
                }
                mapE.put("screen_name", screenName);
                Function0 function0 = dVar.f54643i;
                kVar.h(type, link, function0 != null ? (ArrayList) function0.invoke() : null, mapE);
                AnalyticsData analytics = cta.getAnalytics();
                if (analytics != null) {
                    Map<String, String> extraData = analytics.getExtraData();
                    LinkedHashMap linkedHashMap = extraData != null ? new LinkedHashMap(extraData) : new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = dVar.U;
                    BusinessLine businessLine = dVar.f54639e;
                    int i2 = ((Boolean) dVar.E.getF87262a()).booleanValue() ? 0 : dVar.f54646l + 1;
                    GridLayout layout = aVar.getLayout();
                    int columns = layout != null ? layout.getColumns() : 1;
                    GridLayout layout2 = aVar.getLayout();
                    int rows = layout2 != null ? layout2.getRows() : 1;
                    GridLayout layout3 = aVar.getLayout();
                    if (layout3 == null || (itemOrdering = layout3.getItemOrdering()) == null) {
                        itemOrdering = GridItemOrdering.COLUMN_WISE;
                    }
                    GridItemOrdering gridItemOrdering = itemOrdering;
                    Function0 function1 = dVar.f54643i;
                    businessLine.getClass();
                    gridItemOrdering.getClass();
                    in.swiggy.android.dovoucher.di.a.C(linkedHashMap, linkedHashMap2, businessLine, i2, columns, rows, gridItemOrdering, function1);
                    dagger.a aVar4 = dVar.p;
                    if (aVar4 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) aVar4.get();
                    dagger.a aVar6 = dVar.p;
                    if (aVar6 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) aVar6.get();
                    String screenName2 = analytics.getScreenName();
                    String clickObjectName = analytics.getClickObjectName();
                    String str = clickObjectName == null ? "-" : clickObjectName;
                    String value = analytics.getValue();
                    String str2 = value == null ? "-" : value;
                    Integer position = analytics.getPosition();
                    int iIntValue = position != null ? position.intValue() : 9999;
                    String context = analytics.getContext();
                    aVar5.d(aVar7.s(screenName2, str, str2, iIntValue, context == null ? "-" : context, linkedHashMap));
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x031e  */
    /* JADX WARN: Code duplicated, block: B:197:0x0337  */
    /* JADX WARN: Code duplicated, block: B:235:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:245:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:255:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0458  */
    /* JADX WARN: Code duplicated, block: B:313:0x0502  */
    /* JADX WARN: Code duplicated, block: B:330:0x0530  */
    /* JADX WARN: Code duplicated, block: B:339:0x0547  */
    /* JADX WARN: Code duplicated, block: B:349:0x0560  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:363:0x0589 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x058b  */
    /* JADX WARN: Code duplicated, block: B:365:0x058e  */
    /* JADX WARN: Code duplicated, block: B:368:0x0595  */
    /* JADX WARN: Code duplicated, block: B:369:0x059c  */
    /* JADX WARN: Code duplicated, block: B:372:0x05a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:374:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:377:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:378:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:425:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:445:0x06f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:446:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:447:0x0700  */
    /* JADX WARN: Code duplicated, block: B:450:0x0706  */
    /* JADX WARN: Code duplicated, block: B:451:0x070d  */
    /* JADX WARN: Code duplicated, block: B:454:0x0716 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:455:0x0718  */
    /* JADX WARN: Code duplicated, block: B:456:0x071b  */
    /* JADX WARN: Code duplicated, block: B:459:0x0721  */
    /* JADX WARN: Code duplicated, block: B:460:0x0728  */
    /* JADX WARN: Code duplicated, block: B:463:0x0731 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:464:0x0733  */
    /* JADX WARN: Code duplicated, block: B:466:0x0737  */
    /* JADX WARN: Code duplicated, block: B:469:0x073e  */
    /* JADX WARN: Code duplicated, block: B:470:0x0741  */
    /* JADX WARN: Code duplicated, block: B:519:0x084a  */
    /* JADX WARN: Code duplicated, block: B:529:0x0863  */
    /* JADX WARN: Code duplicated, block: B:543:0x088d  */
    /* JADX WARN: Code duplicated, block: B:554:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:653:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:656:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:659:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:661:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:664:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:719:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x010e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0117  */
    /* JADX WARN: Code duplicated, block: B:81:0x0127  */
    /* JADX WARN: Code duplicated, block: B:83:0x012f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0135  */
    /* JADX WARN: Code duplicated, block: B:88:0x013c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        TextStyleV2 textStyleV2;
        b bVar;
        boolean z;
        boolean z2;
        in.swiggy.android.widget.inlineFilters.viewmodels.e eVar;
        TextColor textColor;
        boolean z3;
        boolean z4;
        long j6;
        boolean z5;
        in.swiggy.android.widget.inlineFilters.viewmodels.e eVar2;
        TextColor textColor2;
        ObservableBoolean observableBoolean;
        long j7;
        long j8;
        TextColor textColor3;
        String str2;
        int i2;
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar2;
        int i3;
        int i4;
        int i5;
        in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar3;
        long j9;
        long j10;
        long j11;
        int i6;
        String str3;
        Icon icon;
        String str4;
        IconColor iconColor;
        in.swiggy.android.locationhalfcard.viewmodels.a aVar;
        Integer num;
        Integer num2;
        int i7;
        Typeface typefaceA;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        long j12;
        long j13;
        String str5;
        String str6;
        Drawable drawable;
        androidx.databinding.q qVar;
        String str7;
        boolean z6;
        boolean z7;
        boolean z8;
        String str8;
        androidx.databinding.q qVar2;
        boolean z9;
        boolean z10;
        String str9;
        ObservableField observableField3;
        ObservableField observableField4;
        long j14;
        boolean z11;
        Integer num3;
        String str10;
        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar2;
        float f2;
        int i8;
        String str11;
        boolean z12;
        ThemeType themeType;
        int i9;
        Resources.Theme themeK0;
        boolean z13;
        int i10;
        float dimension;
        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar3;
        ObservableField observableField5;
        PreSearchQueryWidgetType preSearchQueryWidgetType;
        long j15;
        long j16;
        long j17;
        long j18;
        String str12;
        boolean z14;
        TextColor textColor4;
        LabelFont labelFont;
        boolean z15;
        in.swiggy.android.menu.category.l lVar;
        float f3;
        float f4;
        float f5;
        boolean z16;
        int i11;
        String str13;
        float f6;
        float f7;
        int i12;
        int i13;
        String str14;
        in.swiggy.android.menu.category.l lVar2;
        boolean z17;
        LabelFont labelFont2;
        float f8;
        float f9;
        LabelFont labelFont3;
        String str15;
        in.swiggy.android.widget.commons.i iVar;
        float f10;
        int i14;
        float f11;
        ObservableInt observableInt2;
        float f12;
        boolean zBooleanValue;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.y;
                    this.y = 0L;
                    break;
                }
                Drawable drawable2 = (Drawable) this.C;
                Integer num4 = (Integer) this.B;
                Integer num5 = (Integer) this.A;
                Integer num6 = (Integer) this.z;
                long j19 = 17 & j2;
                long j20 = 18 & j2;
                int iF = j20 != 0 ? z.F(num4) : 0;
                long j21 = 20 & j2;
                int iF2 = j21 != 0 ? z.F(num5) : 0;
                long j22 = j2 & 24;
                int iF3 = j22 != 0 ? z.F(num6) : 0;
                if (j20 != 0) {
                    com.facebook.appevents.c.j0((View) this.x, iF);
                }
                if (j19 != 0) {
                    c0.h((View) this.x, drawable2);
                }
                if (j22 != 0) {
                    com.facebook.appevents.c.k0((View) this.x, iF3);
                }
                if (j21 != 0) {
                    com.facebook.appevents.c.l0((View) this.x, iF2);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.widget.inlineFilters.viewmodels.a aVar4 = (in.swiggy.android.widget.inlineFilters.viewmodels.a) this.A;
                if ((31 & j3) != 0) {
                    if ((j3 & 24) == 0 || aVar4 == null) {
                        str = null;
                        bVar = null;
                    } else {
                        str = aVar4.f73573a;
                        bVar = (b) this.C;
                        if (bVar == null) {
                            bVar = new b(0);
                            this.C = bVar;
                        }
                        bVar.b = aVar4;
                    }
                    if ((j3 & 26) != 0) {
                        if (aVar4 != null) {
                            observableBoolean = aVar4.f73584m;
                            j4 = FileUtils.ONE_KB;
                            eVar2 = aVar4.f73577f;
                        } else {
                            j4 = FileUtils.ONE_KB;
                            observableBoolean = null;
                            eVar2 = null;
                        }
                        R(1, observableBoolean);
                        z5 = observableBoolean != null ? observableBoolean.b : false;
                    } else {
                        j4 = FileUtils.ONE_KB;
                        z5 = false;
                        eVar2 = null;
                    }
                    long j23 = j3 & 28;
                    j5 = 25;
                    if (j23 != 0) {
                        ObservableBoolean observableBoolean2 = aVar4 != null ? aVar4.f73580i : null;
                        R(2, observableBoolean2);
                        boolean z18 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if (j23 != 0) {
                            j3 |= z18 ? 320L : 160L;
                        }
                        textColor2 = z18 ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        textStyleV2 = z18 ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = null;
                        textColor2 = null;
                    }
                    long j24 = j3 & 25;
                    if (j24 != 0) {
                        boolean z19 = aVar4 != null ? aVar4.f73576e : false;
                        if (j24 != 0) {
                            j3 = z19 ? j3 | j4 : j3 | 512;
                        }
                        textColor = textColor2;
                        eVar = eVar2;
                        z2 = z5;
                        z = z19;
                    } else {
                        textColor = textColor2;
                        eVar = eVar2;
                        z2 = z5;
                        z = false;
                    }
                } else {
                    j4 = FileUtils.ONE_KB;
                    j5 = 25;
                    str = null;
                    textStyleV2 = null;
                    bVar = null;
                    z = false;
                    z2 = false;
                    eVar = null;
                    textColor = null;
                }
                if ((j3 & j4) != 0) {
                    ObservableBoolean observableBoolean3 = aVar4 != null ? aVar4.f73583l : null;
                    z3 = false;
                    R(0, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z4 = observableBoolean3.b;
                    }
                    j6 = j3 & j5;
                    if (j6 != 0 || !z) {
                        z4 = z3;
                    }
                    if ((j3 & 24) != 0) {
                        com.bumptech.glide.d.y0((DlsTextView) this.z, str);
                        com.facebook.appevents.c.o0((ConstraintLayout) this.B, bVar);
                    }
                    if ((j3 & 28) != 0) {
                        u.p((DlsTextView) this.z, textStyleV2);
                        u.n((DlsTextView) this.z, textColor);
                    }
                    if (j6 != 0) {
                        com.facebook.appevents.c.z0((View) this.x, z4);
                    }
                    if ((j3 & 26) != 0) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) this.B;
                        WeakHashMap weakHashMap = in.swiggy.android.g.f51602a;
                        constraintLayout.getClass();
                        if (z2 || eVar == null) {
                            return;
                        }
                        eVar.invoke(Integer.valueOf(constraintLayout.getWidth()));
                        return;
                    }
                    return;
                }
                z3 = false;
                z4 = z3;
                j6 = j3 & j5;
                if (j6 != 0) {
                    z4 = z3;
                } else {
                    z4 = z3;
                }
                if ((j3 & 24) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.B, bVar);
                }
                if ((j3 & 28) != 0) {
                    u.p((DlsTextView) this.z, textStyleV2);
                    u.n((DlsTextView) this.z, textColor);
                }
                if (j6 != 0) {
                    com.facebook.appevents.c.z0((View) this.x, z4);
                }
                if ((j3 & 26) != 0) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) this.B;
                    WeakHashMap weakHashMap2 = in.swiggy.android.g.f51602a;
                    constraintLayout2.getClass();
                    if (z2) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                synchronized (this) {
                    j7 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.feature.filters.viewmodel.d dVar = (in.swiggy.android.feature.filters.viewmodel.d) this.C;
                if ((63 & j7) != 0) {
                    if ((j7 & 41) == 0) {
                        str2 = null;
                    } else {
                        ObservableField observableField6 = dVar != null ? dVar.x : null;
                        R(0, observableField6);
                        if (observableField6 != null) {
                            str2 = (String) observableField6.e();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j7 & 42) == 0) {
                        i5 = 0;
                    } else {
                        ObservableInt observableInt3 = dVar != null ? dVar.C : null;
                        R(1, observableInt3);
                        if (observableInt3 != null) {
                            i5 = observableInt3.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    if ((j7 & 40) == 0 || dVar == null) {
                        j8 = 56;
                        i3 = 0;
                        bVar3 = null;
                    } else {
                        i3 = dVar.B;
                        j8 = 56;
                        bVar3 = dVar.E;
                    }
                    if ((j7 & 44) == 0) {
                        i2 = 0;
                    } else {
                        ObservableInt observableInt4 = dVar != null ? dVar.D : null;
                        R(2, observableInt4);
                        if (observableInt4 != null) {
                            i2 = observableInt4.b;
                        } else {
                            i2 = 0;
                        }
                    }
                    if ((j7 & j8) == 0) {
                        textColor3 = null;
                    } else {
                        ObservableField observableField7 = dVar != null ? dVar.A : null;
                        R(4, observableField7);
                        if (observableField7 != null) {
                            textColor3 = (TextColor) observableField7.e();
                        } else {
                            textColor3 = null;
                        }
                    }
                    i4 = i5;
                    bVar2 = bVar3;
                } else {
                    j8 = 56;
                    textColor3 = null;
                    str2 = null;
                    i2 = 0;
                    bVar2 = null;
                    i3 = 0;
                    i4 = 0;
                }
                if ((42 & j7) != 0) {
                    m.d((View) this.x, i4);
                }
                if ((j7 & 40) != 0) {
                    u.k((ConstraintLayout) this.z, i3);
                    androidx.transition.h.S((ConstraintLayout) this.z, Haptic.Weak, bVar2);
                }
                if ((32 & j7) != 0) {
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) this.z;
                    com.facebook.appevents.c.W(constraintLayout3, constraintLayout3.getResources().getString(in.swiggy.android.foodcommons.i.go_to_filter_options), null, null, null, null);
                }
                if ((j7 & j8) != 0) {
                    DlsTextView dlsTextView = (DlsTextView) this.A;
                    if (textColor3 != null && dlsTextView != null) {
                        dlsTextView.setTextColor(textColor3);
                    }
                }
                if ((j7 & 41) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
                }
                if ((j7 & 44) != 0) {
                    m.d((View) this.B, i2);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j9 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.locationhalfcard.viewmodels.b bVar4 = (in.swiggy.android.locationhalfcard.viewmodels.b) this.B;
                if ((127 & j9) != 0) {
                    if ((j9 & 97) == 0) {
                        str4 = null;
                    } else {
                        ObservableField observableField8 = bVar4 != null ? bVar4.f55547l : null;
                        R(0, observableField8);
                        if (observableField8 != null) {
                            str4 = (String) observableField8.e();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j9 & 96) == 0 || bVar4 == null) {
                        j10 = 112;
                        iconColor = null;
                        aVar = null;
                        num = null;
                        num2 = null;
                    } else {
                        iconColor = bVar4.r;
                        j10 = 112;
                        aVar = new in.swiggy.android.locationhalfcard.viewmodels.a(bVar4, 0);
                        num = (Integer) bVar4.p.getF87262a();
                        num2 = (Integer) bVar4.q.getF87262a();
                    }
                    if ((j9 & 98) != 0) {
                        j11 = 104;
                        ObservableInt observableInt5 = bVar4 != null ? bVar4.f55546k : null;
                        R(1, observableInt5);
                        i7 = observableInt5 != null ? observableInt5.b : 0;
                        if ((j9 & 100) == 0) {
                            icon = null;
                        } else {
                            if (bVar4 != null) {
                                observableField2 = (ObservableField) bVar4.f55544i.getF87262a();
                            } else {
                                observableField2 = null;
                            }
                            R(2, observableField2);
                            if (observableField2 != null) {
                                icon = (Icon) observableField2.e();
                            } else {
                                icon = null;
                            }
                        }
                        if ((j9 & j11) == 0) {
                            str3 = null;
                        } else {
                            if (bVar4 != null) {
                                observableField = bVar4.f55545j;
                            } else {
                                observableField = null;
                            }
                            R(3, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.e();
                            } else {
                                str3 = null;
                            }
                        }
                        if ((j9 & j10) == 0) {
                            i6 = 0;
                        } else {
                            if (bVar4 != null) {
                                observableInt = bVar4.f55548m;
                            } else {
                                observableInt = null;
                            }
                            R(4, observableInt);
                            if (observableInt != null) {
                                i6 = observableInt.b;
                            } else {
                                i6 = 0;
                            }
                        }
                    } else {
                        j11 = 104;
                    }
                    if ((j9 & 100) == 0) {
                        icon = null;
                    } else {
                        if (bVar4 != null) {
                            observableField2 = (ObservableField) bVar4.f55544i.getF87262a();
                        } else {
                            observableField2 = null;
                        }
                        R(2, observableField2);
                        if (observableField2 != null) {
                            icon = (Icon) observableField2.e();
                        } else {
                            icon = null;
                        }
                    }
                    if ((j9 & j11) == 0) {
                        str3 = null;
                    } else {
                        if (bVar4 != null) {
                            observableField = bVar4.f55545j;
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.e();
                        } else {
                            str3 = null;
                        }
                    }
                    if ((j9 & j10) == 0) {
                        i6 = 0;
                    } else {
                        if (bVar4 != null) {
                            observableInt = bVar4.f55548m;
                        } else {
                            observableInt = null;
                        }
                        R(4, observableInt);
                        if (observableInt != null) {
                            i6 = observableInt.b;
                        } else {
                            i6 = 0;
                        }
                    }
                } else {
                    j10 = 112;
                    j11 = 104;
                    i6 = 0;
                    str3 = null;
                    icon = null;
                    str4 = null;
                    iconColor = null;
                    aVar = null;
                    num = null;
                    num2 = null;
                    i7 = 0;
                }
                if ((j9 & j11) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.x, str3);
                }
                if ((j9 & 96) != 0) {
                    in.swiggy.android.widget.list.label.di.a.F((SwiggyTextView) this.x, num);
                    in.swiggy.android.widget.list.label.di.a.F((SwiggyTextView) this.z, num2);
                    DlsIcon dlsIcon = (DlsIcon) this.A;
                    dlsIcon.getClass();
                    com.facebook.appevents.c.d0(dlsIcon, iconColor);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.C, aVar);
                }
                if ((j9 & 98) != 0) {
                    SwiggyTextView swiggyTextView = (SwiggyTextView) this.x;
                    swiggyTextView.getClass();
                    if (i7 != 0) {
                        typefaceA = i7 != 1 ? null : androidx.core.content.res.m.a(swiggyTextView.getContext(), in.swiggy.android.dls.j.gilroy_black);
                    } else {
                        typefaceA = androidx.core.content.res.m.a(swiggyTextView.getContext(), in.swiggy.android.dls.j.gilroy_medium);
                    }
                    if (typefaceA != null) {
                        swiggyTextView.setTypeface(typefaceA);
                    }
                }
                if ((64 & j9) != 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.W((SwiggyTextView) this.x);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.W((SwiggyTextView) this.z);
                    ConstraintLayout constraintLayout4 = (ConstraintLayout) this.C;
                    com.facebook.appevents.c.W(constraintLayout4, String.format(constraintLayout4.getResources().getString(in.swiggy.android.track.n.action_select_content_description), new Object[0]), null, null, null, null);
                }
                if ((j9 & 97) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.z, str4);
                }
                if ((j9 & 100) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.d.d((DlsIcon) this.A, icon);
                }
                if ((j9 & j10) != 0) {
                    m.X((ConstraintLayout) this.C, i6);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j12 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.account.b bVar5 = (in.swiggy.android.mvvm.viewmodels.account.b) this.C;
                long j25 = j12 & 512;
                HashMap map = j25 != 0 ? (HashMap) in.swiggy.android.commonapp.a.f31304h.getF87262a() : null;
                if ((1023 & j12) != 0) {
                    if ((j12 & 545) == 0) {
                        str8 = null;
                    } else {
                        ObservableField observableField9 = bVar5 != null ? bVar5.x : null;
                        R(0, observableField9);
                        if (observableField9 != null) {
                            str8 = (String) observableField9.e();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j12 & 546) != 0) {
                        qVar2 = bVar5 != null ? bVar5.F : null;
                        T(1, qVar2);
                    } else {
                        qVar2 = null;
                    }
                    if ((j12 & 548) == 0) {
                        drawable = null;
                    } else {
                        ObservableField observableField10 = bVar5 != null ? bVar5.G : null;
                        R(2, observableField10);
                        if (observableField10 != null) {
                            drawable = (Drawable) observableField10.e();
                        } else {
                            drawable = null;
                        }
                    }
                    if ((j12 & 552) == 0) {
                        z9 = false;
                    } else {
                        ObservableBoolean observableBoolean4 = bVar5 != null ? bVar5.E : null;
                        R(3, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z9 = observableBoolean4.b;
                        } else {
                            z9 = false;
                        }
                    }
                    if ((j12 & 560) == 0) {
                        z10 = false;
                    } else {
                        ObservableBoolean observableBoolean5 = bVar5 != null ? bVar5.B : null;
                        R(4, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z10 = observableBoolean5.b;
                        } else {
                            z10 = false;
                        }
                    }
                    if ((j12 & 608) != 0) {
                        ObservableBoolean observableBoolean6 = bVar5 != null ? bVar5.C : null;
                        j13 = 552;
                        R(6, observableBoolean6);
                        z8 = observableBoolean6 != null ? observableBoolean6.b : false;
                        if ((j12 & 672) == 0) {
                            str9 = null;
                        } else {
                            if (bVar5 != null) {
                                observableField4 = bVar5.y;
                            } else {
                                observableField4 = null;
                            }
                            R(7, observableField4);
                            if (observableField4 != null) {
                                str9 = (String) observableField4.e();
                            } else {
                                str9 = null;
                            }
                        }
                        if ((j12 & 800) == 0) {
                            boolean z20 = z10;
                            z6 = z9;
                            str6 = str9;
                            z7 = z20;
                            androidx.databinding.q qVar3 = qVar2;
                            str7 = str8;
                            qVar = qVar3;
                            str5 = null;
                        } else {
                            if (bVar5 != null) {
                                observableField3 = bVar5.z;
                            } else {
                                observableField3 = null;
                            }
                            R(8, observableField3);
                            if (observableField3 != null) {
                                str5 = (String) observableField3.e();
                                boolean z21 = z10;
                                z6 = z9;
                                str6 = str9;
                                z7 = z21;
                                androidx.databinding.q qVar4 = qVar2;
                                str7 = str8;
                                qVar = qVar4;
                            } else {
                                boolean z22 = z10;
                                z6 = z9;
                                str6 = str9;
                                z7 = z22;
                                androidx.databinding.q qVar5 = qVar2;
                                str7 = str8;
                                qVar = qVar5;
                                str5 = null;
                            }
                        }
                    } else {
                        j13 = 552;
                    }
                    if ((j12 & 672) == 0) {
                        str9 = null;
                    } else {
                        if (bVar5 != null) {
                            observableField4 = bVar5.y;
                        } else {
                            observableField4 = null;
                        }
                        R(7, observableField4);
                        if (observableField4 != null) {
                            str9 = (String) observableField4.e();
                        } else {
                            str9 = null;
                        }
                    }
                    if ((j12 & 800) == 0) {
                        boolean z23 = z10;
                        z6 = z9;
                        str6 = str9;
                        z7 = z23;
                        androidx.databinding.q qVar6 = qVar2;
                        str7 = str8;
                        qVar = qVar6;
                        str5 = null;
                    } else {
                        if (bVar5 != null) {
                            observableField3 = bVar5.z;
                        } else {
                            observableField3 = null;
                        }
                        R(8, observableField3);
                        if (observableField3 != null) {
                            str5 = (String) observableField3.e();
                            boolean z24 = z10;
                            z6 = z9;
                            str6 = str9;
                            z7 = z24;
                            androidx.databinding.q qVar7 = qVar2;
                            str7 = str8;
                            qVar = qVar7;
                        } else {
                            boolean z25 = z10;
                            z6 = z9;
                            str6 = str9;
                            z7 = z25;
                            androidx.databinding.q qVar8 = qVar2;
                            str7 = str8;
                            qVar = qVar8;
                            str5 = null;
                        }
                    }
                } else {
                    j13 = 552;
                    str5 = null;
                    str6 = null;
                    drawable = null;
                    qVar = null;
                    str7 = null;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                }
                if ((j12 & j13) != 0) {
                    com.facebook.appevents.c.z0((SwiggyRecyclerView) this.x, z6);
                }
                if ((j12 & 546) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyRecyclerView) this.x, qVar);
                }
                if (j25 != 0) {
                    com.facebook.appevents.c.n0((SwiggyRecyclerView) this.x, true);
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyRecyclerView) this.x, map, true, false, null, null, 0, 0, null, false, null);
                }
                if ((j12 & 548) != 0) {
                    ((SwiggyTextView) this.z).setBackground(drawable);
                }
                if ((j12 & 800) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.z, str5);
                }
                if ((j12 & 608) != 0) {
                    com.facebook.appevents.c.z0((SwiggyTextView) this.z, z8);
                }
                if ((j12 & 560) != 0) {
                    com.facebook.appevents.c.z0((SwiggyTextView) this.A, z7);
                }
                if ((j12 & 672) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.A, str6);
                }
                if ((j12 & 545) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.B, str7);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j14 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar6 = (in.swiggy.android.widgetviewmodels.search.presearchquery.b) this.C;
                if ((j14 & 255) != 0) {
                    if ((j14 & 193) == 0) {
                        z13 = false;
                    } else {
                        ObservableBoolean observableBoolean7 = bVar6 != null ? bVar6.C : null;
                        R(0, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z13 = observableBoolean7.b;
                        } else {
                            z13 = false;
                        }
                    }
                    if ((j14 & 194) == 0) {
                        i10 = 0;
                    } else {
                        ObservableInt observableInt6 = bVar6 != null ? bVar6.u : null;
                        R(1, observableInt6);
                        if (observableInt6 != null) {
                            i10 = observableInt6.b;
                        } else {
                            i10 = 0;
                        }
                    }
                    long j26 = j14 & 192;
                    if (j26 != 0) {
                        if (bVar6 != null) {
                            str11 = bVar6.z;
                            aVar3 = bVar6.E;
                            preSearchQueryWidgetType = bVar6.f79576c;
                        } else {
                            str11 = null;
                            aVar3 = null;
                            preSearchQueryWidgetType = null;
                        }
                        boolean z26 = preSearchQueryWidgetType == PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES;
                        if (j26 != 0) {
                            j14 = z26 ? j14 | 512 : j14 | 256;
                        }
                        dimension = ((LinearLayout) this.x).getResources().getDimension(z26 ? in.swiggy.android.commonsui.ui.g.dimen_11dp : f.dimen_10dp);
                    } else {
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        str11 = null;
                        aVar3 = null;
                    }
                    if ((j14 & 200) != 0) {
                        if (bVar6 != null) {
                            themeType = (ThemeType) bVar6.s.getF87262a();
                            observableField5 = bVar6.v;
                        } else {
                            themeType = null;
                            observableField5 = null;
                        }
                        R(3, observableField5);
                        num3 = observableField5 != null ? (Integer) observableField5.e() : null;
                    } else {
                        num3 = null;
                        themeType = null;
                    }
                    if ((j14 & 196) == 0) {
                        str10 = null;
                    } else {
                        ObservableField observableField11 = bVar6 != null ? bVar6.B : null;
                        R(2, observableField11);
                        if (observableField11 != null) {
                            str10 = (String) observableField11.e();
                        } else {
                            str10 = null;
                        }
                    }
                    if ((j14 & 208) == 0) {
                        i9 = 0;
                    } else {
                        ObservableInt observableInt7 = bVar6 != null ? bVar6.x : null;
                        R(4, observableInt7);
                        if (observableInt7 != null) {
                            i9 = observableInt7.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    if ((j14 & 224) == 0) {
                        in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar5 = aVar3;
                        z12 = z13;
                        aVar2 = aVar5;
                        float f13 = dimension;
                        i8 = i10;
                        f2 = f13;
                        z11 = false;
                    } else {
                        ObservableBoolean observableBoolean8 = bVar6 != null ? bVar6.y : null;
                        R(5, observableBoolean8);
                        if (observableBoolean8 != null) {
                            z11 = observableBoolean8.b;
                            in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar6 = aVar3;
                            z12 = z13;
                            aVar2 = aVar6;
                            float f14 = dimension;
                            i8 = i10;
                            f2 = f14;
                        } else {
                            in.swiggy.android.widgetviewmodels.search.presearchquery.a aVar7 = aVar3;
                            z12 = z13;
                            aVar2 = aVar7;
                            float f15 = dimension;
                            i8 = i10;
                            f2 = f15;
                            z11 = false;
                        }
                    }
                } else {
                    z11 = false;
                    num3 = null;
                    str10 = null;
                    aVar2 = null;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i8 = 0;
                    str11 = null;
                    z12 = false;
                    themeType = null;
                    i9 = 0;
                }
                if ((j14 & 192) != 0) {
                    v.E((LinearLayout) this.x, f2);
                    androidx.transition.h.S((LinearLayout) this.x, Haptic.Weak, aVar2);
                    com.facebook.appevents.cloudbridge.c.b0((DlsTextView) this.B, themeType);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str11);
                }
                if ((j14 & 200) != 0) {
                    LinearLayout linearLayout = (LinearLayout) this.x;
                    int i15 = c0.f58299a;
                    linearLayout.getClass();
                    int iIntValue = num3 != null ? num3.intValue() : 0;
                    if (iIntValue != 0) {
                        Context context = linearLayout.getContext();
                        if (themeType != null) {
                            context.getClass();
                            themeK0 = kotlin.jvm.internal.u.k0(themeType, context);
                            if (themeK0 == null) {
                                ThemeType themeType2 = ThemeType.DEFAULT;
                                context.getClass();
                                themeK0 = kotlin.jvm.internal.u.k0(themeType2, context);
                            }
                        } else {
                            ThemeType themeType3 = ThemeType.DEFAULT;
                            context.getClass();
                            themeK0 = kotlin.jvm.internal.u.k0(themeType3, context);
                        }
                        Drawable drawable3 = new androidx.appcompat.view.d(context, themeK0).getDrawable(iIntValue);
                        if (drawable3 != null) {
                            linearLayout.setBackground(drawable3);
                        }
                    }
                }
                if ((j14 & 208) != 0) {
                    ((ImageView) this.z).setImageResource(i9);
                }
                if ((j14 & 224) != 0) {
                    com.facebook.appevents.c.z0((ImageView) this.z, z11);
                }
                if ((j14 & 194) != 0) {
                    in.swiggy.android.widget.clustercard.di.a.G((ImageView) this.z, i8);
                }
                if ((j14 & 196) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.D((AppCompatImageView) this.A, str10);
                }
                if ((j14 & 193) != 0) {
                    com.facebook.appevents.c.z0((AppCompatImageView) this.A, z12);
                    return;
                }
                return;
            case 6:
                Z();
                return;
            case 7:
                a0();
                return;
            case 8:
                c0();
                return;
            case 9:
                d0();
                return;
            case 10:
                e0();
                return;
            case 11:
                f0();
                return;
            case 12:
                i0();
                return;
            case 13:
                j0();
                return;
            case 14:
                l0();
                return;
            case 15:
                m0();
                return;
            case 16:
                n0();
                return;
            case 17:
                p0();
                return;
            case 18:
                q0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                t0();
                return;
            case 20:
                v0();
                return;
            case 21:
                w0();
                return;
            case 22:
                x0();
                return;
            case 23:
                y0();
                return;
            case 24:
                z0();
                return;
            case 25:
                A0();
                return;
            case 26:
                B0();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                G0();
                return;
            case 28:
                I0();
                return;
            default:
                synchronized (this) {
                    j15 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) this.C;
                if ((j15 & 255) != 0) {
                    long j27 = j15 & 192;
                    j17 = 196;
                    if (j27 != 0) {
                        if (mVar != null) {
                            str13 = (String) mVar.v.getF87262a();
                            lVar2 = mVar.x;
                            j18 = 200;
                            i13 = mVar.u;
                            zBooleanValue = ((Boolean) mVar.s.getF87262a()).booleanValue();
                        } else {
                            j18 = 200;
                            i13 = 0;
                            zBooleanValue = false;
                            str13 = null;
                            lVar2 = null;
                        }
                        z16 = !zBooleanValue;
                    } else {
                        j18 = 200;
                        i13 = 0;
                        z16 = false;
                        str13 = null;
                        lVar2 = null;
                    }
                    j16 = 0;
                    if ((j15 & 193) == 0) {
                        str14 = null;
                    } else {
                        ObservableField observableField12 = mVar != null ? mVar.f55720l : null;
                        R(0, observableField12);
                        if (observableField12 != null) {
                            str14 = (String) observableField12.e();
                        } else {
                            str14 = null;
                        }
                    }
                    if ((j15 & 196) == 0) {
                        z15 = false;
                    } else {
                        ObservableBoolean observableBoolean9 = mVar != null ? mVar.r : null;
                        R(2, observableBoolean9);
                        if (observableBoolean9 != null) {
                            z15 = observableBoolean9.b;
                        } else {
                            z15 = false;
                        }
                    }
                    if ((j15 & j18) == 0) {
                        z17 = false;
                    } else {
                        ObservableBoolean observableBoolean10 = mVar != null ? mVar.f55721m : null;
                        R(3, observableBoolean10);
                        if (observableBoolean10 != null) {
                            z17 = observableBoolean10.b;
                        } else {
                            z17 = false;
                        }
                    }
                    if ((j15 & 208) != 0) {
                        in.swiggy.android.widget.commons.b bVar7 = mVar != null ? (in.swiggy.android.widget.commons.b) mVar.q.getF87262a() : null;
                        if (j27 == 0 || bVar7 == null) {
                            textColor4 = null;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f9 = bVar7.b;
                            f6 = bVar7.f69514a;
                            f8 = bVar7.f69515c;
                            textColor4 = bVar7.f69517e;
                        }
                        ObservableField observableField13 = bVar7 != null ? bVar7.f69518f : null;
                        z14 = z17;
                        R(4, observableField13);
                        labelFont2 = observableField13 != null ? (LabelFont) observableField13.e() : null;
                    } else {
                        z14 = z17;
                        labelFont2 = null;
                        textColor4 = null;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j15 & 224) != 0) {
                        ObservableField observableField14 = mVar != null ? mVar.f55719k : null;
                        labelFont3 = labelFont2;
                        R(5, observableField14);
                        str15 = observableField14 != null ? (String) observableField14.e() : null;
                        if ((j15 & 194) != 0) {
                            if (mVar != null) {
                                iVar = (in.swiggy.android.widget.commons.i) mVar.p.getF87262a();
                            } else {
                                iVar = null;
                            }
                            if (j27 != 0 || iVar == null) {
                                f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                i14 = 0;
                                f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            } else {
                                i14 = iVar.f69583d;
                                f11 = iVar.f69588i;
                                f10 = iVar.f69587h;
                            }
                            if (iVar != null) {
                                observableInt2 = iVar.f69584e;
                            } else {
                                observableInt2 = null;
                            }
                            f12 = f10;
                            R(1, observableInt2);
                            if (observableInt2 != null) {
                                lVar = lVar2;
                                i12 = observableInt2.b;
                                i11 = i14;
                                str12 = str15;
                                f4 = f11;
                                f3 = f12;
                            } else {
                                lVar = lVar2;
                                str12 = str15;
                                i12 = 0;
                                i11 = i14;
                                f4 = f11;
                                f3 = f12;
                            }
                        } else {
                            lVar = lVar2;
                            str12 = str15;
                            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i11 = 0;
                            i12 = 0;
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        f7 = f9;
                        f5 = f8;
                        labelFont = labelFont3;
                    } else {
                        labelFont3 = labelFont2;
                    }
                    if ((j15 & 194) != 0) {
                        if (mVar != null) {
                            iVar = (in.swiggy.android.widget.commons.i) mVar.p.getF87262a();
                        } else {
                            iVar = null;
                        }
                        if (j27 != 0) {
                            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i14 = 0;
                            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i14 = 0;
                            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if (iVar != null) {
                            observableInt2 = iVar.f69584e;
                        } else {
                            observableInt2 = null;
                        }
                        f12 = f10;
                        R(1, observableInt2);
                        if (observableInt2 != null) {
                            lVar = lVar2;
                            i12 = observableInt2.b;
                            i11 = i14;
                            str12 = str15;
                            f4 = f11;
                            f3 = f12;
                        } else {
                            lVar = lVar2;
                            str12 = str15;
                            i12 = 0;
                            i11 = i14;
                            f4 = f11;
                            f3 = f12;
                        }
                    } else {
                        lVar = lVar2;
                        str12 = str15;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i11 = 0;
                        i12 = 0;
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    f7 = f9;
                    f5 = f8;
                    labelFont = labelFont3;
                } else {
                    j16 = 0;
                    j17 = 196;
                    j18 = 200;
                    j15 = j15;
                    str12 = null;
                    z14 = false;
                    textColor4 = null;
                    labelFont = null;
                    z15 = false;
                    lVar = null;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z16 = false;
                    i11 = 0;
                    str13 = null;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i12 = 0;
                    i13 = 0;
                    str14 = null;
                }
                LabelFont labelFont4 = labelFont;
                if ((j15 & 192) != j16) {
                    m.g0((View) this.x, f3);
                    m.h0((View) this.x, f4);
                    ((View) this.x).setBackgroundColor(i11);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.z, lVar);
                    ConstraintLayout constraintLayout5 = (ConstraintLayout) this.z;
                    PopupWindow popupWindow = in.swiggy.android.menu.adapter.h.f55660a;
                    constraintLayout5.getClass();
                    TypedArray typedArrayObtainStyledAttributes = constraintLayout5.getContext().getTheme().obtainStyledAttributes(new int[]{i13});
                    typedArrayObtainStyledAttributes.getClass();
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        constraintLayout5.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    com.facebook.appevents.c.z0((DlsIcon) this.A, z16);
                    v.E((DlsTextView) this.B, f5);
                    v.F((DlsTextView) this.B, f6);
                    v.A((DlsTextView) this.B, f7);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str13);
                    com.facebook.appevents.c.e0((DlsTextView) this.B, textColor4);
                }
                if ((j15 & j18) != j16) {
                    com.facebook.appevents.c.z0((View) this.x, z14);
                }
                if ((j15 & 194) != j16) {
                    com.facebook.appevents.c.k0((View) this.x, i12);
                }
                if ((j15 & 224) != j16 && z.p >= 4) {
                    ((ConstraintLayout) this.z).setContentDescription(str12);
                    ((DlsTextView) this.B).setContentDescription(str12);
                }
                if ((j15 & 193) != j16) {
                    com.facebook.appevents.c.W((ConstraintLayout) this.z, str14, null, null, null, null);
                }
                if ((j15 & 128) != j16) {
                    ((DlsIcon) this.A).setIcon(Icon.GENERIC_CHEVRON_UP_16_DP);
                }
                if ((j15 & j17) != j16) {
                    in.swiggy.android.menu.adapter.h.f((DlsIcon) this.A, z15);
                }
                if ((j15 & 208) != j16) {
                    in.swiggy.android.mvvm.bindingadapters.b.l0((DlsTextView) this.B, labelFont4);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            case 26:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th28) {
                        throw th28;
                    }
                }
            case 28:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th29) {
                        throw th29;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th30) {
                        throw th30;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.y = 512L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 26:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 28:
                synchronized (this) {
                    this.y = 256L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
        }
    }
}
