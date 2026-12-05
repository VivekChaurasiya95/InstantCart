package in.swiggy.android.clusterwidget.databinding;

import android.animation.LayoutTransition;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.transition.o;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;
import com.google.android.play.core.splitinstall.l;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.commonsui.ui.view.NonScrollableRecyclerView;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.view.RoundedFrameLayout;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dish.databinding.w0;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imPdp.viewmodels.b0;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mxn.bindingadapters.c0;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.mxn.n;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.SmallCard;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.view.SwiggyCardView;
import in.swiggy.android.view.SwiggyImageView;
import in.swiggy.android.view.SwiggyRecyclerView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.dls.componentkit.ratingbar.CustomRatingBar;
import in.swiggy.dls.componentkit.ratingbar.SwiggyRatingBar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends z implements in.swiggy.android.instamart_widgets.generated.callback.a, in.swiggy.android.mxn.generated.callback.a {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public Object E;
    public final /* synthetic */ int w;
    public final AppCompatTextView x;
    public long y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view, int i2) {
        super(2, view, gVar);
        this.w = i2;
        int i3 = 14;
        int i4 = 10;
        int i5 = 6;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 5, null, null);
                ImageCard imageCard = (ImageCard) objArrX[1];
                DlsTextView dlsTextView = (DlsTextView) objArrX[2];
                CustomRatingBar customRatingBar = (CustomRatingBar) objArrX[3];
                RecyclerView recyclerView = (RecyclerView) objArrX[4];
                super(5, view, gVar);
                this.z = imageCard;
                this.x = dlsTextView;
                this.A = customRatingBar;
                this.B = recyclerView;
                this.E = new com.google.android.gms.dynamic.d(this, 14);
                this.y = -1L;
                imageCard.setTag(null);
                dlsTextView.setTag(null);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
                this.D = constraintLayout;
                constraintLayout.setTag(null);
                customRatingBar.setTag(null);
                recyclerView.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = z.x(gVar, view, 6, null, null);
                IconTextView iconTextView = (IconTextView) objArrX2[1];
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX2[5];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX2[2];
                SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX2[4];
                CardView cardView = (CardView) objArrX2[3];
                super(3, view, gVar);
                this.z = iconTextView;
                this.A = swiggyTextView;
                this.B = swiggyTextView2;
                this.x = swiggyTextView3;
                this.C = cardView;
                this.y = -1L;
                iconTextView.setTag(null);
                swiggyTextView.setTag(null);
                swiggyTextView2.setTag(null);
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX2[0];
                this.E = constraintLayout2;
                constraintLayout2.setTag(null);
                swiggyTextView3.setTag(null);
                cardView.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = z.x(gVar, view, 5, null, null);
                NormalButton normalButton = (NormalButton) objArrX3[4];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX3[3];
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX3[1];
                DlsTextView dlsTextView3 = (DlsTextView) objArrX3[2];
                super(2, view, gVar);
                this.z = normalButton;
                this.x = dlsTextView2;
                this.A = appCompatImageView;
                this.B = dlsTextView3;
                this.y = -1L;
                normalButton.setTag(null);
                dlsTextView2.setTag(null);
                appCompatImageView.setTag(null);
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX3[0];
                this.D = constraintLayout3;
                constraintLayout3.setTag(null);
                dlsTextView3.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = z.x(gVar, view, 6, null, null);
                ImageView imageView = (ImageView) objArrX4[1];
                super(10, view, gVar);
                this.z = imageView;
                this.y = -1L;
                imageView.setTag(null);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX4[0];
                this.B = constraintLayout4;
                constraintLayout4.setTag(null);
                DlsTextView dlsTextView4 = (DlsTextView) objArrX4[2];
                this.x = dlsTextView4;
                dlsTextView4.setTag(null);
                DlsTextView dlsTextView5 = (DlsTextView) objArrX4[3];
                this.C = dlsTextView5;
                dlsTextView5.setTag(null);
                TextView textView = (TextView) objArrX4[4];
                this.D = textView;
                textView.setTag(null);
                View view2 = (View) objArrX4[5];
                this.E = view2;
                view2.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = z.x(gVar, view, 7, null, null);
                ImageView imageView2 = (ImageView) objArrX5[3];
                NonScrollableRecyclerView nonScrollableRecyclerView = (NonScrollableRecyclerView) objArrX5[5];
                DlsTextView dlsTextView6 = (DlsTextView) objArrX5[6];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX5[1];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX5[2];
                TextView textView2 = (TextView) objArrX5[4];
                super(9, view, gVar);
                this.z = imageView2;
                this.A = nonScrollableRecyclerView;
                this.x = dlsTextView6;
                this.B = dlsTextView7;
                this.C = dlsTextView8;
                this.D = textView2;
                this.y = -1L;
                imageView2.setTag(null);
                nonScrollableRecyclerView.setTag(null);
                dlsTextView6.setTag(null);
                dlsTextView7.setTag(null);
                ((ConstraintLayout) objArrX5[0]).setTag(null);
                dlsTextView8.setTag(null);
                textView2.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView9 = (DlsTextView) objArrX6[1];
                SwiggyRatingBar swiggyRatingBar = (SwiggyRatingBar) objArrX6[2];
                super(3, view, gVar);
                this.x = dlsTextView9;
                this.z = swiggyRatingBar;
                this.E = new com.google.android.material.snackbar.e(this, 15);
                this.y = -1L;
                dlsTextView9.setTag(null);
                swiggyRatingBar.setTag(null);
                ((LinearLayout) objArrX6[0]).setTag(null);
                View view3 = (View) objArrX6[3];
                this.B = view3;
                view3.setTag(null);
                DlsTextView dlsTextView10 = (DlsTextView) objArrX6[4];
                this.C = dlsTextView10;
                dlsTextView10.setTag(null);
                RecyclerView recyclerView2 = (RecyclerView) objArrX6[5];
                this.D = recyclerView2;
                recyclerView2.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView11 = (DlsTextView) objArrX7[4];
                ImageView imageView3 = (ImageView) objArrX7[1];
                ImageView imageView4 = (ImageView) objArrX7[5];
                DlsTextView dlsTextView12 = (DlsTextView) objArrX7[3];
                DlsTextView dlsTextView13 = (DlsTextView) objArrX7[2];
                super(0, view, gVar);
                this.x = dlsTextView11;
                this.z = imageView3;
                this.A = imageView4;
                this.B = dlsTextView12;
                this.C = dlsTextView13;
                this.y = -1L;
                dlsTextView11.setTag(null);
                imageView3.setTag(null);
                imageView4.setTag(null);
                ((ConstraintLayout) objArrX7[0]).setTag(null);
                dlsTextView12.setTag(null);
                dlsTextView13.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = z.x(gVar, view, 5, null, null);
                SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX8[1];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX8[0];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX8[2];
                SwiggyRecyclerView swiggyRecyclerView = (SwiggyRecyclerView) objArrX8[3];
                super(3, view, gVar);
                this.A = swiggyImageView;
                this.x = dlsTextView14;
                this.B = swiggyRecyclerView;
                this.y = -1L;
                swiggyImageView.setTag(null);
                constraintLayout5.setTag(null);
                dlsTextView14.setTag(null);
                NormalButton normalButton2 = (NormalButton) objArrX8[4];
                this.z = normalButton2;
                normalButton2.setTag(null);
                swiggyRecyclerView.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX9 = z.x(gVar, view, 5, null, null);
                DlsIcon dlsIcon = (DlsIcon) objArrX9[4];
                LinearLayout linearLayout = (LinearLayout) objArrX9[0];
                DlsTextView dlsTextView15 = (DlsTextView) objArrX9[3];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX9[1];
                MaterialCardView materialCardView = (MaterialCardView) objArrX9[2];
                super(3, view, gVar);
                this.z = dlsIcon;
                this.A = linearLayout;
                this.x = dlsTextView15;
                this.B = swiggyCommonRecyclerView;
                this.C = materialCardView;
                this.y = -1L;
                dlsIcon.setTag(null);
                linearLayout.setTag(null);
                dlsTextView15.setTag(null);
                swiggyCommonRecyclerView.setTag(null);
                materialCardView.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX10 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView16 = (DlsTextView) objArrX10[4];
                LinearLayout linearLayout2 = (LinearLayout) objArrX10[1];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) objArrX10[5];
                DlsTextView dlsTextView17 = (DlsTextView) objArrX10[2];
                DlsTextView dlsTextView18 = (DlsTextView) objArrX10[3];
                super(3, view, gVar);
                this.x = dlsTextView16;
                this.z = linearLayout2;
                this.A = swiggyCommonRecyclerView2;
                this.B = dlsTextView17;
                this.C = dlsTextView18;
                this.y = -1L;
                dlsTextView16.setTag(null);
                linearLayout2.setTag(null);
                swiggyCommonRecyclerView2.setTag(null);
                dlsTextView17.setTag(null);
                ((ConstraintLayout) objArrX10[0]).setTag(null);
                dlsTextView18.setTag(null);
                K(view);
                this.E = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i5);
                t();
                break;
            case 11:
                Object[] objArrX11 = z.x(gVar, view, 6, null, null);
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX11[2];
                DlsTextView dlsTextView19 = (DlsTextView) objArrX11[4];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX11[5];
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX11[3];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = (SwiggyCommonRecyclerView) objArrX11[1];
                super(5, view, gVar);
                this.z = constraintLayout6;
                this.x = dlsTextView19;
                this.A = appCompatImageView2;
                this.B = appCompatImageView3;
                this.C = swiggyCommonRecyclerView3;
                this.y = -1L;
                constraintLayout6.setTag(null);
                dlsTextView19.setTag(null);
                appCompatImageView2.setTag(null);
                appCompatImageView3.setTag(null);
                ((ConstraintLayout) objArrX11[0]).setTag(null);
                swiggyCommonRecyclerView3.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX12 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView20 = (DlsTextView) objArrX12[4];
                LinearLayout linearLayout3 = (LinearLayout) objArrX12[1];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView4 = (SwiggyCommonRecyclerView) objArrX12[5];
                DlsTextView dlsTextView21 = (DlsTextView) objArrX12[2];
                DlsTextView dlsTextView22 = (DlsTextView) objArrX12[3];
                super(3, view, gVar);
                this.x = dlsTextView20;
                this.z = linearLayout3;
                this.A = swiggyCommonRecyclerView4;
                this.B = dlsTextView21;
                this.C = dlsTextView22;
                this.y = -1L;
                dlsTextView20.setTag(null);
                linearLayout3.setTag(null);
                swiggyCommonRecyclerView4.setTag(null);
                dlsTextView21.setTag(null);
                ((ConstraintLayout) objArrX12[0]).setTag(null);
                dlsTextView22.setTag(null);
                K(view);
                this.E = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i5);
                t();
                break;
            case 13:
                Object[] objArrX13 = z.x(gVar, view, 6, null, null);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX13[2];
                DlsTextView dlsTextView23 = (DlsTextView) objArrX13[4];
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX13[5];
                AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX13[3];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView5 = (SwiggyCommonRecyclerView) objArrX13[1];
                super(5, view, gVar);
                this.z = constraintLayout7;
                this.x = dlsTextView23;
                this.A = appCompatImageView4;
                this.B = appCompatImageView5;
                this.C = swiggyCommonRecyclerView5;
                this.y = -1L;
                constraintLayout7.setTag(null);
                dlsTextView23.setTag(null);
                appCompatImageView4.setTag(null);
                appCompatImageView5.setTag(null);
                ((ConstraintLayout) objArrX13[0]).setTag(null);
                swiggyCommonRecyclerView5.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX14 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView24 = (DlsTextView) objArrX14[4];
                ImageCard imageCard2 = (ImageCard) objArrX14[2];
                MaterialCardView materialCardView2 = (MaterialCardView) objArrX14[1];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView6 = (SwiggyCommonRecyclerView) objArrX14[5];
                DlsTextView dlsTextView25 = (DlsTextView) objArrX14[3];
                super(6, view, gVar);
                this.x = dlsTextView24;
                this.z = imageCard2;
                this.A = materialCardView2;
                this.B = swiggyCommonRecyclerView6;
                this.C = dlsTextView25;
                this.y = -1L;
                dlsTextView24.setTag(null);
                imageCard2.setTag(null);
                materialCardView2.setTag(null);
                swiggyCommonRecyclerView6.setTag(null);
                FrameLayout frameLayout = (FrameLayout) objArrX14[0];
                this.E = frameLayout;
                frameLayout.setTag(null);
                dlsTextView25.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX15 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView26 = (DlsTextView) objArrX15[4];
                LinearLayout linearLayout4 = (LinearLayout) objArrX15[1];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView7 = (SwiggyCommonRecyclerView) objArrX15[5];
                DlsTextView dlsTextView27 = (DlsTextView) objArrX15[2];
                DlsTextView dlsTextView28 = (DlsTextView) objArrX15[3];
                super(3, view, gVar);
                this.x = dlsTextView26;
                this.z = linearLayout4;
                this.A = swiggyCommonRecyclerView7;
                this.B = dlsTextView27;
                this.C = dlsTextView28;
                this.y = -1L;
                dlsTextView26.setTag(null);
                linearLayout4.setTag(null);
                swiggyCommonRecyclerView7.setTag(null);
                dlsTextView27.setTag(null);
                ((ConstraintLayout) objArrX15[0]).setTag(null);
                dlsTextView28.setTag(null);
                K(view);
                this.E = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i5);
                t();
                break;
            case 16:
                Object[] objArrX16 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView29 = (DlsTextView) objArrX16[3];
                DlsTextView dlsTextView30 = (DlsTextView) objArrX16[4];
                LinearLayout linearLayout5 = (LinearLayout) objArrX16[1];
                super(6, view, gVar);
                this.x = dlsTextView29;
                this.z = dlsTextView30;
                this.A = linearLayout5;
                this.y = -1L;
                dlsTextView29.setTag(null);
                dlsTextView30.setTag(null);
                linearLayout5.setTag(null);
                ((ConstraintLayout) objArrX16[0]).setTag(null);
                DlsTextView dlsTextView31 = (DlsTextView) objArrX16[2];
                this.C = dlsTextView31;
                dlsTextView31.setTag(null);
                View view4 = (View) objArrX16[5];
                this.D = view4;
                view4.setTag(null);
                K(view);
                this.E = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i5);
                t();
                break;
            case 17:
                Object[] objArrX17 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView32 = (DlsTextView) objArrX17[4];
                LinearLayout linearLayout6 = (LinearLayout) objArrX17[1];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView8 = (SwiggyCommonRecyclerView) objArrX17[5];
                DlsTextView dlsTextView33 = (DlsTextView) objArrX17[2];
                DlsTextView dlsTextView34 = (DlsTextView) objArrX17[3];
                super(3, view, gVar);
                this.x = dlsTextView32;
                this.z = linearLayout6;
                this.A = swiggyCommonRecyclerView8;
                this.B = dlsTextView33;
                this.C = dlsTextView34;
                this.y = -1L;
                dlsTextView32.setTag(null);
                linearLayout6.setTag(null);
                swiggyCommonRecyclerView8.setTag(null);
                dlsTextView33.setTag(null);
                ((ConstraintLayout) objArrX17[0]).setTag(null);
                dlsTextView34.setTag(null);
                K(view);
                this.E = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, i5);
                t();
                break;
            case 18:
                Object[] objArrX18 = z.x(gVar, view, 5, null, null);
                SwiggyImageView swiggyImageView2 = (SwiggyImageView) objArrX18[1];
                SwiggyCardView swiggyCardView = (SwiggyCardView) objArrX18[0];
                SwiggyImageView swiggyImageView3 = (SwiggyImageView) objArrX18[4];
                DlsTextView dlsTextView35 = (DlsTextView) objArrX18[3];
                DlsTextView dlsTextView36 = (DlsTextView) objArrX18[2];
                super(2, view, gVar);
                this.z = swiggyImageView2;
                this.A = swiggyCardView;
                this.B = swiggyImageView3;
                this.x = dlsTextView35;
                this.C = dlsTextView36;
                this.y = -1L;
                swiggyImageView2.setTag(null);
                swiggyCardView.setTag(null);
                swiggyImageView3.setTag(null);
                dlsTextView35.setTag(null);
                dlsTextView36.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX19 = z.x(gVar, view, 5, null, null);
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrX19[1];
                MaterialTextView materialTextView = (MaterialTextView) objArrX19[4];
                FrameLayout frameLayout2 = (FrameLayout) objArrX19[0];
                DlsTextView dlsTextView37 = (DlsTextView) objArrX19[3];
                LinearLayout linearLayout7 = (LinearLayout) objArrX19[2];
                super(0, view, gVar);
                this.A = appCompatImageView6;
                this.z = materialTextView;
                this.B = frameLayout2;
                this.x = dlsTextView37;
                this.C = linearLayout7;
                this.y = -1L;
                appCompatImageView6.setTag(null);
                materialTextView.setTag(null);
                frameLayout2.setTag(null);
                dlsTextView37.setTag(null);
                linearLayout7.setTag(null);
                K(view);
                this.E = new c1(this, i4);
                t();
                break;
            case 20:
                Object[] objArrX20 = z.x(gVar, view, 6, null, null);
                TextView textView3 = (TextView) objArrX20[3];
                DlsTextView dlsTextView38 = (DlsTextView) objArrX20[4];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX20[0];
                DlsTextView dlsTextView39 = (DlsTextView) objArrX20[2];
                TextView textView4 = (TextView) objArrX20[5];
                AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrX20[1];
                super(6, view, gVar);
                this.z = textView3;
                this.x = dlsTextView38;
                this.B = constraintLayout8;
                this.C = dlsTextView39;
                this.D = textView4;
                this.A = appCompatImageView7;
                this.y = -1L;
                textView3.setTag(null);
                dlsTextView38.setTag(null);
                constraintLayout8.setTag(null);
                dlsTextView39.setTag(null);
                textView4.setTag(null);
                appCompatImageView7.setTag(null);
                K(view);
                t();
                break;
            case 21:
                Object[] objArrX21 = z.x(gVar, view, 6, null, null);
                DlsTextView dlsTextView40 = (DlsTextView) objArrX21[3];
                DlsTextView dlsTextView41 = (DlsTextView) objArrX21[4];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrX21[0];
                DlsTextView dlsTextView42 = (DlsTextView) objArrX21[2];
                DlsTextView dlsTextView43 = (DlsTextView) objArrX21[5];
                AppCompatImageView appCompatImageView8 = (AppCompatImageView) objArrX21[1];
                super(8, view, gVar);
                this.x = dlsTextView40;
                this.z = dlsTextView41;
                this.B = constraintLayout9;
                this.C = dlsTextView42;
                this.D = dlsTextView43;
                this.A = appCompatImageView8;
                this.y = -1L;
                dlsTextView40.setTag(null);
                dlsTextView41.setTag(null);
                constraintLayout9.setTag(null);
                dlsTextView42.setTag(null);
                dlsTextView43.setTag(null);
                appCompatImageView8.setTag(null);
                K(view);
                t();
                break;
            case 22:
                Object[] objArrX22 = z.x(gVar, view, 5, null, null);
                View view5 = (View) objArrX22[3];
                DlsTextView dlsTextView44 = (DlsTextView) objArrX22[1];
                DlsTextView dlsTextView45 = (DlsTextView) objArrX22[2];
                DlsTextView dlsTextView46 = (DlsTextView) objArrX22[4];
                super(0, view, gVar);
                this.z = view5;
                this.x = dlsTextView44;
                this.A = dlsTextView45;
                this.B = dlsTextView46;
                this.y = -1L;
                view5.setTag(null);
                ConstraintLayout constraintLayout10 = (ConstraintLayout) objArrX22[0];
                this.D = constraintLayout10;
                constraintLayout10.setTag(null);
                dlsTextView44.setTag(null);
                dlsTextView45.setTag(null);
                dlsTextView46.setTag(null);
                K(view);
                this.E = new c1(this, i4);
                t();
                break;
            case 23:
                Object[] objArrX23 = z.x(gVar, view, 4, null, null);
                ImageCard imageCard3 = (ImageCard) objArrX23[1];
                DlsTextView dlsTextView47 = (DlsTextView) objArrX23[2];
                CustomRatingBar customRatingBar2 = (CustomRatingBar) objArrX23[3];
                super(1, view, gVar);
                this.z = imageCard3;
                this.x = dlsTextView47;
                this.A = customRatingBar2;
                this.E = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(this, 4);
                this.y = -1L;
                ConstraintLayout constraintLayout11 = (ConstraintLayout) objArrX23[0];
                this.C = constraintLayout11;
                constraintLayout11.setTag(null);
                imageCard3.setTag(null);
                dlsTextView47.setTag(null);
                customRatingBar2.setTag(null);
                K(view);
                this.D = new c1(this, i3);
                t();
                break;
            case 24:
                Object[] objArrX24 = z.x(gVar, view, 7, null, null);
                View view6 = (View) objArrX24[3];
                SwiggyCommonRecyclerView swiggyCommonRecyclerView9 = (SwiggyCommonRecyclerView) objArrX24[2];
                DlsTextView dlsTextView48 = (DlsTextView) objArrX24[5];
                DlsTextView dlsTextView49 = (DlsTextView) objArrX24[6];
                super(4, view, gVar);
                this.z = view6;
                this.A = swiggyCommonRecyclerView9;
                this.x = dlsTextView48;
                this.B = dlsTextView49;
                this.y = -1L;
                view6.setTag(null);
                ((ConstraintLayout) objArrX24[0]).setTag(null);
                CardContainer cardContainer = (CardContainer) objArrX24[1];
                this.D = cardContainer;
                cardContainer.setTag(null);
                LinearLayout linearLayout8 = (LinearLayout) objArrX24[4];
                this.E = linearLayout8;
                linearLayout8.setTag(null);
                swiggyCommonRecyclerView9.setTag(null);
                dlsTextView48.setTag(null);
                dlsTextView49.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX25 = z.x(gVar, view, 5, null, null);
                NormalButton normalButton3 = (NormalButton) objArrX25[4];
                AppCompatImageView appCompatImageView9 = (AppCompatImageView) objArrX25[1];
                AppCompatImageView appCompatImageView10 = (AppCompatImageView) objArrX25[2];
                DlsTextView dlsTextView50 = (DlsTextView) objArrX25[3];
                this.z = normalButton3;
                this.A = appCompatImageView9;
                this.B = appCompatImageView10;
                this.x = dlsTextView50;
                this.y = -1L;
                normalButton3.setTag(null);
                appCompatImageView9.setTag(null);
                appCompatImageView10.setTag(null);
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) objArrX25[0];
                this.E = roundedFrameLayout;
                roundedFrameLayout.setTag(null);
                dlsTextView50.setTag(null);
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

    private final boolean B0(int i2, int i3, Object obj) {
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 32;
        }
        return true;
    }

    private final boolean G0(int i2, int i3, Object obj) {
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
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.y |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:101:0x0137  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0121  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        SpannableString spannableString;
        ObservableArrayList observableArrayList;
        Function0 function0;
        Function0 function1;
        String str;
        String str2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iF;
        ObservableArrayList observableArrayList2;
        int i7;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.timeline.list.viewModel.component.a aVar = (in.swiggy.android.dash.timeline.list.viewModel.component.a) this.E;
        if ((2047 & j2) != 0) {
            if ((j2 & 1537) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.f41004l : null;
                R(0, observableField4);
                iF = z.F(observableField4 != null ? (Integer) observableField4.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 1538) != 0) {
                observableArrayList2 = aVar != null ? aVar.f41002j : null;
                T(1, observableArrayList2);
            } else {
                observableArrayList2 = null;
            }
            if ((j2 & 1540) != 0) {
                j5 = 1792;
                ObservableInt observableInt4 = aVar != null ? aVar.r : null;
                R(2, observableInt4);
                i3 = observableInt4 != null ? observableInt4.b : 0;
                if ((j2 & 1544) != 0) {
                    if (aVar != null) {
                        observableInt3 = aVar.p;
                    } else {
                        observableInt3 = null;
                    }
                    j6 = 1664;
                    R(3, observableInt3);
                    i4 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j2 & 1552) == 0) {
                        i7 = 0;
                    } else {
                        if (aVar != null) {
                            observableInt2 = aVar.n;
                        } else {
                            observableInt2 = null;
                        }
                        R(4, observableInt2);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                    }
                    if ((j2 & 1568) != 0) {
                        if (aVar != null) {
                            observableInt = aVar.f41003k;
                        } else {
                            observableInt = null;
                        }
                        j7 = 1600;
                        R(5, observableInt);
                        i6 = observableInt != null ? observableInt.b : 0;
                        if ((j2 & 1536) != 0 || aVar == null) {
                            function0 = null;
                            function1 = null;
                        } else {
                            function0 = aVar.s;
                            function1 = aVar.t;
                        }
                        j3 = 1536;
                        if ((j2 & j7) == 0) {
                            str = null;
                        } else {
                            if (aVar != null) {
                                observableField3 = aVar.o;
                            } else {
                                observableField3 = null;
                            }
                            R(6, observableField3);
                            if (observableField3 != null) {
                                str = (String) observableField3.e();
                            } else {
                                str = null;
                            }
                        }
                        if ((j2 & j6) != 0) {
                            if (aVar != null) {
                                observableField2 = aVar.q;
                            } else {
                                observableField2 = null;
                            }
                            j4 = 1568;
                            R(7, observableField2);
                            if (observableField2 != null) {
                                str2 = (String) observableField2.e();
                            }
                            if ((j2 & j5) == 0) {
                                int i8 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i8;
                                spannableString = null;
                            } else {
                                if (aVar != null) {
                                    observableField = aVar.f41005m;
                                } else {
                                    observableField = null;
                                }
                                R(8, observableField);
                                if (observableField != null) {
                                    spannableString = (SpannableString) observableField.e();
                                    int i9 = iF;
                                    observableArrayList = observableArrayList2;
                                    i2 = i7;
                                    i5 = i9;
                                } else {
                                    int i10 = iF;
                                    observableArrayList = observableArrayList2;
                                    i2 = i7;
                                    i5 = i10;
                                    spannableString = null;
                                }
                            }
                        } else {
                            j4 = 1568;
                        }
                        str2 = null;
                        if ((j2 & j5) == 0) {
                            int i11 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i11;
                            spannableString = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.f41005m;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                spannableString = (SpannableString) observableField.e();
                                int i12 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i12;
                            } else {
                                int i13 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i13;
                                spannableString = null;
                            }
                        }
                    } else {
                        j7 = 1600;
                    }
                    if ((j2 & 1536) != 0) {
                        function0 = null;
                        function1 = null;
                    } else {
                        function0 = null;
                        function1 = null;
                    }
                    j3 = 1536;
                    if ((j2 & j7) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField3 = aVar.o;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            str = (String) observableField3.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.q;
                        } else {
                            observableField2 = null;
                        }
                        j4 = 1568;
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        }
                        if ((j2 & j5) == 0) {
                            int i14 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i14;
                            spannableString = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.f41005m;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                spannableString = (SpannableString) observableField.e();
                                int i15 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i15;
                            } else {
                                int i16 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i16;
                                spannableString = null;
                            }
                        }
                    } else {
                        j4 = 1568;
                    }
                    str2 = null;
                    if ((j2 & j5) == 0) {
                        int i17 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i17;
                        spannableString = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f41005m;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            spannableString = (SpannableString) observableField.e();
                            int i18 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i18;
                        } else {
                            int i19 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i19;
                            spannableString = null;
                        }
                    }
                } else {
                    j6 = 1664;
                }
                if ((j2 & 1552) == 0) {
                    i7 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & 1568) != 0) {
                    if (aVar != null) {
                        observableInt = aVar.f41003k;
                    } else {
                        observableInt = null;
                    }
                    j7 = 1600;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 1536) != 0) {
                        function0 = null;
                        function1 = null;
                    } else {
                        function0 = null;
                        function1 = null;
                    }
                    j3 = 1536;
                    if ((j2 & j7) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField3 = aVar.o;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            str = (String) observableField3.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.q;
                        } else {
                            observableField2 = null;
                        }
                        j4 = 1568;
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        }
                        if ((j2 & j5) == 0) {
                            int i110 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i110;
                            spannableString = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.f41005m;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                spannableString = (SpannableString) observableField.e();
                                int i111 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i111;
                            } else {
                                int i112 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i112;
                                spannableString = null;
                            }
                        }
                    } else {
                        j4 = 1568;
                    }
                    str2 = null;
                    if ((j2 & j5) == 0) {
                        int i113 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i113;
                        spannableString = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f41005m;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            spannableString = (SpannableString) observableField.e();
                            int i114 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i114;
                        } else {
                            int i115 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i115;
                            spannableString = null;
                        }
                    }
                } else {
                    j7 = 1600;
                }
                if ((j2 & 1536) != 0) {
                    function0 = null;
                    function1 = null;
                } else {
                    function0 = null;
                    function1 = null;
                }
                j3 = 1536;
                if ((j2 & j7) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.o;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str = (String) observableField3.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.q;
                    } else {
                        observableField2 = null;
                    }
                    j4 = 1568;
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    }
                    if ((j2 & j5) == 0) {
                        int i116 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i116;
                        spannableString = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f41005m;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            spannableString = (SpannableString) observableField.e();
                            int i117 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i117;
                        } else {
                            int i118 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i118;
                            spannableString = null;
                        }
                    }
                } else {
                    j4 = 1568;
                }
                str2 = null;
                if ((j2 & j5) == 0) {
                    int i119 = iF;
                    observableArrayList = observableArrayList2;
                    i2 = i7;
                    i5 = i119;
                    spannableString = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f41005m;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        spannableString = (SpannableString) observableField.e();
                        int i1110 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i1110;
                    } else {
                        int i1111 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i1111;
                        spannableString = null;
                    }
                }
            } else {
                j5 = 1792;
            }
            if ((j2 & 1544) != 0) {
                if (aVar != null) {
                    observableInt3 = aVar.p;
                } else {
                    observableInt3 = null;
                }
                j6 = 1664;
                R(3, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j2 & 1552) == 0) {
                    i7 = 0;
                } else {
                    if (aVar != null) {
                        observableInt2 = aVar.n;
                    } else {
                        observableInt2 = null;
                    }
                    R(4, observableInt2);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                }
                if ((j2 & 1568) != 0) {
                    if (aVar != null) {
                        observableInt = aVar.f41003k;
                    } else {
                        observableInt = null;
                    }
                    j7 = 1600;
                    R(5, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j2 & 1536) != 0) {
                        function0 = null;
                        function1 = null;
                    } else {
                        function0 = null;
                        function1 = null;
                    }
                    j3 = 1536;
                    if ((j2 & j7) == 0) {
                        str = null;
                    } else {
                        if (aVar != null) {
                            observableField3 = aVar.o;
                        } else {
                            observableField3 = null;
                        }
                        R(6, observableField3);
                        if (observableField3 != null) {
                            str = (String) observableField3.e();
                        } else {
                            str = null;
                        }
                    }
                    if ((j2 & j6) != 0) {
                        if (aVar != null) {
                            observableField2 = aVar.q;
                        } else {
                            observableField2 = null;
                        }
                        j4 = 1568;
                        R(7, observableField2);
                        if (observableField2 != null) {
                            str2 = (String) observableField2.e();
                        }
                        if ((j2 & j5) == 0) {
                            int i1112 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i1112;
                            spannableString = null;
                        } else {
                            if (aVar != null) {
                                observableField = aVar.f41005m;
                            } else {
                                observableField = null;
                            }
                            R(8, observableField);
                            if (observableField != null) {
                                spannableString = (SpannableString) observableField.e();
                                int i1113 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i1113;
                            } else {
                                int i1114 = iF;
                                observableArrayList = observableArrayList2;
                                i2 = i7;
                                i5 = i1114;
                                spannableString = null;
                            }
                        }
                    } else {
                        j4 = 1568;
                    }
                    str2 = null;
                    if ((j2 & j5) == 0) {
                        int i1115 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i1115;
                        spannableString = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f41005m;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            spannableString = (SpannableString) observableField.e();
                            int i1116 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i1116;
                        } else {
                            int i1117 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i1117;
                            spannableString = null;
                        }
                    }
                } else {
                    j7 = 1600;
                }
                if ((j2 & 1536) != 0) {
                    function0 = null;
                    function1 = null;
                } else {
                    function0 = null;
                    function1 = null;
                }
                j3 = 1536;
                if ((j2 & j7) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.o;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str = (String) observableField3.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.q;
                    } else {
                        observableField2 = null;
                    }
                    j4 = 1568;
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    }
                    if ((j2 & j5) == 0) {
                        int i1118 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i1118;
                        spannableString = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f41005m;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            spannableString = (SpannableString) observableField.e();
                            int i1119 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i1119;
                        } else {
                            int i11110 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i11110;
                            spannableString = null;
                        }
                    }
                } else {
                    j4 = 1568;
                }
                str2 = null;
                if ((j2 & j5) == 0) {
                    int i11111 = iF;
                    observableArrayList = observableArrayList2;
                    i2 = i7;
                    i5 = i11111;
                    spannableString = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f41005m;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        spannableString = (SpannableString) observableField.e();
                        int i11112 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i11112;
                    } else {
                        int i11113 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i11113;
                        spannableString = null;
                    }
                }
            } else {
                j6 = 1664;
            }
            if ((j2 & 1552) == 0) {
                i7 = 0;
            } else {
                if (aVar != null) {
                    observableInt2 = aVar.n;
                } else {
                    observableInt2 = null;
                }
                R(4, observableInt2);
                if (observableInt2 != null) {
                    i7 = observableInt2.b;
                } else {
                    i7 = 0;
                }
            }
            if ((j2 & 1568) != 0) {
                if (aVar != null) {
                    observableInt = aVar.f41003k;
                } else {
                    observableInt = null;
                }
                j7 = 1600;
                R(5, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 1536) != 0) {
                    function0 = null;
                    function1 = null;
                } else {
                    function0 = null;
                    function1 = null;
                }
                j3 = 1536;
                if ((j2 & j7) == 0) {
                    str = null;
                } else {
                    if (aVar != null) {
                        observableField3 = aVar.o;
                    } else {
                        observableField3 = null;
                    }
                    R(6, observableField3);
                    if (observableField3 != null) {
                        str = (String) observableField3.e();
                    } else {
                        str = null;
                    }
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableField2 = aVar.q;
                    } else {
                        observableField2 = null;
                    }
                    j4 = 1568;
                    R(7, observableField2);
                    if (observableField2 != null) {
                        str2 = (String) observableField2.e();
                    }
                    if ((j2 & j5) == 0) {
                        int i11114 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i11114;
                        spannableString = null;
                    } else {
                        if (aVar != null) {
                            observableField = aVar.f41005m;
                        } else {
                            observableField = null;
                        }
                        R(8, observableField);
                        if (observableField != null) {
                            spannableString = (SpannableString) observableField.e();
                            int i11115 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i11115;
                        } else {
                            int i11116 = iF;
                            observableArrayList = observableArrayList2;
                            i2 = i7;
                            i5 = i11116;
                            spannableString = null;
                        }
                    }
                } else {
                    j4 = 1568;
                }
                str2 = null;
                if ((j2 & j5) == 0) {
                    int i11117 = iF;
                    observableArrayList = observableArrayList2;
                    i2 = i7;
                    i5 = i11117;
                    spannableString = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f41005m;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        spannableString = (SpannableString) observableField.e();
                        int i11118 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i11118;
                    } else {
                        int i11119 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i11119;
                        spannableString = null;
                    }
                }
            } else {
                j7 = 1600;
            }
            if ((j2 & 1536) != 0) {
                function0 = null;
                function1 = null;
            } else {
                function0 = null;
                function1 = null;
            }
            j3 = 1536;
            if ((j2 & j7) == 0) {
                str = null;
            } else {
                if (aVar != null) {
                    observableField3 = aVar.o;
                } else {
                    observableField3 = null;
                }
                R(6, observableField3);
                if (observableField3 != null) {
                    str = (String) observableField3.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & j6) != 0) {
                if (aVar != null) {
                    observableField2 = aVar.q;
                } else {
                    observableField2 = null;
                }
                j4 = 1568;
                R(7, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
                if ((j2 & j5) == 0) {
                    int i111110 = iF;
                    observableArrayList = observableArrayList2;
                    i2 = i7;
                    i5 = i111110;
                    spannableString = null;
                } else {
                    if (aVar != null) {
                        observableField = aVar.f41005m;
                    } else {
                        observableField = null;
                    }
                    R(8, observableField);
                    if (observableField != null) {
                        spannableString = (SpannableString) observableField.e();
                        int i111111 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i111111;
                    } else {
                        int i111112 = iF;
                        observableArrayList = observableArrayList2;
                        i2 = i7;
                        i5 = i111112;
                        spannableString = null;
                    }
                }
            } else {
                j4 = 1568;
            }
            str2 = null;
            if ((j2 & j5) == 0) {
                int i111113 = iF;
                observableArrayList = observableArrayList2;
                i2 = i7;
                i5 = i111113;
                spannableString = null;
            } else {
                if (aVar != null) {
                    observableField = aVar.f41005m;
                } else {
                    observableField = null;
                }
                R(8, observableField);
                if (observableField != null) {
                    spannableString = (SpannableString) observableField.e();
                    int i111114 = iF;
                    observableArrayList = observableArrayList2;
                    i2 = i7;
                    i5 = i111114;
                } else {
                    int i111115 = iF;
                    observableArrayList = observableArrayList2;
                    i2 = i7;
                    i5 = i111115;
                    spannableString = null;
                }
            }
        } else {
            j3 = 1536;
            j4 = 1568;
            j5 = 1792;
            j6 = 1664;
            j7 = 1600;
            spannableString = null;
            observableArrayList = null;
            function0 = null;
            function1 = null;
            str = null;
            str2 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        long j8 = FileUtils.ONE_KB & j2;
        HashMap map = j8 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40771g.getF87262a() : null;
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0((ImageView) this.z, function0);
            com.facebook.appevents.c.o0((DlsTextView) this.C, function1);
            com.facebook.appevents.c.o0((TextView) this.D, function0);
        }
        if ((j2 & 1552) != 0) {
            m.d((ImageView) this.z, i2);
            m.d((TextView) this.D, i2);
        }
        if ((j2 & j7) != 0) {
            l.K((ImageView) this.z, str, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 1544) != 0) {
            m.d((NonScrollableRecyclerView) this.A, i4);
        }
        if (j8 != 0) {
            androidx.camera.core.impl.utils.executor.i.W((NonScrollableRecyclerView) this.A, map);
            androidx.camera.core.impl.utils.executor.i.d0((NonScrollableRecyclerView) this.A, true);
        }
        if ((j2 & 1538) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0((NonScrollableRecyclerView) this.A, observableArrayList);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
        }
        if ((j2 & 1540) != 0) {
            m.d((DlsTextView) this.x, i3);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.B, spannableString);
        }
        if ((j2 & j4) != 0) {
            m.d((DlsTextView) this.B, i6);
        }
        if ((j2 & 1537) != 0) {
            m.d((DlsTextView) this.C, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    private final void a0() {
        long j2;
        long j3;
        int i2;
        int size;
        boolean z;
        String str;
        ObservableArrayList observableArrayList;
        String str2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.dash.feedback.viewmodels.b bVar = (in.swiggy.android.dash.feedback.viewmodels.b) this.A;
        long j4 = 26;
        if ((31 & j2) != 0) {
            str = ((j2 & 24) == 0 || bVar == null) ? null : bVar.f40806d;
            if ((j2 & 25) != 0) {
                j3 = 28;
                observableArrayList = bVar != null ? bVar.f40809g : null;
                T(0, observableArrayList);
                size = observableArrayList != null ? observableArrayList.size() : 0;
            } else {
                j3 = 28;
                size = 0;
                observableArrayList = null;
            }
            if ((j2 & 26) != 0) {
                ObservableField observableField = bVar != null ? bVar.f40808f : null;
                R(1, observableField);
                str2 = observableField != null ? (String) observableField.e() : null;
                z = !(str2 != null ? str2.isEmpty() : false);
            } else {
                z = false;
                str2 = null;
            }
            if ((j2 & j3) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = bVar != null ? bVar.f40807e : null;
                R(2, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j4 = 26;
            j3 = 28;
            i2 = 0;
            size = 0;
            z = false;
            str = null;
            observableArrayList = null;
            str2 = null;
        }
        long j5 = 25 & j2;
        HashMap map = j5 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40776l.getF87262a() : null;
        if ((24 & j2) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, str);
        }
        if ((j2 & j3) != 0) {
            SwiggyRatingBar.j((SwiggyRatingBar) this.z, i2);
        }
        if ((16 & j2) != 0) {
            SwiggyRatingBar.i((SwiggyRatingBar) this.z, (com.google.android.material.snackbar.e) this.E);
        }
        if ((j2 & j4) != 0) {
            com.google.android.gms.common.wrappers.b.e((View) this.B, z);
            com.bumptech.glide.d.y0((DlsTextView) this.C, str2);
            com.google.android.gms.common.wrappers.b.e((DlsTextView) this.C, z);
        }
        if (j5 != 0) {
            androidx.camera.core.impl.utils.executor.i.b0((RecyclerView) this.D, observableArrayList);
            RecyclerView recyclerView = (RecyclerView) this.D;
            recyclerView.getClass();
            map.getClass();
            if (size > 0) {
                boolean z2 = recyclerView.getLayoutManager() instanceof GridLayoutManager;
                recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
                if (!z2) {
                    int dimensionPixelSize = recyclerView.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                    in.swiggy.android.commonsui.utils.recyclerview.a aVar = new in.swiggy.android.commonsui.utils.recyclerview.a((byte) 0, 0);
                    aVar.b = dimensionPixelSize;
                    recyclerView.h(aVar);
                    in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
                    if (in.swiggy.android.commons.liteListing.g.f31891a.b) {
                        recyclerView.setItemAnimator(null);
                    } else {
                        recyclerView.setItemAnimator(new androidx.recyclerview.widget.m());
                    }
                }
                try {
                    Object tag = recyclerView.getTag(-201);
                    tag.getClass();
                    recyclerView.setAdapter(new in.swiggy.android.commonsui.ui.binding.a(map, (Collection) tag, 12));
                } catch (Exception e2) {
                    w.l("BindingAdapters", e2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    private final void c0() {
        long j2;
        long j3;
        String str;
        q qVar;
        in.swiggy.android.databinding.z zVar;
        String str2;
        in.swiggy.android.databinding.z zVar2;
        String str3;
        int iF;
        String str4;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.explicitSignals.viewmodels.b bVar = (in.swiggy.android.feature.explicitSignals.viewmodels.b) this.C;
        long j4 = 28;
        int i2 = 0;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField = bVar != null ? bVar.f48681g : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 26) == 0) {
                j3 = 24;
                str = null;
                str4 = null;
            } else {
                ObservableField observableField2 = bVar != null ? bVar.f48679e : null;
                R(1, observableField2);
                in.swiggy.android.dls.a aVar = observableField2 != null ? (in.swiggy.android.dls.a) observableField2.e() : null;
                if (aVar != null) {
                    j3 = 24;
                    str4 = aVar.b;
                    str = aVar.f43904a;
                } else {
                    j3 = 24;
                    str = null;
                    str4 = null;
                }
            }
            if ((j2 & 28) != 0) {
                qVar = bVar != null ? bVar.f48678d : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j3) == 0 || bVar == null) {
                i2 = iF;
                str3 = str4;
                zVar = null;
                str2 = null;
                zVar2 = null;
            } else {
                zVar = (in.swiggy.android.databinding.z) this.D;
                if (zVar == null) {
                    zVar = new in.swiggy.android.databinding.z(1);
                    this.D = zVar;
                }
                zVar.b = bVar;
                str2 = bVar.f48680f;
                zVar2 = (in.swiggy.android.databinding.z) this.E;
                if (zVar2 == null) {
                    zVar2 = new in.swiggy.android.databinding.z(0);
                    this.E = zVar2;
                }
                zVar2.b = bVar;
                i2 = iF;
                str3 = str4;
            }
        } else {
            j4 = 28;
            j3 = 24;
            str = null;
            qVar = null;
            zVar = null;
            str2 = null;
            zVar2 = null;
            str3 = null;
        }
        long j5 = 16 & j2;
        HashMap map = j5 != 0 ? (HashMap) in.swiggy.android.mvvm.q.f57884a.getF87262a() : null;
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0((SwiggyImageView) this.A, zVar2);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
            com.facebook.appevents.c.o0((NormalButton) this.z, zVar);
        }
        if ((j2 & 25) != 0) {
            m.d((SwiggyImageView) this.A, i2);
        }
        if (j5 != 0) {
            ((NormalButton) this.z).setButtonSize(NormalButtonSize.Large);
            ((NormalButton) this.z).setButtonType(ButtonType.Primary);
            com.facebook.appevents.c.n0((SwiggyRecyclerView) this.B, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyRecyclerView) this.B, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 26) != 0) {
            if (z.p >= 4) {
                ((NormalButton) this.z).setContentDescription(str);
            }
            com.facebook.appevents.c.W((NormalButton) this.z, str3, null, null, null, null);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyRecyclerView) this.B, qVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x0151  */
    /* JADX WARN: Code duplicated, block: B:109:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0182  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x011a  */
    private final void d0() {
        long j2;
        boolean z;
        long j3;
        int i2;
        q qVar;
        long j4;
        boolean z2;
        w0 w0Var;
        long j5;
        long j6;
        long j7;
        q qVar2;
        HashMap map;
        LayoutTransition layoutTransition;
        float f2;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        b0 b0Var = (b0) this.D;
        HashMap map2 = (j2 & 16) != 0 ? (HashMap) in.swiggy.android.imPdp.e.f52744a.getF87262a() : null;
        if ((31 & j2) != 0) {
            z = b0Var != null;
            if ((j2 & 24) != 0) {
                j2 |= z ? 16704L : 8352L;
            }
            if ((j2 & 26) != 0) {
                j2 |= z ? 66560L : 33280L;
            }
            if ((j2 & 29) != 0) {
                j2 = z ? j2 | 4096 : j2 | 2048;
            }
            if ((j2 & 24) != 0) {
                i2 = z ? 0 : 8;
                j3 = 16;
            } else {
                j3 = 16;
                i2 = 0;
            }
        } else {
            z = false;
            j3 = 16;
            i2 = 0;
        }
        int i3 = ((j2 & FileUtils.ONE_KB) == 0 || b0Var == null) ? 0 : b0Var.f52836f;
        String str = ((j2 & 16384) == 0 || b0Var == null) ? null : b0Var.b;
        if ((j2 & 4096) != 0) {
            qVar = b0Var != null ? b0Var.f52835e : null;
            T(0, qVar);
        } else {
            qVar = null;
        }
        if ((j2 & 65536) != 0) {
            j4 = 29;
            ObservableBoolean observableBoolean = b0Var != null ? b0Var.f52833c : null;
            R(1, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            if ((j2 & 64) != 0 || b0Var == null) {
                w0Var = null;
            } else {
                w0Var = (w0) this.E;
                if (w0Var == null) {
                    w0Var = new w0(26);
                    this.E = w0Var;
                }
                w0Var.b = b0Var;
            }
            j5 = j2 & 24;
            if (j5 != 0) {
                if (!z) {
                    w0Var = null;
                }
                if (!z) {
                    str = null;
                }
            } else {
                str = null;
                w0Var = null;
            }
            j6 = j2 & 26;
            if (j6 != 0) {
                if (!z) {
                    i3 = 0;
                }
                if (!z) {
                    z2 = false;
                }
            } else {
                i3 = 0;
                z2 = false;
            }
            j7 = j2 & j4;
            if (j7 != 0) {
                if (!z) {
                    qVar = null;
                }
                T(2, qVar);
                qVar2 = qVar;
            } else {
                qVar2 = null;
            }
            if (j6 != 0) {
                DlsIcon dlsIcon = (DlsIcon) this.z;
                WeakHashMap weakHashMap = in.swiggy.android.imPdp.i.f52766a;
                dlsIcon.getClass();
                if (z2) {
                    f2 = 180.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator viewPropertyAnimatorRotation = dlsIcon.animate().rotation(f2);
                map = map2;
                viewPropertyAnimatorRotation.setDuration(250L).start();
                swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) this.B;
                swiggyCommonRecyclerView.getClass();
                if (z2) {
                    swiggyCommonRecyclerView.setVisibility(0);
                } else if (swiggyCommonRecyclerView.getVisibility() == 0 || swiggyCommonRecyclerView.getAlpha() < 1.0f) {
                    swiggyCommonRecyclerView.setVisibility(8);
                    swiggyCommonRecyclerView.setAlpha(1.0f);
                } else {
                    swiggyCommonRecyclerView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(200L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(swiggyCommonRecyclerView, 12)).start();
                }
                swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) this.B;
                swiggyCommonRecyclerView2.getClass();
                if (i3 != 0 && z2) {
                    swiggyCommonRecyclerView2.setLayoutAnimation(null);
                    swiggyCommonRecyclerView2.post(new in.swiggy.android.commonsui.bindingadapters.a(swiggyCommonRecyclerView2, 3));
                }
            } else {
                map = map2;
            }
            if (j5 != 0) {
                m.d((LinearLayout) this.A, i2);
                com.bumptech.glide.d.y0((DlsTextView) this.x, str);
                com.facebook.appevents.c.o0((MaterialCardView) this.C, w0Var);
            }
            if ((j2 & j3) != 0) {
                LinearLayout linearLayout = (LinearLayout) this.A;
                WeakHashMap weakHashMap2 = in.swiggy.android.imPdp.i.f52766a;
                linearLayout.getClass();
                layoutTransition = linearLayout.getLayoutTransition();
                if (layoutTransition == null) {
                    layoutTransition = new LayoutTransition();
                }
                layoutTransition.disableTransitionType(3);
                layoutTransition.disableTransitionType(1);
                linearLayout.setLayoutTransition(layoutTransition);
                in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.B, map, false, false, null, null, 0, 0, null, false, null);
            }
            if (j7 != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.B, qVar2);
            }
        }
        j4 = 29;
        z2 = false;
        if ((j2 & 64) != 0) {
            w0Var = null;
        } else {
            w0Var = null;
        }
        j5 = j2 & 24;
        if (j5 != 0) {
            if (!z) {
                w0Var = null;
            }
            if (!z) {
                str = null;
            }
        } else {
            str = null;
            w0Var = null;
        }
        j6 = j2 & 26;
        if (j6 != 0) {
            if (!z) {
                i3 = 0;
            }
            if (!z) {
                z2 = false;
            }
        } else {
            i3 = 0;
            z2 = false;
        }
        j7 = j2 & j4;
        if (j7 != 0) {
            if (!z) {
                qVar = null;
            }
            T(2, qVar);
            qVar2 = qVar;
        } else {
            qVar2 = null;
        }
        if (j6 != 0) {
            DlsIcon dlsIcon2 = (DlsIcon) this.z;
            WeakHashMap weakHashMap3 = in.swiggy.android.imPdp.i.f52766a;
            dlsIcon2.getClass();
            if (z2) {
                f2 = 180.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator viewPropertyAnimatorRotation2 = dlsIcon2.animate().rotation(f2);
            map = map2;
            viewPropertyAnimatorRotation2.setDuration(250L).start();
            swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) this.B;
            swiggyCommonRecyclerView.getClass();
            if (z2) {
                swiggyCommonRecyclerView.setVisibility(0);
            } else if (swiggyCommonRecyclerView.getVisibility() == 0) {
                swiggyCommonRecyclerView.setVisibility(8);
                swiggyCommonRecyclerView.setAlpha(1.0f);
            } else {
                swiggyCommonRecyclerView.setVisibility(8);
                swiggyCommonRecyclerView.setAlpha(1.0f);
            }
            swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) this.B;
            swiggyCommonRecyclerView2.getClass();
            if (i3 != 0) {
                swiggyCommonRecyclerView2.setLayoutAnimation(null);
                swiggyCommonRecyclerView2.post(new in.swiggy.android.commonsui.bindingadapters.a(swiggyCommonRecyclerView2, 3));
            }
        } else {
            map = map2;
        }
        if (j5 != 0) {
            m.d((LinearLayout) this.A, i2);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str);
            com.facebook.appevents.c.o0((MaterialCardView) this.C, w0Var);
        }
        if ((j2 & j3) != 0) {
            LinearLayout linearLayout2 = (LinearLayout) this.A;
            WeakHashMap weakHashMap4 = in.swiggy.android.imPdp.i.f52766a;
            linearLayout2.getClass();
            layoutTransition = linearLayout2.getLayoutTransition();
            if (layoutTransition == null) {
                layoutTransition = new LayoutTransition();
            }
            layoutTransition.disableTransitionType(3);
            layoutTransition.disableTransitionType(1);
            linearLayout2.setLayoutTransition(layoutTransition);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.B, map, false, false, null, null, 0, 0, null, false, null);
        }
        if (j7 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.B, qVar2);
        }
    }

    private final void e0() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        int iF;
        int i2;
        boolean z2;
        String str;
        String str2;
        TextColor textColor;
        TextColor textColor2;
        TextStyleV2 textStyleV2;
        in.swiggy.dls.componentkit.util.d dVar;
        String text;
        q qVar;
        HashMap map;
        boolean z3;
        boolean z4;
        HashMap map2;
        String str3;
        ObservableField observableField;
        in.swiggy.android.tejas.commons.feature.e eVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.colorvariant.b bVar = (in.swiggy.android.instamart_widgets.colorvariant.b) this.D;
        long j6 = 24;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.f54492l : null;
                R(0, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 24) != 0) {
                if (bVar != null) {
                    j3 = 32;
                    textColor = (TextColor) bVar.p.getF87262a();
                    textColor2 = (TextColor) bVar.q.getF87262a();
                    j4 = 28;
                    textStyleV2 = (TextStyleV2) bVar.o.getF87262a();
                    i2 = bVar.f54491k;
                    j5 = 26;
                    dVar = bVar.f54486f;
                    eVar = bVar.f54482a;
                    map2 = bVar.f54493m;
                } else {
                    j3 = 32;
                    j4 = 28;
                    j5 = 26;
                    i2 = 0;
                    textColor = null;
                    textColor2 = null;
                    textStyleV2 = null;
                    dVar = null;
                    eVar = null;
                    map2 = null;
                }
                in.swiggy.android.tejas.commons.feature.a cta = eVar != null ? eVar.getCta() : null;
                text = cta != null ? cta.getText() : null;
            } else {
                j6 = 24;
                j3 = 32;
                j4 = 28;
                j5 = 26;
                i2 = 0;
                textColor = null;
                textColor2 = null;
                textStyleV2 = null;
                dVar = null;
                text = null;
                map2 = null;
            }
            if ((j2 & j5) != 0) {
                qVar = bVar != null ? bVar.f54488h : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            long j7 = j2 & j4;
            z = true;
            if (j7 != 0) {
                if (bVar != null) {
                    observableField = bVar.f54490j;
                    str3 = bVar.n;
                } else {
                    str3 = null;
                    observableField = null;
                }
                R(2, observableField);
                String str4 = observableField != null ? (String) observableField.e() : null;
                boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
                z2 = !zIsEmpty;
                if (j7 != 0) {
                    j2 = !zIsEmpty ? j2 | 64 : j2 | j3;
                }
                str2 = str3;
                map = map2;
                str = str4;
            } else {
                z2 = false;
                map = map2;
                str = null;
                str2 = null;
            }
        } else {
            z = true;
            j6 = 24;
            j3 = 32;
            j4 = 28;
            j5 = 26;
            iF = 0;
            i2 = 0;
            z2 = false;
            str = null;
            str2 = null;
            textColor = null;
            textColor2 = null;
            textStyleV2 = null;
            dVar = null;
            text = null;
            qVar = null;
            map = null;
        }
        if ((j2 & j3) != 0) {
            z3 = !(str != null ? str.isEmpty() : false);
        } else {
            z3 = false;
        }
        long j8 = j2 & j4;
        if (j8 != 0) {
            if (!z2) {
                z = z3;
            }
            z4 = z;
        } else {
            z4 = false;
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, text);
            m.d((DlsTextView) this.x, i2);
            in.swiggy.android.widget.grid.meals.view.di.a.J((SwiggyCommonRecyclerView) this.A, dVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.A, map, false, false, null, null, 0, 0, null, false, null);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.B, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.B, textColor);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.C, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor2);
        }
        if ((16 & j2) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E);
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.A, false);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0((LinearLayout) this.z, z4);
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.A, qVar);
        }
        if ((j2 & 25) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0((SwiggyCommonRecyclerView) this.A, iF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:73:0x0101  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x0112  */
    private final void f0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        boolean z;
        boolean z2;
        boolean z3;
        float f2;
        ObservableArrayList observableArrayList;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        in.swiggy.android.dls.imageloading.g gVar2;
        HashMap map;
        in.swiggy.android.dls.imageloading.g gVar3;
        HashMap map2;
        long j7;
        boolean z4;
        ObservableArrayList observableArrayList2;
        ObservableBoolean observableBoolean;
        boolean zIsEmpty;
        ConstraintLayout constraintLayout;
        Resources resources;
        int i2;
        long j8;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.offerpanel.a aVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.a) this.D;
        long j9 = 127 & j2;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 97) == 0) {
                eVar = null;
            } else {
                ObservableField observableField2 = aVar != null ? aVar.f54817e : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    eVar = (in.swiggy.android.dls.span.e) observableField2.e();
                } else {
                    eVar = null;
                }
            }
            if ((j2 & 104) != 0) {
                if (aVar != null) {
                    gVar3 = (in.swiggy.android.dls.imageloading.g) aVar.f54825m.getF87262a();
                    j4 = 112;
                    hVar = (in.swiggy.android.dls.imageloading.h) aVar.f54824l.getF87262a();
                    observableField = aVar.o;
                } else {
                    j4 = 112;
                    gVar3 = null;
                    hVar = null;
                    observableField = null;
                }
                j5 = 100;
                R(3, observableField);
                str = observableField != null ? (String) observableField.e() : null;
                int i3 = 2;
                if ((j2 & 96) != 0 || aVar == null) {
                    j6 = 98;
                    gVar = null;
                    map2 = null;
                } else {
                    gVar = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E;
                    if (gVar == null) {
                        gVar = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(i3);
                        this.E = gVar;
                    }
                    gVar.b = aVar;
                    j6 = 98;
                    map2 = aVar.f54816d;
                }
                if ((j2 & j6) != 0) {
                    if (aVar != null) {
                        observableBoolean2 = aVar.n;
                    } else {
                        observableBoolean2 = null;
                    }
                    j3 = 96;
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    }
                    j7 = j2 & j5;
                    if (j7 != 0) {
                        if (aVar != null) {
                            observableArrayList2 = aVar.f54815c;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(2, observableArrayList2);
                        if (observableArrayList2 != null) {
                            zIsEmpty = observableArrayList2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        boolean z5 = !zIsEmpty;
                        if (j7 != 0) {
                            if (zIsEmpty) {
                                j8 = 128;
                            } else {
                                j8 = 256;
                            }
                            j2 |= j8;
                        }
                        constraintLayout = (ConstraintLayout) this.z;
                        if (zIsEmpty) {
                            resources = constraintLayout.getResources();
                            i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                        } else {
                            resources = constraintLayout.getResources();
                            i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp;
                        }
                        dimension = resources.getDimension(i2);
                        z4 = z5;
                    } else {
                        z4 = false;
                        observableArrayList2 = null;
                    }
                    if ((j2 & j4) == 0) {
                        z = false;
                    } else {
                        if (aVar != null) {
                            observableBoolean = aVar.f54823k;
                        } else {
                            observableBoolean = null;
                        }
                        R(4, observableBoolean);
                        if (observableBoolean != null) {
                            z = observableBoolean.b;
                        } else {
                            z = false;
                        }
                    }
                    map = map2;
                    f2 = dimension;
                    z2 = z4;
                    gVar2 = gVar3;
                    observableArrayList = observableArrayList2;
                } else {
                    j3 = 96;
                }
                z3 = false;
                j7 = j2 & j5;
                if (j7 != 0) {
                    if (aVar != null) {
                        observableArrayList2 = aVar.f54815c;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(2, observableArrayList2);
                    if (observableArrayList2 != null) {
                        zIsEmpty = observableArrayList2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    boolean z6 = !zIsEmpty;
                    if (j7 != 0) {
                        if (zIsEmpty) {
                            j8 = 256;
                        } else {
                            j8 = 128;
                        }
                        j2 |= j8;
                    }
                    constraintLayout = (ConstraintLayout) this.z;
                    if (zIsEmpty) {
                        resources = constraintLayout.getResources();
                        i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp;
                    } else {
                        resources = constraintLayout.getResources();
                        i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    }
                    dimension = resources.getDimension(i2);
                    z4 = z6;
                } else {
                    z4 = false;
                    observableArrayList2 = null;
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (aVar != null) {
                        observableBoolean = aVar.f54823k;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                map = map2;
                f2 = dimension;
                z2 = z4;
                gVar2 = gVar3;
                observableArrayList = observableArrayList2;
            } else {
                j4 = 112;
                j5 = 100;
                gVar3 = null;
                hVar = null;
            }
            int i4 = 2;
            if ((j2 & 96) != 0) {
                j6 = 98;
                gVar = null;
                map2 = null;
            } else {
                j6 = 98;
                gVar = null;
                map2 = null;
            }
            if ((j2 & j6) != 0) {
                if (aVar != null) {
                    observableBoolean2 = aVar.n;
                } else {
                    observableBoolean2 = null;
                }
                j3 = 96;
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                }
                j7 = j2 & j5;
                if (j7 != 0) {
                    if (aVar != null) {
                        observableArrayList2 = aVar.f54815c;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(2, observableArrayList2);
                    if (observableArrayList2 != null) {
                        zIsEmpty = observableArrayList2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    boolean z7 = !zIsEmpty;
                    if (j7 != 0) {
                        if (zIsEmpty) {
                            j8 = 256;
                        } else {
                            j8 = 128;
                        }
                        j2 |= j8;
                    }
                    constraintLayout = (ConstraintLayout) this.z;
                    if (zIsEmpty) {
                        resources = constraintLayout.getResources();
                        i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp;
                    } else {
                        resources = constraintLayout.getResources();
                        i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                    }
                    dimension = resources.getDimension(i2);
                    z4 = z7;
                } else {
                    z4 = false;
                    observableArrayList2 = null;
                }
                if ((j2 & j4) == 0) {
                    z = false;
                } else {
                    if (aVar != null) {
                        observableBoolean = aVar.f54823k;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                map = map2;
                f2 = dimension;
                z2 = z4;
                gVar2 = gVar3;
                observableArrayList = observableArrayList2;
            } else {
                j3 = 96;
            }
            z3 = false;
            j7 = j2 & j5;
            if (j7 != 0) {
                if (aVar != null) {
                    observableArrayList2 = aVar.f54815c;
                } else {
                    observableArrayList2 = null;
                }
                T(2, observableArrayList2);
                if (observableArrayList2 != null) {
                    zIsEmpty = observableArrayList2.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                boolean z8 = !zIsEmpty;
                if (j7 != 0) {
                    if (zIsEmpty) {
                        j8 = 256;
                    } else {
                        j8 = 128;
                    }
                    j2 |= j8;
                }
                constraintLayout = (ConstraintLayout) this.z;
                if (zIsEmpty) {
                    resources = constraintLayout.getResources();
                    i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp;
                } else {
                    resources = constraintLayout.getResources();
                    i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp;
                }
                dimension = resources.getDimension(i2);
                z4 = z8;
            } else {
                z4 = false;
                observableArrayList2 = null;
            }
            if ((j2 & j4) == 0) {
                z = false;
            } else {
                if (aVar != null) {
                    observableBoolean = aVar.f54823k;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            map = map2;
            f2 = dimension;
            z2 = z4;
            gVar2 = gVar3;
            observableArrayList = observableArrayList2;
        } else {
            j3 = 96;
            j4 = 112;
            j5 = 100;
            j6 = 98;
            z = false;
            z2 = false;
            z3 = false;
            f2 = 0.0f;
            observableArrayList = null;
            eVar = null;
            hVar = null;
            str = null;
            gVar = null;
            gVar2 = null;
            map = null;
        }
        if ((j2 & j5) != 0) {
            m.j0((ConstraintLayout) this.z, f2);
            com.facebook.appevents.c.z0((SwiggyCommonRecyclerView) this.C, z2);
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.C, observableArrayList);
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.z0((ConstraintLayout) this.z, z3);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.x, eVar);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, gVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.C, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.A, z);
        }
        if ((j2 & 104) != 0) {
            o.B((AppCompatImageView) this.B, str, hVar, gVar2);
        }
        if ((j2 & 64) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.C, false);
        }
    }

    private final void i0() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        boolean z2;
        int iF;
        int i2;
        String str;
        String str2;
        TextColor textColor;
        TextColor textColor2;
        TextStyleV2 textStyleV2;
        String text;
        in.swiggy.dls.componentkit.util.d dVar;
        q qVar;
        HashMap map;
        boolean z3;
        TextColor textColor3;
        TextColor textColor4;
        TextStyleV2 textStyleV3;
        in.swiggy.dls.componentkit.util.d dVar2;
        HashMap map2;
        ObservableField observableField;
        String str3;
        in.swiggy.android.tejas.commons.feature.e eVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.imagevariant.b bVar = (in.swiggy.android.instamart_widgets.imagevariant.b) this.D;
        long j6 = 24;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.f54604m : null;
                R(0, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 24) != 0) {
                if (bVar != null) {
                    j3 = 32;
                    textColor3 = (TextColor) bVar.q.getF87262a();
                    textColor4 = (TextColor) bVar.r.getF87262a();
                    j4 = 28;
                    textStyleV3 = (TextStyleV2) bVar.p.getF87262a();
                    i2 = bVar.f54603l;
                    j5 = 26;
                    dVar2 = bVar.f54598g;
                    eVar = bVar.f54593a;
                    map2 = bVar.n;
                } else {
                    j3 = 32;
                    j4 = 28;
                    j5 = 26;
                    i2 = 0;
                    textColor3 = null;
                    textColor4 = null;
                    textStyleV3 = null;
                    dVar2 = null;
                    eVar = null;
                    map2 = null;
                }
                in.swiggy.android.tejas.commons.feature.a cta = eVar != null ? eVar.getCta() : null;
                text = cta != null ? cta.getText() : null;
            } else {
                j6 = 24;
                j3 = 32;
                j4 = 28;
                j5 = 26;
                i2 = 0;
                textColor3 = null;
                textColor4 = null;
                textStyleV3 = null;
                dVar2 = null;
                text = null;
                map2 = null;
            }
            if ((j2 & j5) != 0) {
                qVar = bVar != null ? bVar.f54600i : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            long j7 = j2 & j4;
            z = true;
            if (j7 != 0) {
                if (bVar != null) {
                    str3 = bVar.o;
                    observableField = bVar.f54602k;
                } else {
                    observableField = null;
                    str3 = null;
                }
                R(2, observableField);
                boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
                String str4 = observableField != null ? (String) observableField.e() : null;
                z2 = !zIsEmpty;
                if (j7 != 0) {
                    j2 = !zIsEmpty ? j2 | 64 : j2 | j3;
                }
                map = map2;
                dVar = dVar2;
                textStyleV2 = textStyleV3;
                textColor2 = textColor4;
                textColor = textColor3;
                str2 = str3;
                str = str4;
            } else {
                z2 = false;
                map = map2;
                str = null;
                dVar = dVar2;
                textStyleV2 = textStyleV3;
                textColor2 = textColor4;
                textColor = textColor3;
                str2 = null;
            }
        } else {
            z = true;
            j6 = 24;
            j3 = 32;
            j4 = 28;
            j5 = 26;
            z2 = false;
            iF = 0;
            i2 = 0;
            str = null;
            str2 = null;
            textColor = null;
            textColor2 = null;
            textStyleV2 = null;
            text = null;
            dVar = null;
            qVar = null;
            map = null;
        }
        if ((j2 & j3) != 0) {
            z3 = !(str != null ? str.isEmpty() : false);
        } else {
            z3 = false;
        }
        long j8 = j2 & j4;
        if (j8 == 0) {
            z3 = false;
        } else if (z2) {
            z3 = z;
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, text);
            m.d((DlsTextView) this.x, i2);
            in.swiggy.android.widget.grid.meals.view.di.a.J((SwiggyCommonRecyclerView) this.A, dVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.A, map, false, false, null, null, 0, 0, null, false, null);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.B, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.B, textColor);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.C, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor2);
        }
        if ((16 & j2) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E);
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.A, false);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0((LinearLayout) this.z, z3);
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.A, qVar);
        }
        if ((j2 & 25) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0((SwiggyCommonRecyclerView) this.A, iF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e6  */
    private final void j0() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.imageloading.g gVar;
        in.swiggy.android.dls.imageloading.h hVar;
        String str;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        ObservableArrayList observableArrayList;
        HashMap map;
        in.swiggy.android.dls.span.e eVar2;
        HashMap map2;
        ObservableBoolean observableBoolean;
        boolean zIsEmpty;
        ObservableBoolean observableBoolean2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.offerpanel.j jVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.j) this.D;
        if ((127 & j2) != 0) {
            if ((j2 & 97) == 0) {
                eVar2 = null;
            } else {
                ObservableField observableField2 = jVar != null ? jVar.f54817e : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    eVar2 = (in.swiggy.android.dls.span.e) observableField2.e();
                } else {
                    eVar2 = null;
                }
            }
            if ((j2 & 104) != 0) {
                if (jVar != null) {
                    gVar = (in.swiggy.android.dls.imageloading.g) jVar.f54825m.getF87262a();
                    j3 = 112;
                    hVar = (in.swiggy.android.dls.imageloading.h) jVar.f54824l.getF87262a();
                    observableField = jVar.o;
                } else {
                    j3 = 112;
                    gVar = null;
                    hVar = null;
                    observableField = null;
                }
                j4 = 100;
                R(3, observableField);
                str = observableField != null ? (String) observableField.e() : null;
                int i2 = 4;
                if ((j2 & 96) != 0 || jVar == null) {
                    j5 = 98;
                    gVar2 = null;
                    map2 = null;
                } else {
                    gVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E;
                    if (gVar2 == null) {
                        gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(i2);
                        this.E = gVar2;
                    }
                    gVar2.b = jVar;
                    j5 = 98;
                    map2 = jVar.f54816d;
                }
                if ((j2 & j5) == 0) {
                    z2 = false;
                } else {
                    if (jVar != null) {
                        observableBoolean2 = jVar.n;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(1, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    } else {
                        z2 = false;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (jVar != null) {
                        observableArrayList = jVar.f54815c;
                    } else {
                        observableArrayList = null;
                    }
                    T(2, observableArrayList);
                    if (observableArrayList != null) {
                        zIsEmpty = observableArrayList.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z3 = !zIsEmpty;
                } else {
                    z3 = false;
                    observableArrayList = null;
                }
                if ((j2 & j3) == 0) {
                    eVar = eVar2;
                    z = false;
                } else {
                    if (jVar != null) {
                        observableBoolean = jVar.f54823k;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                        eVar = eVar2;
                    } else {
                        eVar = eVar2;
                        z = false;
                    }
                }
                map = map2;
            } else {
                j3 = 112;
                j4 = 100;
                gVar = null;
                hVar = null;
            }
            int i3 = 4;
            if ((j2 & 96) != 0) {
                j5 = 98;
                gVar2 = null;
                map2 = null;
            } else {
                j5 = 98;
                gVar2 = null;
                map2 = null;
            }
            if ((j2 & j5) == 0) {
                z2 = false;
            } else {
                if (jVar != null) {
                    observableBoolean2 = jVar.n;
                } else {
                    observableBoolean2 = null;
                }
                R(1, observableBoolean2);
                if (observableBoolean2 != null) {
                    z2 = observableBoolean2.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j4) != 0) {
                if (jVar != null) {
                    observableArrayList = jVar.f54815c;
                } else {
                    observableArrayList = null;
                }
                T(2, observableArrayList);
                if (observableArrayList != null) {
                    zIsEmpty = observableArrayList.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z3 = !zIsEmpty;
            } else {
                z3 = false;
                observableArrayList = null;
            }
            if ((j2 & j3) == 0) {
                eVar = eVar2;
                z = false;
            } else {
                if (jVar != null) {
                    observableBoolean = jVar.f54823k;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                    eVar = eVar2;
                } else {
                    eVar = eVar2;
                    z = false;
                }
            }
            map = map2;
        } else {
            j3 = 112;
            j4 = 100;
            j5 = 98;
            z = false;
            z2 = false;
            z3 = false;
            eVar = null;
            gVar = null;
            hVar = null;
            str = null;
            gVar2 = null;
            observableArrayList = null;
            map = null;
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0((ConstraintLayout) this.z, z2);
        }
        if ((j2 & 97) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.x, eVar);
        }
        if ((j2 & 96) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, gVar2);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.C, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0((AppCompatImageView) this.A, z);
        }
        if ((j2 & 104) != 0) {
            o.B((AppCompatImageView) this.B, str, hVar, gVar);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0((SwiggyCommonRecyclerView) this.C, z3);
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.C, observableArrayList);
        }
        if ((j2 & 64) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.C, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x010e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0117  */
    /* JADX WARN: Code duplicated, block: B:82:0x011f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0126  */
    /* JADX WARN: Code duplicated, block: B:85:0x012f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0139  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [in.swiggy.android.instamart_widgets_kit.utils.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2, types: [in.swiggy.android.dls.imageloading.h] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r35v0 */
    /* JADX WARN: Type inference failed for: r35v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r35v3 */
    /* JADX WARN: Type inference failed for: r45v0, types: [androidx.databinding.z, in.swiggy.android.clusterwidget.databinding.i] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v10, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    private final void l0() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float f2;
        float f3;
        ?? r5;
        ?? r6;
        String str;
        ?? r8;
        ?? r10;
        ?? r11;
        ?? r12;
        ?? r35;
        int i2;
        int i3;
        String str2;
        Throwable th;
        long j7;
        float dimension;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int iF;
        ?? r0;
        ?? r13;
        ?? r14;
        ?? r15;
        Object obj7;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        ?? r7;
        ?? r9;
        boolean zG;
        int i4;
        int i5;
        long j8;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.oos.c cVar = (in.swiggy.android.instamart_widgets.oos.c) this.D;
        long j9 = 255 & j2;
        float dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j9 != 0) {
            if ((j2 & 193) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = cVar != null ? cVar.E : null;
                R(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 194) != 0) {
                ObservableInt observableInt = cVar != null ? cVar.G : null;
                th = null;
                R(1, observableInt);
                i3 = observableInt != null ? observableInt.b : 0;
                j7 = j2 & 196;
                j5 = 224;
                if (j7 != 0) {
                    if (cVar != null) {
                        r7 = cVar.N;
                    } else {
                        r7 = th;
                    }
                    R(2, r7);
                    if (r7 != 0) {
                        r9 = (Boolean) r7.e();
                    } else {
                        r9 = th;
                    }
                    zG = z.G(r9);
                    if (j7 != 0) {
                        if (zG) {
                            j8 = 2560;
                        } else {
                            j8 = 1280;
                        }
                        j2 |= j8;
                    }
                    Resources resources = ((MaterialCardView) this.A).getResources();
                    if (zG) {
                        i4 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                    } else {
                        i4 = in.swiggy.android.dls.h.spacing_small;
                    }
                    dimension2 = resources.getDimension(i4);
                    Resources resources2 = ((MaterialCardView) this.A).getResources();
                    if (zG) {
                        i5 = in.swiggy.android.dls.h.spacing_large;
                    } else {
                        i5 = in.swiggy.android.dls.h.spacing_small;
                    }
                    dimension = resources2.getDimension(i5);
                } else {
                    dimension = 0.0f;
                }
                if ((j2 & 192) != 0 || cVar == null) {
                    j6 = 208;
                    obj = th;
                    Object obj8 = obj;
                    Object obj9 = obj8;
                    obj2 = obj9;
                    obj4 = obj8;
                    obj3 = obj9;
                } else {
                    obj = cVar.I;
                    j6 = 208;
                    obj4 = cVar.M;
                    obj3 = (HashMap) cVar.C.getF87262a();
                    obj2 = cVar.J;
                }
                if ((j2 & 200) != 0) {
                    j3 = 200;
                    if (cVar != null) {
                        aVar = cVar.A;
                        if (aVar != null) {
                            Intrinsics.l("bgImageUrlBuilder");
                            throw th;
                        }
                        obj7 = aVar;
                        r15 = cVar.D;
                    } else {
                        Throwable th2 = th;
                        r15 = th2;
                        obj7 = th2;
                    }
                    j4 = 192;
                    R(3, r15);
                    if (r15 != 0) {
                        obj6 = obj7;
                        obj5 = (String) r15.e();
                    } else {
                        obj5 = th;
                        obj6 = obj7;
                    }
                } else {
                    j3 = 200;
                    j4 = 192;
                    Throwable th3 = th;
                    obj5 = th3;
                    obj6 = th3;
                }
                if ((j2 & j6) != 0) {
                    if (cVar != null) {
                        r13 = (ObservableField) cVar.H.getF87262a();
                    } else {
                        r13 = th;
                    }
                    R(4, r13);
                    if (r13 != 0) {
                        r14 = (Integer) r13.e();
                    } else {
                        r14 = th;
                    }
                    iF = z.F(r14);
                } else {
                    iF = 0;
                }
                if ((j2 & 224) == 0) {
                    f3 = dimension;
                    r5 = obj;
                    r35 = obj3;
                    f2 = dimension2;
                    i2 = iF;
                    str = str2;
                    r6 = th;
                    r8 = obj4;
                    r10 = obj2;
                    r11 = obj6;
                    r12 = obj5;
                } else {
                    if (cVar != null) {
                        r0 = cVar.F;
                    } else {
                        r0 = th;
                    }
                    R(5, r0);
                    if (r0 != 0) {
                        f3 = dimension;
                        r5 = obj;
                        r35 = obj3;
                        f2 = dimension2;
                        str = str2;
                        r6 = (String) r0.e();
                        i2 = iF;
                        r8 = obj4;
                        r10 = obj2;
                        r11 = obj6;
                        r12 = obj5;
                    } else {
                        f3 = dimension;
                        r5 = obj;
                        r35 = obj3;
                        f2 = dimension2;
                        i2 = iF;
                        str = str2;
                        r6 = th;
                        r8 = obj4;
                        r10 = obj2;
                        r11 = obj6;
                        r12 = obj5;
                    }
                }
            } else {
                th = null;
            }
            j7 = j2 & 196;
            j5 = 224;
            if (j7 != 0) {
                if (cVar != null) {
                    r7 = cVar.N;
                } else {
                    r7 = th;
                }
                R(2, r7);
                if (r7 != 0) {
                    r9 = (Boolean) r7.e();
                } else {
                    r9 = th;
                }
                zG = z.G(r9);
                if (j7 != 0) {
                    if (zG) {
                        j8 = 2560;
                    } else {
                        j8 = 1280;
                    }
                    j2 |= j8;
                }
                Resources resources3 = ((MaterialCardView) this.A).getResources();
                if (zG) {
                    i4 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                } else {
                    i4 = in.swiggy.android.dls.h.spacing_small;
                }
                dimension2 = resources3.getDimension(i4);
                Resources resources4 = ((MaterialCardView) this.A).getResources();
                if (zG) {
                    i5 = in.swiggy.android.dls.h.spacing_large;
                } else {
                    i5 = in.swiggy.android.dls.h.spacing_small;
                }
                dimension = resources4.getDimension(i5);
            } else {
                dimension = 0.0f;
            }
            if ((j2 & 192) != 0) {
                j6 = 208;
                obj = th;
                Object obj10 = obj;
                Object obj11 = obj10;
                obj2 = obj11;
                obj4 = obj10;
                obj3 = obj11;
            } else {
                j6 = 208;
                obj = th;
                Object obj12 = obj;
                Object obj13 = obj12;
                obj2 = obj13;
                obj4 = obj12;
                obj3 = obj13;
            }
            if ((j2 & 200) != 0) {
                j3 = 200;
                if (cVar != null) {
                    aVar = cVar.A;
                    if (aVar != null) {
                        Intrinsics.l("bgImageUrlBuilder");
                        throw th;
                    }
                    obj7 = aVar;
                    r15 = cVar.D;
                } else {
                    Throwable th4 = th;
                    r15 = th4;
                    obj7 = th4;
                }
                j4 = 192;
                R(3, r15);
                if (r15 != 0) {
                    obj6 = obj7;
                    obj5 = (String) r15.e();
                } else {
                    obj5 = th;
                    obj6 = obj7;
                }
            } else {
                j3 = 200;
                j4 = 192;
                Throwable th5 = th;
                obj5 = th5;
                obj6 = th5;
            }
            if ((j2 & j6) != 0) {
                if (cVar != null) {
                    r13 = (ObservableField) cVar.H.getF87262a();
                } else {
                    r13 = th;
                }
                R(4, r13);
                if (r13 != 0) {
                    r14 = (Integer) r13.e();
                } else {
                    r14 = th;
                }
                iF = z.F(r14);
            } else {
                iF = 0;
            }
            if ((j2 & 224) == 0) {
                f3 = dimension;
                r5 = obj;
                r35 = obj3;
                f2 = dimension2;
                i2 = iF;
                str = str2;
                r6 = th;
                r8 = obj4;
                r10 = obj2;
                r11 = obj6;
                r12 = obj5;
            } else {
                if (cVar != null) {
                    r0 = cVar.F;
                } else {
                    r0 = th;
                }
                R(5, r0);
                if (r0 != 0) {
                    f3 = dimension;
                    r5 = obj;
                    r35 = obj3;
                    f2 = dimension2;
                    str = str2;
                    r6 = (String) r0.e();
                    i2 = iF;
                    r8 = obj4;
                    r10 = obj2;
                    r11 = obj6;
                    r12 = obj5;
                } else {
                    f3 = dimension;
                    r5 = obj;
                    r35 = obj3;
                    f2 = dimension2;
                    i2 = iF;
                    str = str2;
                    r6 = th;
                    r8 = obj4;
                    r10 = obj2;
                    r11 = obj6;
                    r12 = obj5;
                }
            }
        } else {
            j3 = 200;
            j4 = 192;
            j5 = 224;
            j6 = 208;
            f2 = 0.0f;
            f3 = 0.0f;
            r5 = 0;
            r6 = 0;
            str = null;
            r8 = 0;
            r10 = 0;
            r11 = 0;
            r12 = 0;
            r35 = 0;
            i2 = 0;
            i3 = 0;
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, r5);
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) this.B;
            swiggyCommonRecyclerView.getClass();
            r10.getClass();
            if (swiggyCommonRecyclerView.getItemDecorationCount() == 0) {
                swiggyCommonRecyclerView.h(new in.swiggy.android.instamart_widgets_kit.utils.a(r10));
            }
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.B, r8);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.B, r35, false, false, null, null, 0, 0, BusinessLine.Instamart, false, null);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, r6);
        }
        if ((j2 & j3) != 0) {
            u.f((ImageCard) this.z, r12, r11, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 196) != 0) {
            m.j0((MaterialCardView) this.A, f2);
            m.e0((MaterialCardView) this.A, f3);
        }
        if ((j2 & 194) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L((SwiggyCommonRecyclerView) this.B, i3);
        }
        if ((j2 & j6) != 0) {
            ((FrameLayout) this.E).setBackgroundColor(i2);
        }
        if ((j2 & 193) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
    }

    private final void m0() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        int iF;
        int i2;
        boolean z2;
        String str;
        String str2;
        TextColor textColor;
        TextColor textColor2;
        TextStyleV2 textStyleV2;
        in.swiggy.dls.componentkit.util.d dVar;
        String text;
        q qVar;
        HashMap map;
        boolean z3;
        boolean z4;
        HashMap map2;
        String str3;
        ObservableField observableField;
        in.swiggy.android.tejas.commons.feature.e eVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.quantityvariant.b bVar = (in.swiggy.android.instamart_widgets.quantityvariant.b) this.D;
        long j6 = 24;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.q : null;
                R(0, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 24) != 0) {
                if (bVar != null) {
                    j3 = 32;
                    textColor = (TextColor) bVar.u.getF87262a();
                    textColor2 = (TextColor) bVar.v.getF87262a();
                    j4 = 28;
                    textStyleV2 = (TextStyleV2) bVar.t.getF87262a();
                    i2 = bVar.p;
                    j5 = 26;
                    dVar = bVar.f54866k;
                    eVar = bVar.f54857a;
                    map2 = bVar.r;
                } else {
                    j3 = 32;
                    j4 = 28;
                    j5 = 26;
                    i2 = 0;
                    textColor = null;
                    textColor2 = null;
                    textStyleV2 = null;
                    dVar = null;
                    eVar = null;
                    map2 = null;
                }
                in.swiggy.android.tejas.commons.feature.a cta = eVar != null ? eVar.getCta() : null;
                text = cta != null ? cta.getText() : null;
            } else {
                j6 = 24;
                j3 = 32;
                j4 = 28;
                j5 = 26;
                i2 = 0;
                textColor = null;
                textColor2 = null;
                textStyleV2 = null;
                dVar = null;
                text = null;
                map2 = null;
            }
            if ((j2 & j5) != 0) {
                qVar = bVar != null ? bVar.f54868m : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            long j7 = j2 & j4;
            z = true;
            if (j7 != 0) {
                if (bVar != null) {
                    observableField = bVar.o;
                    str3 = bVar.s;
                } else {
                    str3 = null;
                    observableField = null;
                }
                R(2, observableField);
                String str4 = observableField != null ? (String) observableField.e() : null;
                boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
                z2 = !zIsEmpty;
                if (j7 != 0) {
                    j2 = !zIsEmpty ? j2 | 64 : j2 | j3;
                }
                str2 = str3;
                map = map2;
                str = str4;
            } else {
                z2 = false;
                map = map2;
                str = null;
                str2 = null;
            }
        } else {
            z = true;
            j6 = 24;
            j3 = 32;
            j4 = 28;
            j5 = 26;
            iF = 0;
            i2 = 0;
            z2 = false;
            str = null;
            str2 = null;
            textColor = null;
            textColor2 = null;
            textStyleV2 = null;
            dVar = null;
            text = null;
            qVar = null;
            map = null;
        }
        if ((j2 & j3) != 0) {
            z3 = !(str != null ? str.isEmpty() : false);
        } else {
            z3 = false;
        }
        long j8 = j2 & j4;
        if (j8 != 0) {
            if (!z2) {
                z = z3;
            }
            z4 = z;
        } else {
            z4 = false;
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, text);
            m.d((DlsTextView) this.x, i2);
            in.swiggy.android.widget.grid.meals.view.di.a.J((SwiggyCommonRecyclerView) this.A, dVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.A, map, false, false, null, null, 0, 0, null, false, null);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.B, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.B, textColor);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.C, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor2);
        }
        if ((16 & j2) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E);
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.A, false);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0((LinearLayout) this.z, z4);
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.A, qVar);
        }
        if ((j2 & 25) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0((SwiggyCommonRecyclerView) this.A, iF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0142  */
    /* JADX WARN: Code duplicated, block: B:105:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x014d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0157  */
    /* JADX WARN: Code duplicated, block: B:111:0x015e  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:83:0x010f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0116  */
    /* JADX WARN: Code duplicated, block: B:87:0x011b  */
    /* JADX WARN: Code duplicated, block: B:89:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0121  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x012d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0135  */
    private final void n0() {
        long j2;
        long j3;
        long j4;
        float dimension;
        float f2;
        boolean z;
        boolean z2;
        String str;
        int iF;
        TextColor textColor;
        String subtext;
        String text;
        int iF2;
        TextColor textColor2;
        int iN;
        TextColor textColor3;
        String str2;
        boolean z3;
        long j5;
        ObservableField observableField;
        Float f3;
        ObservableBoolean observableBoolean;
        boolean z4;
        int i2;
        long j6;
        ObservableField observableField2;
        Integer num;
        Resources resources;
        int i3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.sizevariant.e eVar = (in.swiggy.android.instamart_widgets.sizevariant.e) this.B;
        long j7 = 255 & j2;
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            if ((j2 & 193) != 0) {
                ObservableField observableField3 = eVar != null ? eVar.f54928i : null;
                R(0, observableField3);
                iF = z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 194) == 0) {
                textColor3 = null;
            } else {
                ObservableField observableField4 = eVar != null ? eVar.f54925f : null;
                R(1, observableField4);
                if (observableField4 != null) {
                    textColor3 = (TextColor) observableField4.e();
                } else {
                    textColor3 = null;
                }
            }
            long j8 = j2 & 196;
            boolean z5 = true;
            if (j8 != 0) {
                ObservableField observableField5 = eVar != null ? eVar.f54924e : null;
                j3 = 224;
                R(2, observableField5);
                str2 = observableField5 != null ? (String) observableField5.e() : null;
                boolean zIsEmpty = str2 != null ? str2.isEmpty() : false;
                if (j8 != 0) {
                    j2 |= zIsEmpty ? 512L : 256L;
                }
                DlsTextView dlsTextView = (DlsTextView) this.C;
                if (zIsEmpty) {
                    resources = dlsTextView.getResources();
                    j4 = 208;
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
                } else {
                    j4 = 208;
                    resources = dlsTextView.getResources();
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_8dp;
                }
                dimension = resources.getDimension(i3);
                z3 = !zIsEmpty;
            } else {
                j3 = 224;
                j4 = 208;
                dimension = 0.0f;
                str2 = null;
                z3 = false;
            }
            if ((j2 & 192) != 0) {
                in.swiggy.android.tejas.commons.feature.g gVar = eVar != null ? eVar.f54921a : null;
                if (gVar != null) {
                    text = gVar.getText();
                    subtext = gVar.getSubtext();
                } else {
                    subtext = null;
                    text = null;
                }
                if ((subtext != null ? subtext.length() : 0) <= 0) {
                }
                if ((j2 & 200) != 0) {
                    if (eVar != null) {
                        observableField2 = eVar.f54927h;
                    } else {
                        observableField2 = null;
                    }
                    R(3, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF2 = z.F(num);
                } else {
                    iF2 = 0;
                }
                j5 = j2 & j4;
                if (j5 != 0) {
                    if (eVar != null) {
                        observableBoolean = eVar.f54923d;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z4 = observableBoolean.b;
                    } else {
                        z4 = false;
                    }
                    if (j5 != 0) {
                        if (z4) {
                            j6 = 10240;
                        } else {
                            j6 = 5120;
                        }
                        j2 |= j6;
                    }
                    if (z4) {
                        textColor2 = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                    } else {
                        textColor2 = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                    }
                    DlsTextView dlsTextView2 = (DlsTextView) this.x;
                    if (z4) {
                        i2 = in.swiggy.android.widget.commons.e.primary_blue;
                    } else {
                        i2 = in.swiggy.android.instamart_widgets.b.color_f2f2f3;
                    }
                    iN = z.n(dlsTextView2, i2);
                } else {
                    textColor2 = null;
                    iN = 0;
                }
                if ((j2 & j3) != 0) {
                    if (eVar != null) {
                        observableField = eVar.f54926g;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        f3 = (Float) observableField.e();
                    } else {
                        f3 = null;
                    }
                    fD = z.D(f3);
                }
                TextColor textColor4 = textColor3;
                str = str2;
                z2 = z3;
                textColor = textColor4;
                f2 = fD;
                z = z5;
            } else {
                subtext = null;
                text = null;
            }
            z5 = false;
            if ((j2 & 200) != 0) {
                if (eVar != null) {
                    observableField2 = eVar.f54927h;
                } else {
                    observableField2 = null;
                }
                R(3, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF2 = z.F(num);
            } else {
                iF2 = 0;
            }
            j5 = j2 & j4;
            if (j5 != 0) {
                if (eVar != null) {
                    observableBoolean = eVar.f54923d;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                } else {
                    z4 = false;
                }
                if (j5 != 0) {
                    if (z4) {
                        j6 = 10240;
                    } else {
                        j6 = 5120;
                    }
                    j2 |= j6;
                }
                if (z4) {
                    textColor2 = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                } else {
                    textColor2 = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                }
                DlsTextView dlsTextView3 = (DlsTextView) this.x;
                if (z4) {
                    i2 = in.swiggy.android.widget.commons.e.primary_blue;
                } else {
                    i2 = in.swiggy.android.instamart_widgets.b.color_f2f2f3;
                }
                iN = z.n(dlsTextView3, i2);
            } else {
                textColor2 = null;
                iN = 0;
            }
            if ((j2 & j3) != 0) {
                if (eVar != null) {
                    observableField = eVar.f54926g;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    f3 = (Float) observableField.e();
                } else {
                    f3 = null;
                }
                fD = z.D(f3);
            }
            TextColor textColor5 = textColor3;
            str = str2;
            z2 = z3;
            textColor = textColor5;
            f2 = fD;
            z = z5;
        } else {
            j3 = 224;
            j4 = 208;
            dimension = 0.0f;
            f2 = 0.0f;
            z = false;
            z2 = false;
            str = null;
            iF = 0;
            textColor = null;
            subtext = null;
            text = null;
            iF2 = 0;
            textColor2 = null;
            iN = 0;
        }
        if ((j2 & 196) != 0) {
            com.facebook.appevents.c.z0((DlsTextView) this.x, z2);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str);
            v.B((DlsTextView) this.C, dimension);
        }
        if ((j2 & j4) != 0) {
            if (z.p >= 21) {
                ((DlsTextView) this.x).setBackgroundTintList(ColorStateList.valueOf(iN));
            }
            u.n((DlsTextView) this.x, textColor2);
        }
        if ((j2 & 192) != 0) {
            com.facebook.appevents.c.z0((DlsTextView) this.z, z);
            com.bumptech.glide.d.y0((DlsTextView) this.z, subtext);
            com.bumptech.glide.d.y0((DlsTextView) this.C, text);
        }
        if ((128 & j2) != 0) {
            com.facebook.appevents.c.o0((LinearLayout) this.A, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E);
        }
        if ((j2 & 200) != 0) {
            m.X((LinearLayout) this.A, iF2);
        }
        if ((j2 & j3) != 0) {
            ((DlsTextView) this.C).setAlpha(f2);
        }
        if ((j2 & 194) != 0) {
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor);
        }
        if ((j2 & 193) != 0) {
            m.d((View) this.D, iF);
        }
    }

    private final void p0() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        boolean z2;
        int iF;
        int i2;
        String str;
        String str2;
        TextColor textColor;
        TextColor textColor2;
        TextStyleV2 textStyleV2;
        String text;
        in.swiggy.dls.componentkit.util.d dVar;
        q qVar;
        HashMap map;
        boolean z3;
        TextColor textColor3;
        TextColor textColor4;
        TextStyleV2 textStyleV3;
        in.swiggy.dls.componentkit.util.d dVar2;
        HashMap map2;
        ObservableField observableField;
        String str3;
        in.swiggy.android.tejas.commons.feature.e eVar;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.instamart_widgets.sizevariant.b bVar = (in.swiggy.android.instamart_widgets.sizevariant.b) this.D;
        long j6 = 24;
        if ((31 & j2) != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableField2 = bVar != null ? bVar.f54917l : null;
                R(0, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 24) != 0) {
                if (bVar != null) {
                    j3 = 32;
                    textColor3 = (TextColor) bVar.p.getF87262a();
                    textColor4 = (TextColor) bVar.q.getF87262a();
                    j4 = 28;
                    textStyleV3 = (TextStyleV2) bVar.o.getF87262a();
                    i2 = bVar.f54916k;
                    j5 = 26;
                    dVar2 = bVar.f54910e;
                    eVar = bVar.f54907a;
                    map2 = bVar.f54918m;
                } else {
                    j3 = 32;
                    j4 = 28;
                    j5 = 26;
                    i2 = 0;
                    textColor3 = null;
                    textColor4 = null;
                    textStyleV3 = null;
                    dVar2 = null;
                    eVar = null;
                    map2 = null;
                }
                in.swiggy.android.tejas.commons.feature.a cta = eVar != null ? eVar.getCta() : null;
                text = cta != null ? cta.getText() : null;
            } else {
                j6 = 24;
                j3 = 32;
                j4 = 28;
                j5 = 26;
                i2 = 0;
                textColor3 = null;
                textColor4 = null;
                textStyleV3 = null;
                dVar2 = null;
                text = null;
                map2 = null;
            }
            if ((j2 & j5) != 0) {
                qVar = bVar != null ? bVar.f54913h : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            long j7 = j2 & j4;
            z = true;
            if (j7 != 0) {
                if (bVar != null) {
                    str3 = bVar.n;
                    observableField = bVar.f54915j;
                } else {
                    observableField = null;
                    str3 = null;
                }
                R(2, observableField);
                boolean zIsEmpty = str3 != null ? str3.isEmpty() : false;
                String str4 = observableField != null ? (String) observableField.e() : null;
                z2 = !zIsEmpty;
                if (j7 != 0) {
                    j2 = !zIsEmpty ? j2 | 64 : j2 | j3;
                }
                map = map2;
                dVar = dVar2;
                textStyleV2 = textStyleV3;
                textColor2 = textColor4;
                textColor = textColor3;
                str2 = str3;
                str = str4;
            } else {
                z2 = false;
                map = map2;
                str = null;
                dVar = dVar2;
                textStyleV2 = textStyleV3;
                textColor2 = textColor4;
                textColor = textColor3;
                str2 = null;
            }
        } else {
            z = true;
            j6 = 24;
            j3 = 32;
            j4 = 28;
            j5 = 26;
            z2 = false;
            iF = 0;
            i2 = 0;
            str = null;
            str2 = null;
            textColor = null;
            textColor2 = null;
            textStyleV2 = null;
            text = null;
            dVar = null;
            qVar = null;
            map = null;
        }
        if ((j2 & j3) != 0) {
            z3 = !(str != null ? str.isEmpty() : false);
        } else {
            z3 = false;
        }
        long j8 = j2 & j4;
        if (j8 == 0) {
            z3 = false;
        } else if (z2) {
            z3 = z;
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, text);
            m.d((DlsTextView) this.x, i2);
            in.swiggy.android.widget.grid.meals.view.di.a.J((SwiggyCommonRecyclerView) this.A, dVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.A, map, false, false, null, null, 0, 0, null, false, null);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.B, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.B, textColor);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.C, textStyleV2);
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor2);
        }
        if ((16 & j2) != 0) {
            com.facebook.appevents.c.o0((DlsTextView) this.x, (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.E);
            in.swiggy.android.commonsui.bindingadapters.g.u0((SwiggyCommonRecyclerView) this.A, false);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0((LinearLayout) this.z, z3);
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.A, qVar);
        }
        if ((j2 & 25) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0((SwiggyCommonRecyclerView) this.A, iF);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    private final void q0() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dls.span.e eVar2;
        c1 c1Var;
        String str;
        String str2;
        int placeHolderImageRes;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.home.swiggyonenba.d dVar = (in.swiggy.android.mxn.feature.home.swiggyonenba.d) this.D;
        long j5 = 12;
        long j6 = 13;
        int i8 = 0;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                eVar2 = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.w : null;
                R(0, observableField);
                if (observableField != null) {
                    eVar2 = (in.swiggy.android.dls.span.e) observableField.e();
                } else {
                    eVar2 = null;
                }
            }
            if ((j2 & 12) == 0 || dVar == null) {
                j4 = 14;
                i2 = 0;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                placeHolderImageRes = 0;
                i7 = 0;
                c1Var = null;
                str2 = null;
                str = null;
            } else {
                str = (String) dVar.L.getF87262a();
                i7 = dVar.F;
                i2 = dVar.D;
                i3 = dVar.f59029l;
                j4 = 14;
                i4 = dVar.H;
                i5 = dVar.M;
                c1Var = (c1) this.E;
                if (c1Var == null) {
                    c1Var = new c1(5);
                    this.E = c1Var;
                }
                c1Var.b = dVar;
                str2 = (String) dVar.K.getF87262a();
                i6 = dVar.E;
                placeHolderImageRes = dVar.getPlaceHolderImageRes();
            }
            if ((j2 & j4) == j3) {
                eVar = null;
            } else {
                ObservableField observableField2 = dVar != null ? dVar.x : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    eVar = (in.swiggy.android.dls.span.e) observableField2.e();
                } else {
                    eVar = null;
                }
            }
            i8 = placeHolderImageRes;
        } else {
            j3 = 0;
            j5 = 12;
            j6 = 13;
            j4 = 14;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            eVar = null;
            eVar2 = null;
            c1Var = null;
            str = null;
            str2 = null;
        }
        if ((j2 & j5) != j3) {
            SwiggyImageView swiggyImageView = (SwiggyImageView) this.z;
            ColorDrawable colorDrawable = new ColorDrawable(i8);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
            l.J(swiggyImageView, str, colorDrawable, bucketKey$BucketKeyValue);
            com.facebook.appevents.c.o0((SwiggyCardView) this.A, c1Var);
            com.facebook.appevents.c.l0((SwiggyCardView) this.A, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.U((SwiggyImageView) this.B, i2);
            androidx.compose.foundation.text.contextmenu.internal.z.R((SwiggyImageView) this.B, i6);
            m.d((SwiggyImageView) this.B, i5);
            l.F((SwiggyImageView) this.B, str2, i2, i6, new ColorDrawable(i8), bucketKey$BucketKeyValue);
            ((DlsTextView) this.x).setTextColor(i4);
            ((DlsTextView) this.C).setTextColor(i7);
        }
        if ((j2 & 8) != j3) {
            SwiggyCardView swiggyCardView = (SwiggyCardView) this.A;
            com.facebook.appevents.c.W(swiggyCardView, swiggyCardView.getResources().getString(n.action_open), null, null, null, null);
        }
        if ((j2 & j4) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.x, eVar);
        }
        if ((j2 & j6) != j3) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.C, eVar2);
        }
    }

    private final void t0() {
        long j2;
        float f2;
        String strF;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        float f3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.home.timebound.d dVar = (in.swiggy.android.mxn.feature.home.timebound.d) this.D;
        long j3 = 3 & j2;
        if (j3 == 0 || dVar == null) {
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            strF = null;
            i2 = 0;
            i3 = 0;
            str = null;
            str2 = null;
            str3 = null;
            f3 = 0.0f;
        } else {
            i2 = dVar.f59068m;
            i3 = dVar.f59067l;
            strF = in.swiggy.android.commons.utils.contextservice.c.f(dVar.n, i2, i3, dVar.t.e(), null, dVar.x, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            str2 = dVar.u;
            str3 = dVar.v;
            f2 = dVar.r;
            f3 = dVar.s;
            str = dVar.w;
        }
        long j4 = j2 & 2;
        int i4 = j4 != 0 ? in.swiggy.android.dls.f.textAppearanceDiscountSubtext : 0;
        if (j3 != 0) {
            l.K((AppCompatImageView) this.A, strF, BucketKey$BucketKeyValue.PASSIVE);
            com.bumptech.glide.d.y0((MaterialTextView) this.z, str);
            MaterialTextView materialTextView = (MaterialTextView) this.z;
            materialTextView.getClass();
            if (str3 != null) {
                try {
                    materialTextView.setTextColor(com.facebook.appevents.internal.e.Q(str3, 0));
                } catch (Exception e2) {
                    w.l("BindingAdapters", e2);
                }
            }
            m.k0(i3, (FrameLayout) this.B);
            m.c0(i2, (FrameLayout) this.B);
            m.i0((DlsTextView) this.x, f3);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
            m.f0((LinearLayout) this.C, f2);
        }
        if (j4 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y((MaterialTextView) this.z, i4);
            com.facebook.appevents.c.o0((FrameLayout) this.B, (c1) this.E);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0180 A[PHI: r5
  0x0180: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v9 java.lang.String) binds: [B:98:0x016c, B:104:0x017c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ed  */
    private final void v0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        String strQ0;
        String str2;
        String str3;
        int i2;
        boolean z;
        int i3;
        int i4;
        ObservableField observableField;
        int i5;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        int iIntValue;
        boolean z5;
        int i6;
        int i7;
        String strQ1;
        int iF;
        String str5;
        String str6;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.home.offer.d dVar = (in.swiggy.android.mxn.feature.home.offer.d) this.E;
        if ((255 & j2) != 0) {
            if ((j2 & 192) == 0 || dVar == null) {
                j4 = 224;
                j5 = 208;
                iIntValue = 0;
                z5 = false;
                i6 = 0;
                i7 = 0;
                str3 = null;
                strQ1 = null;
            } else {
                iIntValue = ((Number) dVar.T.getF87262a()).intValue();
                j4 = 224;
                str3 = (String) dVar.c1.getF87262a();
                z5 = dVar.W;
                strQ1 = dVar.Q0();
                j5 = 208;
                i6 = dVar.n;
                i7 = dVar.o;
            }
            if ((j2 & 193) != 0) {
                j6 = 256;
                ObservableField observableField2 = dVar != null ? dVar.G : null;
                R(0, observableField2);
                iF = z.F(observableField2 != null ? (Integer) observableField2.e() : null);
            } else {
                j6 = 256;
                iF = 0;
            }
            if ((j2 & 194) != 0) {
                observableField = dVar != null ? dVar.H : null;
                R(1, observableField);
                if (observableField != null) {
                }
            } else {
                observableField = null;
            }
            if ((j2 & 196) == 0) {
                str5 = null;
            } else {
                ObservableField observableField3 = dVar != null ? dVar.S : null;
                R(2, observableField3);
                if (observableField3 != null) {
                    str5 = (String) observableField3.e();
                } else {
                    str5 = null;
                }
            }
            long j7 = j2 & 200;
            if (j7 != 0) {
                ObservableBoolean observableBoolean = dVar != null ? dVar.Y : null;
                R(3, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j7 != 0) {
                    j2 = z2 ? j2 | 512 : j2 | j6;
                }
            } else {
                z2 = false;
            }
            if ((j2 & j5) == 0) {
                str6 = null;
            } else {
                ObservableField observableField4 = dVar != null ? dVar.L : null;
                R(4, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableField observableField5 = dVar != null ? dVar.X : null;
                j3 = 194;
                R(5, observableField5);
                str4 = observableField5 != null ? (String) observableField5.e() : null;
                i5 = iF;
                i4 = i7;
                i3 = i6;
                z = z5;
                i2 = iIntValue;
                str2 = str5;
                str = str6;
                strQ0 = strQ1;
            } else {
                j3 = 194;
            }
            i5 = iF;
            i4 = i7;
            i3 = i6;
            z = z5;
            i2 = iIntValue;
            str2 = str5;
            str = str6;
            strQ0 = strQ1;
        } else {
            j3 = 194;
            j4 = 224;
            j5 = 208;
            j6 = 256;
            str = null;
            strQ0 = null;
            str2 = null;
            str3 = null;
            i2 = 0;
            z = false;
            i3 = 0;
            i4 = 0;
            observableField = null;
            i5 = 0;
            str4 = null;
            z2 = false;
        }
        int i8 = (j2 & 128) != 0 ? in.swiggy.android.dls.f.textAppearanceDiscountSubtext : 0;
        if ((j2 & j6) != 0 && dVar != null) {
            z = dVar.W;
        }
        long j8 = j2 & 200;
        if (j8 != 0) {
            z3 = z2 ? true : z;
            if (j8 != 0) {
                j2 = z3 ? j2 | 2048 : j2 | FileUtils.ONE_KB;
            }
        } else {
            z3 = false;
        }
        if ((j2 & FileUtils.ONE_KB) == 0) {
            z4 = false;
        } else {
            if (dVar != null) {
                strQ0 = dVar.Q0();
            }
            if ((strQ0 != null ? strQ0.length() : 0) > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        long j9 = j2 & 200;
        if (j9 == 0) {
            z4 = false;
        } else if (z3) {
            z4 = true;
        }
        if ((j2 & 192) != 0) {
            com.bumptech.glide.d.y0((TextView) this.z, strQ0);
            ((TextView) this.z).setTextColor(i2);
            v.F((ConstraintLayout) this.B, i3);
            v.A((ConstraintLayout) this.B, i4);
            ((TextView) this.D).setTextColor(i2);
            com.facebook.appevents.c.z0((TextView) this.D, z);
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.A;
            l.Q(appCompatImageView, str3, com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.android.mxn.j.ic_offer_icon), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j2 & 128) != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y((TextView) this.z, i8);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y((TextView) this.D, i8);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0((TextView) this.z, z4);
            com.facebook.appevents.c.z0((DlsTextView) this.x, z2);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, str4);
        }
        if ((j2 & 193) != 0 && z.p >= 16) {
            ((ConstraintLayout) this.B).setImportantForAccessibility(i5);
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.D((ConstraintLayout) this.B, observableField);
        }
        if ((j2 & j5) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
        if ((j2 & 196) != 0) {
            com.bumptech.glide.d.y0((TextView) this.D, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0161  */
    /* JADX WARN: Code duplicated, block: B:81:0x0166  */
    /* JADX WARN: Code duplicated, block: B:84:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Code duplicated, block: B:93:0x018d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0196  */
    /* JADX WARN: Code duplicated, block: B:97:0x019d  */
    private final void w0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float dimension;
        float dimension2;
        ObservableField observableField;
        String str;
        String str2;
        String str3;
        String str4;
        LabelFont labelFont;
        String str5;
        Integer num;
        Integer num2;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object failure;
        boolean z6;
        LabelFont labelFont2;
        String str6;
        String strQ0;
        ObservableField observableField2;
        Integer num3;
        Integer num4;
        String str7;
        int iF;
        int i6;
        String str8;
        String str9;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        Integer num5;
        ObservableField observableField6;
        ObservableField observableField7;
        boolean zU0;
        Resources resources;
        int i7;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.home.offer.d dVar = (in.swiggy.android.mxn.feature.home.offer.d) this.E;
        String strQ1 = null;
        if ((1023 & j2) != 0) {
            long j8 = j2 & 768;
            j3 = 896;
            if (j8 != 0) {
                if (dVar != null) {
                    str2 = (String) dVar.c1.getF87262a();
                    z6 = dVar.W;
                    strQ0 = dVar.Q0();
                    zU0 = dVar.U0();
                    j4 = 800;
                    i3 = dVar.n;
                    i4 = dVar.o;
                    j5 = 784;
                    labelFont2 = (LabelFont) dVar.R.getF87262a();
                    str6 = (String) dVar.Q.getF87262a();
                    j6 = 776;
                    i5 = dVar.p;
                } else {
                    j4 = 800;
                    j5 = 784;
                    j6 = 776;
                    z6 = false;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    zU0 = false;
                    str2 = null;
                    labelFont2 = null;
                    str6 = null;
                    strQ0 = null;
                }
                if (j8 != 0) {
                    j2 |= zU0 ? 34816L : 17408L;
                }
                dimension = ((DlsTextView) this.D).getResources().getDimension(zU0 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_2dp);
                DlsTextView dlsTextView = (DlsTextView) this.C;
                if (zU0) {
                    resources = dlsTextView.getResources();
                    j7 = 836;
                    i7 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    j7 = 836;
                    resources = dlsTextView.getResources();
                    i7 = in.swiggy.android.commonsui.ui.g.dimen_2dp;
                }
                dimension2 = resources.getDimension(i7);
            } else {
                j4 = 800;
                j5 = 784;
                j6 = 776;
                j7 = 836;
                z6 = false;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                dimension = 0.0f;
                dimension2 = 0.0f;
                str2 = null;
                labelFont2 = null;
                str6 = null;
                strQ0 = null;
            }
            if ((j2 & 769) != 0) {
                observableField2 = dVar != null ? dVar.H : null;
                R(0, observableField2);
                if (observableField2 != null) {
                }
            } else {
                observableField2 = null;
            }
            long j9 = j2 & 770;
            if (j9 != 0) {
                ObservableBoolean observableBoolean = dVar != null ? dVar.Y : null;
                R(1, observableBoolean);
                z = observableBoolean != null ? observableBoolean.b : false;
                if (j9 != 0) {
                    j2 = z ? j2 | 8192 : j2 | 4096;
                }
            } else {
                z = false;
            }
            if ((j2 & j7) != 0) {
                if (dVar != null) {
                    observableField7 = dVar.p1;
                    observableField6 = dVar.g1;
                } else {
                    observableField6 = null;
                    observableField7 = null;
                }
                R(2, observableField7);
                R(6, observableField6);
                num4 = observableField7 != null ? (Integer) observableField7.e() : null;
                num3 = observableField6 != null ? (Integer) observableField6.e() : null;
            } else {
                j2 = j2;
                num3 = null;
                num4 = null;
            }
            if ((j2 & j6) != 0) {
                ObservableField observableField8 = dVar != null ? dVar.X : null;
                num = num3;
                R(3, observableField8);
                if (observableField8 != null) {
                    str7 = (String) observableField8.e();
                }
                if ((j2 & j5) != 0) {
                    if (dVar != null) {
                        observableField5 = dVar.G;
                    } else {
                        observableField5 = null;
                    }
                    R(4, observableField5);
                    if (observableField5 != null) {
                        num5 = (Integer) observableField5.e();
                    } else {
                        num5 = null;
                    }
                    iF = z.F(num5);
                } else {
                    iF = 0;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        observableField4 = dVar.S;
                    } else {
                        observableField4 = null;
                    }
                    i6 = iF;
                    R(5, observableField4);
                    if (observableField4 != null) {
                        str8 = (String) observableField4.e();
                    }
                    if ((j2 & 896) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.L;
                        } else {
                            observableField3 = null;
                        }
                        str9 = str8;
                        R(7, observableField3);
                        if (observableField3 != null) {
                            strQ1 = (String) observableField3.e();
                        }
                    } else {
                        str9 = str8;
                    }
                    observableField = observableField2;
                    i2 = i6;
                    str5 = str6;
                    labelFont = labelFont2;
                    str4 = str7;
                    num2 = num4;
                    str = strQ1;
                    strQ1 = strQ0;
                    z2 = z6;
                    str3 = str9;
                } else {
                    i6 = iF;
                }
                str8 = null;
                if ((j2 & 896) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.L;
                    } else {
                        observableField3 = null;
                    }
                    str9 = str8;
                    R(7, observableField3);
                    if (observableField3 != null) {
                        strQ1 = (String) observableField3.e();
                    }
                } else {
                    str9 = str8;
                }
                observableField = observableField2;
                i2 = i6;
                str5 = str6;
                labelFont = labelFont2;
                str4 = str7;
                num2 = num4;
                str = strQ1;
                strQ1 = strQ0;
                z2 = z6;
                str3 = str9;
            } else {
                num = num3;
            }
            str7 = null;
            if ((j2 & j5) != 0) {
                if (dVar != null) {
                    observableField5 = dVar.G;
                } else {
                    observableField5 = null;
                }
                R(4, observableField5);
                if (observableField5 != null) {
                    num5 = (Integer) observableField5.e();
                } else {
                    num5 = null;
                }
                iF = z.F(num5);
            } else {
                iF = 0;
            }
            if ((j2 & j4) != 0) {
                if (dVar != null) {
                    observableField4 = dVar.S;
                } else {
                    observableField4 = null;
                }
                i6 = iF;
                R(5, observableField4);
                if (observableField4 != null) {
                    str8 = (String) observableField4.e();
                }
                if ((j2 & 896) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.L;
                    } else {
                        observableField3 = null;
                    }
                    str9 = str8;
                    R(7, observableField3);
                    if (observableField3 != null) {
                        strQ1 = (String) observableField3.e();
                    }
                } else {
                    str9 = str8;
                }
                observableField = observableField2;
                i2 = i6;
                str5 = str6;
                labelFont = labelFont2;
                str4 = str7;
                num2 = num4;
                str = strQ1;
                strQ1 = strQ0;
                z2 = z6;
                str3 = str9;
            } else {
                i6 = iF;
            }
            str8 = null;
            if ((j2 & 896) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.L;
                } else {
                    observableField3 = null;
                }
                str9 = str8;
                R(7, observableField3);
                if (observableField3 != null) {
                    strQ1 = (String) observableField3.e();
                }
            } else {
                str9 = str8;
            }
            observableField = observableField2;
            i2 = i6;
            str5 = str6;
            labelFont = labelFont2;
            str4 = str7;
            num2 = num4;
            str = strQ1;
            strQ1 = strQ0;
            z2 = z6;
            str3 = str9;
        } else {
            j3 = 896;
            j4 = 800;
            j5 = 784;
            j6 = 776;
            j7 = 836;
            j2 = j2;
            dimension = 0.0f;
            dimension2 = 0.0f;
            observableField = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            labelFont = null;
            str5 = null;
            num = null;
            num2 = null;
            i2 = 0;
            z = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z2 = false;
        }
        boolean z7 = ((j2 & 4096) == 0 || dVar == null) ? z2 : dVar.W;
        long j10 = j2 & 770;
        if (j10 != 0) {
            z3 = z ? true : z7;
            if (j10 != 0) {
                j2 = z3 ? j2 | 131072 : j2 | 65536;
            }
        } else {
            z3 = false;
        }
        if ((j2 & 65536) != 0) {
            if (dVar != null) {
                strQ1 = dVar.Q0();
            }
            z4 = (strQ1 != null ? strQ1.length() : 0) > 0;
        } else {
            z4 = false;
        }
        String str10 = strQ1;
        long j11 = j2 & 770;
        if (j11 != 0) {
            z5 = z3 ? true : z4;
        } else {
            z5 = false;
        }
        if ((j2 & 768) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.x, str10);
            v.F((ConstraintLayout) this.B, i3);
            v.A((ConstraintLayout) this.B, i4);
            v.E((ConstraintLayout) this.B, i5);
            m.j0((DlsTextView) this.C, dimension2);
            DlsTextView dlsTextView2 = (DlsTextView) this.C;
            dlsTextView2.getClass();
            try {
                k kVar = Result.b;
                if (str5 != null && !StringsKt.T(str5)) {
                    dlsTextView2.setTextColor(in.swiggy.android.widget.grid.rxcards.view.di.b.Z(str5, 0));
                    failure = Unit.f87273a;
                    Throwable thA = Result.a(failure);
                    if (thA != null) {
                        LogInstrumentation.d("obd_bindingadapter_tag", "Error failed - " + thA.getMessage());
                    }
                }
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            in.swiggy.android.mvvm.bindingadapters.b.l0((DlsTextView) this.C, labelFont);
            com.facebook.appevents.c.z0((DlsTextView) this.D, z7);
            m.j0((DlsTextView) this.D, dimension);
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.A;
            l.Q(appCompatImageView, str2, com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.android.mxn.j.ic_offer_icon), BucketKey$BucketKeyValue.PASSIVE);
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0((DlsTextView) this.x, z5);
            com.facebook.appevents.c.z0((DlsTextView) this.z, z);
        }
        if ((j2 & j6) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.z, str4);
        }
        if ((j2 & j5) != 0 && z.p >= 16) {
            ((ConstraintLayout) this.B).setImportantForAccessibility(i2);
        }
        if ((j2 & 769) != 0) {
            com.facebook.appevents.c.D((ConstraintLayout) this.B, observableField);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.D, str3);
        }
        if ((j2 & j7) != 0) {
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) this.A;
            int i8 = in.swiggy.android.mxn.bindingadapters.w.f58362a;
            appCompatImageView2.getClass();
            c0.b(appCompatImageView2);
            if (num == null || num2 == null) {
                return;
            }
            c0.a(appCompatImageView2, num.intValue(), num2.intValue());
        }
    }

    private final void x0() {
        long j2;
        long j3;
        float f2;
        float f3;
        float f4;
        String str;
        TextColor textColor;
        TextStyleV2 textStyleV2;
        String str2;
        TextColor textColor2;
        TextStyleV2 textStyleV3;
        int i2;
        int i3;
        int i4;
        float f5;
        TextStyleV2 textStyleV4;
        TextColor textColor3;
        TextColor textColor4;
        TextStyleV2 textStyleV5;
        String str3;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.y;
            j3 = 0;
            this.y = 0L;
        }
        in.swiggy.android.mxn.feature.stackedwidget.header.a aVar = (in.swiggy.android.mxn.feature.stackedwidget.header.a) this.C;
        long j4 = 3;
        long j5 = j2 & 3;
        float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        String str4 = null;
        if (j5 != 0) {
            if (aVar != null) {
                str4 = aVar.f59168a;
                TextStyleV2 textStyleV6 = aVar.f59178l;
                boolean z3 = aVar.o;
                str2 = aVar.b;
                str3 = aVar.f59169c;
                float f7 = aVar.f59172f;
                f3 = aVar.f59174h;
                i2 = aVar.n;
                f4 = aVar.f59173g;
                z = aVar.f59170d;
                textColor4 = aVar.f59176j;
                f5 = aVar.f59175i;
                textColor3 = aVar.f59177k;
                textStyleV5 = aVar.f59179m;
                textStyleV4 = textStyleV6;
                f6 = f7;
                z2 = z3;
            } else {
                f5 = 0.0f;
                f3 = 0.0f;
                f4 = 0.0f;
                textStyleV4 = null;
                textColor3 = null;
                textColor4 = null;
                textStyleV5 = null;
                str2 = null;
                str3 = null;
                i2 = 0;
                z = false;
                z2 = false;
            }
            if (j5 != 0) {
                j2 |= z2 ? 32L : 16L;
            }
            if ((j2 & j4) != j3) {
                j2 |= z ? 8L : 4L;
            }
            textColor = textColor4;
            i4 = z2 ? 0 : 8;
            i3 = z ? 0 : 8;
            textStyleV3 = textStyleV5;
            textStyleV2 = textStyleV4;
            f2 = f5;
            str = str3;
            textColor2 = textColor3;
        } else {
            j2 = j2;
            j3 = 0;
            j4 = 3;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            str = null;
            textColor = null;
            textStyleV2 = null;
            str2 = null;
            textColor2 = null;
            textStyleV3 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        long j6 = j2;
        if ((j6 & j4) != j3) {
            m.d(this.z, i4);
            v.E((ConstraintLayout) this.D, f6);
            v.F((ConstraintLayout) this.D, f4);
            v.B((ConstraintLayout) this.D, f3);
            v.A((ConstraintLayout) this.D, f2);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str4);
            com.facebook.appevents.c.e0((DlsTextView) this.x, textColor);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.x, textStyleV2);
            m.j0((DlsTextView) this.A, i2);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
            com.facebook.appevents.c.e0((DlsTextView) this.A, textColor2);
            in.swiggy.android.commons.utils.c.X((DlsTextView) this.A, textStyleV3);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str);
            m.d((DlsTextView) this.B, i3);
        }
        if ((j6 & 2) != j3) {
            com.facebook.appevents.c.o0((DlsTextView) this.B, (c1) this.E);
        }
    }

    private final boolean y0(int i2, int i3, Object obj) {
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 32;
        }
        return true;
    }

    private final boolean z0(int i2, int i3, Object obj) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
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
                    case 9:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.y |= 512;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 5:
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
                }
                return false;
            case 7:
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
            case 11:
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
            case 14:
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
            case 15:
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
            case 16:
                return y0(i2, i3, obj);
            case 17:
                return z0(i2, i3, obj);
            case 18:
                return A0(i2, i3, obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return false;
            case 20:
                return B0(i2, i3, obj);
            case 21:
                return G0(i2, i3, obj);
            case 22:
                return false;
            case 23:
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
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 == i2) {
                    this.C = (in.swiggy.android.clusterwidget.k) obj;
                    synchronized (this) {
                        this.y |= 4;
                        break;
                    }
                    c(225);
                    C();
                    return true;
                }
                if (96 != i2) {
                    return false;
                }
                this.D = (Boolean) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(96);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.feature.rating.viewmodel.b) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.locationhalfcard.viewmodels.f) obj;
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
                this.C = (in.swiggy.android.discovery.splitpage.f) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dash.timeline.list.viewModel.q) obj;
                synchronized (this) {
                    this.y |= FileUtils.ONE_KB;
                    break;
                }
                c(225);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.E = (in.swiggy.android.dash.timeline.list.viewModel.component.a) obj;
                synchronized (this) {
                    this.y |= 512;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.dash.feedback.viewmodels.b) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.dash.tracking.cards.viewmodels.n) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.feature.explicitSignals.viewmodels.b) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.D = (b0) obj;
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
                this.D = (in.swiggy.android.instamart_widgets.colorvariant.b) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.instamart_widgets.pdp.offerpanel.a) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.instamart_widgets.imagevariant.b) obj;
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
                this.D = (in.swiggy.android.instamart_widgets.pdp.offerpanel.j) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.instamart_widgets.oos.c) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.instamart_widgets.quantityvariant.b) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.instamart_widgets.sizevariant.e) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.instamart_widgets.sizevariant.b) obj;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.mxn.feature.home.swiggyonenba.d) obj;
                synchronized (this) {
                    this.y |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.mxn.feature.home.timebound.d) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 20:
                if (225 != i2) {
                    return false;
                }
                this.E = (in.swiggy.android.mxn.feature.home.offer.d) obj;
                synchronized (this) {
                    this.y |= 64;
                    break;
                }
                c(225);
                C();
                return true;
            case 21:
                if (225 != i2) {
                    return false;
                }
                this.E = (in.swiggy.android.mxn.feature.home.offer.d) obj;
                synchronized (this) {
                    this.y |= 256;
                    break;
                }
                c(225);
                C();
                return true;
            case 22:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.mxn.feature.stackedwidget.header.a) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 23:
                if (111 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.overlays.imRatingCrouton.ui.b) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(111);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.track.v4.viewmodels.widgetvm.i) obj;
                synchronized (this) {
                    this.y |= 16;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // in.swiggy.android.instamart_widgets.generated.callback.a
    public Unit a() {
        switch (this.w) {
            case 10:
                in.swiggy.android.instamart_widgets.colorvariant.b bVar = (in.swiggy.android.instamart_widgets.colorvariant.b) this.D;
                if (bVar != null && !bVar.r.a()) {
                    bVar.f54485e.invoke(bVar.f54482a);
                }
                break;
            case 11:
            case 13:
            case 14:
            case 18:
            default:
                in.swiggy.android.mxn.feature.stackedwidget.header.a aVar = (in.swiggy.android.mxn.feature.stackedwidget.header.a) this.C;
                if (aVar != null) {
                    aVar.f59171e.invoke();
                }
                break;
            case 12:
                in.swiggy.android.instamart_widgets.imagevariant.b bVar2 = (in.swiggy.android.instamart_widgets.imagevariant.b) this.D;
                if (bVar2 != null && !bVar2.s.a()) {
                    bVar2.f54597f.invoke(bVar2.f54593a);
                }
                break;
            case 15:
                in.swiggy.android.instamart_widgets.quantityvariant.b bVar3 = (in.swiggy.android.instamart_widgets.quantityvariant.b) this.D;
                if (bVar3 != null && !bVar3.w.a()) {
                    bVar3.f54863h.invoke(bVar3.f54857a);
                }
                break;
            case 16:
                in.swiggy.android.instamart_widgets.sizevariant.e eVar = (in.swiggy.android.instamart_widgets.sizevariant.e) this.B;
                if (eVar != null) {
                    in.swiggy.android.tejas.commons.feature.g gVar = eVar.f54921a;
                    if ((gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_SOLD_OUT || gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_IN_STOCK) && !eVar.f54923d.b) {
                        eVar.f54922c.invoke(eVar);
                    }
                }
                break;
            case 17:
                in.swiggy.android.instamart_widgets.sizevariant.b bVar4 = (in.swiggy.android.instamart_widgets.sizevariant.b) this.D;
                if (bVar4 != null && !bVar4.r.a()) {
                    bVar4.f54909d.invoke(bVar4.f54907a);
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.mxn.feature.home.timebound.d dVar = (in.swiggy.android.mxn.feature.home.timebound.d) this.D;
                if (dVar != null) {
                    dVar.f59066k.d(dVar.f59066k.i(dVar.o, "click-DMWS-store-offer", "-", "-", dVar.f69572d, (Map) dVar.y.getF87262a()));
                    p.d(dVar.p, "swiggy://stores/instamart?v=1", null, 6);
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:109:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:197:0x0311 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0313  */
    /* JADX WARN: Code duplicated, block: B:199:0x0316  */
    /* JADX WARN: Code duplicated, block: B:202:0x031d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0324  */
    /* JADX WARN: Code duplicated, block: B:206:0x032c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:207:0x032e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0331  */
    /* JADX WARN: Code duplicated, block: B:211:0x0338  */
    /* JADX WARN: Code duplicated, block: B:212:0x033b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0342 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0344  */
    /* JADX WARN: Code duplicated, block: B:217:0x0347  */
    /* JADX WARN: Code duplicated, block: B:220:0x034e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0351  */
    /* JADX WARN: Code duplicated, block: B:224:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x035a  */
    /* JADX WARN: Code duplicated, block: B:226:0x035d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0364  */
    /* JADX WARN: Code duplicated, block: B:230:0x0367  */
    /* JADX WARN: Code duplicated, block: B:233:0x036e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0370  */
    /* JADX WARN: Code duplicated, block: B:235:0x0373  */
    /* JADX WARN: Code duplicated, block: B:238:0x037b  */
    /* JADX WARN: Code duplicated, block: B:239:0x037e  */
    /* JADX WARN: Code duplicated, block: B:242:0x0385 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x0387  */
    /* JADX WARN: Code duplicated, block: B:244:0x038a  */
    /* JADX WARN: Code duplicated, block: B:247:0x0391  */
    /* JADX WARN: Code duplicated, block: B:248:0x0394  */
    /* JADX WARN: Code duplicated, block: B:251:0x039b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x039d  */
    /* JADX WARN: Code duplicated, block: B:253:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:256:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:257:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:260:0x03b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:262:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:265:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:266:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:269:0x03ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:271:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:274:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:343:0x0533 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:344:0x0535  */
    /* JADX WARN: Code duplicated, block: B:345:0x0538  */
    /* JADX WARN: Code duplicated, block: B:348:0x053f  */
    /* JADX WARN: Code duplicated, block: B:350:0x0545  */
    /* JADX WARN: Code duplicated, block: B:382:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:406:0x06af  */
    /* JADX WARN: Code duplicated, block: B:408:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:411:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:414:0x0704  */
    /* JADX WARN: Code duplicated, block: B:417:0x0712  */
    /* JADX WARN: Code duplicated, block: B:420:0x071f  */
    /* JADX WARN: Code duplicated, block: B:456:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:465:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:474:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:524:0x092d A[Catch: Exception -> 0x0915, TryCatch #6 {Exception -> 0x0915, blocks: (B:511:0x08df, B:513:0x08f4, B:514:0x08f9, B:516:0x0906, B:518:0x0911, B:521:0x0917, B:522:0x091a, B:524:0x092d, B:526:0x0932, B:528:0x093c, B:529:0x0940, B:531:0x0949, B:532:0x094b), top: B:629:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:525:0x0930  */
    /* JADX WARN: Code duplicated, block: B:528:0x093c A[Catch: Exception -> 0x0915, TryCatch #6 {Exception -> 0x0915, blocks: (B:511:0x08df, B:513:0x08f4, B:514:0x08f9, B:516:0x0906, B:518:0x0911, B:521:0x0917, B:522:0x091a, B:524:0x092d, B:526:0x0932, B:528:0x093c, B:529:0x0940, B:531:0x0949, B:532:0x094b), top: B:629:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:531:0x0949 A[Catch: Exception -> 0x0915, TryCatch #6 {Exception -> 0x0915, blocks: (B:511:0x08df, B:513:0x08f4, B:514:0x08f9, B:516:0x0906, B:518:0x0911, B:521:0x0917, B:522:0x091a, B:524:0x092d, B:526:0x0932, B:528:0x093c, B:529:0x0940, B:531:0x0949, B:532:0x094b), top: B:629:0x08df }] */
    /* JADX WARN: Code duplicated, block: B:574:0x09ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:575:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:577:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:580:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:583:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:638:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        Function0 function0;
        String str;
        String str2;
        String str3;
        String str4;
        int iF;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long j6;
        int i9;
        String str5;
        Function0 function1;
        String str6;
        String str7;
        ObservableField observableField;
        long j7;
        long j8;
        String str8;
        in.swiggy.android.commonsui.utils.dls.a aVar;
        ObservableArrayList observableArrayList;
        String str9;
        float f2;
        int i10;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        Object tag;
        Collection collection;
        in.swiggy.android.mvvm.recyclerview.adapter.d dVar;
        in.swiggy.android.mvvm.recyclerview.adapter.c cVar;
        float f8;
        long j9;
        String str10;
        String str11;
        String str12;
        String strO;
        in.swiggy.android.locationhalfcard.viewmodels.d dVar2;
        float fFloatValue;
        int i11;
        int iIntValue;
        int iIntValue2;
        int i12;
        CardView cardView;
        String str13;
        ObservableField observableField2;
        ObservableField observableField3;
        long j10;
        long j11;
        long j12;
        String str14;
        String str15;
        String str16;
        String str17;
        com.example.widget_inline_filters.databinding.b bVar;
        int i13;
        int i14;
        int iIntValue3;
        String str18;
        int iIntValue4;
        ObservableInt observableInt;
        long j13;
        long j14;
        String str19;
        Function0 function2;
        String str20;
        String str21;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f9;
        float f10;
        String str22;
        Function0 function3;
        float f11;
        int i21;
        int i22;
        ObservableField observableField4;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableFloat observableFloat;
        ObservableInt observableInt5;
        ObservableInt observableInt6;
        ObservableFloat observableFloat2;
        ObservableField observableField5;
        long j15;
        boolean z;
        String str23;
        String str24;
        String str25;
        String str26;
        h1 h1Var;
        String title;
        boolean z2;
        String str27;
        SmallCard smallCard;
        String str28;
        String subtitle;
        CTA cta;
        long j16;
        String str29;
        String str30;
        in.swiggy.android.dls.imageloading.h hVar;
        float f12;
        long j17;
        long j18;
        String str31;
        in.swiggy.android.dls.cardcontainer.a aVar2;
        String str32;
        q qVar;
        float f13;
        float dimension;
        int i23 = 7;
        int i24 = 6;
        str = null;
        String str33 = null;
        Integer num = null;
        boolean z3 = false;
        c = 0;
        char c2 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) this.C;
                Boolean bool = (Boolean) this.D;
                long j19 = 20;
                if ((23 & j2) != 0) {
                    if ((j2 & 20) == 0 || kVar == null) {
                        j4 = 22;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                    } else {
                        int i25 = kVar.V1;
                        i3 = kVar.T1;
                        i4 = kVar.X1;
                        i7 = kVar.Y1;
                        i8 = kVar.a2;
                        j4 = 22;
                        i5 = kVar.Z1;
                        i6 = i25;
                        i2 = kVar.C1;
                    }
                    if ((j2 & 21) != 0) {
                        j3 = 21;
                        ObservableField observableField6 = kVar != null ? kVar.N : null;
                        R(0, observableField6);
                        in.swiggy.android.clusterwidget.datamodel.g gVar = observableField6 != null ? (in.swiggy.android.clusterwidget.datamodel.g) observableField6.e() : null;
                        if (gVar != null) {
                            str6 = "https://media-assets.swiggy.com/MERCHANDISING_BANNERS/IMAGES/MERCH/2026/5/21/2c091644-5ce1-4dd3-8440-24422cd681d5_Widget.jpeg";
                            str7 = "https://media-assets.swiggy.com/android/static-assets/images/sampling_refresh_loading.png";
                            str5 = gVar.f31154a;
                            str4 = gVar.b;
                            function1 = gVar.f31155c;
                        }
                        if ((j2 & j4) != 0) {
                            if (kVar != null) {
                                observableField = kVar.U1;
                            } else {
                                observableField = null;
                            }
                            R(1, observableField);
                            iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                        } else {
                            iF = 0;
                        }
                        str3 = str5;
                        str = str6;
                        function0 = function1;
                        str2 = str7;
                        j5 = j2;
                    } else {
                        j3 = 21;
                    }
                    str5 = null;
                    function1 = null;
                    str4 = null;
                    str6 = null;
                    str7 = null;
                    if ((j2 & j4) != 0) {
                        if (kVar != null) {
                            observableField = kVar.U1;
                        } else {
                            observableField = null;
                        }
                        R(1, observableField);
                        iF = z.F(observableField != null ? (Integer) observableField.e() : null);
                    } else {
                        iF = 0;
                    }
                    str3 = str5;
                    str = str6;
                    function0 = function1;
                    str2 = str7;
                    j5 = j2;
                } else {
                    j3 = 21;
                    j19 = 20;
                    j4 = 22;
                    j5 = j2;
                    function0 = null;
                    str = null;
                    str2 = null;
                    str3 = null;
                    str4 = null;
                    iF = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                }
                long j20 = j5 & 24;
                if (j20 != 0) {
                    boolean zG = z.G(bool);
                    j6 = j20 != 0 ? zG ? j5 | 64 : j5 | 32 : j5;
                    i9 = zG ? 0 : 8;
                } else {
                    j6 = j5;
                    i9 = 0;
                }
                if ((j6 & j3) != 0) {
                    com.facebook.appevents.c.o0((NormalButton) this.z, function0);
                    com.bumptech.glide.d.y0((NormalButton) this.z, str4);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) this.A;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
                    l.N(appCompatImageView, str, bucketKey$BucketKeyValue);
                    l.N((AppCompatImageView) this.B, str2, bucketKey$BucketKeyValue);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str3);
                }
                if ((j6 & 16) != 0) {
                    ((NormalButton) this.z).setButtonType(ButtonType.Primary);
                }
                if ((j6 & j19) != 0) {
                    m.i0((RoundedFrameLayout) this.E, i3);
                    m.j0((RoundedFrameLayout) this.E, i2);
                    m.f0((RoundedFrameLayout) this.E, i6);
                    androidx.compose.foundation.text.contextmenu.internal.z.O((RoundedFrameLayout) this.E, i8, i5, i7, i4);
                }
                if ((j6 & j4) != 0) {
                    m.e0((RoundedFrameLayout) this.E, iF);
                }
                if ((j6 & 24) != 0) {
                    m.d((RoundedFrameLayout) this.E, i9);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j7 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.feature.rating.viewmodel.b bVar2 = (in.swiggy.android.feature.rating.viewmodel.b) this.C;
                if ((127 & j7) != 0) {
                    if ((j7 & 97) != 0) {
                        observableArrayList = bVar2 != null ? bVar2.n : null;
                        T(0, observableArrayList);
                    } else {
                        observableArrayList = null;
                    }
                    if ((j7 & 96) == 0 || bVar2 == null) {
                        j8 = 112;
                        str8 = null;
                        aVar = null;
                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        str8 = "InstamartAssets/scooter.png";
                        aVar = bVar2.o;
                        in.swiggy.android.commonsui.cornerradius.b bVar3 = bVar2.f49996a;
                        f5 = bVar3.b;
                        j8 = 112;
                        f6 = bVar3.f32224c;
                        f7 = bVar3.f32225d;
                        f4 = bVar3.f32223a;
                    }
                    if ((j7 & 98) == 0) {
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        ObservableFloat observableFloat3 = bVar2 != null ? bVar2.p : null;
                        R(1, observableFloat3);
                        if (observableFloat3 != null) {
                            f8 = observableFloat3.b;
                        } else {
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    if ((j7 & 100) == 0) {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        ObservableFloat observableFloat4 = bVar2 != null ? bVar2.f50006l : null;
                        R(2, observableFloat4);
                        if (observableFloat4 != null) {
                            f2 = observableFloat4.b;
                        } else {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    if ((j7 & 104) == 0) {
                        str9 = null;
                    } else {
                        ObservableField observableField7 = bVar2 != null ? bVar2.f50005k : null;
                        R(3, observableField7);
                        if (observableField7 != null) {
                            str9 = (String) observableField7.e();
                        } else {
                            str9 = null;
                        }
                    }
                    long j21 = j7 & j8;
                    if (j21 != 0) {
                        ObservableBoolean observableBoolean = bVar2 != null ? bVar2.f50007m : null;
                        R(4, observableBoolean);
                        boolean z4 = observableBoolean != null ? observableBoolean.b : false;
                        if (j21 != 0) {
                            j7 |= z4 ? 256L : 128L;
                        }
                        i10 = z4 ? 0 : 8;
                    } else {
                        i10 = 0;
                    }
                    f3 = f8;
                } else {
                    j8 = 112;
                    str8 = null;
                    aVar = null;
                    observableArrayList = null;
                    str9 = null;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    i10 = 0;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j7 & 96) != 0) {
                    u.f((ImageCard) this.z, str8, aVar, BucketKey$BucketKeyValue.AGGRESSIVE);
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.D;
                    in.swiggy.android.instamart_widgets.di.a.M(constraintLayout, f4, f5, f6, f7, z.n(constraintLayout, in.swiggy.android.grouporder.b.white));
                }
                if ((j7 & 104) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str9);
                }
                if ((j7 & 98) != 0) {
                    v.A((ConstraintLayout) this.D, f3);
                }
                if ((j7 & 100) != 0) {
                    SwiggyRatingBar.j((CustomRatingBar) this.A, f2);
                }
                if ((j7 & 64) != 0) {
                    SwiggyRatingBar.i((CustomRatingBar) this.A, (com.google.android.gms.dynamic.d) this.E);
                    RecyclerView recyclerView = (RecyclerView) this.B;
                    HashMap mapE = p0.e(new Pair(in.swiggy.android.feature.rating.viewmodel.c.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.commonapp.i.rating_disposition_item)));
                    ((RecyclerView) this.B).getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small);
                    float dimension2 = ((RecyclerView) this.B).getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small);
                    recyclerView.getClass();
                    try {
                        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView.getContext());
                        flexboxLayoutManager.h1(0);
                        flexboxLayoutManager.i1(1);
                        if (flexboxLayoutManager.r != 0) {
                            flexboxLayoutManager.r = 0;
                            flexboxLayoutManager.B0();
                        }
                        flexboxLayoutManager.g1(0);
                        recyclerView.setLayoutManager(flexboxLayoutManager);
                        int itemDecorationCount = recyclerView.getItemDecorationCount();
                        for (int i26 = 0; i26 < itemDecorationCount; i26++) {
                            b1 b1VarV = recyclerView.V(i26);
                            b1VarV.getClass();
                            if (b1VarV instanceof in.swiggy.android.instamart.c) {
                                recyclerView.m0(i26);
                                recyclerView.h(new in.swiggy.android.instamart.c((int) dimension2));
                                tag = recyclerView.getTag(-201);
                                if (tag instanceof Collection) {
                                    collection = (Collection) tag;
                                } else {
                                    collection = null;
                                }
                                Object tag2 = recyclerView.getTag(-202);
                                dVar = tag2 instanceof in.swiggy.android.mvvm.recyclerview.adapter.d ? (in.swiggy.android.mvvm.recyclerview.adapter.d) tag2 : null;
                                cVar = new in.swiggy.android.mvvm.recyclerview.adapter.c(mapE, collection);
                                if (dVar != null) {
                                    cVar.f57897h = dVar;
                                }
                                recyclerView.setAdapter(cVar);
                            }
                            break;
                        }
                        recyclerView.h(new in.swiggy.android.instamart.c((int) dimension2));
                        tag = recyclerView.getTag(-201);
                        if (tag instanceof Collection) {
                            collection = (Collection) tag;
                        } else {
                            collection = null;
                        }
                        Object tag3 = recyclerView.getTag(-202);
                        dVar = tag3 instanceof in.swiggy.android.mvvm.recyclerview.adapter.d ? (in.swiggy.android.mvvm.recyclerview.adapter.d) tag3 : null;
                        cVar = new in.swiggy.android.mvvm.recyclerview.adapter.c(mapE, collection);
                        if (dVar != null) {
                            cVar.f57897h = dVar;
                        }
                        recyclerView.setAdapter(cVar);
                    } catch (Exception e2) {
                        w.l("ImBindingAdapter", e2);
                    }
                    break;
                }
                if ((j7 & j8) != 0) {
                    m.d((RecyclerView) this.B, i10);
                }
                if ((j7 & 97) != 0) {
                    m.b0((RecyclerView) this.B, observableArrayList);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j9 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.locationhalfcard.viewmodels.f fVar = (in.swiggy.android.locationhalfcard.viewmodels.f) this.D;
                long j22 = 30;
                if ((31 & j9) != 0) {
                    if ((j9 & 25) == 0) {
                        str13 = null;
                    } else {
                        ObservableField observableField8 = fVar != null ? fVar.f55561i : null;
                        R(0, observableField8);
                        if (observableField8 != null) {
                            str13 = (String) observableField8.e();
                        } else {
                            str13 = null;
                        }
                    }
                    if ((j9 & 30) != 0) {
                        if (fVar != null) {
                            observableField2 = fVar.f55559g;
                            observableField3 = fVar.f55560h;
                        } else {
                            observableField2 = null;
                            observableField3 = null;
                        }
                        R(1, observableField2);
                        R(2, observableField3);
                        str10 = observableField2 != null ? (String) observableField2.e() : null;
                        str11 = observableField3 != null ? (String) observableField3.e() : null;
                        strO = androidx.camera.camera2.internal.l.o(str10 + ',', str11);
                    } else {
                        str10 = null;
                        str11 = null;
                        strO = null;
                    }
                    if ((j9 & 24) == 0 || fVar == null) {
                        str12 = str13;
                        dVar2 = null;
                    } else {
                        dVar2 = new in.swiggy.android.locationhalfcard.viewmodels.d(fVar, i23);
                        iIntValue = ((Number) fVar.r.getF87262a()).intValue();
                        iIntValue2 = ((Number) fVar.u.getF87262a()).intValue();
                        j22 = 30;
                        int iIntValue5 = ((Number) fVar.s.getF87262a()).intValue();
                        num = (Integer) fVar.t.getF87262a();
                        int iIntValue6 = ((Number) fVar.q.getF87262a()).intValue();
                        fFloatValue = ((Number) fVar.v.getF87262a()).floatValue();
                        i12 = iIntValue5;
                        str12 = str13;
                        i11 = iIntValue6;
                    }
                    if ((j9 & 24) != 0) {
                        ((IconTextView) this.z).setTextColor(i11);
                        ((SwiggyTextView) this.A).setTextColor(iIntValue);
                        ((SwiggyTextView) this.B).setTextColor(i11);
                        ((SwiggyTextView) this.x).setTextColor(iIntValue2);
                        cardView = (CardView) this.C;
                        cardView.getClass();
                        if (num != null) {
                            cardView.setCardBackgroundColor(num.intValue());
                        }
                        ((CardView) this.C).setRadius(fFloatValue);
                        com.facebook.appevents.c.o0((CardView) this.C, dVar2);
                        if (z.p >= 21) {
                            ((ConstraintLayout) this.E).setBackgroundTintList(ColorStateList.valueOf(i12));
                        }
                    }
                    if ((j9 & 28) != 0) {
                        com.bumptech.glide.d.y0((SwiggyTextView) this.A, str11);
                    }
                    if ((26 & j9) != 0) {
                        com.bumptech.glide.d.y0((SwiggyTextView) this.B, str10);
                    }
                    if ((j9 & 25) != 0) {
                        com.bumptech.glide.d.y0((SwiggyTextView) this.x, str12);
                        com.facebook.appevents.c.W((CardView) this.C, str12, null, null, null, null);
                    }
                    if ((j9 & j22) != 0 || z.p < 4) {
                        return;
                    }
                    ((CardView) this.C).setContentDescription(strO);
                    return;
                }
                str10 = null;
                str11 = null;
                str12 = null;
                strO = null;
                dVar2 = null;
                fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                i11 = 0;
                iIntValue = 0;
                iIntValue2 = 0;
                i12 = 0;
                if ((j9 & 24) != 0) {
                    ((IconTextView) this.z).setTextColor(i11);
                    ((SwiggyTextView) this.A).setTextColor(iIntValue);
                    ((SwiggyTextView) this.B).setTextColor(i11);
                    ((SwiggyTextView) this.x).setTextColor(iIntValue2);
                    cardView = (CardView) this.C;
                    cardView.getClass();
                    if (num != null) {
                        cardView.setCardBackgroundColor(num.intValue());
                    }
                    ((CardView) this.C).setRadius(fFloatValue);
                    com.facebook.appevents.c.o0((CardView) this.C, dVar2);
                    if (z.p >= 21) {
                        ((ConstraintLayout) this.E).setBackgroundTintList(ColorStateList.valueOf(i12));
                    }
                }
                if ((j9 & 28) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.A, str11);
                }
                if ((26 & j9) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.B, str10);
                }
                if ((j9 & 25) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.x, str12);
                    com.facebook.appevents.c.W((CardView) this.C, str12, null, null, null, null);
                }
                if ((j9 & j22) != 0) {
                    return;
                } else {
                    return;
                }
            case 3:
                synchronized (this) {
                    j10 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.discovery.splitpage.f fVar2 = (in.swiggy.android.discovery.splitpage.f) this.C;
                if ((15 & j10) != 0) {
                    if ((j10 & 12) == 0 || fVar2 == null) {
                        j12 = 14;
                        str18 = null;
                        str14 = null;
                        str15 = null;
                        bVar = null;
                        iIntValue3 = 0;
                        iIntValue4 = 0;
                    } else {
                        str18 = fVar2.f42520c;
                        str14 = (String) fVar2.s.getF87262a();
                        str15 = fVar2.f42521d;
                        iIntValue4 = ((Number) fVar2.f42530m.getF87262a()).intValue();
                        bVar = (com.example.widget_inline_filters.databinding.b) this.E;
                        if (bVar == null) {
                            j12 = 14;
                            bVar = new com.example.widget_inline_filters.databinding.b(14);
                            this.E = bVar;
                        } else {
                            j12 = 14;
                        }
                        bVar.b = fVar2;
                        iIntValue3 = ((Number) fVar2.n.getF87262a()).intValue();
                    }
                    if ((j10 & 13) != 0) {
                        ObservableField observableField9 = fVar2 != null ? fVar2.f42522e : null;
                        j11 = 13;
                        R(0, observableField9);
                        str17 = observableField9 != null ? (String) observableField9.e() : null;
                        if ((j10 & j12) == 0) {
                            i13 = 0;
                        } else {
                            if (fVar2 != null) {
                                observableInt = fVar2.f42523f;
                            } else {
                                observableInt = null;
                            }
                            R(1, observableInt);
                            if (observableInt != null) {
                                i13 = observableInt.b;
                            } else {
                                i13 = 0;
                            }
                        }
                        str16 = str18;
                        i14 = iIntValue4;
                    } else {
                        j11 = 13;
                    }
                    if ((j10 & j12) == 0) {
                        i13 = 0;
                    } else {
                        if (fVar2 != null) {
                            observableInt = fVar2.f42523f;
                        } else {
                            observableInt = null;
                        }
                        R(1, observableInt);
                        if (observableInt != null) {
                            i13 = observableInt.b;
                        } else {
                            i13 = 0;
                        }
                    }
                    str16 = str18;
                    i14 = iIntValue4;
                } else {
                    j11 = 13;
                    j12 = 14;
                    str14 = null;
                    str15 = null;
                    str16 = null;
                    str17 = null;
                    bVar = null;
                    i13 = 0;
                    i14 = 0;
                    iIntValue3 = 0;
                }
                if ((j10 & 12) != 0) {
                    com.facebook.appevents.c.o0((NormalButton) this.z, bVar);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str15);
                    l.N((AppCompatImageView) this.A, str14, BucketKey$BucketKeyValue.PASSIVE);
                    v.F((ConstraintLayout) this.D, i14);
                    m.c0(iIntValue3, (ConstraintLayout) this.D);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str16);
                }
                if ((8 & j10) != 0) {
                    ((NormalButton) this.z).setButtonType(ButtonType.Primary);
                }
                if ((j10 & j11) != 0) {
                    com.bumptech.glide.d.y0((NormalButton) this.z, str17);
                }
                if ((j10 & j12) != 0) {
                    m.d((NormalButton) this.z, i13);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j13 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dash.timeline.list.viewModel.q qVar2 = (in.swiggy.android.dash.timeline.list.viewModel.q) this.A;
                if ((j13 & 4095) != 0) {
                    if ((j13 & 3072) == 0 || qVar2 == null) {
                        str22 = null;
                        function3 = null;
                    } else {
                        str22 = qVar2.f41167a;
                        function3 = qVar2.f41169d;
                    }
                    if ((j13 & 3073) != 0) {
                        j14 = 0;
                        ObservableInt observableInt7 = qVar2 != null ? qVar2.f41173h : null;
                        R(0, observableInt7);
                        i16 = observableInt7 != null ? observableInt7.b : 0;
                        if ((j13 & 3074) == j14) {
                            str19 = null;
                        } else {
                            if (qVar2 != null) {
                                observableField5 = qVar2.f41177l;
                            } else {
                                observableField5 = null;
                            }
                            R(1, observableField5);
                            if (observableField5 != null) {
                                str19 = (String) observableField5.e();
                            } else {
                                str19 = null;
                            }
                        }
                        if ((j13 & 3076) == j14) {
                            f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            if (qVar2 != null) {
                                observableFloat2 = qVar2.f41171f;
                            } else {
                                observableFloat2 = null;
                            }
                            R(2, observableFloat2);
                            if (observableFloat2 != null) {
                                f9 = observableFloat2.b;
                            } else {
                                f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                        }
                        if ((j13 & 3080) == j14) {
                            i20 = 0;
                        } else {
                            if (qVar2 != null) {
                                observableInt6 = qVar2.f41174i;
                            } else {
                                observableInt6 = null;
                            }
                            R(3, observableInt6);
                            if (observableInt6 != null) {
                                i20 = observableInt6.b;
                            } else {
                                i20 = 0;
                            }
                        }
                        if ((j13 & 3088) == j14) {
                            i19 = 0;
                        } else {
                            if (qVar2 != null) {
                                observableInt5 = qVar2.n;
                            } else {
                                observableInt5 = null;
                            }
                            R(4, observableInt5);
                            if (observableInt5 != null) {
                                i19 = observableInt5.b;
                            } else {
                                i19 = 0;
                            }
                        }
                        if ((j13 & 3104) == j14) {
                            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            if (qVar2 != null) {
                                observableFloat = qVar2.f41170e;
                            } else {
                                observableFloat = null;
                            }
                            R(5, observableFloat);
                            if (observableFloat != null) {
                                f11 = observableFloat.b;
                            } else {
                                f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                        }
                        if ((j13 & 3136) == j14) {
                            i21 = 0;
                        } else {
                            if (qVar2 != null) {
                                observableInt4 = qVar2.f41178m;
                            } else {
                                observableInt4 = null;
                            }
                            R(6, observableInt4);
                            if (observableInt4 != null) {
                                i21 = observableInt4.b;
                            } else {
                                i21 = 0;
                            }
                        }
                        if ((j13 & 3200) == j14) {
                            i18 = 0;
                        } else {
                            if (qVar2 != null) {
                                observableInt3 = qVar2.f41172g;
                            } else {
                                observableInt3 = null;
                            }
                            R(7, observableInt3);
                            if (observableInt3 != null) {
                                i18 = observableInt3.b;
                            } else {
                                i18 = 0;
                            }
                        }
                        if ((j13 & 3328) == j14) {
                            i22 = 0;
                        } else {
                            if (qVar2 != null) {
                                observableInt2 = qVar2.f41175j;
                            } else {
                                observableInt2 = null;
                            }
                            R(8, observableInt2);
                            if (observableInt2 != null) {
                                i22 = observableInt2.b;
                            } else {
                                i22 = 0;
                            }
                        }
                        if ((j13 & 3584) != j14) {
                            if (qVar2 != null) {
                                observableField4 = qVar2.f41176k;
                            } else {
                                observableField4 = null;
                            }
                            R(9, observableField4);
                            if (observableField4 != null) {
                                str33 = (String) observableField4.e();
                            }
                        }
                        Function0 function4 = function3;
                        f10 = f11;
                        i17 = i21;
                        str20 = str22;
                        function2 = function4;
                        str21 = str33;
                        i15 = i22;
                    } else {
                        j14 = 0;
                    }
                    if ((j13 & 3074) == j14) {
                        str19 = null;
                    } else {
                        if (qVar2 != null) {
                            observableField5 = qVar2.f41177l;
                        } else {
                            observableField5 = null;
                        }
                        R(1, observableField5);
                        if (observableField5 != null) {
                            str19 = (String) observableField5.e();
                        } else {
                            str19 = null;
                        }
                    }
                    if ((j13 & 3076) == j14) {
                        f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        if (qVar2 != null) {
                            observableFloat2 = qVar2.f41171f;
                        } else {
                            observableFloat2 = null;
                        }
                        R(2, observableFloat2);
                        if (observableFloat2 != null) {
                            f9 = observableFloat2.b;
                        } else {
                            f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    if ((j13 & 3080) == j14) {
                        i20 = 0;
                    } else {
                        if (qVar2 != null) {
                            observableInt6 = qVar2.f41174i;
                        } else {
                            observableInt6 = null;
                        }
                        R(3, observableInt6);
                        if (observableInt6 != null) {
                            i20 = observableInt6.b;
                        } else {
                            i20 = 0;
                        }
                    }
                    if ((j13 & 3088) == j14) {
                        i19 = 0;
                    } else {
                        if (qVar2 != null) {
                            observableInt5 = qVar2.n;
                        } else {
                            observableInt5 = null;
                        }
                        R(4, observableInt5);
                        if (observableInt5 != null) {
                            i19 = observableInt5.b;
                        } else {
                            i19 = 0;
                        }
                    }
                    if ((j13 & 3104) == j14) {
                        f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        if (qVar2 != null) {
                            observableFloat = qVar2.f41170e;
                        } else {
                            observableFloat = null;
                        }
                        R(5, observableFloat);
                        if (observableFloat != null) {
                            f11 = observableFloat.b;
                        } else {
                            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                    }
                    if ((j13 & 3136) == j14) {
                        i21 = 0;
                    } else {
                        if (qVar2 != null) {
                            observableInt4 = qVar2.f41178m;
                        } else {
                            observableInt4 = null;
                        }
                        R(6, observableInt4);
                        if (observableInt4 != null) {
                            i21 = observableInt4.b;
                        } else {
                            i21 = 0;
                        }
                    }
                    if ((j13 & 3200) == j14) {
                        i18 = 0;
                    } else {
                        if (qVar2 != null) {
                            observableInt3 = qVar2.f41172g;
                        } else {
                            observableInt3 = null;
                        }
                        R(7, observableInt3);
                        if (observableInt3 != null) {
                            i18 = observableInt3.b;
                        } else {
                            i18 = 0;
                        }
                    }
                    if ((j13 & 3328) == j14) {
                        i22 = 0;
                    } else {
                        if (qVar2 != null) {
                            observableInt2 = qVar2.f41175j;
                        } else {
                            observableInt2 = null;
                        }
                        R(8, observableInt2);
                        if (observableInt2 != null) {
                            i22 = observableInt2.b;
                        } else {
                            i22 = 0;
                        }
                    }
                    if ((j13 & 3584) != j14) {
                        if (qVar2 != null) {
                            observableField4 = qVar2.f41176k;
                        } else {
                            observableField4 = null;
                        }
                        R(9, observableField4);
                        if (observableField4 != null) {
                            str33 = (String) observableField4.e();
                        }
                    }
                    Function0 function5 = function3;
                    f10 = f11;
                    i17 = i21;
                    str20 = str22;
                    function2 = function5;
                    str21 = str33;
                    i15 = i22;
                } else {
                    j14 = 0;
                    str19 = null;
                    function2 = null;
                    str20 = null;
                    str21 = null;
                    i15 = 0;
                    i16 = 0;
                    i17 = 0;
                    i18 = 0;
                    i19 = 0;
                    i20 = 0;
                    f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j13 & 3074) != j14) {
                    l.K((ImageView) this.z, str19, BucketKey$BucketKeyValue.AGGRESSIVE);
                }
                if ((j13 & 3104) != j14) {
                    m.i0((ConstraintLayout) this.B, f10);
                }
                if ((j13 & 3076) != j14) {
                    m.f0((ConstraintLayout) this.B, f9);
                }
                if ((j13 & 3072) != j14) {
                    com.facebook.appevents.c.o0((ConstraintLayout) this.B, function2);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str20);
                }
                if ((j13 & 3136) != j14) {
                    com.facebook.appevents.c.k0((ConstraintLayout) this.B, i17);
                }
                if ((j13 & 3088) != j14) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) this.B;
                    constraintLayout2.getClass();
                    constraintLayout2.getLayoutParams().width = i19;
                    constraintLayout2.requestLayout();
                }
                if ((j13 & 3073) != j14) {
                    m.d((DlsTextView) this.C, i16);
                }
                if ((j13 & 3584) != j14) {
                    com.bumptech.glide.d.y0((TextView) this.D, str21);
                }
                if ((j13 & 3080) != j14) {
                    m.d((TextView) this.D, i20);
                }
                if ((j13 & 3200) != j14) {
                    com.facebook.appevents.c.y0((TextView) this.D, i18);
                }
                if ((j13 & 3328) != j14) {
                    m.d((View) this.E, i15);
                    return;
                }
                return;
            case 5:
                Z();
                return;
            case 6:
                a0();
                return;
            case 7:
                synchronized (this) {
                    j15 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.dash.tracking.cards.viewmodels.n nVar = (in.swiggy.android.dash.tracking.cards.viewmodels.n) this.D;
                long j23 = j15 & 3;
                if (j23 != 0) {
                    if (nVar != null) {
                        str27 = nVar.f41266i;
                        smallCard = nVar.f41262e;
                        str28 = nVar.f41267j;
                        z2 = nVar.f41264g;
                        h1Var = (h1) this.E;
                        if (h1Var == null) {
                            h1Var = new h1(i24);
                            this.E = h1Var;
                        }
                        h1Var.b = nVar;
                        z = nVar.f41265h;
                    } else {
                        z = false;
                        z2 = false;
                        str27 = null;
                        smallCard = null;
                        str28 = null;
                        h1Var = null;
                    }
                    if (smallCard != null) {
                        cta = smallCard.getCta();
                        title = smallCard.getTitle();
                        subtitle = smallCard.getSubtitle();
                    } else {
                        subtitle = null;
                        cta = null;
                        title = null;
                    }
                    String title2 = cta != null ? cta.getTitle() : null;
                    str26 = subtitle;
                    z3 = z2;
                    str25 = str28;
                    str24 = str27;
                    str23 = title2;
                } else {
                    z = false;
                    str23 = null;
                    str24 = null;
                    str25 = null;
                    str26 = null;
                    h1Var = null;
                    title = null;
                }
                if (j23 != 0) {
                    com.facebook.appevents.c.o0((DlsTextView) this.x, h1Var);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str23);
                    com.google.android.gms.common.wrappers.b.e((DlsTextView) this.x, z3);
                    ImageView imageView = (ImageView) this.z;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = BucketKey$BucketKeyValue.PASSIVE;
                    l.K(imageView, str24, bucketKey$BucketKeyValue2);
                    com.google.android.gms.common.wrappers.b.e((ImageView) this.A, z);
                    l.K((ImageView) this.A, str25, bucketKey$BucketKeyValue2);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str26);
                    com.bumptech.glide.d.y0((DlsTextView) this.C, title);
                    return;
                }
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
                synchronized (this) {
                    j16 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.overlays.imRatingCrouton.ui.b bVar4 = (in.swiggy.android.overlays.imRatingCrouton.ui.b) this.B;
                long j24 = 7 & j16;
                if (j24 != 0) {
                    if ((j16 & 6) == 0 || bVar4 == null) {
                        str29 = null;
                        str30 = null;
                        hVar = null;
                    } else {
                        str29 = bVar4.f61403i;
                        str30 = bVar4.f61404j;
                        hVar = bVar4.f61397c;
                    }
                    ObservableFloat observableFloat5 = bVar4 != null ? bVar4.f61398d : null;
                    R(0, observableFloat5);
                    if (observableFloat5 != null) {
                        f12 = observableFloat5.b;
                    }
                    if ((4 & j16) != 0) {
                        com.facebook.appevents.c.o0((ConstraintLayout) this.C, (c1) this.D);
                        SwiggyRatingBar.i((CustomRatingBar) this.A, (in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) this.E);
                    }
                    if ((j16 & 6) != 0) {
                        u.f((ImageCard) this.z, str30, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
                        com.bumptech.glide.d.y0((DlsTextView) this.x, str29);
                    }
                    if (j24 != 0) {
                        SwiggyRatingBar.j((CustomRatingBar) this.A, f12);
                        return;
                    }
                    return;
                }
                str29 = null;
                str30 = null;
                hVar = null;
                f12 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if ((4 & j16) != 0) {
                    com.facebook.appevents.c.o0((ConstraintLayout) this.C, (c1) this.D);
                    SwiggyRatingBar.i((CustomRatingBar) this.A, (in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) this.E);
                }
                if ((j16 & 6) != 0) {
                    u.f((ImageCard) this.z, str30, hVar, BucketKey$BucketKeyValue.AGGRESSIVE);
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str29);
                }
                if (j24 != 0) {
                    SwiggyRatingBar.j((CustomRatingBar) this.A, f12);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j17 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.widgetvm.i iVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.i) this.C;
                if ((j17 & 63) != 0) {
                    aVar2 = ((j17 & 48) == 0 || iVar == null) ? null : iVar.p;
                    if ((j17 & 49) != 0) {
                        qVar = iVar != null ? iVar.f67720k : null;
                        T(0, qVar);
                    } else {
                        qVar = null;
                    }
                    long j25 = j17 & 50;
                    if (j25 != 0) {
                        ObservableBoolean observableBoolean2 = iVar != null ? iVar.o : null;
                        R(1, observableBoolean2);
                        boolean z5 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if (j25 != 0) {
                            j17 |= z5 ? 640L : 320L;
                        }
                        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) this.A;
                        if (z5) {
                            j18 = 32;
                            dimension = swiggyCommonRecyclerView.getResources().getDimension(in.swiggy.android.dls.h.spacing_0);
                        } else {
                            j18 = 32;
                            dimension = swiggyCommonRecyclerView.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp);
                        }
                        char c3 = z5 ? (char) 0 : '\b';
                        f13 = dimension;
                        c2 = c3;
                    } else {
                        j18 = 32;
                        f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j17 & 52) == 0) {
                        str32 = null;
                    } else {
                        ObservableField observableField10 = iVar != null ? iVar.f67722m : null;
                        R(2, observableField10);
                        if (observableField10 != null) {
                            str32 = (String) observableField10.e();
                        } else {
                            str32 = null;
                        }
                    }
                    if ((j17 & 56) == 0) {
                        str31 = null;
                    } else {
                        ObservableField observableField11 = iVar != null ? iVar.n : null;
                        R(3, observableField11);
                        if (observableField11 != null) {
                            str31 = (String) observableField11.e();
                        } else {
                            str31 = null;
                        }
                    }
                } else {
                    j18 = 32;
                    str31 = null;
                    aVar2 = null;
                    str32 = null;
                    qVar = null;
                    f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                long j26 = j17 & j18;
                HashMap map = j26 != 0 ? (HashMap) in.swiggy.android.track.q.f66373c.getF87262a() : null;
                if ((j17 & 50) != 0) {
                    m.d(this.z, c2);
                    m.d((LinearLayout) this.E, c2);
                    v.A((SwiggyCommonRecyclerView) this.A, f13);
                }
                if ((j17 & 48) != 0) {
                    ((CardContainer) this.D).setDataModel(aVar2);
                }
                if ((j17 & 49) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0((SwiggyCommonRecyclerView) this.A, qVar);
                }
                if (j26 != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.K0((SwiggyCommonRecyclerView) this.A, map, true, false, null, null, 0, 0, null, false, null);
                }
                if ((j17 & 52) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.x, str32);
                }
                if ((j17 & 56) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str31);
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
            default:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th25) {
                        throw th25;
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
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.y = 2048L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.y = FileUtils.ONE_KB;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.y = 64L;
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
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.y = 8L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 20:
                synchronized (this) {
                    this.y = 128L;
                    break;
                }
                C();
                return;
            case 21:
                synchronized (this) {
                    this.y = 512L;
                    break;
                }
                C();
                return;
            case 22:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            case 23:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.y = 32L;
                    break;
                }
                C();
                return;
        }
    }
}
