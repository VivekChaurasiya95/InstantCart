package in.swiggy.android.clusterwidget.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commonapp.databinding.k;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.RoundedFrameLayout;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.databinding.i2;
import in.swiggy.android.dish.customisation.viewmodels.i0;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.print.viewmodels.b0;
import in.swiggy.android.feature.search.facets.o;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mxn.bindingadapters.w;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.mxn.n;
import in.swiggy.android.searchsuggestion.m0;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.view.FlowLayout;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyRoundImageView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.VegIndicator;
import in.swiggy.android.widget.rxcards.viewmodels.item.t;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.ImageChicletCard;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import in.swiggy.dls.im.componentkit.BottomCropLottieView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends z implements in.swiggy.android.instamart_widgets.generated.callback.a {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public final /* synthetic */ int w;
    public long x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view, int i2) {
        super(2, view, gVar);
        this.w = i2;
        int i3 = 6;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 5, null, null);
                MaterialCardView materialCardView = (MaterialCardView) objArrX[3];
                RelativeLayout relativeLayout = (RelativeLayout) objArrX[1];
                MaterialCardView materialCardView2 = (MaterialCardView) objArrX[0];
                AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX[4];
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX[2];
                super(2, view, gVar);
                this.y = materialCardView;
                this.z = relativeLayout;
                this.A = materialCardView2;
                this.B = appCompatTextView;
                this.C = appCompatTextView2;
                this.x = -1L;
                materialCardView.setTag(null);
                relativeLayout.setTag(null);
                materialCardView2.setTag(null);
                appCompatTextView.setTag(null);
                appCompatTextView2.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = z.x(gVar, view, 5, null, null);
                View view2 = (View) objArrX2[4];
                FlowLayout flowLayout = (FlowLayout) objArrX2[3];
                View view3 = (View) objArrX2[2];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX2[0];
                DlsTextView dlsTextView = (DlsTextView) objArrX2[1];
                super(5, view, gVar);
                this.y = view2;
                this.z = flowLayout;
                this.B = view3;
                this.C = constraintLayout;
                this.A = dlsTextView;
                this.x = -1L;
                view2.setTag(null);
                flowLayout.setTag(null);
                view3.setTag(null);
                constraintLayout.setTag(null);
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = z.x(gVar, view, 5, null, null);
                View view4 = (View) objArrX3[4];
                FlowLayout flowLayout2 = (FlowLayout) objArrX3[3];
                View view5 = (View) objArrX3[2];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX3[0];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX3[1];
                super(5, view, gVar);
                this.y = view4;
                this.z = flowLayout2;
                this.B = view5;
                this.C = constraintLayout2;
                this.A = dlsTextView2;
                this.x = -1L;
                view4.setTag(null);
                flowLayout2.setTag(null);
                view5.setTag(null);
                constraintLayout2.setTag(null);
                dlsTextView2.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = z.x(gVar, view, 4, null, null);
                DlsTextView dlsTextView3 = (DlsTextView) objArrX4[2];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX4[0];
                RecyclerView recyclerView = (RecyclerView) objArrX4[3];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX4[1];
                super(3, view, gVar);
                this.A = dlsTextView3;
                this.y = constraintLayout3;
                this.z = recyclerView;
                this.B = dlsTextView4;
                this.x = -1L;
                dlsTextView3.setTag(null);
                constraintLayout3.setTag(null);
                recyclerView.setTag(null);
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX5[2];
                CardContainer cardContainer = (CardContainer) objArrX5[1];
                DlsTextView dlsTextView5 = (DlsTextView) objArrX5[3];
                super(2, view, gVar);
                this.y = appCompatImageView;
                this.z = cardContainer;
                this.A = dlsTextView5;
                this.x = -1L;
                appCompatImageView.setTag(null);
                cardContainer.setTag(null);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX5[0];
                this.C = constraintLayout4;
                constraintLayout4.setTag(null);
                dlsTextView5.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = z.x(gVar, view, 5, null, null);
                View view6 = (View) objArrX6[2];
                DlsTextView dlsTextView6 = (DlsTextView) objArrX6[3];
                ImageView imageView = (ImageView) objArrX6[1];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX6[4];
                super(5, view, gVar);
                this.y = view6;
                this.A = dlsTextView6;
                this.z = imageView;
                this.B = dlsTextView7;
                this.x = -1L;
                view6.setTag(null);
                dlsTextView6.setTag(null);
                imageView.setTag(null);
                ((ConstraintLayout) objArrX6[0]).setTag(null);
                dlsTextView7.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = z.x(gVar, view, 5, null, null);
                ImageView imageView2 = (ImageView) objArrX7[2];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX7[3];
                DlsTextView dlsTextView9 = (DlsTextView) objArrX7[4];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX7[1];
                super(7, view, gVar);
                this.y = imageView2;
                this.A = dlsTextView8;
                this.z = dlsTextView9;
                this.B = dlsTextView10;
                this.x = -1L;
                imageView2.setTag(null);
                dlsTextView8.setTag(null);
                dlsTextView9.setTag(null);
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX7[0];
                this.D = constraintLayout5;
                constraintLayout5.setTag(null);
                dlsTextView10.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = z.x(gVar, view, 6, null, null);
                IconTextView iconTextView = (IconTextView) objArrX8[1];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX8[3];
                TextView textView = (TextView) objArrX8[5];
                TextView textView2 = (TextView) objArrX8[4];
                super(9, view, gVar);
                this.y = iconTextView;
                this.A = dlsTextView11;
                this.z = textView;
                this.B = textView2;
                this.x = -1L;
                iconTextView.setTag(null);
                dlsTextView11.setTag(null);
                textView.setTag(null);
                textView2.setTag(null);
                ((ConstraintLayout) objArrX8[0]).setTag(null);
                LinearLayout linearLayout = (LinearLayout) objArrX8[2];
                this.D = linearLayout;
                linearLayout.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX9 = z.x(gVar, view, 4, null, null);
                IconTextView iconTextView2 = (IconTextView) objArrX9[3];
                TextView textView3 = (TextView) objArrX9[1];
                LinearLayout linearLayout2 = (LinearLayout) objArrX9[0];
                TextView textView4 = (TextView) objArrX9[2];
                super(2, view, gVar);
                this.y = iconTextView2;
                this.z = textView3;
                this.A = linearLayout2;
                this.B = textView4;
                this.x = -1L;
                iconTextView2.setTag(null);
                textView3.setTag(null);
                linearLayout2.setTag(null);
                textView4.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX10 = z.x(gVar, view, 5, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ((LinearLayout) objArrX10[0]).setTag(null);
                ImageView imageView3 = (ImageView) objArrX10[1];
                this.z = imageView3;
                imageView3.setTag(null);
                DlsTextView dlsTextView12 = (DlsTextView) objArrX10[2];
                this.A = dlsTextView12;
                dlsTextView12.setTag(null);
                DlsTextView dlsTextView13 = (DlsTextView) objArrX10[3];
                this.B = dlsTextView13;
                dlsTextView13.setTag(null);
                CardView cardView = (CardView) objArrX10[4];
                this.C = cardView;
                cardView.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX11 = z.x(gVar, view, 4, null, null);
                TextView textView5 = (TextView) objArrX11[1];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX11[3];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX11[0];
                TextView textView6 = (TextView) objArrX11[2];
                super(1, view, gVar);
                this.z = textView5;
                this.y = appCompatImageView2;
                this.A = constraintLayout6;
                this.B = textView6;
                this.x = -1L;
                textView5.setTag(null);
                appCompatImageView2.setTag(null);
                constraintLayout6.setTag(null);
                textView6.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX12 = z.x(gVar, view, 5, null, null);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX12[0];
                SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX12[1];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX12[2];
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX12[4];
                DlsTextView dlsTextView15 = (DlsTextView) objArrX12[3];
                super(6, view, gVar);
                this.z = constraintLayout7;
                this.B = swiggyRoundImageView;
                this.A = dlsTextView14;
                this.y = appCompatImageView3;
                this.C = dlsTextView15;
                this.x = -1L;
                constraintLayout7.setTag(null);
                swiggyRoundImageView.setTag(null);
                dlsTextView14.setTag(null);
                appCompatImageView3.setTag(null);
                dlsTextView15.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX13 = z.x(gVar, view, 3, null, null);
                SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX13[1];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX13[0];
                super(1, view, gVar);
                this.y = swiggyImageView;
                this.z = constraintLayout8;
                this.x = -1L;
                swiggyImageView.setTag(null);
                SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX13[2];
                this.B = swiggyImageView2;
                swiggyImageView2.setTag(null);
                constraintLayout8.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX14 = z.x(gVar, view, 5, null, null);
                NormalButton normalButton = (NormalButton) objArrX14[4];
                DlsTextView dlsTextView16 = (DlsTextView) objArrX14[3];
                DlsTextView dlsTextView17 = (DlsTextView) objArrX14[2];
                ImageView imageView4 = (ImageView) objArrX14[1];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrX14[0];
                super(1, view, gVar);
                this.y = normalButton;
                this.A = dlsTextView16;
                this.z = dlsTextView17;
                this.B = imageView4;
                this.x = -1L;
                normalButton.setTag(null);
                dlsTextView16.setTag(null);
                dlsTextView17.setTag(null);
                imageView4.setTag(null);
                constraintLayout9.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX15 = z.x(gVar, view, 6, null, null);
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX15[4];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX15[3];
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) objArrX15[2];
                VegIndicator vegIndicator = (VegIndicator) objArrX15[1];
                super(4, view, gVar);
                this.y = swiggyTextView;
                this.z = swiggyTextView2;
                this.A = appCompatRadioButton;
                this.B = vegIndicator;
                this.x = -1L;
                ((RelativeLayout) objArrX15[0]).setTag(null);
                SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX15[5];
                this.D = swiggyTextView3;
                swiggyTextView3.setTag(null);
                swiggyTextView.setTag(null);
                swiggyTextView2.setTag(null);
                appCompatRadioButton.setTag(null);
                vegIndicator.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX16 = z.x(gVar, view, 5, null, null);
                DlsTextView dlsTextView18 = (DlsTextView) objArrX16[4];
                DlsTextView dlsTextView19 = (DlsTextView) objArrX16[3];
                MaterialCardView materialCardView3 = (MaterialCardView) objArrX16[1];
                super(5, view, gVar);
                this.A = dlsTextView18;
                this.y = dlsTextView19;
                this.z = materialCardView3;
                this.x = -1L;
                dlsTextView18.setTag(null);
                dlsTextView19.setTag(null);
                materialCardView3.setTag(null);
                ((ConstraintLayout) objArrX16[0]).setTag(null);
                View view7 = (View) objArrX16[2];
                this.C = view7;
                view7.setTag(null);
                K(view);
                this.D = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i3);
                t();
                break;
            case 17:
                Object[] objArrX17 = z.x(gVar, view, 5, null, null);
                ImageCard imageCard = (ImageCard) objArrX17[2];
                ImageCard imageCard2 = (ImageCard) objArrX17[1];
                DlsTextView dlsTextView20 = (DlsTextView) objArrX17[4];
                DlsTextView dlsTextView21 = (DlsTextView) objArrX17[3];
                super(0, view, gVar);
                this.y = imageCard;
                this.z = imageCard2;
                this.A = dlsTextView20;
                this.B = dlsTextView21;
                this.x = -1L;
                imageCard.setTag(null);
                imageCard2.setTag(null);
                dlsTextView20.setTag(null);
                dlsTextView21.setTag(null);
                ConstraintLayout constraintLayout10 = (ConstraintLayout) objArrX17[0];
                this.D = constraintLayout10;
                constraintLayout10.setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX18 = z.x(gVar, view, 6, null, null);
                RecyclerView recyclerView2 = (RecyclerView) objArrX18[5];
                ConstraintLayout constraintLayout11 = (ConstraintLayout) objArrX18[2];
                BottomCropLottieView bottomCropLottieView = (BottomCropLottieView) objArrX18[1];
                DlsTextView dlsTextView22 = (DlsTextView) objArrX18[4];
                DlsTextView dlsTextView23 = (DlsTextView) objArrX18[3];
                super(3, view, gVar);
                this.y = recyclerView2;
                this.z = constraintLayout11;
                this.B = bottomCropLottieView;
                this.A = dlsTextView22;
                this.C = dlsTextView23;
                this.x = -1L;
                recyclerView2.setTag(null);
                constraintLayout11.setTag(null);
                bottomCropLottieView.setTag(null);
                ((FrameLayout) objArrX18[0]).setTag(null);
                dlsTextView22.setTag(null);
                dlsTextView23.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX19 = z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX19[1];
                DlsTextView dlsTextView24 = (DlsTextView) objArrX19[3];
                DlsTextView dlsTextView25 = (DlsTextView) objArrX19[2];
                super(4, view, gVar);
                this.y = appCompatImageView4;
                this.A = dlsTextView24;
                this.z = dlsTextView25;
                this.x = -1L;
                appCompatImageView4.setTag(null);
                CardContainer cardContainer2 = (CardContainer) objArrX19[0];
                this.C = cardContainer2;
                cardContainer2.setTag(null);
                dlsTextView24.setTag(null);
                dlsTextView25.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX20 = z.x(gVar, view, 4, null, null);
                FrameLayout frameLayout = (FrameLayout) objArrX20[0];
                View view8 = (View) objArrX20[1];
                DlsTextView dlsTextView26 = (DlsTextView) objArrX20[3];
                super(2, view, gVar);
                this.y = frameLayout;
                this.z = view8;
                this.A = dlsTextView26;
                this.x = -1L;
                frameLayout.setTag(null);
                CardView cardView2 = (CardView) objArrX20[2];
                this.C = cardView2;
                cardView2.setTag(null);
                view8.setTag(null);
                dlsTextView26.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX21 = z.x(gVar, view, 5, null, null);
                AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX21[4];
                DlsTextView dlsTextView27 = (DlsTextView) objArrX21[3];
                ConstraintLayout constraintLayout12 = (ConstraintLayout) objArrX21[0];
                ImageChicletCard imageChicletCard = (ImageChicletCard) objArrX21[1];
                DlsTextView dlsTextView28 = (DlsTextView) objArrX21[2];
                super(0, view, gVar);
                this.y = appCompatImageView5;
                this.A = dlsTextView27;
                this.z = constraintLayout12;
                this.B = imageChicletCard;
                this.C = dlsTextView28;
                this.x = -1L;
                appCompatImageView5.setTag(null);
                dlsTextView27.setTag(null);
                constraintLayout12.setTag(null);
                imageChicletCard.setTag(null);
                dlsTextView28.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX22 = z.x(gVar, view, 5, null, null);
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrX22[3];
                DlsTextView dlsTextView29 = (DlsTextView) objArrX22[4];
                ConstraintLayout constraintLayout13 = (ConstraintLayout) objArrX22[0];
                ConstraintLayout constraintLayout14 = (ConstraintLayout) objArrX22[1];
                DlsTextView dlsTextView30 = (DlsTextView) objArrX22[2];
                super(0, view, gVar);
                this.y = appCompatImageView6;
                this.A = dlsTextView29;
                this.z = constraintLayout13;
                this.B = constraintLayout14;
                this.C = dlsTextView30;
                this.x = -1L;
                appCompatImageView6.setTag(null);
                dlsTextView29.setTag(null);
                constraintLayout13.setTag(null);
                constraintLayout14.setTag(null);
                dlsTextView30.setTag(null);
                K(view);
                t();
                break;
            case 23:
                Object[] objArrX23 = z.x(gVar, view, 4, null, null);
                ImageCard imageCard3 = (ImageCard) objArrX23[2];
                DlsTextView dlsTextView31 = (DlsTextView) objArrX23[3];
                super(1, view, gVar);
                this.y = imageCard3;
                this.A = dlsTextView31;
                this.x = -1L;
                imageCard3.setTag(null);
                dlsTextView31.setTag(null);
                ConstraintLayout constraintLayout15 = (ConstraintLayout) objArrX23[0];
                this.B = constraintLayout15;
                constraintLayout15.setTag(null);
                View view9 = (View) objArrX23[1];
                this.C = view9;
                view9.setTag(null);
                K(view);
                t();
                break;
            case 24:
                Object[] objArrX24 = z.x(gVar, view, 4, null, null);
                ImageCard imageCard4 = (ImageCard) objArrX24[2];
                DlsTextView dlsTextView32 = (DlsTextView) objArrX24[3];
                super(2, view, gVar);
                this.y = imageCard4;
                this.A = dlsTextView32;
                this.x = -1L;
                imageCard4.setTag(null);
                dlsTextView32.setTag(null);
                CardContainer cardContainer3 = (CardContainer) objArrX24[0];
                this.B = cardContainer3;
                cardContainer3.setTag(null);
                View view10 = (View) objArrX24[1];
                this.C = view10;
                view10.setTag(null);
                K(view);
                t();
                break;
            case 25:
                Object[] objArrX25 = z.x(gVar, view, 4, null, null);
                ImageCard imageCard5 = (ImageCard) objArrX25[2];
                DlsTextView dlsTextView33 = (DlsTextView) objArrX25[3];
                super(2, view, gVar);
                this.y = imageCard5;
                this.A = dlsTextView33;
                this.x = -1L;
                imageCard5.setTag(null);
                dlsTextView33.setTag(null);
                CardContainer cardContainer4 = (CardContainer) objArrX25[0];
                this.B = cardContainer4;
                cardContainer4.setTag(null);
                View view11 = (View) objArrX25[1];
                this.C = view11;
                view11.setTag(null);
                K(view);
                t();
                break;
            case 26:
                Object[] objArrX26 = z.x(gVar, view, 4, null, null);
                super(1, view, gVar);
                this.x = -1L;
                ((LinearLayout) objArrX26[0]).setTag(null);
                DlsTextView dlsTextView34 = (DlsTextView) objArrX26[1];
                this.A = dlsTextView34;
                dlsTextView34.setTag(null);
                IconTextView iconTextView3 = (IconTextView) objArrX26[2];
                this.z = iconTextView3;
                iconTextView3.setTag(null);
                IconTextView iconTextView4 = (IconTextView) objArrX26[3];
                this.B = iconTextView4;
                iconTextView4.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX27 = z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrX27[1];
                AppCompatImageView appCompatImageView8 = (AppCompatImageView) objArrX27[2];
                DlsTextView dlsTextView35 = (DlsTextView) objArrX27[3];
                this.y = appCompatImageView7;
                this.z = appCompatImageView8;
                this.A = dlsTextView35;
                this.x = -1L;
                appCompatImageView7.setTag(null);
                appCompatImageView8.setTag(null);
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) objArrX27[0];
                this.D = roundedFrameLayout;
                roundedFrameLayout.setTag(null);
                dlsTextView35.setTag(null);
                K(view);
                t();
                break;
        }
    }

    private final boolean A0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 8;
        }
        return true;
    }

    private final boolean B0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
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
            this.x |= 2;
        }
        return true;
    }

    private final boolean G0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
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
            this.x |= 2;
        }
        return true;
    }

    private final boolean I0(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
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
            this.x |= 2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fd  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        float f3;
        float f4;
        SpannableString spannableString;
        int i2;
        String str;
        boolean z;
        boolean z2;
        SpannableString spannableString2;
        SpannableString spannableString3;
        boolean z3;
        boolean z4;
        boolean z5;
        String str2;
        SpannableString spannableString4;
        int i3;
        ObservableFloat observableFloat;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        ObservableFloat observableFloat2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.d dVar = (in.swiggy.android.dash.timeline.list.viewModel.d) this.C;
        if ((511 & j2) != 0) {
            if ((j2 & 385) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean2 = dVar != null ? dVar.f41130l : null;
                R(0, observableBoolean2);
                if (observableBoolean2 != null) {
                    z = observableBoolean2.b;
                } else {
                    z = false;
                }
            }
            if ((j2 & 386) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.f41122d : null;
                R(1, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 384) == 0 || dVar == null) {
                j5 = 448;
                j6 = 416;
                j7 = 400;
                spannableString4 = null;
                z2 = false;
                spannableString2 = null;
                spannableString3 = null;
                z3 = false;
                z4 = false;
            } else {
                spannableString4 = dVar.f41128j;
                j5 = 448;
                z2 = dVar.f41129k;
                spannableString2 = dVar.f41124f;
                j6 = 416;
                spannableString3 = dVar.f41126h;
                z3 = dVar.f41127i;
                j7 = 400;
                z4 = dVar.f41125g;
            }
            if ((j2 & 388) != 0) {
                ObservableFloat observableFloat3 = dVar != null ? dVar.f41121c : null;
                j8 = 392;
                R(2, observableFloat3);
                if (observableFloat3 != null) {
                    f3 = observableFloat3.b;
                }
                if ((j2 & j8) == 0) {
                    f4 = 0.0f;
                } else {
                    if (dVar != null) {
                        observableFloat2 = dVar.f41120a;
                    } else {
                        observableFloat2 = null;
                    }
                    R(3, observableFloat2);
                    if (observableFloat2 != null) {
                        f4 = observableFloat2.b;
                    } else {
                        f4 = 0.0f;
                    }
                }
                if ((j2 & j7) != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f41131m;
                    } else {
                        observableBoolean = null;
                    }
                    j4 = 388;
                    R(4, observableBoolean);
                    z5 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j2 & j6) != 0) {
                        if (dVar != null) {
                            observableInt = dVar.f41123e;
                        } else {
                            observableInt = null;
                        }
                        j3 = j2;
                        R(5, observableInt);
                        i3 = observableInt != null ? observableInt.b : 0;
                        if ((j3 & j5) == 0) {
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i3;
                            f2 = 0.0f;
                        } else {
                            if (dVar != null) {
                                observableFloat = dVar.b;
                            } else {
                                observableFloat = null;
                            }
                            R(6, observableFloat);
                            if (observableFloat != null) {
                                int i4 = i3;
                                f2 = observableFloat.b;
                                spannableString = spannableString4;
                                str = str2;
                                i2 = i4;
                            } else {
                                spannableString = spannableString4;
                                str = str2;
                                i2 = i3;
                                f2 = 0.0f;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j5) == 0) {
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i3;
                        f2 = 0.0f;
                    } else {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            int i5 = i3;
                            f2 = observableFloat.b;
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i5;
                        } else {
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i3;
                            f2 = 0.0f;
                        }
                    }
                } else {
                    j4 = 388;
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableInt = dVar.f41123e;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j5) == 0) {
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i3;
                        f2 = 0.0f;
                    } else {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            int i6 = i3;
                            f2 = observableFloat.b;
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i6;
                        } else {
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i3;
                            f2 = 0.0f;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    spannableString = spannableString4;
                    str = str2;
                    i2 = i3;
                    f2 = 0.0f;
                } else {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        int i7 = i3;
                        f2 = observableFloat.b;
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i7;
                    } else {
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i3;
                        f2 = 0.0f;
                    }
                }
            } else {
                j8 = 392;
            }
            f3 = 0.0f;
            if ((j2 & j8) == 0) {
                f4 = 0.0f;
            } else {
                if (dVar != null) {
                    observableFloat2 = dVar.f41120a;
                } else {
                    observableFloat2 = null;
                }
                R(3, observableFloat2);
                if (observableFloat2 != null) {
                    f4 = observableFloat2.b;
                } else {
                    f4 = 0.0f;
                }
            }
            if ((j2 & j7) != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.f41131m;
                } else {
                    observableBoolean = null;
                }
                j4 = 388;
                R(4, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j2 & j6) != 0) {
                    if (dVar != null) {
                        observableInt = dVar.f41123e;
                    } else {
                        observableInt = null;
                    }
                    j3 = j2;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j3 & j5) == 0) {
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i3;
                        f2 = 0.0f;
                    } else {
                        if (dVar != null) {
                            observableFloat = dVar.b;
                        } else {
                            observableFloat = null;
                        }
                        R(6, observableFloat);
                        if (observableFloat != null) {
                            int i8 = i3;
                            f2 = observableFloat.b;
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i8;
                        } else {
                            spannableString = spannableString4;
                            str = str2;
                            i2 = i3;
                            f2 = 0.0f;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    spannableString = spannableString4;
                    str = str2;
                    i2 = i3;
                    f2 = 0.0f;
                } else {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        int i9 = i3;
                        f2 = observableFloat.b;
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i9;
                    } else {
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i3;
                        f2 = 0.0f;
                    }
                }
            } else {
                j4 = 388;
            }
            if ((j2 & j6) != 0) {
                if (dVar != null) {
                    observableInt = dVar.f41123e;
                } else {
                    observableInt = null;
                }
                j3 = j2;
                R(5, observableInt);
                if (observableInt != null) {
                }
                if ((j3 & j5) == 0) {
                    spannableString = spannableString4;
                    str = str2;
                    i2 = i3;
                    f2 = 0.0f;
                } else {
                    if (dVar != null) {
                        observableFloat = dVar.b;
                    } else {
                        observableFloat = null;
                    }
                    R(6, observableFloat);
                    if (observableFloat != null) {
                        int i10 = i3;
                        f2 = observableFloat.b;
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i10;
                    } else {
                        spannableString = spannableString4;
                        str = str2;
                        i2 = i3;
                        f2 = 0.0f;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j5) == 0) {
                spannableString = spannableString4;
                str = str2;
                i2 = i3;
                f2 = 0.0f;
            } else {
                if (dVar != null) {
                    observableFloat = dVar.b;
                } else {
                    observableFloat = null;
                }
                R(6, observableFloat);
                if (observableFloat != null) {
                    int i11 = i3;
                    f2 = observableFloat.b;
                    spannableString = spannableString4;
                    str = str2;
                    i2 = i11;
                } else {
                    spannableString = spannableString4;
                    str = str2;
                    i2 = i3;
                    f2 = 0.0f;
                }
            }
        } else {
            j3 = j2;
            j4 = 388;
            j5 = 448;
            j6 = 416;
            j7 = 400;
            j8 = 392;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            spannableString = null;
            i2 = 0;
            str = null;
            z = false;
            z2 = false;
            spannableString2 = null;
            spannableString3 = null;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if ((j3 & j6) != 0) {
            m.d((ImageView) this.y, i2);
        }
        if ((j3 & 386) != 0) {
            l.K((ImageView) this.y, str, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j3 & j4) != 0) {
            m.f0((DlsTextView) this.A, f3);
        }
        if ((j3 & 384) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.A, spannableString);
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.A, z2);
            com.bumptech.glide.d.y0((DlsTextView) this.z, spannableString3);
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.z, z3);
            com.bumptech.glide.d.y0((DlsTextView) this.B, spannableString2);
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.B, z4);
        }
        if ((j3 & j7) != 0) {
            com.google.android.gms.common.wrappers.b.e((DlsTextView) this.A, z5);
        }
        if ((j3 & 385) != 0) {
            com.google.android.gms.common.wrappers.b.e((DlsTextView) this.z, z);
        }
        if ((j3 & j8) != 0) {
            m.j0((ConstraintLayout) this.D, f4);
        }
        if ((j3 & j5) != 0) {
            m.e0((ConstraintLayout) this.D, f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0127  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0118  */
    /* JADX WARN: Code duplicated, block: B:99:0x0120  */
    private final void a0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        float f2;
        int i2;
        int i3;
        SpannableString spannableString;
        int i4;
        SpannableString spannableString2;
        boolean z;
        SpannableString spannableString3;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        SpannableString spannableString4;
        SpannableString spannableString5;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableInt observableInt6;
        ObservableFloat observableFloat;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.dash.itemdetail.list.a aVar = (in.swiggy.android.dash.itemdetail.list.a) this.C;
        long j9 = 2047 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 1537) == 0) {
                spannableString4 = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.f40825c : null;
                R(0, observableField);
                if (observableField != null) {
                    spannableString4 = (SpannableString) observableField.e();
                } else {
                    spannableString4 = null;
                }
            }
            if ((j2 & 1536) == 0 || aVar == null) {
                j5 = 1792;
                j6 = 1664;
                z = false;
                z2 = false;
                z3 = false;
                spannableString5 = null;
                spannableString3 = null;
            } else {
                spannableString5 = aVar.f40831i;
                j5 = 1792;
                z = aVar.f40833k;
                spannableString3 = aVar.f40832j;
                j6 = 1664;
                z2 = aVar.f40835m;
                z3 = aVar.f40834l;
            }
            if ((j2 & 1538) != 0) {
                j7 = 1600;
                ObservableInt observableInt7 = aVar != null ? aVar.f40824a : null;
                R(1, observableInt7);
                if (observableInt7 != null) {
                    i5 = observableInt7.b;
                }
                if ((j2 & 1540) != 0) {
                    if (aVar != null) {
                        observableFloat = aVar.n;
                    } else {
                        observableFloat = null;
                    }
                    j8 = 1568;
                    R(2, observableFloat);
                    if (observableFloat != null) {
                        f3 = observableFloat.b;
                    }
                } else {
                    j8 = 1568;
                }
                if ((j2 & 1544) == 0) {
                    i6 = 0;
                } else {
                    if (aVar != null) {
                        observableInt6 = aVar.f40830h;
                    } else {
                        observableInt6 = null;
                    }
                    R(3, observableInt6);
                    if (observableInt6 != null) {
                        i6 = observableInt6.b;
                    } else {
                        i6 = 0;
                    }
                }
                if ((j2 & 1552) == 0) {
                    i7 = 0;
                } else {
                    if (aVar != null) {
                        observableInt5 = aVar.f40828f;
                    } else {
                        observableInt5 = null;
                    }
                    R(4, observableInt5);
                    if (observableInt5 != null) {
                        i7 = observableInt5.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & j8) != 0) {
                    if (aVar != null) {
                        observableInt4 = aVar.f40827e;
                    } else {
                        observableInt4 = null;
                    }
                    j4 = 1552;
                    R(5, observableInt4);
                    if (observableInt4 != null) {
                        i8 = observableInt4.b;
                    }
                    if ((j2 & j7) == 0) {
                        i4 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt3 = aVar.b;
                        } else {
                            observableInt3 = null;
                        }
                        R(6, observableInt3);
                        if (observableInt3 != null) {
                            i4 = observableInt3.b;
                        } else {
                            i4 = 0;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            observableInt2 = aVar.f40829g;
                        } else {
                            observableInt2 = null;
                        }
                        j3 = j2;
                        R(7, observableInt2);
                        i3 = observableInt2 != null ? observableInt2.b : 0;
                        if ((j3 & j5) == 0) {
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                            i2 = 0;
                        } else {
                            if (aVar != null) {
                                observableInt = aVar.f40826d;
                            } else {
                                observableInt = null;
                            }
                            R(8, observableInt);
                            if (observableInt != null) {
                                i2 = observableInt.b;
                                spannableString = spannableString5;
                                spannableString2 = spannableString4;
                                f2 = f3;
                            } else {
                                spannableString = spannableString5;
                                spannableString2 = spannableString4;
                                f2 = f3;
                                i2 = 0;
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    if ((j3 & j5) == 0) {
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f40826d;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                        } else {
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                            i2 = 0;
                        }
                    }
                } else {
                    j4 = 1552;
                }
                i8 = 0;
                if ((j2 & j7) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt3 = aVar.b;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.f40829g;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = j2;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j5) == 0) {
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f40826d;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                        } else {
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    spannableString = spannableString5;
                    spannableString2 = spannableString4;
                    f2 = f3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f40826d;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                    } else {
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                        i2 = 0;
                    }
                }
            } else {
                j7 = 1600;
            }
            i5 = 0;
            if ((j2 & 1540) != 0) {
                if (aVar != null) {
                    observableFloat = aVar.n;
                } else {
                    observableFloat = null;
                }
                j8 = 1568;
                R(2, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            } else {
                j8 = 1568;
            }
            if ((j2 & 1544) == 0) {
                i6 = 0;
            } else {
                if (aVar != null) {
                    observableInt6 = aVar.f40830h;
                } else {
                    observableInt6 = null;
                }
                R(3, observableInt6);
                if (observableInt6 != null) {
                    i6 = observableInt6.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & 1552) == 0) {
                i7 = 0;
            } else {
                if (aVar != null) {
                    observableInt5 = aVar.f40828f;
                } else {
                    observableInt5 = null;
                }
                R(4, observableInt5);
                if (observableInt5 != null) {
                    i7 = observableInt5.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & j8) != 0) {
                if (aVar != null) {
                    observableInt4 = aVar.f40827e;
                } else {
                    observableInt4 = null;
                }
                j4 = 1552;
                R(5, observableInt4);
                if (observableInt4 != null) {
                    i8 = observableInt4.b;
                }
                if ((j2 & j7) == 0) {
                    i4 = 0;
                } else {
                    if (aVar != null) {
                        observableInt3 = aVar.b;
                    } else {
                        observableInt3 = null;
                    }
                    R(6, observableInt3);
                    if (observableInt3 != null) {
                        i4 = observableInt3.b;
                    } else {
                        i4 = 0;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableInt2 = aVar.f40829g;
                    } else {
                        observableInt2 = null;
                    }
                    j3 = j2;
                    R(7, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j3 & j5) == 0) {
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                        i2 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt = aVar.f40826d;
                        } else {
                            observableInt = null;
                        }
                        R(8, observableInt);
                        if (observableInt != null) {
                            i2 = observableInt.b;
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                        } else {
                            spannableString = spannableString5;
                            spannableString2 = spannableString4;
                            f2 = f3;
                            i2 = 0;
                        }
                    }
                } else {
                    j3 = j2;
                }
                if ((j3 & j5) == 0) {
                    spannableString = spannableString5;
                    spannableString2 = spannableString4;
                    f2 = f3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f40826d;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                    } else {
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                        i2 = 0;
                    }
                }
            } else {
                j4 = 1552;
            }
            i8 = 0;
            if ((j2 & j7) == 0) {
                i4 = 0;
            } else {
                if (aVar != null) {
                    observableInt3 = aVar.b;
                } else {
                    observableInt3 = null;
                }
                R(6, observableInt3);
                if (observableInt3 != null) {
                    i4 = observableInt3.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & j6) != 0) {
                if (aVar != null) {
                    observableInt2 = aVar.f40829g;
                } else {
                    observableInt2 = null;
                }
                j3 = j2;
                R(7, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j3 & j5) == 0) {
                    spannableString = spannableString5;
                    spannableString2 = spannableString4;
                    f2 = f3;
                    i2 = 0;
                } else {
                    if (aVar != null) {
                        observableInt = aVar.f40826d;
                    } else {
                        observableInt = null;
                    }
                    R(8, observableInt);
                    if (observableInt != null) {
                        i2 = observableInt.b;
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                    } else {
                        spannableString = spannableString5;
                        spannableString2 = spannableString4;
                        f2 = f3;
                        i2 = 0;
                    }
                }
            } else {
                j3 = j2;
            }
            if ((j3 & j5) == 0) {
                spannableString = spannableString5;
                spannableString2 = spannableString4;
                f2 = f3;
                i2 = 0;
            } else {
                if (aVar != null) {
                    observableInt = aVar.f40826d;
                } else {
                    observableInt = null;
                }
                R(8, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    spannableString = spannableString5;
                    spannableString2 = spannableString4;
                    f2 = f3;
                } else {
                    spannableString = spannableString5;
                    spannableString2 = spannableString4;
                    f2 = f3;
                    i2 = 0;
                }
            }
        } else {
            j3 = j2;
            j4 = 1552;
            j5 = 1792;
            j6 = 1664;
            j7 = 1600;
            j8 = 1568;
            f2 = 0.0f;
            i2 = 0;
            i3 = 0;
            spannableString = null;
            i4 = 0;
            spannableString2 = null;
            z = false;
            spannableString3 = null;
            z2 = false;
            z3 = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
        }
        if ((j3 & j4) != 0) {
            ((IconTextView) this.y).setTextColor(i7);
        }
        if ((j3 & 1544) != 0) {
            ((IconTextView) this.y).setTextSize(0, i6);
        }
        if ((j3 & j5) != 0) {
            m.d((IconTextView) this.y, i2);
        }
        if ((j3 & j6) != 0) {
            ((IconTextView) this.y).setFontIcon(i3);
        }
        if ((j3 & 1537) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.A, spannableString2);
        }
        if ((j3 & 1536) != 0) {
            androidx.camera.core.impl.utils.executor.i.g0((DlsTextView) this.A, z2);
            com.bumptech.glide.d.y0((TextView) this.z, spannableString);
            androidx.camera.core.impl.utils.executor.i.g0((TextView) this.z, z);
            com.bumptech.glide.d.y0((TextView) this.B, spannableString3);
            androidx.camera.core.impl.utils.executor.i.g0((TextView) this.B, z3);
        }
        if ((j3 & 1538) != 0) {
            com.facebook.appevents.c.y0((DlsTextView) this.A, i5);
        }
        if ((j3 & 1540) != 0) {
            m.f0((TextView) this.z, f2);
        }
        if ((j3 & j7) != 0) {
            com.facebook.appevents.c.y0((TextView) this.z, i4);
            com.facebook.appevents.c.y0((TextView) this.B, i4);
        }
        if ((j3 & j8) != 0) {
            m.d((LinearLayout) this.D, i8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    private final void c0() {
        long j2;
        int iIntValue;
        int i2;
        h1 h1Var;
        String str;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.feature.diagnostics.filestorage.items.b bVar = (in.swiggy.android.feature.diagnostics.filestorage.items.b) this.C;
        long j3 = 7 & j2;
        boolean z = false;
        String str2 = null;
        if (j3 != 0) {
            ObservableInt observableInt = bVar != null ? bVar.F : null;
            R(0, observableInt);
            i2 = observableInt != null ? observableInt.b : 0;
            if ((j2 & 6) == 0 || bVar == null) {
                iIntValue = 0;
            } else {
                String strK4 = bVar.k4();
                h1 h1Var2 = (h1) this.D;
                if (h1Var2 == null) {
                    h1Var2 = new h1(8);
                    this.D = h1Var2;
                }
                h1Var2.b = bVar;
                boolean z2 = bVar.D;
                String str3 = bVar.w;
                iIntValue = ((Number) bVar.x.getF87262a()).intValue();
                h1Var = h1Var2;
                z = z2;
                str = strK4;
                str2 = str3;
            }
            if ((j2 & 6) != 0) {
                com.facebook.appevents.c.z0((IconTextView) this.y, z);
                m.i0((TextView) this.z, iIntValue);
                com.bumptech.glide.d.y0((TextView) this.z, str2);
                com.facebook.appevents.c.o0((LinearLayout) this.A, h1Var);
                com.bumptech.glide.d.y0((TextView) this.B, str);
            }
            if (j3 != 0 || z.p < 11) {
            }
            ((IconTextView) this.y).setRotation(i2);
            return;
        }
        iIntValue = 0;
        i2 = 0;
        h1Var = null;
        str = null;
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.z0((IconTextView) this.y, z);
            m.i0((TextView) this.z, iIntValue);
            com.bumptech.glide.d.y0((TextView) this.z, str2);
            com.facebook.appevents.c.o0((LinearLayout) this.A, h1Var);
            com.bumptech.glide.d.y0((TextView) this.B, str);
        }
        if (j3 != 0) {
        }
    }

    private final void d0() {
        long j2;
        String str;
        h1 h1Var;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.irctc.a aVar = (in.swiggy.android.irctc.a) this.y;
        long j3 = j2 & 3;
        if (j3 == 0 || aVar == null) {
            str = null;
            h1Var = null;
            str2 = null;
            str3 = null;
        } else {
            str = "Oops! Something went wrong";
            h1Var = (h1) this.D;
            if (h1Var == null) {
                h1Var = new h1(9);
                this.D = h1Var;
            }
            h1Var.b = aVar;
            str2 = aVar.b;
            str3 = "Please give it another try.";
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D((ImageView) this.z, str2);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str3);
            com.facebook.appevents.c.o0((CardView) this.C, h1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    private final void e0() {
        long j2;
        long j3;
        long j4;
        in.swiggy.android.listingkit.model.a aVar;
        String str;
        Font font;
        h1 h1Var;
        String str2;
        int iIntValue;
        int iIntValue2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        o oVar = (o) this.C;
        long j5 = 7;
        long j6 = j2 & 7;
        long j7 = 6;
        boolean z3 = false;
        if (j6 != 0) {
            if ((j2 & 6) == 0 || oVar == null) {
                j7 = 6;
                j4 = 16;
                aVar = null;
                str = null;
                font = null;
                h1Var = null;
                str2 = null;
                iIntValue = 0;
                iIntValue2 = 0;
            } else {
                str2 = oVar.f50331c;
                aVar = (in.swiggy.android.listingkit.model.a) oVar.f50338j.getF87262a();
                str = oVar.f50332d;
                iIntValue = ((Number) oVar.f50336h.getF87262a()).intValue();
                iIntValue2 = ((Number) oVar.f50337i.getF87262a()).intValue();
                j4 = 16;
                font = oVar.f50335g;
                h1Var = (h1) this.D;
                if (h1Var == null) {
                    h1Var = new h1(10);
                    this.D = h1Var;
                }
                h1Var.b = oVar;
            }
            z = oVar != null ? oVar.f50333e : false;
            if (j6 != 0) {
                j2 = z ? j2 | j4 : j2 | 8;
            }
        } else {
            j3 = 0;
            j5 = 7;
            j7 = 6;
            j4 = 16;
            aVar = null;
            str = null;
            font = null;
            h1Var = null;
            str2 = null;
            iIntValue = 0;
            iIntValue2 = 0;
            z = false;
        }
        if ((j2 & j4) == j3) {
            z2 = false;
        } else {
            ObservableBoolean observableBoolean = oVar != null ? oVar.f50334f : null;
            R(0, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            } else {
                z2 = false;
            }
        }
        long j8 = j2 & j5;
        if (j8 != j3 && z) {
            z3 = z2;
        }
        if ((j2 & j7) != j3) {
            com.bumptech.glide.d.y0((TextView) this.z, str);
            com.facebook.appevents.c.o0((ConstraintLayout) this.A, h1Var);
            w.s((ConstraintLayout) this.A, aVar);
            com.bumptech.glide.d.y0((TextView) this.B, str2);
            androidx.compose.foundation.text.contextmenu.internal.z.Q((TextView) this.B, font);
            ((TextView) this.B).setTextColor(iIntValue);
            if (z.p >= 21) {
                ((AppCompatImageView) this.y).setImageTintList(ColorStateList.valueOf(iIntValue2));
            }
        }
        if (j8 != j3) {
            com.facebook.appevents.c.z0((TextView) this.z, z3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code duplicated, block: B:75:0x0114  */
    /* JADX WARN: Code duplicated, block: B:76:0x0117  */
    /* JADX WARN: Code duplicated, block: B:80:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0122  */
    /* JADX WARN: Code duplicated, block: B:83:0x0127  */
    /* JADX WARN: Code duplicated, block: B:86:0x012f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    private final void f0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        boolean z;
        String str;
        Drawable drawable;
        in.swiggy.android.dls.span.e eVar;
        String str2;
        TextStyleV2 textStyleV2;
        int placeHolderImageRes;
        String str3;
        TextColor textColor;
        String string;
        Drawable drawableQ;
        ObservableInt observableInt;
        ObservableField observableField;
        int length;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableField observableField4;
        boolean z2;
        String str4;
        String str5;
        StringBuilder sb;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.searchsuggestion.o oVar = (in.swiggy.android.searchsuggestion.o) this.D;
        if ((255 & j2) != 0) {
            long j7 = j2 & 192;
            if (j7 != 0) {
                if (oVar != null) {
                    str4 = oVar.t;
                    j4 = 224;
                    str5 = (String) oVar.j2.getF87262a();
                    eVar = oVar.v;
                    j5 = 208;
                    z2 = oVar.z2;
                    sb = oVar.k2;
                } else {
                    j4 = 224;
                    j5 = 208;
                    z2 = false;
                    str4 = null;
                    str5 = null;
                    eVar = null;
                    sb = null;
                }
                if (j7 != 0) {
                    j2 |= z2 ? 512L : 256L;
                }
                drawableQ = com.bumptech.glide.e.q(((AppCompatImageView) this.y).getContext(), z2 ? in.swiggy.android.searchsuggestion.i.show_category_home : AbstractC0233r.search_icon);
                j6 = 200;
                string = ((ConstraintLayout) this.z).getResources().getString(n.search_suggestions_content_desc, str4, sb, str5);
            } else {
                j4 = 224;
                j5 = 208;
                j6 = 200;
                string = null;
                drawableQ = null;
                eVar = null;
            }
            if ((j2 & 193) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = oVar != null ? oVar.y : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 194) != 0) {
                if (oVar != null) {
                    observableField4 = oVar.D;
                    placeHolderImageRes = oVar.getPlaceHolderImageRes();
                } else {
                    placeHolderImageRes = 0;
                    observableField4 = null;
                }
                R(1, observableField4);
                str2 = observableField4 != null ? (String) observableField4.e() : null;
                if ((j2 & 196) == 0) {
                    textColor = null;
                } else {
                    if (oVar != null) {
                        observableField3 = oVar.S;
                    } else {
                        observableField3 = null;
                    }
                    R(2, observableField3);
                    if (observableField3 != null) {
                        textColor = (TextColor) observableField3.e();
                    } else {
                        textColor = null;
                    }
                }
                if ((j2 & j6) == 0) {
                    textStyleV2 = null;
                } else {
                    if (oVar != null) {
                        observableField2 = oVar.y2;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        textStyleV2 = (TextStyleV2) observableField2.e();
                    } else {
                        textStyleV2 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (oVar != null) {
                        observableField = oVar.x2;
                    } else {
                        observableField = null;
                    }
                    R(4, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        length = str3.length();
                    } else {
                        length = 0;
                    }
                    boolean z3 = length > 0;
                    if ((j2 & j4) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.f58708g;
                        } else {
                            observableInt = null;
                        }
                        j3 = 196;
                        R(5, observableInt);
                        i2 = observableInt != null ? observableInt.b : 0;
                        drawable = drawableQ;
                        str = string;
                        z = z3;
                    } else {
                        j3 = 196;
                    }
                    drawable = drawableQ;
                    str = string;
                    z = z3;
                } else {
                    str3 = null;
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.f58708g;
                    } else {
                        observableInt = null;
                    }
                    j3 = 196;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    drawable = drawableQ;
                    str = string;
                    z = z3;
                } else {
                    j3 = 196;
                }
                drawable = drawableQ;
                str = string;
                z = z3;
            } else {
                placeHolderImageRes = 0;
            }
            if ((j2 & 196) == 0) {
                textColor = null;
            } else {
                if (oVar != null) {
                    observableField3 = oVar.S;
                } else {
                    observableField3 = null;
                }
                R(2, observableField3);
                if (observableField3 != null) {
                    textColor = (TextColor) observableField3.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & j6) == 0) {
                textStyleV2 = null;
            } else {
                if (oVar != null) {
                    observableField2 = oVar.y2;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    textStyleV2 = (TextStyleV2) observableField2.e();
                } else {
                    textStyleV2 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (oVar != null) {
                    observableField = oVar.x2;
                } else {
                    observableField = null;
                }
                R(4, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    length = str3.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                }
                if ((j2 & j4) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.f58708g;
                    } else {
                        observableInt = null;
                    }
                    j3 = 196;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    drawable = drawableQ;
                    str = string;
                    z = z3;
                } else {
                    j3 = 196;
                }
                drawable = drawableQ;
                str = string;
                z = z3;
            } else {
                str3 = null;
            }
            if ((j2 & j4) != 0) {
                if (oVar != null) {
                    observableInt = oVar.f58708g;
                } else {
                    observableInt = null;
                }
                j3 = 196;
                R(5, observableInt);
                if (observableInt != null) {
                }
                drawable = drawableQ;
                str = string;
                z = z3;
            } else {
                j3 = 196;
            }
            drawable = drawableQ;
            str = string;
            z = z3;
        } else {
            j3 = 196;
            j4 = 224;
            j5 = 208;
            j6 = 200;
            i2 = 0;
            i3 = 0;
            z = false;
            str = null;
            drawable = null;
            eVar = null;
            str2 = null;
            textStyleV2 = null;
            placeHolderImageRes = 0;
            str3 = null;
            textColor = null;
        }
        if ((j2 & 192) != 0) {
            if (z.p >= 4) {
                ((ConstraintLayout) this.z).setContentDescription(str);
            }
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar);
            ((AppCompatImageView) this.y).setImageDrawable(drawable);
        }
        if ((128 & j2) != 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.z;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(n.action_select), null, null, null, null);
        }
        if ((j2 & 193) != 0) {
            SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) this.B;
            swiggyRoundImageView.getClass();
            if (i3 != 0) {
                swiggyRoundImageView.setBackground(swiggyRoundImageView.getContext().getDrawable(i3));
            }
        }
        if ((j2 & j4) != 0) {
            ((SwiggyRoundImageView) this.B).setCornerRadius(i2);
        }
        if ((j2 & 194) != 0) {
            l.J((SwiggyRoundImageView) this.B, str2, new ColorDrawable(placeHolderImageRes), BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0((DlsTextView) this.C, z);
            ((DlsTextView) this.C).setText(str3);
        }
        if ((j2 & j6) != 0) {
            u.p((DlsTextView) this.C, textStyleV2);
        }
        if ((j2 & j3) != 0) {
            u.n((DlsTextView) this.C, textColor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i0() {
        long j2;
        String str;
        i2 i2Var;
        i2 i2Var2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.feature.themedrop.c cVar = (in.swiggy.android.feature.themedrop.c) this.A;
        long j3 = 7 & j2;
        i2 i2Var3 = null;
        String strL = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || cVar == null) {
                i2Var = null;
                i2Var2 = null;
            } else {
                i2Var = (i2) this.C;
                if (i2Var == null) {
                    i2Var = new i2(1);
                    this.C = i2Var;
                }
                i2Var.b = cVar;
                i2Var2 = (i2) this.D;
                if (i2Var2 == null) {
                    i2Var2 = new i2(0);
                    this.D = i2Var2;
                }
                i2Var2.b = cVar;
            }
            MutableLiveData mutableLiveData = cVar != null ? cVar.f50530e : null;
            O(0, mutableLiveData);
            PopupInfo popupInfo = mutableLiveData != null ? (PopupInfo) mutableLiveData.getValue() : null;
            String image = popupInfo != null ? popupInfo.getImage() : null;
            if (cVar != null) {
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f50529d;
                strL = in.swiggy.android.commons.utils.contextservice.c.l(cVar2, -1, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d(), image, null, 56);
            }
            str = strL;
            i2Var3 = i2Var2;
        } else {
            str = null;
            i2Var = null;
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0((SwiggyImageView) this.y, i2Var3);
            com.facebook.appevents.c.o0((SwiggyImageView) this.B, i2Var);
            com.facebook.appevents.c.o0((ConstraintLayout) this.z, i2Var3);
        }
        if (j3 != 0) {
            l.K((SwiggyImageView) this.B, str, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    private final void j0() {
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        k kVar;
        int i2;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) this.C;
        String str4 = null;
        if ((127 & j2) != 0) {
            str3 = ((j2 & 69) == 0 || fVar == null) ? null : fVar.f68432g;
            str2 = ((j2 & 73) == 0 || fVar == null) ? null : fVar.f68433h;
            if ((j2 & 97) == j3) {
                j4 = 67;
                kVar = null;
            } else {
                e0 e0Var = fVar != null ? fVar.f68436k : null;
                if (e0Var != null) {
                    j4 = 67;
                    kVar = (k) this.D;
                    if (kVar == null) {
                        kVar = new k(3);
                        this.D = kVar;
                    }
                    kVar.b = e0Var;
                } else {
                    j4 = 67;
                    kVar = null;
                }
            }
            if ((j2 & 81) != j3 && fVar != null) {
                str4 = fVar.f68434i;
            }
            if ((j2 & j4) == j3 || fVar == null) {
                str = str4;
            } else {
                i2 = fVar.f68431f;
                str = str4;
            }
            if ((j2 & 81) != j3) {
                com.bumptech.glide.d.y0((NormalButton) this.y, str);
            }
            if ((j2 & 97) != j3) {
                com.facebook.appevents.c.o0((NormalButton) this.y, kVar);
            }
            if ((64 & j2) != j3) {
                ((NormalButton) this.y).setButtonType(ButtonType.Primary);
            }
            if ((j2 & 73) != j3) {
                com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
            }
            if ((j2 & 69) != j3) {
                com.bumptech.glide.d.y0((DlsTextView) this.z, str3);
            }
            if ((j2 & j4) != j3) {
                l.D((ImageView) this.B, i2);
            }
        }
        j3 = 0;
        j4 = 67;
        str = null;
        str2 = null;
        str3 = null;
        kVar = null;
        i2 = 0;
        if ((j2 & 81) != j3) {
            com.bumptech.glide.d.y0((NormalButton) this.y, str);
        }
        if ((j2 & 97) != j3) {
            com.facebook.appevents.c.o0((NormalButton) this.y, kVar);
        }
        if ((64 & j2) != j3) {
            ((NormalButton) this.y).setButtonType(ButtonType.Primary);
        }
        if ((j2 & 73) != j3) {
            com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
        }
        if ((j2 & 69) != j3) {
            com.bumptech.glide.d.y0((DlsTextView) this.z, str3);
        }
        if ((j2 & j4) != j3) {
            l.D((ImageView) this.B, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    private final void l0() {
        long j2;
        long j3;
        long j4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String strE;
        String str;
        String strA;
        String str2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        i0 i0Var = (i0) this.C;
        String str3 = null;
        if ((31 & j2) != 0) {
            if ((j2 & 21) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = i0Var != null ? i0Var.f43451h : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            long j5 = j2 & 20;
            j3 = 28;
            if (j5 != 0) {
                Variation variation = i0Var != null ? i0Var.f43449f : null;
                if (variation != null) {
                    strA = variation.a();
                    j4 = 22;
                    str = variation.mName;
                    strE = variation.e();
                } else {
                    j4 = 22;
                    strE = null;
                    str = null;
                    strA = null;
                }
                z4 = strA == null;
                z5 = str == null;
                if (j5 != 0) {
                    j2 |= z4 ? 64L : 32L;
                }
                if ((j2 & 20) != 0) {
                    j2 |= z5 ? 256L : 128L;
                }
            } else {
                j4 = 22;
                z4 = false;
                z5 = false;
                strE = null;
                str = null;
                strA = null;
            }
            if ((j2 & j4) == 0) {
                z3 = false;
            } else {
                ObservableBoolean observableBoolean2 = i0Var != null ? i0Var.f43450g : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 28) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean3 = i0Var != null ? i0Var.f43452i : null;
                R(3, observableBoolean3);
                if (observableBoolean3 != null) {
                    z = observableBoolean3.b;
                } else {
                    z = false;
                }
            }
        } else {
            j3 = 28;
            j4 = 22;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            strE = null;
            str = null;
            strA = null;
        }
        long j6 = 20 & j2;
        if (j6 != 0) {
            String str4 = z4 ? "" : strA;
            if (z5) {
                str = "";
            }
            String str5 = str4;
            str3 = str;
            str2 = str5;
        } else {
            str2 = null;
        }
        if (j6 != 0) {
            com.bumptech.glide.d.y0((SwiggyTextView) this.D, str3);
            com.bumptech.glide.d.y0((SwiggyTextView) this.y, str2);
            com.bumptech.glide.d.y0((SwiggyTextView) this.z, str3);
            VegIndicator vegIndicator = (VegIndicator) this.B;
            vegIndicator.setIsVeg(strE);
            vegIndicator.setVegIcon(strE);
            vegIndicator.setVisibility(0);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((SwiggyTextView) this.y, z);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.utils.toolargetool.d.F((AppCompatRadioButton) this.A, z3);
        }
        if ((j2 & 21) != 0) {
            ((AppCompatRadioButton) this.A).setEnabled(z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    private final void m0() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        int i2;
        boolean z;
        int i3;
        String str;
        int i4;
        String subtext;
        boolean z2;
        int iN;
        TextColor textColor;
        int i5;
        boolean z3;
        long j6;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean;
        boolean z4;
        int i6;
        long j7;
        in.swiggy.android.tejas.commons.feature.g gVar;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.instamart_widgets.colorvariant.e eVar = (in.swiggy.android.instamart_widgets.colorvariant.e) this.B;
        long j8 = 127 & j2;
        long j9 = 100;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            if ((j2 & 97) == 0) {
                i3 = 0;
            } else {
                ObservableInt observableInt2 = eVar != null ? eVar.f54502h : null;
                R(0, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                } else {
                    i3 = 0;
                }
            }
            if ((j2 & 98) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt3 = eVar != null ? eVar.f54501g : null;
                R(1, observableInt3);
                if (observableInt3 != null) {
                    i5 = observableInt3.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & 100) != 0) {
                j4 = 112;
                ObservableField observableField = eVar != null ? eVar.f54500f : null;
                R(2, observableField);
                str = observableField != null ? (String) observableField.e() : null;
                z3 = !(str != null ? str.isEmpty() : false);
            } else {
                j4 = 112;
                str = null;
                z3 = false;
            }
            if ((j2 & 96) != 0) {
                j5 = 104;
                if (eVar != null) {
                    gVar = eVar.f54496a;
                    f3 = eVar.f54504j;
                } else {
                    gVar = null;
                }
                subtext = gVar != null ? gVar.getSubtext() : null;
                z2 = (subtext != null ? subtext.length() : 0) > 0;
                j6 = j2 & j5;
                j3 = 96;
                if (j6 != 0) {
                    if (eVar != null) {
                        observableBoolean = eVar.f54499e;
                    } else {
                        observableBoolean = null;
                    }
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j6 != 0) {
                        if (z4) {
                            j7 = 1280;
                        } else {
                            j7 = 640;
                        }
                        j2 |= j7;
                    }
                    if (z4) {
                        textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                    } else {
                        textColor = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                    }
                    DlsTextView dlsTextView = (DlsTextView) this.A;
                    if (z4) {
                        i6 = in.swiggy.android.widget.commons.e.primary_blue;
                    } else {
                        i6 = in.swiggy.android.instamart_widgets.b.color_f2f2f3;
                    }
                    iN = z.n(dlsTextView, i6);
                } else {
                    iN = 0;
                    textColor = null;
                }
                if ((j2 & j4) == 0) {
                    i2 = i5;
                    z = z3;
                    f2 = f3;
                    i4 = 0;
                } else {
                    if (eVar != null) {
                        observableInt = eVar.f54503i;
                    } else {
                        observableInt = null;
                    }
                    R(4, observableInt);
                    if (observableInt != null) {
                        boolean z5 = z3;
                        i4 = observableInt.b;
                        i2 = i5;
                        z = z5;
                        f2 = f3;
                    } else {
                        i2 = i5;
                        z = z3;
                        f2 = f3;
                        i4 = 0;
                    }
                }
            } else {
                j5 = 104;
                subtext = null;
            }
            j6 = j2 & j5;
            j3 = 96;
            if (j6 != 0) {
                if (eVar != null) {
                    observableBoolean = eVar.f54499e;
                } else {
                    observableBoolean = null;
                }
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if (j6 != 0) {
                    if (z4) {
                        j7 = 1280;
                    } else {
                        j7 = 640;
                    }
                    j2 |= j7;
                }
                if (z4) {
                    textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                } else {
                    textColor = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                }
                DlsTextView dlsTextView2 = (DlsTextView) this.A;
                if (z4) {
                    i6 = in.swiggy.android.widget.commons.e.primary_blue;
                } else {
                    i6 = in.swiggy.android.instamart_widgets.b.color_f2f2f3;
                }
                iN = z.n(dlsTextView2, i6);
            } else {
                iN = 0;
                textColor = null;
            }
            if ((j2 & j4) == 0) {
                i2 = i5;
                z = z3;
                f2 = f3;
                i4 = 0;
            } else {
                if (eVar != null) {
                    observableInt = eVar.f54503i;
                } else {
                    observableInt = null;
                }
                R(4, observableInt);
                if (observableInt != null) {
                    boolean z6 = z3;
                    i4 = observableInt.b;
                    i2 = i5;
                    z = z6;
                    f2 = f3;
                } else {
                    i2 = i5;
                    z = z3;
                    f2 = f3;
                    i4 = 0;
                }
            }
        } else {
            j3 = 96;
            j9 = 100;
            j4 = 112;
            j5 = 104;
            f2 = 0.0f;
            i2 = 0;
            z = false;
            i3 = 0;
            str = null;
            i4 = 0;
            subtext = null;
            z2 = false;
            iN = 0;
            textColor = null;
        }
        if ((j2 & j9) != 0) {
            com.facebook.appevents.c.z0((DlsTextView) this.A, z);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
        }
        if ((j2 & j5) != 0) {
            if (z.p >= 21) {
                ((DlsTextView) this.A).setBackgroundTintList(ColorStateList.valueOf(iN));
            }
            u.n((DlsTextView) this.A, textColor);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((DlsTextView) this.y, z2);
            com.bumptech.glide.d.y0((DlsTextView) this.y, subtext);
            ((View) this.C).setAlpha(f2);
        }
        if ((64 & j2) != 0) {
            com.facebook.appevents.c.o0((MaterialCardView) this.z, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.D);
        }
        if ((j2 & 98) != 0) {
            ((MaterialCardView) this.z).setStrokeColor(i2);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.swiggylynx.utils.f.M((MaterialCardView) this.z, i3);
        }
        if ((j2 & j4) != 0) {
            View view = (View) this.C;
            view.getClass();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(i4);
            view.setBackground(gradientDrawable);
        }
    }

    private final void n0() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        String str;
        in.swiggy.android.dls.imageloading.h hVar;
        in.swiggy.android.dls.imageloading.h hVar2;
        String str2;
        String str3;
        String str4;
        String str5;
        in.swiggy.android.instamart_widgets.inlinebanner.usecase.c cVarS3;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.instamart_widgets.inlinebanner.d dVar = (in.swiggy.android.instamart_widgets.inlinebanner.d) this.C;
        long j4 = j2 & 3;
        boolean z3 = false;
        String str6 = null;
        if (j4 != 0) {
            if (dVar != null) {
                hVar = (in.swiggy.android.dls.imageloading.h) dVar.L.getF87262a();
                hVar2 = (in.swiggy.android.dls.imageloading.h) dVar.K.getF87262a();
                cVarS3 = dVar.S3();
            } else {
                cVarS3 = null;
                hVar = null;
                hVar2 = null;
            }
            in.swiggy.android.instamart_widgets.inlinebanner.usecase.f fVarQ = cVarS3 != null ? cVarS3.q() : null;
            if (fVarQ != null) {
                str2 = fVarQ.f54668c;
                str3 = fVarQ.b;
                str4 = fVarQ.f54669d;
                str = fVarQ.f54667a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
            }
            boolean z4 = fVarQ != null;
            boolean z5 = str3 == null;
            z3 = str == null;
            if (j4 != 0) {
                j2 |= z5 ? 8L : 4L;
            }
            if ((j2 & 3) != j3) {
                j2 |= z3 ? 32L : 16L;
            }
            z2 = z4;
            z = z3;
            z3 = z5;
        } else {
            j3 = 0;
            z = false;
            z2 = false;
            str = null;
            hVar = null;
            hVar2 = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        long j5 = j2 & 3;
        if (j5 != j3) {
            str6 = z3 ? "" : str3;
            str5 = z ? "" : str;
        } else {
            str5 = null;
        }
        if (j5 != j3) {
            ImageCard imageCard = (ImageCard) this.y;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
            u.f(imageCard, str6, hVar, bucketKey$BucketKeyValue);
            u.f((ImageCard) this.z, str5, hVar2, bucketKey$BucketKeyValue);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str4);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
            com.facebook.appevents.c.z0((ConstraintLayout) this.D, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    private final void p0() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int iF;
        int i2;
        String str;
        ArrayList arrayList;
        b1 b1Var;
        String str2;
        String string;
        boolean z2;
        Integer num;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.mxn.coloredChips.g gVar = (in.swiggy.android.mxn.coloredChips.g) this.D;
        long j6 = 24;
        boolean z3 = false;
        if ((31 & j2) != 0) {
            if ((j2 & 24) != 0) {
                if (gVar != null) {
                    str = gVar.f58407m;
                    num = gVar.o;
                    j3 = 28;
                    i2 = gVar.v;
                    arrayList = gVar.u;
                    j4 = 26;
                    b1Var = (b1) gVar.f58406l.getF87262a();
                    str2 = gVar.n;
                } else {
                    j3 = 28;
                    j4 = 26;
                    i2 = 0;
                    num = null;
                    str = null;
                    arrayList = null;
                    b1Var = null;
                    str2 = null;
                }
                j5 = 25;
                string = ((DlsTextView) this.C).getResources().getString(n.search_recent_content_desc, str);
                iF = z.F(num);
            } else {
                j3 = 28;
                j4 = 26;
                j5 = 25;
                iF = 0;
                i2 = 0;
                str = null;
                arrayList = null;
                b1Var = null;
                str2 = null;
                string = null;
            }
            if ((j2 & j5) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = gVar != null ? gVar.r : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableBoolean observableBoolean2 = gVar != null ? gVar.p : null;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                }
            }
            if ((j2 & j3) != 0) {
                R(2, gVar != null ? gVar.q : null);
            }
            z = z3;
            z3 = z2;
        } else {
            j6 = 24;
            j3 = 28;
            j4 = 26;
            j5 = 25;
            z = false;
            iF = 0;
            i2 = 0;
            str = null;
            arrayList = null;
            b1Var = null;
            str2 = null;
            string = null;
        }
        long j7 = j2 & j6;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59456h.getF87262a() : null;
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0((RecyclerView) this.y, z3);
            RecyclerView recyclerView = (RecyclerView) this.y;
            Boolean boolValueOf = Boolean.valueOf(z3);
            recyclerView.getClass();
            if (boolValueOf.equals(Boolean.TRUE)) {
                recyclerView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                x xVar = new x(recyclerView, 1);
                if (recyclerView.getWidth() > 0) {
                    xVar.invoke();
                } else if (recyclerView.isLaidOut()) {
                    recyclerView.post(new in.swiggy.android.imOverlay.ui.b(xVar, 11));
                } else {
                    recyclerView.getViewTreeObserver().addOnPreDrawListener(new androidx.core.splashscreen.b(2, recyclerView, xVar));
                }
            }
        }
        if (j7 != 0) {
            _COROUTINE.a.E((RecyclerView) this.y, b1Var);
            in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.y, arrayList);
            ((RecyclerView) this.y).u0(i2);
            in.swiggy.android.mvvm.bindingadapters.b.J0((RecyclerView) this.y, map, iF, true);
            ((DlsTextView) this.A).setText(str2);
            ((DlsTextView) this.C).setText(str);
            if (z.p >= 4) {
                ((DlsTextView) this.C).setContentDescription(string);
            }
        }
        if ((j2 & j3) != 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.z;
            int i3 = w.f58362a;
            constraintLayout.getClass();
            Context context = constraintLayout.getContext();
            String packageName = context.getPackageName();
            int identifier = context.getResources().getIdentifier("titleText", "id", packageName);
            int identifier2 = context.getResources().getIdentifier("subTitleText", "id", packageName);
            View viewFindViewById = constraintLayout.findViewById(identifier);
            View viewFindViewById2 = constraintLayout.findViewById(identifier2);
            if (viewFindViewById != null && viewFindViewById2 != null) {
                float f2 = 16.0f * constraintLayout.getResources().getDisplayMetrics().density;
                List<View> listJ = a0.j(viewFindViewById, viewFindViewById2);
                for (View view : listJ) {
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.setTranslationY(f2);
                    view.setVisibility(4);
                }
                for (View view2 : listJ) {
                    com.swiggy.gandalf.widgets.v2.h.g(view2.animate().alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(1050L).setDuration(300L)).withStartAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view2, 14)).start();
                }
            }
        }
        if ((j2 & j4) != 0) {
            w.m((BottomCropLottieView) this.B, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3  */
    private final void q0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        TextColor textColor;
        String str;
        String str2;
        c1 c1Var;
        in.swiggy.android.dls.cardcontainer.a aVar;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        String str3;
        TextColor textColor2;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        b0 b0Var = (b0) this.B;
        TextColor textColor3 = null;
        if ((63 & j2) != 0) {
            if ((j2 & 48) == 0 || b0Var == null) {
                j3 = 0;
                str = null;
                str2 = null;
                c1Var = null;
            } else {
                c1Var = (c1) this.D;
                if (c1Var == null) {
                    c1Var = new c1(17);
                    this.D = c1Var;
                }
                c1Var.b = b0Var;
                str = b0Var.f49774g;
                str2 = b0Var.f49775h;
            }
            if ((j2 & 49) != j3) {
                j5 = 56;
                ObservableField observableField4 = b0Var != null ? b0Var.f49776i : null;
                R(0, observableField4);
                if (observableField4 != null) {
                    aVar = (in.swiggy.android.dls.cardcontainer.a) observableField4.e();
                }
                if ((j2 & 52) != j3) {
                    if (b0Var != null) {
                        gVar = (in.swiggy.android.dls.imageloading.g) b0Var.n.getF87262a();
                        j6 = 50;
                        hVar = (in.swiggy.android.dls.imageloading.h) b0Var.o.getF87262a();
                        observableField3 = b0Var.f49779l;
                    } else {
                        j6 = 50;
                        gVar = null;
                        hVar = null;
                        observableField3 = null;
                    }
                    j4 = 52;
                    R(2, observableField3);
                    if (observableField3 != null) {
                        str3 = (String) observableField3.e();
                    } else {
                        str3 = null;
                    }
                } else {
                    j4 = 52;
                    j6 = 50;
                    gVar = null;
                    hVar = null;
                    str3 = null;
                }
                if ((j2 & j6) == j3) {
                    textColor2 = null;
                } else {
                    if (b0Var != null) {
                        observableField2 = b0Var.f49778k;
                    } else {
                        observableField2 = null;
                    }
                    R(1, observableField2);
                    if (observableField2 != null) {
                        textColor2 = (TextColor) observableField2.e();
                    } else {
                        textColor2 = null;
                    }
                }
                if ((j2 & j5) != j3) {
                    if (b0Var != null) {
                        observableField = b0Var.f49777j;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        textColor3 = (TextColor) observableField.e();
                    }
                }
                textColor = textColor3;
            } else {
                j5 = 56;
            }
            aVar = null;
            if ((j2 & 52) != j3) {
                if (b0Var != null) {
                    gVar = (in.swiggy.android.dls.imageloading.g) b0Var.n.getF87262a();
                    j6 = 50;
                    hVar = (in.swiggy.android.dls.imageloading.h) b0Var.o.getF87262a();
                    observableField3 = b0Var.f49779l;
                } else {
                    j6 = 50;
                    gVar = null;
                    hVar = null;
                    observableField3 = null;
                }
                j4 = 52;
                R(2, observableField3);
                if (observableField3 != null) {
                    str3 = (String) observableField3.e();
                } else {
                    str3 = null;
                }
            } else {
                j4 = 52;
                j6 = 50;
                gVar = null;
                hVar = null;
                str3 = null;
            }
            if ((j2 & j6) == j3) {
                textColor2 = null;
            } else {
                if (b0Var != null) {
                    observableField2 = b0Var.f49778k;
                } else {
                    observableField2 = null;
                }
                R(1, observableField2);
                if (observableField2 != null) {
                    textColor2 = (TextColor) observableField2.e();
                } else {
                    textColor2 = null;
                }
            }
            if ((j2 & j5) != j3) {
                if (b0Var != null) {
                    observableField = b0Var.f49777j;
                } else {
                    observableField = null;
                }
                R(3, observableField);
                if (observableField != null) {
                    textColor3 = (TextColor) observableField.e();
                }
            }
            textColor = textColor3;
        } else {
            j3 = 0;
            j4 = 52;
            j5 = 56;
            j6 = 50;
            textColor = null;
            str = null;
            str2 = null;
            c1Var = null;
            aVar = null;
            gVar = null;
            hVar = null;
            str3 = null;
            textColor2 = null;
        }
        if ((j2 & j4) != j3) {
            androidx.transition.o.B((AppCompatImageView) this.y, str3, hVar, gVar);
        }
        if ((j2 & 49) != j3) {
            ((CardContainer) this.C).setDataModel(aVar);
        }
        if ((j2 & 48) != j3) {
            com.facebook.appevents.c.o0((CardContainer) this.C, c1Var);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
            com.bumptech.glide.d.y0((DlsTextView) this.z, str);
        }
        if ((j2 & j5) != j3) {
            u.n((DlsTextView) this.A, textColor);
        }
        if ((j2 & j6) != j3) {
            u.n((DlsTextView) this.z, textColor2);
        }
    }

    private final void t0() {
        long j2;
        long j3;
        int i2;
        String strB;
        in.swiggy.android.dls.span.e eVar;
        c1 c1Var;
        int iF;
        in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        m0 m0Var = (m0) this.B;
        int i3 = 0;
        c1 c1Var2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) != 0) {
                if (m0Var != null) {
                    aVar = m0Var.f64207k;
                    eVar = m0Var.f64208l;
                    c1Var = (c1) this.D;
                    if (c1Var == null) {
                        c1Var = new c1(28);
                        this.D = c1Var;
                    }
                    c1Var.b = m0Var;
                } else {
                    c1Var = null;
                    aVar = null;
                    eVar = null;
                }
                strB = aVar != null ? aVar.b() : null;
            } else {
                j3 = 0;
                c1Var = null;
                strB = null;
                eVar = null;
            }
            if ((j2 & 13) != j3) {
                ObservableField observableField = m0Var != null ? m0Var.f64209m : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 14) != j3) {
                ObservableInt observableInt = m0Var != null ? m0Var.f64206j : null;
                R(1, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            c1Var2 = c1Var;
            i2 = i3;
            i3 = iF;
        } else {
            j3 = 0;
            i2 = 0;
            strB = null;
            eVar = null;
        }
        if ((12 & j2) != j3) {
            com.facebook.appevents.c.o0((FrameLayout) this.y, c1Var2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar);
            if (z.p >= 4) {
                ((DlsTextView) this.A).setContentDescription(strB);
            }
        }
        if ((j2 & 13) != j3) {
            ((CardView) this.C).setCardBackgroundColor(i3);
            m.Y((View) this.z, i3);
        }
        if ((j2 & 14) != j3) {
            m.i0((View) this.z, i2);
        }
        if ((j2 & 8) != j3) {
            DlsTextView dlsTextView = (DlsTextView) this.A;
            com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.searchsuggestion.l.action_search), null, null, null, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0115  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    private final void v0() {
        long j2;
        int i2;
        in.swiggy.android.dls.span.e eVarH1;
        String strX0;
        in.swiggy.android.widget.rxcards.viewmodels.item.i iVar;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.e eVar;
        OrderabilityCommunication orderabilityCommunication;
        String text;
        OrderabilityCommunication orderabilityCommunication2;
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.f fVar;
        TextMessage subTitle;
        String text2;
        TextMessage title;
        TextMessage subTitle2;
        TextMessage title2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.item.h hVar = (in.swiggy.android.widget.rxcards.viewmodels.item.h) this.D;
        long j3 = j2 & 3;
        boolean z = false;
        if (j3 == 0 || hVar == null) {
            i2 = 0;
            eVarH1 = null;
            strX0 = null;
            iVar = null;
            eVar = null;
        } else {
            iVar = hVar.Z;
            String str = hVar.x.getData().mImagePath;
            str.getClass();
            in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(hVar.p1, false, Integer.valueOf(hVar.A1), Integer.valueOf(hVar.C1), true, false, 496);
            in.swiggy.android.commonsui.utils.dls.i iVar2 = hVar.g1;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
            in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
            in.swiggy.dls.componentkit.nuggets.a aVar = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar2, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, bucketKey$BucketKeyValue, true, 8)));
            in.swiggy.android.dls.onelabel.e eVarF1 = hVar.f1();
            in.swiggy.android.widget.commons.offers.b bVar = hVar.G;
            RestaurantEntity restaurantEntity = hVar.x;
            Restaurant data = restaurantEntity.getData();
            IFeatureFlags iFeatureFlags = hVar.x1;
            OfferType offerTypeM = h0.M(data, g0.f(iFeatureFlags), g0.d(iFeatureFlags));
            in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVar = ((bVar.f69611h.length() <= 0 && !(in.swiggy.android.widget.rxcards.viewmodels.item.g.f77966a[offerTypeM.ordinal()] == 1)) || !hVar.e1.getData().q()) ? null : new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c(bVar.f69611h, bVar.f69612i, null, null, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(h0.L(restaurantEntity.getData(), false, g0.f(iFeatureFlags), g0.d(iFeatureFlags)), offerTypeM, 10), 12);
            Boolean boolValueOf = Boolean.valueOf(!hVar.e1.getData().q());
            String str2 = "";
            RestaurantEntity restaurantEntity2 = hVar.x;
            OrderabilityCommunication orderabilityCommunication3 = restaurantEntity2.getData().orderabilityCommunication;
            if (((orderabilityCommunication3 == null || (title2 = orderabilityCommunication3.getTitle()) == null) ? null : title2.getText()) != null) {
                orderabilityCommunication = restaurantEntity2.getData().orderabilityCommunication;
                if (orderabilityCommunication != null || (title = orderabilityCommunication.getTitle()) == null || (text = title.getText()) == null) {
                    text = "";
                }
                orderabilityCommunication2 = restaurantEntity2.getData().orderabilityCommunication;
                if (orderabilityCommunication2 != null && (subTitle = orderabilityCommunication2.getSubTitle()) != null && (text2 = subTitle.getText()) != null) {
                    str2 = text2;
                }
                fVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.f(text, str2);
            } else {
                OrderabilityCommunication orderabilityCommunication4 = restaurantEntity2.getData().orderabilityCommunication;
                if (((orderabilityCommunication4 == null || (subTitle2 = orderabilityCommunication4.getSubTitle()) == null) ? null : subTitle2.getText()) != null) {
                    orderabilityCommunication = restaurantEntity2.getData().orderabilityCommunication;
                    if (orderabilityCommunication != null) {
                        text = "";
                    } else {
                        text = "";
                    }
                    orderabilityCommunication2 = restaurantEntity2.getData().orderabilityCommunication;
                    if (orderabilityCommunication2 != null) {
                        str2 = text2;
                    }
                    fVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.f(text, str2);
                } else {
                    fVar = null;
                }
            }
            Boolean boolValueOf2 = Boolean.valueOf(hVar.v);
            boolean zA = in.swiggy.android.perfmetrics.utils.b.f62146a.a(hVar.x1);
            XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
            IFeatureFlags iFeatureFlags2 = hVar.x1;
            iFeatureFlags2.getClass();
            eVar = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.e(aVar, eVarF1, cVar, boolValueOf, fVar, boolValueOf2, null, null, zA, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(hVar.x1) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair(XPKeys.USE_OVERLAY2, String.valueOf(hVar.y1.b()))), false, null, null, 31104);
            strX0 = hVar.X0();
            z = hVar.P;
            eVarH1 = hVar.h1();
            i2 = hVar.C0;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.y, z);
            androidx.compose.foundation.text.contextmenu.internal.z.X((AppCompatImageView) this.y, i2);
            com.bumptech.glide.d.y0((DlsTextView) this.A, strX0);
            com.facebook.appevents.c.o0((ConstraintLayout) this.z, iVar);
            ((ImageChicletCard) this.B).setDataModel(eVar);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.C, eVarH1);
        }
    }

    private final void w0() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        boolean z;
        String str4;
        String strA;
        String strD0;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        t tVar = (t) this.D;
        long j4 = j2 & 3;
        int i2 = 0;
        String str5 = null;
        if (j4 != 0) {
            if (tVar != null) {
                String str6 = tVar.q;
                str6.getClass();
                SwiggyOneInfo swiggyOneInfo = tVar.p0.swiggyOneInfo;
                String exclusiveOfferMessage = swiggyOneInfo != null ? swiggyOneInfo.getExclusiveOfferMessage() : null;
                z = !(exclusiveOfferMessage == null || exclusiveOfferMessage.length() == 0);
                strA = in.swiggy.android.commons.utils.contextservice.c.a(tVar.f78010l, tVar.p0.mImagePath, tVar.c2);
                Restaurant restaurant = tVar.p0;
                str3 = restaurant.contentDescription;
                SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
                String exclusiveOfferMessage2 = swiggyOneInfo2 != null ? swiggyOneInfo2.getExclusiveOfferMessage() : null;
                if (exclusiveOfferMessage2 == null || exclusiveOfferMessage2.length() == 0) {
                    strD0 = "";
                } else {
                    SwiggyOneInfo swiggyOneInfo3 = restaurant.swiggyOneInfo;
                    strD0 = com.bumptech.glide.d.D0(swiggyOneInfo3 != null ? swiggyOneInfo3.getExclusiveOfferMessage() : null);
                }
                str4 = strD0;
                str5 = str6;
            } else {
                z = false;
                str4 = null;
                strA = null;
                str3 = null;
            }
            if (j4 != 0) {
                j2 |= z ? 8L : 4L;
            }
            i2 = z ? 0 : 4;
            String str7 = strA;
            str2 = str4;
            str = str5;
            str5 = str7;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
            str3 = null;
        }
        if ((j2 & 3) != j3) {
            l.K((AppCompatImageView) this.y, str5, BucketKey$BucketKeyValue.MODERATE_HIGH);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
            m.d((ConstraintLayout) this.B, i2);
            com.bumptech.glide.d.y0((DlsTextView) this.C, str2);
            if (z.p >= 4) {
                ((ConstraintLayout) this.z).setContentDescription(str3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x0() {
        long j2;
        long j3;
        float f2;
        boolean z;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        String str;
        TextStyleV2 textStyleV2;
        in.swiggy.android.dls.imageloading.h hVar;
        TextColor textColor;
        int i2;
        String str2;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.widget.stackedDiscovery.viewmodels.f fVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.f) this.z;
        long j4 = j2 & 7;
        int i3 = 0;
        String str3 = null;
        if (j4 != 0) {
            if ((j2 & 6) == 0 || fVar == null) {
                i2 = 0;
                cVar = null;
                str = null;
                str2 = null;
                hVar = null;
            } else {
                str2 = fVar.f78628a;
                hVar = (in.swiggy.android.dls.imageloading.h) fVar.f78637k.getF87262a();
                i2 = fVar.f78635i;
                cVar = (in.swiggy.android.splash_revamped.databinding.c) this.D;
                if (cVar == null) {
                    cVar = new in.swiggy.android.splash_revamped.databinding.c(21);
                    this.D = cVar;
                }
                cVar.b = fVar;
                str = fVar.b;
            }
            ObservableBoolean observableBoolean = fVar != null ? fVar.f78636j : null;
            R(0, observableBoolean);
            boolean z2 = observableBoolean != null ? observableBoolean.b : 0;
            if (j4 != 0) {
                j2 |= z2 != 0 ? 336L : 168L;
            }
            TextStyleV2 textStyleV3 = z2 != 0 ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            TextColor textColor2 = z2 != 0 ? TextColor.TEXT_COLOR_BUTTON_SECONDARY : TextColor.TEXT_COLOR_MED_EMPHASIS;
            f2 = z2 != 0 ? 1.1f : 1.0f;
            int i4 = i2;
            textColor = textColor2;
            z = (z2 ^ 1) == true ? 1 : 0;
            i3 = i4;
            String str4 = str2;
            textStyleV2 = textStyleV3;
            str3 = str4;
        } else {
            j3 = 0;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z = false;
            cVar = null;
            str = null;
            textStyleV2 = null;
            hVar = null;
            textColor = null;
        }
        if ((7 & j2) != j3) {
            if (z.p >= 11) {
                ((ImageCard) this.y).setScaleX(f2);
                ((ImageCard) this.y).setScaleY(f2);
            }
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.A, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.A, textColor);
            com.facebook.appevents.c.z0((View) this.C, z);
        }
        if ((j2 & 6) != j3) {
            u.h((ImageCard) this.y, str, hVar, BucketKey$BucketKeyValue.MODERATE_HIGH, i3);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str3);
            com.facebook.appevents.c.o0((ConstraintLayout) this.B, cVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    private final void y0() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        int i2;
        TextColor textColor;
        String str;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        in.swiggy.android.dls.cardcontainer.a aVar;
        in.swiggy.android.dls.imageloading.h hVar;
        int i3;
        String str2;
        long j6;
        TextColor textColor2;
        long j7;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.widget.stackedDiscovery.viewmodels.m mVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.m) this.z;
        int i4 = 0;
        boolean z2 = false;
        String str3 = null;
        TextColor textColor3 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || mVar == null) {
                j5 = 14;
                i3 = 0;
                i2 = 0;
                str2 = null;
                str = null;
                cVar = null;
                hVar = null;
            } else {
                str = mVar.f78628a;
                hVar = (in.swiggy.android.dls.imageloading.h) mVar.f78637k.getF87262a();
                str2 = mVar.b;
                i3 = mVar.f78635i;
                j5 = 14;
                cVar = (in.swiggy.android.splash_revamped.databinding.c) this.D;
                if (cVar == null) {
                    cVar = new in.swiggy.android.splash_revamped.databinding.c(22);
                    this.D = cVar;
                }
                cVar.b = mVar;
                i2 = mVar.n;
            }
            if ((j2 & 13) != j3) {
                j4 = 13;
                ObservableField observableField = mVar != null ? (ObservableField) mVar.o.getF87262a() : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.android.dls.cardcontainer.a) observableField.e();
                }
                j6 = j2 & j5;
                if (j6 != j3) {
                    ObservableBoolean observableBoolean = mVar != null ? mVar.f78636j : null;
                    R(1, observableBoolean);
                    z2 = observableBoolean != null ? observableBoolean.b : false;
                    if (j6 != j3) {
                        if (z2) {
                            j7 = 32;
                        } else {
                            j7 = 16;
                        }
                        j2 |= j7;
                    }
                    if (z2) {
                        textColor2 = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                    } else {
                        textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    textColor3 = textColor2;
                }
                TextColor textColor4 = textColor3;
                str3 = str2;
                textColor = textColor4;
                z = z2;
                i4 = i3;
            } else {
                j4 = 13;
            }
            aVar = null;
            j6 = j2 & j5;
            if (j6 != j3) {
                if (mVar != null) {
                }
                R(1, observableBoolean);
                if (observableBoolean != null) {
                }
                if (j6 != j3) {
                    if (z2) {
                        j7 = 32;
                    } else {
                        j7 = 16;
                    }
                    j2 |= j7;
                }
                if (z2) {
                    textColor2 = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                } else {
                    textColor2 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
                textColor3 = textColor2;
            }
            TextColor textColor5 = textColor3;
            str3 = str2;
            textColor = textColor5;
            z = z2;
            i4 = i3;
        } else {
            j3 = 0;
            j4 = 13;
            j5 = 14;
            z = false;
            i2 = 0;
            textColor = null;
            str = null;
            cVar = null;
            aVar = null;
            hVar = null;
        }
        if ((j2 & 12) != j3) {
            u.h((ImageCard) this.y, str3, hVar, BucketKey$BucketKeyValue.MODERATE_HIGH, i4);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
            CardContainer cardContainer = (CardContainer) this.B;
            cardContainer.getClass();
            ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
            layoutParams.width = i2;
            cardContainer.setLayoutParams(layoutParams);
            com.facebook.appevents.c.o0((CardContainer) this.B, cVar);
        }
        if ((j2 & j5) != j3) {
            com.facebook.appevents.c.e0((DlsTextView) this.A, textColor);
            com.facebook.appevents.c.z0((View) this.C, z);
        }
        if ((j2 & j4) != j3) {
            ((CardContainer) this.B).setDataModel(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006e  */
    private final void z0() {
        long j2;
        long j3;
        long j4;
        boolean z;
        TextColor textColor;
        String str;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        in.swiggy.android.dls.cardcontainer.a aVar;
        in.swiggy.android.dls.imageloading.h hVar;
        int i2;
        String str2;
        synchronized (this) {
            j2 = this.x;
            j3 = 0;
            this.x = 0L;
        }
        in.swiggy.android.widget.stackedDiscovery.viewmodels.n nVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.n) this.z;
        int i3 = 0;
        boolean z2 = false;
        String str3 = null;
        TextColor textColor2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 12) == 0 || nVar == null) {
                j4 = 14;
                i2 = 0;
                str2 = null;
                str = null;
                cVar = null;
                hVar = null;
            } else {
                str = nVar.f78628a;
                hVar = (in.swiggy.android.dls.imageloading.h) nVar.f78637k.getF87262a();
                str2 = nVar.b;
                i2 = nVar.f78635i;
                j4 = 14;
                cVar = (in.swiggy.android.splash_revamped.databinding.c) this.D;
                if (cVar == null) {
                    cVar = new in.swiggy.android.splash_revamped.databinding.c(23);
                    this.D = cVar;
                }
                cVar.b = nVar;
            }
            if ((j2 & 13) == j3) {
                aVar = null;
            } else {
                ObservableField observableField = nVar != null ? (ObservableField) nVar.n.getF87262a() : null;
                R(0, observableField);
                if (observableField != null) {
                    aVar = (in.swiggy.android.dls.cardcontainer.a) observableField.e();
                } else {
                    aVar = null;
                }
            }
            long j5 = j2 & j4;
            if (j5 != j3) {
                ObservableBoolean observableBoolean = nVar != null ? nVar.f78636j : null;
                R(1, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != j3) {
                    j2 |= z2 ? 32L : 16L;
                }
                textColor2 = z2 ? TextColor.TEXT_COLOR_BUTTON_SECONDARY : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            }
            TextColor textColor3 = textColor2;
            str3 = str2;
            textColor = textColor3;
            z = z2;
            i3 = i2;
        } else {
            j3 = 0;
            j4 = 14;
            z = false;
            textColor = null;
            str = null;
            cVar = null;
            aVar = null;
            hVar = null;
        }
        if ((12 & j2) != j3) {
            u.h((ImageCard) this.y, str3, hVar, BucketKey$BucketKeyValue.MODERATE_HIGH, i3);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
            com.facebook.appevents.c.o0((CardContainer) this.B, cVar);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.e0((DlsTextView) this.A, textColor);
            com.facebook.appevents.c.z0((View) this.C, z);
        }
        if ((j2 & 13) != j3) {
            ((CardContainer) this.B).setDataModel(aVar);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 5:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 7:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 8:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 8:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.x |= 256;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 9:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 10:
                return false;
            case 11:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 5) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 32;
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
                            this.x |= 1;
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                    if (i3 == 49) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                    if (i3 == 204) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                    if (i3 == 45) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                    if (i3 == 9) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                    if (i3 == 5) {
                        synchronized (this) {
                            this.x |= 32;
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
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 16:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 8;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 4) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 16;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 17:
                return false;
            case 18:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return A0(i2, i3, obj);
            case 20:
                return B0(i2, i3, obj);
            case 21:
                return false;
            case 22:
                return false;
            case 23:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 24:
                return G0(i2, i3, obj);
            case 25:
                return I0(i2, i3, obj);
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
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
                if (225 == i2) {
                    this.B = (in.swiggy.android.clusterwidget.k) obj;
                    synchronized (this) {
                        this.x |= 4;
                        break;
                    }
                    c(225);
                    C();
                    return true;
                }
                if (96 != i2) {
                    return false;
                }
                this.C = (Boolean) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(96);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.feature.landing.viewmodel.x) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.feature.search.presearchquery.f) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.feature.search.presearchquery.g) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.feature.search.presearchquery.a) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.discovery.splitpage.m) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.dash.alternativeselection.list.a) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.dash.timeline.list.viewModel.d) obj;
                synchronized (this) {
                    this.x |= 128;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.dash.itemdetail.list.a) obj;
                synchronized (this) {
                    this.x |= 512;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.feature.diagnostics.filestorage.items.b bVar = (in.swiggy.android.feature.diagnostics.filestorage.items.b) obj;
                R(1, bVar);
                this.C = bVar;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.irctc.a) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.C = (o) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.searchsuggestion.o) obj;
                synchronized (this) {
                    this.x |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.feature.themedrop.c) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
                R(0, fVar);
                this.C = fVar;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                i0 i0Var = (i0) obj;
                R(2, i0Var);
                this.C = i0Var;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.instamart_widgets.colorvariant.e) obj;
                synchronized (this) {
                    this.x |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.instamart_widgets.inlinebanner.d) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.mxn.coloredChips.g) obj;
                synchronized (this) {
                    this.x |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.B = (b0) obj;
                synchronized (this) {
                    this.x |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.B = (m0) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.widget.rxcards.viewmodels.item.h) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.D = (t) obj;
                synchronized (this) {
                    this.x |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.stackedDiscovery.viewmodels.f) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 24:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.stackedDiscovery.viewmodels.m) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 25:
                if (225 != i2) {
                    return false;
                }
                this.z = (in.swiggy.android.widget.stackedDiscovery.viewmodels.n) obj;
                synchronized (this) {
                    this.x |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.dodigitalmenu.viewmodel.d) obj;
                synchronized (this) {
                    this.x |= 2;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public Unit a() {
        in.swiggy.android.instamart_widgets.colorvariant.e eVar = (in.swiggy.android.instamart_widgets.colorvariant.e) this.B;
        if (eVar == null) {
            return null;
        }
        in.swiggy.android.tejas.commons.feature.g gVar = eVar.f54496a;
        if ((gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_SOLD_OUT && gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_IN_STOCK) || eVar.f54499e.b) {
            return null;
        }
        eVar.f54498d.invoke(eVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x015c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x018e  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:213:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:277:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:294:0x0418  */
    /* JADX WARN: Code duplicated, block: B:354:0x0542  */
    /* JADX WARN: Code duplicated, block: B:386:0x059a  */
    /* JADX WARN: Code duplicated, block: B:420:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:422:0x0600  */
    /* JADX WARN: Code duplicated, block: B:425:0x060f  */
    /* JADX WARN: Code duplicated, block: B:427:0x0620  */
    /* JADX WARN: Code duplicated, block: B:430:0x0640  */
    /* JADX WARN: Code duplicated, block: B:433:0x064f  */
    /* JADX WARN: Code duplicated, block: B:436:0x065f  */
    /* JADX WARN: Code duplicated, block: B:439:0x066c  */
    /* JADX WARN: Code duplicated, block: B:442:0x067a  */
    /* JADX WARN: Code duplicated, block: B:487:0x0743  */
    /* JADX WARN: Code duplicated, block: B:558:0x0818  */
    /* JADX WARN: Code duplicated, block: B:560:0x081b  */
    /* JADX WARN: Code duplicated, block: B:563:0x082a  */
    /* JADX WARN: Code duplicated, block: B:565:0x083b  */
    /* JADX WARN: Code duplicated, block: B:568:0x085e  */
    /* JADX WARN: Code duplicated, block: B:571:0x086d  */
    /* JADX WARN: Code duplicated, block: B:574:0x087d  */
    /* JADX WARN: Code duplicated, block: B:577:0x088a  */
    /* JADX WARN: Code duplicated, block: B:580:0x0898  */
    /* JADX WARN: Code duplicated, block: B:619:0x0939  */
    /* JADX WARN: Code duplicated, block: B:665:0x0a2b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:666:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:668:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:671:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:672:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:675:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:726:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int iF;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str;
        String str2;
        String str3;
        int i8;
        int i9;
        String str4;
        String str5;
        ObservableField observableField;
        Integer num;
        long j6;
        Spanned spanned;
        String str6;
        int iF2;
        int i10;
        int iF3;
        String str7;
        int iF4;
        int iF5;
        int i11;
        String str8;
        Spanned spannedFromHtml;
        int iF6;
        Integer num2;
        Integer num3;
        String str9;
        Integer num4;
        Integer num5;
        long j7;
        long j8;
        ObservableArrayList observableArrayList;
        int iF7;
        int iIntValue;
        String string;
        in.swiggy.android.dls.span.e eVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zY3;
        int iIntValue2;
        int iIntValue3;
        boolean z4;
        boolean z5;
        long j9;
        boolean z6;
        long j10;
        boolean z7;
        long j11;
        ConstraintLayout constraintLayout;
        ObservableArrayList observableArrayList2;
        boolean z8;
        ObservableArrayList observableArrayList3;
        String str10;
        long j12;
        long j13;
        String string2;
        int iF8;
        ObservableArrayList observableArrayList4;
        boolean z9;
        boolean z10;
        in.swiggy.android.dls.span.e eVar2;
        boolean z11;
        int iIntValue4;
        boolean zY4;
        int iIntValue5;
        boolean z12;
        boolean z13;
        long j14;
        boolean z14;
        long j15;
        ConstraintLayout constraintLayout2;
        String str11;
        long j16;
        long j17;
        boolean z15;
        int i12;
        boolean zBooleanValue;
        b1 b1Var;
        String string3;
        q qVar;
        com.example.widget_inline_filters.databinding.b bVar;
        String str12;
        com.example.widget_inline_filters.databinding.b bVar2;
        long j18;
        long j19;
        float f2;
        float dimension;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        String str13;
        String str14;
        in.swiggy.android.dls.cardcontainer.a aVar;
        com.example.widget_inline_filters.databinding.b bVar3;
        float dimension2;
        String str15;
        long j20;
        long j21;
        boolean z16;
        boolean z17;
        long j22;
        int i13;
        int i14;
        String str16;
        String str17;
        com.example.widget_inline_filters.databinding.b bVar4;
        com.example.widget_inline_filters.databinding.b bVar5;
        long j23;
        in.swiggy.dls.dodigitalmenu.databinding.h hVar;
        String string4;
        in.swiggy.dls.dodigitalmenu.databinding.h hVar2;
        Resources resources;
        int i15;
        long j24 = 0;
        char c2 = 0;
        i = 0;
        i = 0;
        int i16 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) this.B;
                Boolean bool = (Boolean) this.C;
                if ((23 & j2) != 0) {
                    if ((j2 & 20) == 0 || kVar == null) {
                        j3 = 22;
                        j4 = 21;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                    } else {
                        i2 = kVar.V1;
                        i5 = kVar.T1;
                        i6 = kVar.X1;
                        i8 = kVar.Y1;
                        j3 = 22;
                        i3 = kVar.a2;
                        i4 = kVar.Z1;
                        j4 = 21;
                        i7 = kVar.C1;
                    }
                    if ((j2 & j4) != 0) {
                        ObservableField observableField2 = kVar != null ? kVar.N : null;
                        R(0, observableField2);
                        in.swiggy.android.clusterwidget.datamodel.g gVar = observableField2 != null ? (in.swiggy.android.clusterwidget.datamodel.g) observableField2.e() : null;
                        if (gVar != null) {
                            str = "https://media-assets.swiggy.com/MERCHANDISING_BANNERS/IMAGES/MERCH/2026/5/21/2c091644-5ce1-4dd3-8440-24422cd681d5_Widget.jpeg";
                            str5 = "https://media-assets.swiggy.com/android/static-assets/images/sampling_refresh_loading.png";
                            str4 = gVar.f31154a;
                        }
                        if ((j2 & j3) != 0) {
                            if (kVar != null) {
                                observableField = kVar.U1;
                            } else {
                                observableField = null;
                            }
                            R(1, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            iF = z.F(num);
                        } else {
                            iF = 0;
                        }
                        str3 = str4;
                        str2 = str5;
                        j5 = 20;
                    }
                    str4 = null;
                    str = null;
                    str5 = null;
                    if ((j2 & j3) != 0) {
                        if (kVar != null) {
                            observableField = kVar.U1;
                        } else {
                            observableField = null;
                        }
                        R(1, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        iF = z.F(num);
                    } else {
                        iF = 0;
                    }
                    str3 = str4;
                    str2 = str5;
                    j5 = 20;
                } else {
                    j3 = 22;
                    j4 = 21;
                    j5 = 20;
                    iF = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    str = null;
                    str2 = null;
                    str3 = null;
                    i8 = 0;
                }
                long j25 = j2 & 24;
                if (j25 != 0) {
                    boolean zG = z.G(bool);
                    if (j25 != 0) {
                        j2 |= zG ? 64L : 32L;
                    }
                    i9 = zG ? 0 : 8;
                } else {
                    i9 = 0;
                }
                if ((j2 & j4) != 0) {
                    AppCompatImageView appCompatImageView = (AppCompatImageView) this.y;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
                    l.N(appCompatImageView, str, bucketKey$BucketKeyValue);
                    l.N((AppCompatImageView) this.z, str2, bucketKey$BucketKeyValue);
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str3);
                }
                if ((j2 & j5) != 0) {
                    m.i0((RoundedFrameLayout) this.D, i5);
                    m.j0((RoundedFrameLayout) this.D, i7);
                    m.f0((RoundedFrameLayout) this.D, i2);
                    androidx.compose.foundation.text.contextmenu.internal.z.O((RoundedFrameLayout) this.D, i3, i4, i8, i6);
                }
                if ((j2 & j3) != 0) {
                    m.e0((RoundedFrameLayout) this.D, iF);
                }
                if ((j2 & 24) != 0) {
                    m.d((RoundedFrameLayout) this.D, i9);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.landing.viewmodel.x xVar = (in.swiggy.android.feature.landing.viewmodel.x) this.D;
                if ((j6 & 15) != 0) {
                    if ((j6 & 12) != 0) {
                        if (xVar != null) {
                            str8 = xVar.f49451d;
                            num2 = xVar.n;
                            i10 = xVar.f49457j;
                            num3 = xVar.f49456i;
                            str9 = xVar.f49454g;
                            num4 = xVar.f49460m;
                            num5 = xVar.f49455h;
                        } else {
                            str8 = null;
                            num2 = null;
                            i10 = 0;
                            num3 = null;
                            str9 = null;
                            num4 = null;
                            num5 = null;
                        }
                        iF2 = z.F(num2);
                        iF3 = z.F(num3);
                        spannedFromHtml = Html.fromHtml(str9);
                        iF4 = z.F(num4);
                        iF5 = z.F(num5);
                    } else {
                        str8 = null;
                        iF2 = 0;
                        i10 = 0;
                        iF3 = 0;
                        spannedFromHtml = null;
                        iF4 = 0;
                        iF5 = 0;
                    }
                    if ((j6 & 13) != 0) {
                        ObservableField observableField3 = xVar != null ? xVar.f49452e : null;
                        R(0, observableField3);
                        iF6 = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
                    } else {
                        iF6 = 0;
                    }
                    if ((j6 & 14) == 0) {
                        spanned = spannedFromHtml;
                        i11 = iF6;
                        str7 = str8;
                        str6 = null;
                    } else {
                        ObservableField observableField4 = xVar != null ? xVar.f49453f : null;
                        R(1, observableField4);
                        if (observableField4 != null) {
                            String str18 = str8;
                            str6 = (String) observableField4.e();
                            spanned = spannedFromHtml;
                            str7 = str18;
                            i11 = iF6;
                        } else {
                            spanned = spannedFromHtml;
                            i11 = iF6;
                            str7 = str8;
                            str6 = null;
                        }
                    }
                } else {
                    spanned = null;
                    str6 = null;
                    iF2 = 0;
                    i10 = 0;
                    iF3 = 0;
                    str7 = null;
                    iF4 = 0;
                    iF5 = 0;
                    i11 = 0;
                }
                if ((j6 & 12) != 0) {
                    ((MaterialCardView) this.y).setCardBackgroundColor(iF4);
                    ((RelativeLayout) this.z).setGravity(i10);
                    ((MaterialCardView) this.A).setCardBackgroundColor(iF5);
                    com.bumptech.glide.d.y0((AppCompatTextView) this.B, str7);
                    ((AppCompatTextView) this.B).setTextColor(iF2);
                    com.bumptech.glide.d.y0((AppCompatTextView) this.C, spanned);
                    ((AppCompatTextView) this.C).setTextColor(iF3);
                }
                if ((j6 & 14) != 0 && z.p >= 4) {
                    ((MaterialCardView) this.A).setContentDescription(str6);
                }
                if ((8 & j6) != 0) {
                    com.facebook.appevents.c.Q((MaterialCardView) this.A, true);
                }
                if ((j6 & 13) != 0) {
                    m.d((AppCompatTextView) this.B, i11);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.search.presearchquery.f fVar = (in.swiggy.android.feature.search.presearchquery.f) this.D;
                long j26 = j7 & 97;
                HashMap mapB = j26 != 0 ? in.swiggy.android.commonapp.a.b() : null;
                if ((j7 & 127) != 0) {
                    if ((j7 & 96) != 0) {
                        if (fVar != null) {
                            str10 = fVar.t;
                            eVar = (in.swiggy.android.dls.span.e) fVar.N.getF87262a();
                            z = s.w(fVar.f50482m) && !fVar.B;
                            zY3 = fVar.Y3();
                            iIntValue2 = ((Number) fVar.M.getF87262a()).intValue();
                            iIntValue3 = ((Number) fVar.L.getF87262a()).intValue();
                            iIntValue = ((Number) fVar.x.getF87262a()).intValue();
                        } else {
                            iIntValue = 0;
                            str10 = null;
                            eVar = null;
                            z = false;
                            zY3 = false;
                            iIntValue2 = 0;
                            iIntValue3 = 0;
                        }
                        j8 = 256;
                        string = ((DlsTextView) this.A).getResources().getString(in.swiggy.android.commonapp.m.search_recent_content_desc, str10);
                    } else {
                        j8 = 256;
                        iIntValue = 0;
                        string = null;
                        eVar = null;
                        z = false;
                        zY3 = false;
                        iIntValue2 = 0;
                        iIntValue3 = 0;
                    }
                    if (j26 != 0) {
                        observableArrayList2 = fVar != null ? fVar.s : null;
                        T(0, observableArrayList2);
                    } else {
                        observableArrayList2 = null;
                    }
                    if ((j7 & 98) == 0) {
                        z8 = false;
                    } else {
                        ObservableBoolean observableBoolean = fVar != null ? fVar.r : null;
                        R(1, observableBoolean);
                        if (observableBoolean != null) {
                            z8 = observableBoolean.b;
                        } else {
                            z8 = false;
                        }
                    }
                    long j27 = j7 & 112;
                    if (j27 != 0) {
                        boolean z18 = fVar != null ? fVar.K : false;
                        z4 = !z18;
                        if (j27 != 0) {
                            j7 = !z18 ? j7 | j8 : j7 | 128;
                        }
                    } else {
                        z4 = false;
                    }
                    if ((j7 & 100) != 0) {
                        ObservableField observableField5 = fVar != null ? fVar.u : null;
                        R(2, observableField5);
                        iF7 = z.F(observableField5 != null ? (Integer) observableField5.e() : null);
                    } else {
                        iF7 = 0;
                    }
                    if ((j7 & 104) != 0) {
                        ObservableBoolean observableBoolean2 = fVar != null ? fVar.O : null;
                        observableArrayList3 = observableArrayList2;
                        R(3, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z19 = observableBoolean2.b;
                            z3 = z8;
                            z2 = z19;
                            observableArrayList = observableArrayList3;
                        }
                    } else {
                        observableArrayList3 = observableArrayList2;
                    }
                    z3 = z8;
                    observableArrayList = observableArrayList3;
                    z2 = false;
                } else {
                    j8 = 256;
                    observableArrayList = null;
                    iF7 = 0;
                    iIntValue = 0;
                    string = null;
                    eVar = null;
                    z = false;
                    z2 = false;
                    z3 = false;
                    zY3 = false;
                    iIntValue2 = 0;
                    iIntValue3 = 0;
                    z4 = false;
                }
                if ((j7 & j8) != 0) {
                    z5 = !(fVar != null ? fVar.C : false);
                } else {
                    z5 = false;
                }
                long j28 = j7 & 112;
                if (j28 != 0) {
                    if (!z4) {
                        z5 = false;
                    }
                    if (j28 != 0) {
                        j7 = z5 ? j7 | FileUtils.ONE_KB : j7 | 512;
                    }
                    long j29 = j7;
                    z6 = z5;
                    j9 = j29;
                } else {
                    j9 = j7;
                    z6 = false;
                }
                if ((j9 & FileUtils.ONE_KB) != 0) {
                    ObservableBoolean observableBoolean3 = fVar != null ? fVar.w : null;
                    j10 = j9;
                    R(4, observableBoolean3);
                    z7 = observableBoolean3 != null ? observableBoolean3.b : false;
                    j11 = j10 & 112;
                    if (j11 != 0 || !z6) {
                        z7 = false;
                    }
                    if (j11 != 0) {
                        com.facebook.appevents.c.z0((View) this.y, z7);
                    }
                    if ((j10 & 96) != 0) {
                        m.e0((FlowLayout) this.z, iIntValue3);
                        constraintLayout = (ConstraintLayout) this.C;
                        constraintLayout.getClass();
                        if (z) {
                            constraintLayout.setBackgroundColor(0);
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.L((ConstraintLayout) this.C, zY3, Integer.valueOf(iIntValue));
                        m.j0((DlsTextView) this.A, iIntValue2);
                        in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar);
                        if (z.p >= 4) {
                            ((DlsTextView) this.A).setContentDescription(string);
                        }
                    }
                    if ((j10 & 100) != 0) {
                        FlowLayout flowLayout = (FlowLayout) this.z;
                        flowLayout.getClass();
                        flowLayout.setMaxLines(iF7);
                    }
                    if ((j10 & 97) != 0) {
                        in.swiggy.android.menu.adapter.h.a((FlowLayout) this.z, mapB, observableArrayList);
                    }
                    if ((j10 & 104) != 0) {
                        in.swiggy.android.widgetlist.menufooter.di.a.Q((View) this.B, false, z2);
                    }
                    if ((j10 & 98) != 0) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.m0((ConstraintLayout) this.C, z3);
                        return;
                    }
                    return;
                }
                j10 = j9;
                j11 = j10 & 112;
                if (j11 != 0) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (j11 != 0) {
                    com.facebook.appevents.c.z0((View) this.y, z7);
                }
                if ((j10 & 96) != 0) {
                    m.e0((FlowLayout) this.z, iIntValue3);
                    constraintLayout = (ConstraintLayout) this.C;
                    constraintLayout.getClass();
                    if (z) {
                        constraintLayout.setBackgroundColor(0);
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.L((ConstraintLayout) this.C, zY3, Integer.valueOf(iIntValue));
                    m.j0((DlsTextView) this.A, iIntValue2);
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar);
                    if (z.p >= 4) {
                        ((DlsTextView) this.A).setContentDescription(string);
                    }
                }
                if ((j10 & 100) != 0) {
                    FlowLayout flowLayout2 = (FlowLayout) this.z;
                    flowLayout2.getClass();
                    flowLayout2.setMaxLines(iF7);
                }
                if ((j10 & 97) != 0) {
                    in.swiggy.android.menu.adapter.h.a((FlowLayout) this.z, mapB, observableArrayList);
                }
                if ((j10 & 104) != 0) {
                    in.swiggy.android.widgetlist.menufooter.di.a.Q((View) this.B, false, z2);
                }
                if ((j10 & 98) != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.m0((ConstraintLayout) this.C, z3);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j12 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.search.presearchquery.g gVar2 = (in.swiggy.android.feature.search.presearchquery.g) this.D;
                long j30 = j12 & 97;
                HashMap mapB2 = j30 != 0 ? in.swiggy.android.commonapp.a.b() : null;
                if ((j12 & 127) != 0) {
                    if ((j12 & 96) != 0) {
                        if (gVar2 != null) {
                            str11 = gVar2.t;
                            eVar2 = (in.swiggy.android.dls.span.e) gVar2.N.getF87262a();
                            z11 = s.w(gVar2.f50482m) && !gVar2.B;
                            zY4 = gVar2.Y3();
                            iIntValue5 = ((Number) gVar2.M.getF87262a()).intValue();
                            j13 = 256;
                            iIntValue4 = ((Number) gVar2.L.getF87262a()).intValue();
                        } else {
                            j13 = 256;
                            str11 = null;
                            eVar2 = null;
                            z11 = false;
                            iIntValue4 = 0;
                            zY4 = false;
                            iIntValue5 = 0;
                        }
                        string2 = ((DlsTextView) this.A).getResources().getString(in.swiggy.android.commonapp.m.search_recent_content_desc, str11);
                    } else {
                        j13 = 256;
                        string2 = null;
                        eVar2 = null;
                        z11 = false;
                        iIntValue4 = 0;
                        zY4 = false;
                        iIntValue5 = 0;
                    }
                    if (j30 != 0) {
                        observableArrayList4 = gVar2 != null ? gVar2.s : null;
                        T(0, observableArrayList4);
                    } else {
                        observableArrayList4 = null;
                    }
                    if ((j12 & 98) == 0) {
                        z10 = false;
                    } else {
                        ObservableBoolean observableBoolean4 = gVar2 != null ? gVar2.r : null;
                        R(1, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z10 = observableBoolean4.b;
                        } else {
                            z10 = false;
                        }
                    }
                    long j31 = j12 & 112;
                    if (j31 != 0) {
                        boolean z20 = gVar2 != null ? gVar2.K : false;
                        z12 = !z20;
                        if (j31 != 0) {
                            j12 = !z20 ? j12 | j13 : j12 | 128;
                        }
                    } else {
                        z12 = false;
                    }
                    if ((j12 & 100) != 0) {
                        ObservableField observableField6 = gVar2 != null ? gVar2.u : null;
                        R(2, observableField6);
                        iF8 = z.F(observableField6 != null ? (Integer) observableField6.e() : null);
                    } else {
                        iF8 = 0;
                    }
                    if ((j12 & 104) == 0) {
                        z9 = false;
                    } else {
                        ObservableBoolean observableBoolean5 = gVar2 != null ? gVar2.O : null;
                        R(3, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z9 = observableBoolean5.b;
                        } else {
                            z9 = false;
                        }
                    }
                } else {
                    j13 = 256;
                    string2 = null;
                    iF8 = 0;
                    observableArrayList4 = null;
                    z9 = false;
                    z10 = false;
                    eVar2 = null;
                    z11 = false;
                    iIntValue4 = 0;
                    zY4 = false;
                    iIntValue5 = 0;
                    z12 = false;
                }
                if ((j12 & j13) != 0) {
                    z13 = !(gVar2 != null ? gVar2.C : false);
                } else {
                    z13 = false;
                }
                long j32 = j12 & 112;
                if (j32 != 0) {
                    if (!z12) {
                        z13 = false;
                    }
                    if (j32 != 0) {
                        j12 = z13 ? j12 | FileUtils.ONE_KB : j12 | 512;
                    }
                } else {
                    z13 = false;
                }
                if ((j12 & FileUtils.ONE_KB) != 0) {
                    ObservableBoolean observableBoolean6 = gVar2 != null ? gVar2.w : null;
                    j14 = j12;
                    R(4, observableBoolean6);
                    z14 = observableBoolean6 != null ? observableBoolean6.b : false;
                    j15 = j14 & 112;
                    if (j15 != 0 || !z13) {
                        z14 = false;
                    }
                    if (j15 != 0) {
                        com.facebook.appevents.c.z0((View) this.y, z14);
                    }
                    if ((j14 & 96) != 0) {
                        m.e0((FlowLayout) this.z, iIntValue4);
                        constraintLayout2 = (ConstraintLayout) this.C;
                        constraintLayout2.getClass();
                        if (z11) {
                            constraintLayout2.setBackgroundColor(0);
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.L((ConstraintLayout) this.C, zY4, null);
                        m.j0((DlsTextView) this.A, iIntValue5);
                        in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar2);
                        if (z.p >= 4) {
                            ((DlsTextView) this.A).setContentDescription(string2);
                        }
                    }
                    if ((j14 & 100) != 0) {
                        FlowLayout flowLayout3 = (FlowLayout) this.z;
                        flowLayout3.getClass();
                        flowLayout3.setMaxLines(iF8);
                    }
                    if ((j14 & 97) != 0) {
                        in.swiggy.android.menu.adapter.h.a((FlowLayout) this.z, mapB2, observableArrayList4);
                    }
                    if ((j14 & 104) != 0) {
                        in.swiggy.android.widgetlist.menufooter.di.a.Q((View) this.B, false, z9);
                    }
                    if ((j14 & 98) != 0) {
                        in.swiggy.android.widget.grid.rxcards.view.di.b.m0((ConstraintLayout) this.C, z10);
                        return;
                    }
                    return;
                }
                j14 = j12;
                j15 = j14 & 112;
                if (j15 != 0) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (j15 != 0) {
                    com.facebook.appevents.c.z0((View) this.y, z14);
                }
                if ((j14 & 96) != 0) {
                    m.e0((FlowLayout) this.z, iIntValue4);
                    constraintLayout2 = (ConstraintLayout) this.C;
                    constraintLayout2.getClass();
                    if (z11) {
                        constraintLayout2.setBackgroundColor(0);
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.L((ConstraintLayout) this.C, zY4, null);
                    m.j0((DlsTextView) this.A, iIntValue5);
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar2);
                    if (z.p >= 4) {
                        ((DlsTextView) this.A).setContentDescription(string2);
                    }
                }
                if ((j14 & 100) != 0) {
                    FlowLayout flowLayout4 = (FlowLayout) this.z;
                    flowLayout4.getClass();
                    flowLayout4.setMaxLines(iF8);
                }
                if ((j14 & 97) != 0) {
                    in.swiggy.android.menu.adapter.h.a((FlowLayout) this.z, mapB2, observableArrayList4);
                }
                if ((j14 & 104) != 0) {
                    in.swiggy.android.widgetlist.menufooter.di.a.Q((View) this.B, false, z9);
                }
                if ((j14 & 98) != 0) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.m0((ConstraintLayout) this.C, z10);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j16 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.feature.search.presearchquery.a aVar2 = (in.swiggy.android.feature.search.presearchquery.a) this.C;
                long j33 = 25 & j16;
                HashMap mapB3 = j33 != 0 ? in.swiggy.android.commonapp.a.b() : null;
                if ((31 & j16) != 0) {
                    if ((j16 & 24) != 0) {
                        if (aVar2 != null) {
                            zBooleanValue = ((Boolean) aVar2.E.getF87262a()).booleanValue();
                            j17 = 28;
                            bVar2 = (com.example.widget_inline_filters.databinding.b) this.D;
                            if (bVar2 == null) {
                                bVar2 = new com.example.widget_inline_filters.databinding.b(11);
                                this.D = bVar2;
                            }
                            bVar2.b = aVar2;
                            str12 = aVar2.J;
                            b1Var = (b1) aVar2.q.getF87262a();
                        } else {
                            j17 = 28;
                            zBooleanValue = false;
                            b1Var = null;
                            bVar2 = null;
                            str12 = null;
                        }
                        string3 = ((DlsTextView) this.B).getResources().getString(in.swiggy.android.commonapp.m.search_recent_content_desc, str12);
                    } else {
                        j17 = 28;
                        zBooleanValue = false;
                        string3 = null;
                        b1Var = null;
                        bVar2 = null;
                        str12 = null;
                    }
                    if (j33 == 0) {
                        i12 = 0;
                    } else {
                        ObservableInt observableInt = aVar2 != null ? aVar2.v : null;
                        R(0, observableInt);
                        if (observableInt != null) {
                            i12 = observableInt.b;
                        } else {
                            i12 = 0;
                        }
                    }
                    if ((j16 & 26) != j24) {
                        qVar = aVar2 != null ? aVar2.s : null;
                        T(1, qVar);
                    } else {
                        qVar = null;
                    }
                    if ((j16 & j17) == j24) {
                        z15 = false;
                    } else {
                        ObservableBoolean observableBoolean7 = aVar2 != null ? aVar2.r : null;
                        R(2, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z15 = observableBoolean7.b;
                        } else {
                            z15 = false;
                        }
                    }
                    bVar = bVar2;
                } else {
                    j24 = 0;
                    j17 = 28;
                    z15 = false;
                    i12 = 0;
                    zBooleanValue = false;
                    b1Var = null;
                    string3 = null;
                    qVar = null;
                    bVar = null;
                    str12 = null;
                }
                if ((j16 & 16) != j24) {
                    DlsTextView dlsTextView = (DlsTextView) this.A;
                    dlsTextView.setText(dlsTextView.getResources().getString(in.swiggy.android.commonapp.m.action_clear));
                }
                if ((j16 & 24) != j24) {
                    com.facebook.appevents.c.o0((DlsTextView) this.A, bVar);
                    com.facebook.appevents.c.z0((DlsTextView) this.A, zBooleanValue);
                    _COROUTINE.a.E((RecyclerView) this.z, b1Var);
                    ((DlsTextView) this.B).setText(str12);
                    if (z.p >= 4) {
                        ((DlsTextView) this.B).setContentDescription(string3);
                    }
                }
                if ((j16 & j17) != j24) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.m0((ConstraintLayout) this.y, z15);
                }
                if ((j16 & 26) != j24) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((RecyclerView) this.z, qVar);
                }
                if (j33 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.J0((RecyclerView) this.z, mapB3, i12, false);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j18 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.discovery.splitpage.m mVar = (in.swiggy.android.discovery.splitpage.m) this.B;
                if ((j18 & 15) != 0) {
                    long j34 = j18 & 12;
                    if (j34 != 0) {
                        if (mVar != null) {
                            str14 = mVar.f42570l;
                            j19 = 14;
                            str15 = (String) mVar.p.getF87262a();
                            z16 = mVar.f42571m;
                            j20 = 128;
                            z17 = mVar.f42566h;
                            bVar3 = (com.example.widget_inline_filters.databinding.b) this.D;
                            if (bVar3 == null) {
                                j21 = FileUtils.ONE_KB;
                                bVar3 = new com.example.widget_inline_filters.databinding.b(17);
                                this.D = bVar3;
                            } else {
                                j21 = FileUtils.ONE_KB;
                            }
                            bVar3.b = mVar;
                        } else {
                            j19 = 14;
                            j20 = 128;
                            j21 = FileUtils.ONE_KB;
                            z16 = false;
                            z17 = false;
                            str15 = null;
                            str14 = null;
                            bVar3 = null;
                        }
                        if (j34 != 0) {
                            j18 = z16 ? j18 | 2048 : j18 | j21;
                        }
                        if ((j18 & 12) != 0) {
                            j18 = z17 ? j18 | j20 : j18 | 64;
                        }
                        dimension2 = ((ConstraintLayout) this.C).getResources().getDimension(z16 ? in.swiggy.android.mxn.i.dimen_16dp : in.swiggy.android.commonapp.f.dimen_24dp);
                        dimension = ((ConstraintLayout) this.C).getResources().getDimension(z17 ? in.swiggy.android.mxn.i.dimen_16dp : in.swiggy.android.commonapp.f.dimen_0dp);
                    } else {
                        j19 = 14;
                        dimension2 = 0.0f;
                        dimension = 0.0f;
                        str15 = null;
                        str14 = null;
                        bVar3 = null;
                    }
                    if ((j18 & 13) == 0) {
                        aVar = null;
                    } else {
                        ObservableField observableField7 = mVar != null ? mVar.o : null;
                        R(0, observableField7);
                        if (observableField7 != null) {
                            aVar = (in.swiggy.android.dls.cardcontainer.a) observableField7.e();
                        } else {
                            aVar = null;
                        }
                    }
                    long j35 = j18 & j19;
                    if (j35 != 0) {
                        ObservableBoolean observableBoolean8 = mVar != null ? mVar.n : null;
                        R(1, observableBoolean8);
                        boolean z21 = observableBoolean8 != null ? observableBoolean8.b : false;
                        if (j35 != 0) {
                            j18 |= z21 ? 544L : 272L;
                        }
                        TextStyleV2 textStyleV3 = z21 ? TextStyleV2.CAPTION_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                        f2 = dimension2;
                        textColor = z21 ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        textStyleV2 = textStyleV3;
                        str13 = str15;
                    } else {
                        f2 = dimension2;
                        str13 = str15;
                        textStyleV2 = null;
                        textColor = null;
                    }
                } else {
                    j19 = 14;
                    f2 = 0.0f;
                    dimension = 0.0f;
                    textStyleV2 = null;
                    textColor = null;
                    str13 = null;
                    str14 = null;
                    aVar = null;
                    bVar3 = null;
                }
                if ((j18 & 12) != 0) {
                    l.N((AppCompatImageView) this.y, str13, BucketKey$BucketKeyValue.AGGRESSIVE);
                    in.swiggy.android.network.interceptors.v.F((ConstraintLayout) this.C, f2);
                    in.swiggy.android.network.interceptors.v.A((ConstraintLayout) this.C, dimension);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.C, bVar3);
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str14);
                }
                if ((j18 & 13) != 0) {
                    ((CardContainer) this.z).setDataModel(aVar);
                }
                if ((j18 & j19) != 0) {
                    u.p((DlsTextView) this.A, textStyleV2);
                    u.n((DlsTextView) this.A, textColor);
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j22 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dash.alternativeselection.list.a aVar3 = (in.swiggy.android.dash.alternativeselection.list.a) this.C;
                if ((j22 & 127) != 0) {
                    if ((j22 & 96) == 0 || aVar3 == null) {
                        bVar5 = null;
                    } else {
                        bVar5 = (com.example.widget_inline_filters.databinding.b) this.D;
                        if (bVar5 == null) {
                            bVar5 = new com.example.widget_inline_filters.databinding.b(26);
                            this.D = bVar5;
                        }
                        bVar5.b = aVar3;
                    }
                    if ((j22 & 97) == 0) {
                        i14 = 0;
                    } else {
                        ObservableInt observableInt2 = aVar3 != null ? aVar3.f40759f : null;
                        R(0, observableInt2);
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                    }
                    if ((j22 & 98) == 0) {
                        str17 = null;
                    } else {
                        ObservableField observableField8 = aVar3 != null ? aVar3.f40758e : null;
                        R(1, observableField8);
                        if (observableField8 != null) {
                            str17 = (String) observableField8.e();
                        } else {
                            str17 = null;
                        }
                    }
                    if ((j22 & 100) == 0) {
                        str16 = null;
                    } else {
                        ObservableField observableField9 = aVar3 != null ? aVar3.b : null;
                        R(2, observableField9);
                        if (observableField9 != null) {
                            str16 = (String) observableField9.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j22 & 104) == 0) {
                        i13 = 0;
                    } else {
                        ObservableInt observableInt3 = aVar3 != null ? aVar3.f40757d : null;
                        R(3, observableInt3);
                        if (observableInt3 != null) {
                            i13 = observableInt3.b;
                        } else {
                            i13 = 0;
                        }
                    }
                    if ((j22 & 112) != 0) {
                        ObservableInt observableInt4 = aVar3 != null ? aVar3.f40756c : null;
                        R(4, observableInt4);
                        if (observableInt4 != null) {
                            i16 = observableInt4.b;
                        }
                    }
                    bVar4 = bVar5;
                } else {
                    i13 = 0;
                    i14 = 0;
                    str16 = null;
                    str17 = null;
                    bVar4 = null;
                }
                if ((j22 & 96) != 0) {
                    com.facebook.appevents.c.o0((View) this.y, bVar4);
                    com.facebook.appevents.c.o0((DlsTextView) this.A, bVar4);
                    com.facebook.appevents.c.o0((DlsTextView) this.B, bVar4);
                }
                if ((j22 & 112) != 0) {
                    com.facebook.appevents.c.k0((ImageView) this.z, i16);
                }
                if ((j22 & 104) != 0) {
                    ImageView imageView = (ImageView) this.z;
                    imageView.getClass();
                    imageView.getLayoutParams().width = i13;
                    imageView.requestLayout();
                }
                if ((j22 & 100) != 0) {
                    l.K((ImageView) this.z, str16, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
                if ((j22 & 97) != 0) {
                    m.d((DlsTextView) this.B, i14);
                }
                if ((j22 & 98) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str17);
                    return;
                }
                return;
            case 7:
                Z();
                return;
            case 8:
                a0();
                return;
            case 9:
                c0();
                return;
            case 10:
                d0();
                return;
            case 11:
                e0();
                return;
            case 12:
                f0();
                return;
            case 13:
                i0();
                return;
            case 14:
                j0();
                return;
            case 15:
                l0();
                return;
            case 16:
                m0();
                return;
            case 17:
                n0();
                return;
            case 18:
                p0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                q0();
                return;
            case 20:
                t0();
                return;
            case 21:
                v0();
                return;
            case 22:
                w0();
                return;
            case 23:
                x0();
                return;
            case 24:
                y0();
                return;
            case 25:
                z0();
                return;
            default:
                synchronized (this) {
                    j23 = this.x;
                    this.x = 0L;
                    break;
                }
                in.swiggy.android.dodigitalmenu.viewmodel.d dVar = (in.swiggy.android.dodigitalmenu.viewmodel.d) this.y;
                long j36 = j23 & 7;
                if (j36 != 0) {
                    if ((j23 & 6) == 0 || dVar == null) {
                        hVar = null;
                        hVar2 = null;
                    } else {
                        hVar2 = (in.swiggy.dls.dodigitalmenu.databinding.h) this.C;
                        if (hVar2 == null) {
                            hVar2 = new in.swiggy.dls.dodigitalmenu.databinding.h(1);
                            this.C = hVar2;
                        }
                        hVar2.b = dVar;
                        hVar = (in.swiggy.dls.dodigitalmenu.databinding.h) this.D;
                        if (hVar == null) {
                            hVar = new in.swiggy.dls.dodigitalmenu.databinding.h(0);
                            this.D = hVar;
                        }
                        hVar.b = dVar;
                    }
                    ObservableBoolean observableBoolean9 = dVar != null ? dVar.b : null;
                    R(0, observableBoolean9);
                    boolean z22 = observableBoolean9 != null ? observableBoolean9.b : false;
                    if (j36 != 0) {
                        j23 |= z22 ? 80L : 40L;
                    }
                    char c3 = z22 ? '\b' : (char) 0;
                    DlsTextView dlsTextView2 = (DlsTextView) this.A;
                    if (z22) {
                        resources = dlsTextView2.getResources();
                        i15 = in.swiggy.dls.dodigitalmenu.f.dm_curated_feedback_thanks;
                    } else {
                        resources = dlsTextView2.getResources();
                        i15 = in.swiggy.dls.dodigitalmenu.f.dm_curated_feedback_prompt;
                    }
                    string4 = resources.getString(i15);
                    c2 = c3;
                } else {
                    hVar = null;
                    string4 = null;
                    hVar2 = null;
                }
                if ((7 & j23) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.A, string4);
                    m.d((IconTextView) this.z, c2);
                    m.d((IconTextView) this.B, c2);
                }
                if ((j23 & 6) != 0) {
                    com.facebook.appevents.c.o0((IconTextView) this.z, hVar);
                    com.facebook.appevents.c.o0((IconTextView) this.B, hVar2);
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
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            case 20:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
            case 21:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th22) {
                        throw th22;
                    }
                }
            case 22:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th23) {
                        throw th23;
                    }
                }
            case 23:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th24) {
                        throw th24;
                    }
                }
            case 24:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th25) {
                        throw th25;
                    }
                }
            case 25:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th26) {
                        throw th26;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th27) {
                        throw th27;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.x = 256L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.x = FileUtils.ONE_KB;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.x = 128L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.x = 64L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.x = 16L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.x = 32L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 24:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            case 25:
                synchronized (this) {
                    this.x = 8L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
        }
    }
}
