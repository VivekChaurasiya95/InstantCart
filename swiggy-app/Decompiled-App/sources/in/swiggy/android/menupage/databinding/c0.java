package in.swiggy.android.menupage.databinding;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EdpEntityMastHeadWidgetItem;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.view.SwiggyRoundImageView;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import in.swiggy.dls.componentkit.nuggets.logocard.LogoChicletCard;
import in.swiggy.dls.componentkit.orderitemscallout.DlsCkOrderItemsCalloutView;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends androidx.databinding.z {
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ int w;
    public Object x;
    public Object y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(androidx.databinding.g gVar, View view, int i2) {
        super(1, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, null);
                DlsTextView dlsTextView = (DlsTextView) objArrX[2];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
                DlsTextView dlsTextView3 = (DlsTextView) objArrX[1];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
                super(2, view, gVar);
                this.A = dlsTextView;
                this.B = dlsTextView2;
                this.C = dlsTextView3;
                this.x = constraintLayout;
                this.z = -1L;
                dlsTextView.setTag(null);
                dlsTextView2.setTag(null);
                dlsTextView3.setTag(null);
                constraintLayout.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.z = -1L;
                EntityMastHeadWidgetItem entityMastHeadWidgetItem = (EntityMastHeadWidgetItem) objArrX2[0];
                this.B = entityMastHeadWidgetItem;
                entityMastHeadWidgetItem.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.z = -1L;
                EdpEntityMastHeadWidgetItem edpEntityMastHeadWidgetItem = (EdpEntityMastHeadWidgetItem) objArrX3[0];
                this.B = edpEntityMastHeadWidgetItem;
                edpEntityMastHeadWidgetItem.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 3, null, null);
                super(2, view, gVar);
                this.z = -1L;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX4[0];
                this.x = constraintLayout2;
                constraintLayout2.setTag(null);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX4[1];
                this.C = appCompatImageView;
                appCompatImageView.setTag(null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX4[2];
                this.y = dLSLottieAnimationView;
                dLSLottieAnimationView.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 4, null, null);
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX5[3];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX5[2];
                SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX5[1];
                super(8, view, gVar);
                this.A = swiggyTextView;
                this.B = swiggyTextView2;
                this.x = swiggyTextView3;
                this.z = -1L;
                swiggyTextView.setTag(null);
                swiggyTextView2.setTag(null);
                RelativeLayout relativeLayout = (RelativeLayout) objArrX5[0];
                this.y = relativeLayout;
                relativeLayout.setTag(null);
                swiggyTextView3.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = androidx.databinding.z.x(gVar, view, 5, null, null);
                View view2 = (View) objArrX6[4];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX6[3];
                DlsTextView dlsTextView5 = (DlsTextView) objArrX6[2];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX6[1];
                super(0, view, gVar);
                this.C = view2;
                this.A = dlsTextView4;
                this.B = dlsTextView5;
                this.x = appCompatImageView2;
                this.z = -1L;
                view2.setTag(null);
                dlsTextView4.setTag(null);
                dlsTextView5.setTag(null);
                ((ConstraintLayout) objArrX6[0]).setTag(null);
                appCompatImageView2.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = androidx.databinding.z.x(gVar, view, 4, null, null);
                DlsTextView dlsTextView6 = (DlsTextView) objArrX7[2];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX7[1];
                LinearLayout linearLayout = (LinearLayout) objArrX7[0];
                super(11, view, gVar);
                this.A = dlsTextView6;
                this.B = dlsTextView7;
                this.x = linearLayout;
                this.z = -1L;
                View view3 = (View) objArrX7[3];
                this.C = view3;
                view3.setTag(null);
                dlsTextView6.setTag(null);
                dlsTextView7.setTag(null);
                linearLayout.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = androidx.databinding.z.x(gVar, view, 5, null, null);
                DlsTextView dlsTextView8 = (DlsTextView) objArrX8[4];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX8[0];
                SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX8[1];
                TextView textView = (TextView) objArrX8[3];
                DlsTextView dlsTextView9 = (DlsTextView) objArrX8[2];
                super(1, view, gVar);
                this.A = dlsTextView8;
                this.x = constraintLayout3;
                this.B = swiggyRoundImageView;
                this.C = textView;
                this.y = dlsTextView9;
                this.z = -1L;
                dlsTextView8.setTag(null);
                constraintLayout3.setTag(null);
                swiggyRoundImageView.setTag(null);
                textView.setTag(null);
                dlsTextView9.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX9 = androidx.databinding.z.x(gVar, view, 4, null, null);
                DlsIcon dlsIcon = (DlsIcon) objArrX9[1];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX9[3];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX9[2];
                super(4, view, gVar);
                this.A = dlsIcon;
                this.B = dlsTextView10;
                this.C = dlsTextView11;
                this.z = -1L;
                dlsIcon.setTag(null);
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX9[0];
                this.x = constraintLayout4;
                constraintLayout4.setTag(null);
                dlsTextView10.setTag(null);
                dlsTextView11.setTag(null);
                K(view);
                t();
                break;
            case 10:
                Object[] objArrX10 = androidx.databinding.z.x(gVar, view, 4, null, null);
                ImageView imageView = (ImageView) objArrX10[2];
                DlsCkOrderItemsCalloutView dlsCkOrderItemsCalloutView = (DlsCkOrderItemsCalloutView) objArrX10[1];
                ImageView imageView2 = (ImageView) objArrX10[3];
                super(1, view, gVar);
                this.A = imageView;
                this.B = dlsCkOrderItemsCalloutView;
                this.C = imageView2;
                this.z = -1L;
                imageView.setTag(null);
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX10[0];
                this.x = constraintLayout5;
                constraintLayout5.setTag(null);
                dlsCkOrderItemsCalloutView.setTag(null);
                imageView2.setTag(null);
                K(view);
                t();
                break;
            case 11:
                Object[] objArrX11 = androidx.databinding.z.x(gVar, view, 3, null, null);
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX11[1];
                DlsTextView dlsTextView12 = (DlsTextView) objArrX11[2];
                super(4, view, gVar);
                this.A = appCompatImageView3;
                this.B = dlsTextView12;
                this.z = -1L;
                LinearLayout linearLayout2 = (LinearLayout) objArrX11[0];
                this.C = linearLayout2;
                linearLayout2.setTag(null);
                appCompatImageView3.setTag(null);
                dlsTextView12.setTag(null);
                K(view);
                t();
                break;
            case 12:
                Object[] objArrX12 = androidx.databinding.z.x(gVar, view, 3, null, null);
                CardView cardView = (CardView) objArrX12[2];
                super(0, view, gVar);
                this.A = cardView;
                this.z = -1L;
                cardView.setTag(null);
                CardView cardView2 = (CardView) objArrX12[0];
                this.x = cardView2;
                cardView2.setTag(null);
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX12[1];
                this.C = appCompatImageView4;
                appCompatImageView4.setTag(null);
                K(view);
                t();
                break;
            case 13:
                Object[] objArrX13 = androidx.databinding.z.x(gVar, view, 4, null, null);
                FrameLayout frameLayout = (FrameLayout) objArrX13[2];
                LinearLayout linearLayout3 = (LinearLayout) objArrX13[1];
                DlsTextView dlsTextView13 = (DlsTextView) objArrX13[3];
                MaterialCardView materialCardView = (MaterialCardView) objArrX13[0];
                super(4, view, gVar);
                this.A = frameLayout;
                this.B = linearLayout3;
                this.x = dlsTextView13;
                this.C = materialCardView;
                this.z = -1L;
                frameLayout.setTag(null);
                linearLayout3.setTag(null);
                dlsTextView13.setTag(null);
                materialCardView.setTag(null);
                K(view);
                t();
                break;
            case 14:
                Object[] objArrX14 = androidx.databinding.z.x(gVar, view, 5, null, null);
                View view4 = (View) objArrX14[3];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX14[2];
                DlsTextView dlsTextView15 = (DlsTextView) objArrX14[1];
                super(3, view, gVar);
                this.C = view4;
                this.A = dlsTextView14;
                this.B = dlsTextView15;
                this.z = -1L;
                ((ConstraintLayout) objArrX14[0]).setTag(null);
                View view5 = (View) objArrX14[4];
                this.y = view5;
                view5.setTag(null);
                view4.setTag(null);
                dlsTextView14.setTag(null);
                dlsTextView15.setTag(null);
                K(view);
                t();
                break;
            case 15:
                Object[] objArrX15 = androidx.databinding.z.x(gVar, view, 4, null, null);
                DlsTextView dlsTextView16 = (DlsTextView) objArrX15[3];
                DlsTextView dlsTextView17 = (DlsTextView) objArrX15[2];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX15[0];
                LogoChicletCard logoChicletCard = (LogoChicletCard) objArrX15[1];
                super(0, view, gVar);
                this.A = dlsTextView16;
                this.B = dlsTextView17;
                this.x = constraintLayout6;
                this.C = logoChicletCard;
                this.z = -1L;
                dlsTextView16.setTag(null);
                dlsTextView17.setTag(null);
                constraintLayout6.setTag(null);
                logoChicletCard.setTag(null);
                K(view);
                t();
                break;
            case 16:
                Object[] objArrX16 = androidx.databinding.z.x(gVar, view, 4, null, null);
                AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX16[1];
                DlsTextView dlsTextView18 = (DlsTextView) objArrX16[2];
                DlsTextView dlsTextView19 = (DlsTextView) objArrX16[3];
                super(0, view, gVar);
                this.A = appCompatImageView5;
                this.B = dlsTextView18;
                this.x = dlsTextView19;
                this.z = -1L;
                LinearLayout linearLayout4 = (LinearLayout) objArrX16[0];
                this.y = linearLayout4;
                linearLayout4.setTag(null);
                appCompatImageView5.setTag(null);
                dlsTextView18.setTag(null);
                dlsTextView19.setTag(null);
                K(view);
                t();
                break;
            case 17:
                Object[] objArrX17 = androidx.databinding.z.x(gVar, view, 3, null, null);
                MaterialCardView materialCardView2 = (MaterialCardView) objArrX17[0];
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrX17[1];
                AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrX17[2];
                super(1, view, gVar);
                this.A = materialCardView2;
                this.B = appCompatImageView6;
                this.x = appCompatImageView7;
                this.z = -1L;
                materialCardView2.setTag(null);
                appCompatImageView6.setTag(null);
                appCompatImageView7.setTag(null);
                K(view);
                t();
                break;
            case 18:
                Object[] objArrX18 = androidx.databinding.z.x(gVar, view, 3, null, null);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX18[0];
                DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX18[1];
                DLSLottieAnimationView dLSLottieAnimationView3 = (DLSLottieAnimationView) objArrX18[2];
                super(2, view, gVar);
                this.x = constraintLayout7;
                this.A = dLSLottieAnimationView2;
                this.B = dLSLottieAnimationView3;
                this.z = -1L;
                constraintLayout7.setTag(null);
                dLSLottieAnimationView2.setTag(null);
                dLSLottieAnimationView3.setTag(null);
                K(view);
                t();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Object[] objArrX19 = androidx.databinding.z.x(gVar, view, 4, null, null);
                DlsTextView dlsTextView20 = (DlsTextView) objArrX19[1];
                AppCompatTextView appCompatTextView = (AppCompatTextView) objArrX19[2];
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrX19[3];
                super(0, view, gVar);
                this.A = dlsTextView20;
                this.B = appCompatTextView;
                this.C = appCompatTextView2;
                this.z = -1L;
                dlsTextView20.setTag(null);
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX19[0];
                this.x = constraintLayout8;
                constraintLayout8.setTag(null);
                appCompatTextView.setTag(null);
                appCompatTextView2.setTag(null);
                K(view);
                t();
                break;
            case 20:
                Object[] objArrX20 = androidx.databinding.z.x(gVar, view, 5, null, null);
                DoMenuMastheadView doMenuMastheadView = (DoMenuMastheadView) objArrX20[1];
                LinearLayout linearLayout5 = (LinearLayout) objArrX20[2];
                super(4, view, gVar);
                this.A = doMenuMastheadView;
                this.B = linearLayout5;
                this.z = -1L;
                doMenuMastheadView.setTag(null);
                ((LinearLayout) objArrX20[0]).setTag(null);
                DlsTextView dlsTextView21 = (DlsTextView) objArrX20[3];
                this.C = dlsTextView21;
                dlsTextView21.setTag(null);
                AppCompatImageButton appCompatImageButton = (AppCompatImageButton) objArrX20[4];
                this.y = appCompatImageButton;
                appCompatImageButton.setTag(null);
                linearLayout5.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX21 = androidx.databinding.z.x(gVar, view, 4, null, null);
                SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX21[3];
                SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX21[2];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrX21[0];
                View view6 = (View) objArrX21[1];
                this.A = swiggyTextView4;
                this.B = swiggyTextView5;
                this.x = constraintLayout9;
                this.C = view6;
                this.z = -1L;
                swiggyTextView4.setTag(null);
                swiggyTextView5.setTag(null);
                constraintLayout9.setTag(null);
                view6.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0151  */
    /* JADX WARN: Code duplicated, block: B:102:0x0156  */
    /* JADX WARN: Code duplicated, block: B:105:0x015f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0162  */
    /* JADX WARN: Code duplicated, block: B:110:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x016d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0170  */
    /* JADX WARN: Code duplicated, block: B:115:0x0178  */
    /* JADX WARN: Code duplicated, block: B:116:0x017f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0189  */
    /* JADX WARN: Code duplicated, block: B:121:0x018c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0195  */
    /* JADX WARN: Code duplicated, block: B:125:0x019c  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[PHI: r2
  0x0077: PHI (r2v31 long) = (r2v0 long), (r2v46 long) binds: [B:19:0x0051, B:32:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x011f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0127  */
    /* JADX WARN: Code duplicated, block: B:90:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:96:0x0147  */
    /* JADX WARN: Code duplicated, block: B:99:0x014f A[DONT_INVERT] */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        TextColor textColor;
        String str;
        Boolean bool;
        TextStyle textStyle;
        ObservableField observableField;
        TextStyle textStyle2;
        TextColor textColor2;
        String str2;
        String str3;
        String str4;
        int i2;
        int i3;
        boolean z;
        int i4;
        String str5;
        String string;
        String string2;
        String string3;
        String str6;
        String str7;
        ObservableField observableField2;
        int i5;
        int i6;
        TextStyle textStyle3;
        boolean z2;
        String string4;
        String string5;
        Boolean bool2;
        TextStyle textStyle4;
        long j8;
        TextColor textColor3;
        ObservableField observableField3;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableInt observableInt;
        ObservableField observableField7;
        ObservableBoolean observableBoolean;
        long j9;
        long j10;
        ObservableField observableField8;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.searchcommons.tabs.k kVar = (in.swiggy.android.searchcommons.tabs.k) this.y;
        if ((8191 & j2) != 0) {
            if ((j2 & 6145) != 0) {
                observableField2 = kVar != null ? kVar.r : null;
                R(0, observableField2);
                str2 = observableField2 != null ? (String) observableField2.e() : null;
            } else {
                observableField2 = null;
                str2 = null;
            }
            long j11 = j2 & 6146;
            j4 = 7168;
            if (j11 == 0) {
                i5 = 0;
            } else {
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.q : null;
                R(1, observableBoolean2);
                boolean z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j11 != 0) {
                    j2 |= z3 ? 65536L : 32768L;
                }
                if (z3) {
                    i5 = 0;
                } else {
                    i5 = 4;
                }
            }
            if ((j2 & 6148) != 0) {
                ObservableInt observableInt2 = kVar != null ? kVar.t : null;
                j5 = 6656;
                R(2, observableInt2);
                if (observableInt2 != null) {
                    i6 = observableInt2.b;
                }
                if ((j2 & 6152) == 0) {
                    textStyle3 = null;
                } else {
                    if (kVar != null) {
                        observableField8 = kVar.f63558j;
                    } else {
                        observableField8 = null;
                    }
                    R(3, observableField8);
                    if (observableField8 != null) {
                        textStyle3 = (TextStyle) observableField8.e();
                    } else {
                        textStyle3 = null;
                    }
                }
                if ((j2 & 6161) != 0) {
                    if (kVar != null) {
                        observableBoolean = kVar.q;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                    } else {
                        z2 = false;
                    }
                    if ((j2 & 6160) != 0) {
                        if (z2) {
                            j10 = 1064960;
                        } else {
                            j10 = 532480;
                        }
                        j2 |= j10;
                    }
                    if ((j2 & 6161) != 0) {
                        if (z2) {
                            j9 = 4456448;
                        } else {
                            j9 = 2228224;
                        }
                        j2 |= j9;
                    }
                    if ((j2 & 6160) != 0) {
                        if (z2) {
                            string4 = null;
                            j6 = 6400;
                        } else {
                            j6 = 6400;
                            string4 = ((DlsTextView) this.B).getResources().getString(in.swiggy.android.searchcommons.l.action_select_content_description);
                        }
                        if (z2) {
                            string5 = null;
                            j7 = 6272;
                        } else {
                            j7 = 6272;
                            string5 = ((DlsTextView) this.A).getResources().getString(in.swiggy.android.searchcommons.l.action_select_content_description);
                        }
                    } else {
                        j6 = 6400;
                        j7 = 6272;
                    }
                    if ((j2 & 6176) == 0) {
                        textColor2 = null;
                    } else {
                        if (kVar != null) {
                            observableField7 = kVar.f63557i;
                        } else {
                            observableField7 = null;
                        }
                        R(5, observableField7);
                        if (observableField7 != null) {
                            textColor2 = (TextColor) observableField7.e();
                        } else {
                            textColor2 = null;
                        }
                    }
                    if ((j2 & 6208) != 0) {
                        if (kVar != null) {
                            observableInt = kVar.s;
                        } else {
                            observableInt = null;
                        }
                        j3 = 6208;
                        R(6, observableInt);
                        if (observableInt != null) {
                            i4 = observableInt.b;
                        }
                        if ((j2 & j7) == 0) {
                            bool2 = null;
                        } else {
                            if (kVar != null) {
                                observableField6 = kVar.f63560l;
                            } else {
                                observableField6 = null;
                            }
                            R(7, observableField6);
                            if (observableField6 != null) {
                                bool2 = (Boolean) observableField6.e();
                            } else {
                                bool2 = null;
                            }
                        }
                        if ((j2 & j6) == 0) {
                            textStyle4 = null;
                        } else {
                            if (kVar != null) {
                                observableField5 = kVar.n;
                            } else {
                                observableField5 = null;
                            }
                            R(8, observableField5);
                            if (observableField5 != null) {
                                textStyle4 = (TextStyle) observableField5.e();
                            } else {
                                textStyle4 = null;
                            }
                        }
                        if ((j2 & j5) != 0) {
                            if (kVar != null) {
                                observableField4 = kVar.f63561m;
                            } else {
                                observableField4 = null;
                            }
                            j8 = j2;
                            R(9, observableField4);
                            if (observableField4 != null) {
                                textColor3 = (TextColor) observableField4.e();
                            }
                            if ((j8 & 7168) == 0) {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle4;
                                str = null;
                            } else {
                                if (kVar != null) {
                                    observableField3 = kVar.f63559k;
                                } else {
                                    observableField3 = null;
                                }
                                R(10, observableField3);
                                if (observableField3 != null) {
                                    str4 = string5;
                                    z = z2;
                                    i3 = i6;
                                    observableField = observableField2;
                                    bool = bool2;
                                    textColor = textColor3;
                                    TextStyle textStyle5 = textStyle4;
                                    str = (String) observableField3.e();
                                    j2 = j8;
                                    str3 = string4;
                                    textStyle2 = textStyle3;
                                    i2 = i5;
                                    textStyle = textStyle5;
                                } else {
                                    str4 = string5;
                                    z = z2;
                                    i3 = i6;
                                    observableField = observableField2;
                                    bool = bool2;
                                    textColor = textColor3;
                                    j2 = j8;
                                    str3 = string4;
                                    textStyle2 = textStyle3;
                                    i2 = i5;
                                    textStyle = textStyle4;
                                    str = null;
                                }
                            }
                        } else {
                            j8 = j2;
                        }
                        textColor3 = null;
                        if ((j8 & 7168) == 0) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField3 = kVar.f63559k;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                TextStyle textStyle6 = textStyle4;
                                str = (String) observableField3.e();
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle6;
                            } else {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle4;
                                str = null;
                            }
                        }
                    } else {
                        j3 = 6208;
                    }
                    i4 = 0;
                    if ((j2 & j7) == 0) {
                        bool2 = null;
                    } else {
                        if (kVar != null) {
                            observableField6 = kVar.f63560l;
                        } else {
                            observableField6 = null;
                        }
                        R(7, observableField6);
                        if (observableField6 != null) {
                            bool2 = (Boolean) observableField6.e();
                        } else {
                            bool2 = null;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        textStyle4 = null;
                    } else {
                        if (kVar != null) {
                            observableField5 = kVar.n;
                        } else {
                            observableField5 = null;
                        }
                        R(8, observableField5);
                        if (observableField5 != null) {
                            textStyle4 = (TextStyle) observableField5.e();
                        } else {
                            textStyle4 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.f63561m;
                        } else {
                            observableField4 = null;
                        }
                        j8 = j2;
                        R(9, observableField4);
                        if (observableField4 != null) {
                            textColor3 = (TextColor) observableField4.e();
                        }
                        if ((j8 & 7168) == 0) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField3 = kVar.f63559k;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                TextStyle textStyle7 = textStyle4;
                                str = (String) observableField3.e();
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle7;
                            } else {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle4;
                                str = null;
                            }
                        }
                    } else {
                        j8 = j2;
                    }
                    textColor3 = null;
                    if ((j8 & 7168) == 0) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField3 = kVar.f63559k;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            TextStyle textStyle8 = textStyle4;
                            str = (String) observableField3.e();
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle8;
                        } else {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        }
                    }
                } else {
                    j6 = 6400;
                    j7 = 6272;
                    z2 = false;
                }
                string4 = null;
                string5 = null;
                if ((j2 & 6176) == 0) {
                    textColor2 = null;
                } else {
                    if (kVar != null) {
                        observableField7 = kVar.f63557i;
                    } else {
                        observableField7 = null;
                    }
                    R(5, observableField7);
                    if (observableField7 != null) {
                        textColor2 = (TextColor) observableField7.e();
                    } else {
                        textColor2 = null;
                    }
                }
                if ((j2 & 6208) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.s;
                    } else {
                        observableInt = null;
                    }
                    j3 = 6208;
                    R(6, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    }
                    if ((j2 & j7) == 0) {
                        bool2 = null;
                    } else {
                        if (kVar != null) {
                            observableField6 = kVar.f63560l;
                        } else {
                            observableField6 = null;
                        }
                        R(7, observableField6);
                        if (observableField6 != null) {
                            bool2 = (Boolean) observableField6.e();
                        } else {
                            bool2 = null;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        textStyle4 = null;
                    } else {
                        if (kVar != null) {
                            observableField5 = kVar.n;
                        } else {
                            observableField5 = null;
                        }
                        R(8, observableField5);
                        if (observableField5 != null) {
                            textStyle4 = (TextStyle) observableField5.e();
                        } else {
                            textStyle4 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.f63561m;
                        } else {
                            observableField4 = null;
                        }
                        j8 = j2;
                        R(9, observableField4);
                        if (observableField4 != null) {
                            textColor3 = (TextColor) observableField4.e();
                        }
                        if ((j8 & 7168) == 0) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField3 = kVar.f63559k;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                TextStyle textStyle9 = textStyle4;
                                str = (String) observableField3.e();
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle9;
                            } else {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle4;
                                str = null;
                            }
                        }
                    } else {
                        j8 = j2;
                    }
                    textColor3 = null;
                    if ((j8 & 7168) == 0) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField3 = kVar.f63559k;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            TextStyle textStyle10 = textStyle4;
                            str = (String) observableField3.e();
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle10;
                        } else {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        }
                    }
                } else {
                    j3 = 6208;
                }
                i4 = 0;
                if ((j2 & j7) == 0) {
                    bool2 = null;
                } else {
                    if (kVar != null) {
                        observableField6 = kVar.f63560l;
                    } else {
                        observableField6 = null;
                    }
                    R(7, observableField6);
                    if (observableField6 != null) {
                        bool2 = (Boolean) observableField6.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & j6) == 0) {
                    textStyle4 = null;
                } else {
                    if (kVar != null) {
                        observableField5 = kVar.n;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        textStyle4 = (TextStyle) observableField5.e();
                    } else {
                        textStyle4 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.f63561m;
                    } else {
                        observableField4 = null;
                    }
                    j8 = j2;
                    R(9, observableField4);
                    if (observableField4 != null) {
                        textColor3 = (TextColor) observableField4.e();
                    }
                    if ((j8 & 7168) == 0) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField3 = kVar.f63559k;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            TextStyle textStyle11 = textStyle4;
                            str = (String) observableField3.e();
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle11;
                        } else {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        }
                    }
                } else {
                    j8 = j2;
                }
                textColor3 = null;
                if ((j8 & 7168) == 0) {
                    str4 = string5;
                    z = z2;
                    i3 = i6;
                    observableField = observableField2;
                    bool = bool2;
                    textColor = textColor3;
                    j2 = j8;
                    str3 = string4;
                    textStyle2 = textStyle3;
                    i2 = i5;
                    textStyle = textStyle4;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField3 = kVar.f63559k;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        TextStyle textStyle12 = textStyle4;
                        str = (String) observableField3.e();
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle12;
                    } else {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    }
                }
            } else {
                j5 = 6656;
            }
            i6 = 0;
            if ((j2 & 6152) == 0) {
                textStyle3 = null;
            } else {
                if (kVar != null) {
                    observableField8 = kVar.f63558j;
                } else {
                    observableField8 = null;
                }
                R(3, observableField8);
                if (observableField8 != null) {
                    textStyle3 = (TextStyle) observableField8.e();
                } else {
                    textStyle3 = null;
                }
            }
            if ((j2 & 6161) != 0) {
                if (kVar != null) {
                    observableBoolean = kVar.q;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
                if ((j2 & 6160) != 0) {
                    if (z2) {
                        j10 = 1064960;
                    } else {
                        j10 = 532480;
                    }
                    j2 |= j10;
                }
                if ((j2 & 6161) != 0) {
                    if (z2) {
                        j9 = 4456448;
                    } else {
                        j9 = 2228224;
                    }
                    j2 |= j9;
                }
                if ((j2 & 6160) != 0) {
                    if (z2) {
                        string4 = null;
                        j6 = 6400;
                    } else {
                        j6 = 6400;
                        string4 = ((DlsTextView) this.B).getResources().getString(in.swiggy.android.searchcommons.l.action_select_content_description);
                    }
                    if (z2) {
                        string5 = null;
                        j7 = 6272;
                    } else {
                        j7 = 6272;
                        string5 = ((DlsTextView) this.A).getResources().getString(in.swiggy.android.searchcommons.l.action_select_content_description);
                    }
                } else {
                    j6 = 6400;
                    j7 = 6272;
                }
                if ((j2 & 6176) == 0) {
                    textColor2 = null;
                } else {
                    if (kVar != null) {
                        observableField7 = kVar.f63557i;
                    } else {
                        observableField7 = null;
                    }
                    R(5, observableField7);
                    if (observableField7 != null) {
                        textColor2 = (TextColor) observableField7.e();
                    } else {
                        textColor2 = null;
                    }
                }
                if ((j2 & 6208) != 0) {
                    if (kVar != null) {
                        observableInt = kVar.s;
                    } else {
                        observableInt = null;
                    }
                    j3 = 6208;
                    R(6, observableInt);
                    if (observableInt != null) {
                        i4 = observableInt.b;
                    }
                    if ((j2 & j7) == 0) {
                        bool2 = null;
                    } else {
                        if (kVar != null) {
                            observableField6 = kVar.f63560l;
                        } else {
                            observableField6 = null;
                        }
                        R(7, observableField6);
                        if (observableField6 != null) {
                            bool2 = (Boolean) observableField6.e();
                        } else {
                            bool2 = null;
                        }
                    }
                    if ((j2 & j6) == 0) {
                        textStyle4 = null;
                    } else {
                        if (kVar != null) {
                            observableField5 = kVar.n;
                        } else {
                            observableField5 = null;
                        }
                        R(8, observableField5);
                        if (observableField5 != null) {
                            textStyle4 = (TextStyle) observableField5.e();
                        } else {
                            textStyle4 = null;
                        }
                    }
                    if ((j2 & j5) != 0) {
                        if (kVar != null) {
                            observableField4 = kVar.f63561m;
                        } else {
                            observableField4 = null;
                        }
                        j8 = j2;
                        R(9, observableField4);
                        if (observableField4 != null) {
                            textColor3 = (TextColor) observableField4.e();
                        }
                        if ((j8 & 7168) == 0) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        } else {
                            if (kVar != null) {
                                observableField3 = kVar.f63559k;
                            } else {
                                observableField3 = null;
                            }
                            R(10, observableField3);
                            if (observableField3 != null) {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                TextStyle textStyle13 = textStyle4;
                                str = (String) observableField3.e();
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle13;
                            } else {
                                str4 = string5;
                                z = z2;
                                i3 = i6;
                                observableField = observableField2;
                                bool = bool2;
                                textColor = textColor3;
                                j2 = j8;
                                str3 = string4;
                                textStyle2 = textStyle3;
                                i2 = i5;
                                textStyle = textStyle4;
                                str = null;
                            }
                        }
                    } else {
                        j8 = j2;
                    }
                    textColor3 = null;
                    if ((j8 & 7168) == 0) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField3 = kVar.f63559k;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            TextStyle textStyle14 = textStyle4;
                            str = (String) observableField3.e();
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle14;
                        } else {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        }
                    }
                } else {
                    j3 = 6208;
                }
                i4 = 0;
                if ((j2 & j7) == 0) {
                    bool2 = null;
                } else {
                    if (kVar != null) {
                        observableField6 = kVar.f63560l;
                    } else {
                        observableField6 = null;
                    }
                    R(7, observableField6);
                    if (observableField6 != null) {
                        bool2 = (Boolean) observableField6.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & j6) == 0) {
                    textStyle4 = null;
                } else {
                    if (kVar != null) {
                        observableField5 = kVar.n;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        textStyle4 = (TextStyle) observableField5.e();
                    } else {
                        textStyle4 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.f63561m;
                    } else {
                        observableField4 = null;
                    }
                    j8 = j2;
                    R(9, observableField4);
                    if (observableField4 != null) {
                        textColor3 = (TextColor) observableField4.e();
                    }
                    if ((j8 & 7168) == 0) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField3 = kVar.f63559k;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            TextStyle textStyle15 = textStyle4;
                            str = (String) observableField3.e();
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle15;
                        } else {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        }
                    }
                } else {
                    j8 = j2;
                }
                textColor3 = null;
                if ((j8 & 7168) == 0) {
                    str4 = string5;
                    z = z2;
                    i3 = i6;
                    observableField = observableField2;
                    bool = bool2;
                    textColor = textColor3;
                    j2 = j8;
                    str3 = string4;
                    textStyle2 = textStyle3;
                    i2 = i5;
                    textStyle = textStyle4;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField3 = kVar.f63559k;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        TextStyle textStyle16 = textStyle4;
                        str = (String) observableField3.e();
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle16;
                    } else {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    }
                }
            } else {
                j6 = 6400;
                j7 = 6272;
                z2 = false;
            }
            string4 = null;
            string5 = null;
            if ((j2 & 6176) == 0) {
                textColor2 = null;
            } else {
                if (kVar != null) {
                    observableField7 = kVar.f63557i;
                } else {
                    observableField7 = null;
                }
                R(5, observableField7);
                if (observableField7 != null) {
                    textColor2 = (TextColor) observableField7.e();
                } else {
                    textColor2 = null;
                }
            }
            if ((j2 & 6208) != 0) {
                if (kVar != null) {
                    observableInt = kVar.s;
                } else {
                    observableInt = null;
                }
                j3 = 6208;
                R(6, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                }
                if ((j2 & j7) == 0) {
                    bool2 = null;
                } else {
                    if (kVar != null) {
                        observableField6 = kVar.f63560l;
                    } else {
                        observableField6 = null;
                    }
                    R(7, observableField6);
                    if (observableField6 != null) {
                        bool2 = (Boolean) observableField6.e();
                    } else {
                        bool2 = null;
                    }
                }
                if ((j2 & j6) == 0) {
                    textStyle4 = null;
                } else {
                    if (kVar != null) {
                        observableField5 = kVar.n;
                    } else {
                        observableField5 = null;
                    }
                    R(8, observableField5);
                    if (observableField5 != null) {
                        textStyle4 = (TextStyle) observableField5.e();
                    } else {
                        textStyle4 = null;
                    }
                }
                if ((j2 & j5) != 0) {
                    if (kVar != null) {
                        observableField4 = kVar.f63561m;
                    } else {
                        observableField4 = null;
                    }
                    j8 = j2;
                    R(9, observableField4);
                    if (observableField4 != null) {
                        textColor3 = (TextColor) observableField4.e();
                    }
                    if ((j8 & 7168) == 0) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    } else {
                        if (kVar != null) {
                            observableField3 = kVar.f63559k;
                        } else {
                            observableField3 = null;
                        }
                        R(10, observableField3);
                        if (observableField3 != null) {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            TextStyle textStyle17 = textStyle4;
                            str = (String) observableField3.e();
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle17;
                        } else {
                            str4 = string5;
                            z = z2;
                            i3 = i6;
                            observableField = observableField2;
                            bool = bool2;
                            textColor = textColor3;
                            j2 = j8;
                            str3 = string4;
                            textStyle2 = textStyle3;
                            i2 = i5;
                            textStyle = textStyle4;
                            str = null;
                        }
                    }
                } else {
                    j8 = j2;
                }
                textColor3 = null;
                if ((j8 & 7168) == 0) {
                    str4 = string5;
                    z = z2;
                    i3 = i6;
                    observableField = observableField2;
                    bool = bool2;
                    textColor = textColor3;
                    j2 = j8;
                    str3 = string4;
                    textStyle2 = textStyle3;
                    i2 = i5;
                    textStyle = textStyle4;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField3 = kVar.f63559k;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        TextStyle textStyle18 = textStyle4;
                        str = (String) observableField3.e();
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle18;
                    } else {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    }
                }
            } else {
                j3 = 6208;
            }
            i4 = 0;
            if ((j2 & j7) == 0) {
                bool2 = null;
            } else {
                if (kVar != null) {
                    observableField6 = kVar.f63560l;
                } else {
                    observableField6 = null;
                }
                R(7, observableField6);
                if (observableField6 != null) {
                    bool2 = (Boolean) observableField6.e();
                } else {
                    bool2 = null;
                }
            }
            if ((j2 & j6) == 0) {
                textStyle4 = null;
            } else {
                if (kVar != null) {
                    observableField5 = kVar.n;
                } else {
                    observableField5 = null;
                }
                R(8, observableField5);
                if (observableField5 != null) {
                    textStyle4 = (TextStyle) observableField5.e();
                } else {
                    textStyle4 = null;
                }
            }
            if ((j2 & j5) != 0) {
                if (kVar != null) {
                    observableField4 = kVar.f63561m;
                } else {
                    observableField4 = null;
                }
                j8 = j2;
                R(9, observableField4);
                if (observableField4 != null) {
                    textColor3 = (TextColor) observableField4.e();
                }
                if ((j8 & 7168) == 0) {
                    str4 = string5;
                    z = z2;
                    i3 = i6;
                    observableField = observableField2;
                    bool = bool2;
                    textColor = textColor3;
                    j2 = j8;
                    str3 = string4;
                    textStyle2 = textStyle3;
                    i2 = i5;
                    textStyle = textStyle4;
                    str = null;
                } else {
                    if (kVar != null) {
                        observableField3 = kVar.f63559k;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        TextStyle textStyle19 = textStyle4;
                        str = (String) observableField3.e();
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle19;
                    } else {
                        str4 = string5;
                        z = z2;
                        i3 = i6;
                        observableField = observableField2;
                        bool = bool2;
                        textColor = textColor3;
                        j2 = j8;
                        str3 = string4;
                        textStyle2 = textStyle3;
                        i2 = i5;
                        textStyle = textStyle4;
                        str = null;
                    }
                }
            } else {
                j8 = j2;
            }
            textColor3 = null;
            if ((j8 & 7168) == 0) {
                str4 = string5;
                z = z2;
                i3 = i6;
                observableField = observableField2;
                bool = bool2;
                textColor = textColor3;
                j2 = j8;
                str3 = string4;
                textStyle2 = textStyle3;
                i2 = i5;
                textStyle = textStyle4;
                str = null;
            } else {
                if (kVar != null) {
                    observableField3 = kVar.f63559k;
                } else {
                    observableField3 = null;
                }
                R(10, observableField3);
                if (observableField3 != null) {
                    str4 = string5;
                    z = z2;
                    i3 = i6;
                    observableField = observableField2;
                    bool = bool2;
                    textColor = textColor3;
                    TextStyle textStyle110 = textStyle4;
                    str = (String) observableField3.e();
                    j2 = j8;
                    str3 = string4;
                    textStyle2 = textStyle3;
                    i2 = i5;
                    textStyle = textStyle110;
                } else {
                    str4 = string5;
                    z = z2;
                    i3 = i6;
                    observableField = observableField2;
                    bool = bool2;
                    textColor = textColor3;
                    j2 = j8;
                    str3 = string4;
                    textStyle2 = textStyle3;
                    i2 = i5;
                    textStyle = textStyle4;
                    str = null;
                }
            }
        } else {
            j3 = 6208;
            j4 = 7168;
            j5 = 6656;
            j6 = 6400;
            j7 = 6272;
            textColor = null;
            str = null;
            bool = null;
            textStyle = null;
            observableField = null;
            textStyle2 = null;
            textColor2 = null;
            str2 = null;
            str3 = null;
            str4 = null;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
        }
        if ((j2 & 6684672) != 0) {
            if (kVar != null) {
                observableField = kVar.r;
            }
            R(0, observableField);
            if (observableField != null) {
                str2 = (String) observableField.e();
            }
            String string6 = (j2 & 131072) != 0 ? ((DlsTextView) this.A).getResources().getString(in.swiggy.android.searchcommons.l.search_filter, str2) : null;
            string2 = (j2 & 2097152) != 0 ? ((DlsTextView) this.B).getResources().getString(in.swiggy.android.searchcommons.l.search_filter, str2) : null;
            string3 = (j2 & 262144) != 0 ? ((DlsTextView) this.A).getResources().getString(in.swiggy.android.searchcommons.l.search_showing_result_by_category, str2) : null;
            string = (j2 & 4194304) != 0 ? ((DlsTextView) this.B).getResources().getString(in.swiggy.android.searchcommons.l.search_showing_result_by_category, str2) : null;
            str6 = str2;
            str5 = string6;
        } else {
            str5 = null;
            string = null;
            string2 = null;
            string3 = null;
            str6 = str2;
        }
        long j12 = j2 & 6161;
        if (j12 != 0) {
            String str8 = z ? string3 : str5;
            if (!z) {
                string = string2;
            }
            str7 = str8;
        } else {
            str7 = null;
            string = null;
        }
        if ((j2 & 6176) != 0) {
            com.facebook.appevents.c.a0((View) this.C, textColor2);
            com.facebook.appevents.c.e0((DlsTextView) this.B, textColor2);
        }
        if ((j2 & 6146) != 0) {
            kotlin.jvm.internal.m.d((View) this.C, i2);
        }
        if ((j2 & j3) != 0) {
            float f2 = i4;
            in.swiggy.android.network.interceptors.v.E((DlsTextView) this.A, f2);
            in.swiggy.android.network.interceptors.v.B((DlsTextView) this.A, f2);
            in.swiggy.android.network.interceptors.v.E((DlsTextView) this.B, f2);
            in.swiggy.android.network.interceptors.v.B((DlsTextView) this.B, f2);
        }
        if (j12 != 0 && androidx.databinding.z.p >= 4) {
            ((DlsTextView) this.A).setContentDescription(str7);
            ((DlsTextView) this.B).setContentDescription(string);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
        }
        if ((j2 & j7) != 0) {
            kotlin.jvm.internal.m.e((DlsTextView) this.A, bool);
        }
        if ((j2 & 6160) != 0) {
            com.facebook.appevents.c.Q((DlsTextView) this.A, z);
            com.facebook.appevents.c.W((DlsTextView) this.A, str4, null, null, null, null);
            com.facebook.appevents.c.Q((DlsTextView) this.B, z);
            com.facebook.appevents.c.W((DlsTextView) this.B, str3, null, null, null, null);
        }
        if ((j2 & j6) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.o((DlsTextView) this.A, textStyle);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.e0((DlsTextView) this.A, textColor);
        }
        if ((j2 & 6145) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.B, str6);
        }
        if ((j2 & 6152) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.o((DlsTextView) this.B, textStyle2);
        }
        if ((j2 & 6148) != 0) {
            kotlin.jvm.internal.m.f0((LinearLayout) this.x, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a0() {
        long j2;
        long j3;
        in.swiggy.dls.componentkit.orderitemscallout.d dVar;
        boolean z;
        int iQ;
        int iQ2;
        int iQ3;
        int i2;
        int iQ4;
        in.swiggy.android.track.v4.viewmodels.widgetvm.d dVar2;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.k kVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.k) this.y;
        long j4 = 7;
        long j5 = j2 & 7;
        long j6 = 6;
        float fQ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Object obj = null;
        if (j5 != 0) {
            long j7 = j2 & 6;
            if (j7 != 0) {
                if (kVar != null) {
                    if (!kVar.f67728d.f66560i) {
                        fQ = com.google.android.play.core.appupdate.b.Q(8.0f, ((in.swiggy.android.commons.utils.contextservice.b) kVar.f67731g).f31949a);
                    }
                    in.swiggy.android.track.v4.data.orderitemscallout.model.c cVar = kVar.f67728d;
                    z = cVar.f66560i;
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = kVar.f67731g;
                    Padding padding = cVar.f66558g;
                    iQ = com.google.android.play.core.appupdate.b.Q(padding != null ? padding.getLeft() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a);
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = kVar.f67731g;
                    Padding padding2 = kVar.f67728d.f66558g;
                    iQ2 = com.google.android.play.core.appupdate.b.Q(padding2 != null ? padding2.getRight() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a);
                    in.swiggy.android.commons.utils.contextservice.c cVar4 = kVar.f67731g;
                    Padding padding3 = kVar.f67728d.f66558g;
                    iQ3 = com.google.android.play.core.appupdate.b.Q(padding3 != null ? padding3.getTop() : 8.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a);
                    dVar2 = kVar.f67737m;
                    in.swiggy.android.commons.utils.contextservice.c cVar5 = kVar.f67731g;
                    Padding padding4 = kVar.f67728d.f66558g;
                    iQ4 = com.google.android.play.core.appupdate.b.Q(padding4 != null ? padding4.getBottom() : 8.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar5).f31949a);
                } else {
                    dVar2 = null;
                    z = false;
                    iQ = 0;
                    iQ2 = 0;
                    iQ3 = 0;
                    iQ4 = 0;
                }
                if (j7 != 0) {
                    j2 |= z ? 16L : 8L;
                }
                i2 = z ? 0 : 8;
            } else {
                j3 = 0;
                j4 = 7;
                j6 = 6;
                dVar2 = null;
                z = false;
                iQ = 0;
                iQ2 = 0;
                iQ3 = 0;
                i2 = 0;
                iQ4 = 0;
            }
            ObservableField observableField = kVar != null ? kVar.f67735k : null;
            R(0, observableField);
            dVar = observableField != null ? (in.swiggy.dls.componentkit.orderitemscallout.d) observableField.e() : null;
            obj = dVar2;
        } else {
            j3 = 0;
            j4 = 7;
            j6 = 6;
            dVar = 0;
            z = false;
            iQ = 0;
            iQ2 = 0;
            iQ3 = 0;
            i2 = 0;
            iQ4 = 0;
        }
        if ((j2 & j6) != j3) {
            kotlin.jvm.internal.m.d((ImageView) this.A, i2);
            ConstraintLayout constraintLayout = (ConstraintLayout) this.x;
            constraintLayout.getClass();
            constraintLayout.setBackgroundColor(z ? 0 : -1);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) this.x;
            constraintLayout2.getClass();
            constraintLayout2.addOnLayoutChangeListener(new in.swiggy.android.discovery.fragment.j(2, obj, constraintLayout2));
            kotlin.jvm.internal.m.i0((DlsCkOrderItemsCalloutView) this.B, iQ);
            kotlin.jvm.internal.m.f0((DlsCkOrderItemsCalloutView) this.B, iQ2);
            kotlin.jvm.internal.m.j0((DlsCkOrderItemsCalloutView) this.B, iQ3);
            kotlin.jvm.internal.m.e0((DlsCkOrderItemsCalloutView) this.B, iQ4);
            kotlin.jvm.internal.m.d((ImageView) this.C, i2);
            if (androidx.databinding.z.p >= 21) {
                ((DlsCkOrderItemsCalloutView) this.B).setElevation(fQ);
            }
        }
        if ((j2 & j4) != j3) {
            ((DlsCkOrderItemsCalloutView) this.B).setDataModel(dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    private final void c0() {
        long j2;
        long j3;
        long j4;
        long j5;
        String str;
        String str2;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        TextStyleV2 textStyleV2;
        Drawable drawable;
        int i2;
        int i3;
        int i4;
        int i5;
        String str3;
        in.swiggy.android.splash_revamped.databinding.c cVar2;
        long j6;
        String str4;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        boolean z;
        long j7;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.clustercard.itemwidget.tab.d dVar = (in.swiggy.android.widget.clustercard.itemwidget.tab.d) this.x;
        if ((63 & j2) != 0) {
            if ((j2 & 48) == 0 || dVar == null) {
                j4 = 56;
                i5 = 0;
                str3 = null;
                cVar2 = null;
            } else {
                str3 = dVar.f69403j;
                j4 = 56;
                cVar2 = (in.swiggy.android.splash_revamped.databinding.c) this.y;
                if (cVar2 == null) {
                    cVar2 = new in.swiggy.android.splash_revamped.databinding.c(13);
                    this.y = cVar2;
                }
                cVar2.b = dVar;
                i5 = dVar.f69399f;
            }
            if ((j2 & 49) != 0) {
                j5 = 52;
                ObservableField observableField3 = dVar != null ? dVar.o : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    textStyleV2 = (TextStyleV2) observableField3.e();
                }
                j6 = j2 & 50;
                if (j6 != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f69406m;
                    } else {
                        observableField2 = null;
                    }
                    j3 = 50;
                    R(1, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.e();
                    } else {
                        str4 = null;
                    }
                    z = str4 != null;
                    if (j6 != 0) {
                        if (z) {
                            j7 = 128;
                        } else {
                            j7 = 64;
                        }
                        j2 |= j7;
                    }
                    if (z) {
                        i4 = 8;
                    }
                    if ((j2 & j5) == 0) {
                        drawable = null;
                    } else {
                        if (dVar != null) {
                            observableField = dVar.f69405l;
                        } else {
                            observableField = null;
                        }
                        R(2, observableField);
                        if (observableField != null) {
                            drawable = (Drawable) observableField.e();
                        } else {
                            drawable = null;
                        }
                    }
                    if ((j2 & j4) == 0) {
                        str = str4;
                        i2 = i5;
                        cVar = cVar2;
                        str2 = str3;
                        i3 = 0;
                    } else {
                        if (dVar != null) {
                            observableInt = dVar.n;
                        } else {
                            observableInt = null;
                        }
                        R(3, observableInt);
                        if (observableInt != null) {
                            String str5 = str3;
                            i3 = observableInt.b;
                            str = str4;
                            i2 = i5;
                            cVar = cVar2;
                            str2 = str5;
                        } else {
                            str = str4;
                            i2 = i5;
                            cVar = cVar2;
                            str2 = str3;
                            i3 = 0;
                        }
                    }
                } else {
                    j3 = 50;
                    str4 = null;
                }
                i4 = 0;
                if ((j2 & j5) == 0) {
                    drawable = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.f69405l;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        drawable = (Drawable) observableField.e();
                    } else {
                        drawable = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    str = str4;
                    i2 = i5;
                    cVar = cVar2;
                    str2 = str3;
                    i3 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.n;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        String str6 = str3;
                        i3 = observableInt.b;
                        str = str4;
                        i2 = i5;
                        cVar = cVar2;
                        str2 = str6;
                    } else {
                        str = str4;
                        i2 = i5;
                        cVar = cVar2;
                        str2 = str3;
                        i3 = 0;
                    }
                }
            } else {
                j5 = 52;
            }
            textStyleV2 = null;
            j6 = j2 & 50;
            if (j6 != 0) {
                if (dVar != null) {
                    observableField2 = dVar.f69406m;
                } else {
                    observableField2 = null;
                }
                j3 = 50;
                R(1, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.e();
                } else {
                    str4 = null;
                }
                if (str4 != null) {
                }
                if (j6 != 0) {
                    if (z) {
                        j7 = 128;
                    } else {
                        j7 = 64;
                    }
                    j2 |= j7;
                }
                if (z) {
                    i4 = 8;
                }
                if ((j2 & j5) == 0) {
                    drawable = null;
                } else {
                    if (dVar != null) {
                        observableField = dVar.f69405l;
                    } else {
                        observableField = null;
                    }
                    R(2, observableField);
                    if (observableField != null) {
                        drawable = (Drawable) observableField.e();
                    } else {
                        drawable = null;
                    }
                }
                if ((j2 & j4) == 0) {
                    str = str4;
                    i2 = i5;
                    cVar = cVar2;
                    str2 = str3;
                    i3 = 0;
                } else {
                    if (dVar != null) {
                        observableInt = dVar.n;
                    } else {
                        observableInt = null;
                    }
                    R(3, observableInt);
                    if (observableInt != null) {
                        String str7 = str3;
                        i3 = observableInt.b;
                        str = str4;
                        i2 = i5;
                        cVar = cVar2;
                        str2 = str7;
                    } else {
                        str = str4;
                        i2 = i5;
                        cVar = cVar2;
                        str2 = str3;
                        i3 = 0;
                    }
                }
            } else {
                j3 = 50;
                str4 = null;
            }
            i4 = 0;
            if ((j2 & j5) == 0) {
                drawable = null;
            } else {
                if (dVar != null) {
                    observableField = dVar.f69405l;
                } else {
                    observableField = null;
                }
                R(2, observableField);
                if (observableField != null) {
                    drawable = (Drawable) observableField.e();
                } else {
                    drawable = null;
                }
            }
            if ((j2 & j4) == 0) {
                str = str4;
                i2 = i5;
                cVar = cVar2;
                str2 = str3;
                i3 = 0;
            } else {
                if (dVar != null) {
                    observableInt = dVar.n;
                } else {
                    observableInt = null;
                }
                R(3, observableInt);
                if (observableInt != null) {
                    String str8 = str3;
                    i3 = observableInt.b;
                    str = str4;
                    i2 = i5;
                    cVar = cVar2;
                    str2 = str8;
                } else {
                    str = str4;
                    i2 = i5;
                    cVar = cVar2;
                    str2 = str3;
                    i3 = 0;
                }
            }
        } else {
            j3 = 50;
            j4 = 56;
            j5 = 52;
            str = null;
            str2 = null;
            cVar = null;
            textStyleV2 = null;
            drawable = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        if ((j2 & j5) != 0) {
            ((LinearLayout) this.C).setBackground(drawable);
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0((LinearLayout) this.C, cVar);
            com.facebook.appevents.c.l0((LinearLayout) this.C, i2);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d((AppCompatImageView) this.A, i4);
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.M((AppCompatImageView) this.A, str, null);
        }
        if ((j2 & j4) != 0) {
            ((DlsTextView) this.B).setTextColor(i3);
        }
        if ((j2 & 49) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.p((DlsTextView) this.B, textStyleV2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:52:0x0107  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:66:0x012e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0136  */
    /* JADX WARN: Code duplicated, block: B:71:0x0153  */
    private final void d0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        String string;
        TextStyle textStyle;
        TextColor textColor;
        com.google.android.material.shape.o oVar;
        float bottom;
        float left;
        float left2;
        float top;
        float right;
        float f2;
        float f3;
        float right2;
        int i2;
        float f4;
        int i3;
        float f5;
        float f6;
        long j8;
        in.swiggy.android.listingkit.model.a aVar;
        in.swiggy.android.dls.span.e eVar;
        float f7;
        int i4;
        TextStyle textStyle2;
        in.swiggy.android.dls.span.e eVar2;
        float bottom2;
        float top2;
        float f8;
        ObservableFloat observableFloat;
        ObservableFloat observableFloat2;
        ObservableField observableField;
        boolean z;
        LabelSpacing labelSpacing;
        LabelSpacing labelSpacing2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.item.expandable.cta.a aVar2 = (in.swiggy.android.widget.item.expandable.cta.a) this.y;
        if ((63 & j2) != 0) {
            long j9 = j2 & 48;
            j4 = 56;
            if (j9 != 0) {
                if (aVar2 != null) {
                    labelSpacing = (LabelSpacing) aVar2.f74491k.getF87262a();
                    textStyle2 = aVar2.v;
                    j5 = 52;
                    z = aVar2.n;
                    labelSpacing2 = (LabelSpacing) aVar2.f74493m.getF87262a();
                    j6 = 50;
                    textColor = aVar2.u;
                    eVar2 = (in.swiggy.android.dls.span.e) aVar2.F.getF87262a();
                    j7 = 49;
                    aVar = (in.swiggy.android.listingkit.model.a) aVar2.s.getF87262a();
                } else {
                    j5 = 52;
                    j6 = 50;
                    j7 = 49;
                    z = false;
                    labelSpacing = null;
                    textStyle2 = null;
                    labelSpacing2 = null;
                    textColor = null;
                    eVar2 = null;
                    aVar = null;
                }
                if (j9 != 0) {
                    j2 |= z ? 128L : 64L;
                }
                if (labelSpacing != null) {
                    top = labelSpacing.getTop();
                    left2 = labelSpacing.getLeft();
                    bottom = labelSpacing.getBottom();
                    right = labelSpacing.getRight();
                } else {
                    top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    left2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                i4 = z ? 1 : 8388611;
                if (labelSpacing2 != null) {
                    bottom2 = labelSpacing2.getBottom();
                    left = labelSpacing2.getLeft();
                    top2 = labelSpacing2.getTop();
                    right2 = labelSpacing2.getRight();
                } else {
                    right2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    bottom2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    top2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                string = eVar2 != null ? eVar2.toString() : null;
            } else {
                j5 = 52;
                j6 = 50;
                j7 = 49;
                i4 = 0;
                textStyle2 = null;
                textColor = null;
                eVar2 = null;
                aVar = null;
                string = null;
                top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                right2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                left2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                bottom2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                top2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & j7) != 0) {
                j3 = 48;
                ObservableFloat observableFloat3 = aVar2 != null ? aVar2.P : null;
                R(0, observableFloat3);
                if (observableFloat3 != null) {
                    f4 = observableFloat3.b;
                }
                if ((j2 & j6) != 0) {
                    if (aVar2 != null) {
                        observableField = aVar2.N;
                        i3 = aVar2.o;
                    } else {
                        observableField = null;
                        i3 = 0;
                    }
                    j8 = j2;
                    R(1, observableField);
                    if (observableField != null) {
                        oVar = (com.google.android.material.shape.o) observableField.e();
                    } else {
                        oVar = null;
                    }
                } else {
                    j8 = j2;
                    oVar = null;
                    i3 = 0;
                }
                if ((j8 & j5) == 0) {
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    if (aVar2 != null) {
                        observableFloat2 = aVar2.O;
                    } else {
                        observableFloat2 = null;
                    }
                    R(2, observableFloat2);
                    if (observableFloat2 != null) {
                        f8 = observableFloat2.b;
                    } else {
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                }
                if ((j8 & 56) == 0) {
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    if (aVar2 != null) {
                        observableFloat = aVar2.Q;
                    } else {
                        observableFloat = null;
                    }
                    R(3, observableFloat);
                    if (observableFloat != null) {
                        f6 = observableFloat.b;
                    } else {
                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                }
                i2 = i4;
                f3 = bottom2;
                f5 = f8;
                eVar = eVar2;
                textStyle = textStyle2;
                f2 = top2;
            } else {
                j3 = 48;
            }
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if ((j2 & j6) != 0) {
                if (aVar2 != null) {
                    observableField = aVar2.N;
                    i3 = aVar2.o;
                } else {
                    observableField = null;
                    i3 = 0;
                }
                j8 = j2;
                R(1, observableField);
                if (observableField != null) {
                    oVar = (com.google.android.material.shape.o) observableField.e();
                } else {
                    oVar = null;
                }
            } else {
                j8 = j2;
                oVar = null;
                i3 = 0;
            }
            if ((j8 & j5) == 0) {
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (aVar2 != null) {
                    observableFloat2 = aVar2.O;
                } else {
                    observableFloat2 = null;
                }
                R(2, observableFloat2);
                if (observableFloat2 != null) {
                    f8 = observableFloat2.b;
                } else {
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            if ((j8 & 56) == 0) {
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (aVar2 != null) {
                    observableFloat = aVar2.Q;
                } else {
                    observableFloat = null;
                }
                R(3, observableFloat);
                if (observableFloat != null) {
                    f6 = observableFloat.b;
                } else {
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            i2 = i4;
            f3 = bottom2;
            f5 = f8;
            eVar = eVar2;
            textStyle = textStyle2;
            f2 = top2;
        } else {
            j3 = 48;
            j4 = 56;
            j5 = 52;
            j6 = 50;
            j7 = 49;
            string = null;
            textStyle = null;
            textColor = null;
            oVar = null;
            bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            left = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            left2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            top = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            right2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i2 = 0;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            i3 = 0;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            j8 = j2;
            aVar = null;
            eVar = null;
        }
        if ((j8 & j3) != 0) {
            f7 = f4;
            kotlin.jvm.internal.m.i0((FrameLayout) this.A, left2);
            kotlin.jvm.internal.m.j0((FrameLayout) this.A, top);
            kotlin.jvm.internal.m.f0((FrameLayout) this.A, right);
            kotlin.jvm.internal.m.e0((FrameLayout) this.A, bottom);
            in.swiggy.android.widgetlist.menufooter.di.a.O((FrameLayout) this.A, aVar);
            in.swiggy.android.network.interceptors.v.E((DlsTextView) this.x, left);
            in.swiggy.android.network.interceptors.v.F((DlsTextView) this.x, f2);
            in.swiggy.android.network.interceptors.v.B((DlsTextView) this.x, right2);
            in.swiggy.android.network.interceptors.v.A((DlsTextView) this.x, f3);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.x, eVar);
            com.facebook.appevents.c.j0((DlsTextView) this.x, i2);
            ((DlsTextView) this.x).setTextColor(textColor);
            ((DlsTextView) this.x).setTextStyle(textStyle);
            androidx.compose.foundation.text.contextmenu.internal.z.a0((MaterialCardView) this.C, 0, 0);
            if (androidx.databinding.z.p >= 4) {
                ((DlsTextView) this.x).setContentDescription(string);
            }
        } else {
            f7 = f4;
        }
        if ((j8 & j7) != 0) {
            kotlin.jvm.internal.m.j0((LinearLayout) this.B, f7);
        }
        if ((j8 & j4) != 0) {
            kotlin.jvm.internal.m.e0((LinearLayout) this.B, f6);
        }
        if ((j8 & j5) != 0) {
            ((MaterialCardView) this.C).setCardElevation(f5);
        }
        if ((j8 & j6) != 0) {
            MaterialCardView materialCardView = (MaterialCardView) this.C;
            materialCardView.getClass();
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.f0(materialCardView, oVar);
            if (i3 == 0) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().getTheme().obtainStyledAttributes(new int[]{i3});
            typedArrayObtainStyledAttributes.getClass();
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            if (color != 0) {
                materialCardView.setCardBackgroundColor(color);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    private final void e0() {
        long j2;
        long j3;
        long j4;
        int i2;
        int i3;
        String str;
        String str2;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.widget.item.label.g gVar = (in.swiggy.android.widget.item.label.g) this.x;
        boolean z = false;
        if ((31 & j2) != 0) {
            if ((j2 & 24) == 0 || gVar == null) {
                str = null;
                str2 = null;
            } else {
                str2 = gVar.f74496c;
                str = gVar.f74497d;
            }
            if ((j2 & 25) == j3) {
                i2 = 0;
            } else {
                ObservableInt observableInt = gVar != null ? gVar.f74498e : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 26) != j3) {
                j4 = 28;
                ObservableInt observableInt2 = gVar != null ? gVar.f74499f : null;
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i3 = observableInt2.b;
                }
                if ((j2 & j4) != j3) {
                    if (gVar != null) {
                        observableBoolean = gVar.f74500g;
                    } else {
                        observableBoolean = null;
                    }
                    R(2, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    }
                }
            } else {
                j4 = 28;
            }
            i3 = 0;
            if ((j2 & j4) != j3) {
                if (gVar != null) {
                    observableBoolean = gVar.f74500g;
                } else {
                    observableBoolean = null;
                }
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
        } else {
            j3 = 0;
            j4 = 28;
            i2 = 0;
            i3 = 0;
            str = null;
            str2 = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0((View) this.y, z);
        }
        if ((25 & j2) != j3) {
            kotlin.jvm.internal.m.d0((View) this.C, i2);
            kotlin.jvm.internal.m.j0((DlsTextView) this.B, i2);
        }
        if ((j2 & 24) != j3) {
            com.bumptech.glide.d.y0((DlsTextView) this.A, str);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str2);
        }
        if ((j2 & 26) != j3) {
            in.swiggy.android.network.interceptors.v.E((DlsTextView) this.B, i3);
        }
    }

    private final void f0() {
        long j2;
        in.swiggy.dls.componentkit.nuggets.logocard.b bVar;
        in.swiggy.android.widget.rxcards.viewmodels.item.m mVar;
        String str;
        in.swiggy.android.dls.span.e eVar;
        String str2;
        String subHeader;
        SwiggyOneLogo logoCtx;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.item.r rVar = (in.swiggy.android.widget.rxcards.viewmodels.item.r) this.y;
        long j3 = j2 & 3;
        String string = null;
        if (j3 == 0 || rVar == null) {
            bVar = null;
            mVar = null;
            str = null;
            eVar = null;
            str2 = null;
        } else {
            mVar = rVar.C1;
            String strF1 = rVar.f1();
            String str3 = rVar.q;
            if (rVar.v) {
                char[] cArr = in.swiggy.android.dls.span.a.f45189a;
                eVar = in.swiggy.android.dls.span.a.b(defpackage.w.n("{{", rVar.C.getString(in.swiggy.android.commonsui.ui.n.ad_text), "}} ", str3), TextStyle.BODY3_REGULAR);
            } else {
                str3.getClass();
                eVar = new in.swiggy.android.dls.span.e(str3);
            }
            in.swiggy.android.mvvm.services.k kVar = rVar.C;
            Restaurant restaurant = rVar.p0;
            String str4 = restaurant.mImagePath;
            str4.getClass();
            in.swiggy.android.commonsui.utils.dls.j jVar = rVar.O;
            Integer num = rVar.b2;
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_76dp));
            Integer num2 = rVar.c2;
            in.swiggy.dls.componentkit.nuggets.a aVar = new in.swiggy.dls.componentkit.nuggets.a(new in.swiggy.android.dls.imageloading.e(str4, in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.c(rVar.P, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25)));
            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
            String logo = (swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
            if (logo != null && logo.length() != 0) {
                string = kVar.getString(in.swiggy.android.widget.rxcards.g.benefits);
            }
            String str5 = rVar.W1;
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = in.swiggy.android.dish.dishviewmodels.h0.x(restaurant);
            if (aggregatedDiscountInfoV3X == null || (subHeader = aggregatedDiscountInfoV3X.getSubHeader()) == null) {
                subHeader = "";
            }
            in.swiggy.dls.componentkit.nuggets.logocard.b bVar2 = new in.swiggy.dls.componentkit.nuggets.logocard.b(aVar, string, new in.swiggy.dls.componentkit.nuggets.logocard.a(str5, subHeader));
            Restaurant restaurant2 = rVar.p0;
            String str6 = restaurant2.actionContentDescription;
            str = restaurant2.contentDescription;
            bVar = bVar2;
            str2 = str6;
            string = strF1;
        }
        if (j3 != 0) {
            ((DlsTextView) this.A).setText(string);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.B, eVar);
            com.facebook.appevents.c.o0((ConstraintLayout) this.x, mVar);
            com.facebook.appevents.c.W((ConstraintLayout) this.x, str2, null, null, null, null);
            ((LogoChicletCard) this.C).setDataModel(bVar);
            if (androidx.databinding.z.p >= 4) {
                ((ConstraintLayout) this.x).setContentDescription(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    private final void i0() {
        long j2;
        int i2;
        String strR0;
        String str;
        String str2;
        int i3;
        in.swiggy.android.widget.rxcards.viewmodels.item.i iVar;
        RestaurantEntity restaurantEntity;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.widget.rxcards.viewmodels.item.s sVar = (in.swiggy.android.widget.rxcards.viewmodels.item.s) this.C;
        long j3 = j2 & 3;
        int i4 = 0;
        in.swiggy.android.widget.rxcards.viewmodels.item.i iVar2 = null;
        if (j3 != 0) {
            if (sVar != null) {
                iVar = sVar.Z;
                strR0 = sVar.R0();
                i3 = sVar.A0;
                i2 = sVar.C0;
                restaurantEntity = sVar.x;
            } else {
                i3 = 0;
                i2 = 0;
                iVar = null;
                strR0 = null;
                restaurantEntity = null;
            }
            Restaurant data = restaurantEntity != null ? restaurantEntity.getData() : null;
            if (data != null) {
                String strO = data.o();
                str = data.mName;
                iVar2 = iVar;
                i4 = i3;
                str2 = strO;
            } else {
                str = null;
                iVar2 = iVar;
                i4 = i3;
            }
            if (j3 != 0) {
                androidx.transition.h.S((LinearLayout) this.y, Haptic.Weak, iVar2);
                androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.A, i4);
                androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.A, i2);
                com.google.android.play.core.splitinstall.l.K((AppCompatImageView) this.A, strR0, BucketKey$BucketKeyValue.MODERATE_HIGH);
                com.bumptech.glide.d.y0((DlsTextView) this.B, str);
                com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
            }
        }
        i2 = 0;
        strR0 = null;
        str = null;
        str2 = str;
        if (j3 != 0) {
            androidx.transition.h.S((LinearLayout) this.y, Haptic.Weak, iVar2);
            androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.A, i4);
            androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.A, i2);
            com.google.android.play.core.splitinstall.l.K((AppCompatImageView) this.A, strR0, BucketKey$BucketKeyValue.MODERATE_HIGH);
            com.bumptech.glide.d.y0((DlsTextView) this.B, str);
            com.bumptech.glide.d.y0((DlsTextView) this.x, str2);
        }
    }

    private final void j0() {
        long j2;
        long j3;
        com.google.android.material.shape.o oVar;
        String str;
        String str2;
        Drawable drawable;
        int i2;
        int i3;
        int i4;
        int i5;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        Drawable drawable2;
        String str3;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.widget.instamart.item.grid.viewModel.o oVar2 = (in.swiggy.android.widget.instamart.item.grid.viewModel.o) this.C;
        long j4 = 7;
        long j5 = j2 & 7;
        in.swiggy.android.splash_revamped.databinding.c cVar2 = null;
        if (j5 != 0) {
            if ((j2 & 6) == 0 || oVar2 == null) {
                cVar = null;
                drawable2 = null;
                oVar = null;
                str = null;
                str3 = null;
                i3 = 0;
                i5 = 0;
            } else {
                str = (String) oVar2.q.getF87262a();
                str3 = (String) oVar2.p.getF87262a();
                i5 = oVar2.o;
                cVar = (in.swiggy.android.splash_revamped.databinding.c) this.y;
                if (cVar == null) {
                    cVar = new in.swiggy.android.splash_revamped.databinding.c(26);
                    this.y = cVar;
                }
                cVar.b = oVar2;
                i3 = oVar2.n;
                drawable2 = (Drawable) oVar2.r.getF87262a();
                oVar = (com.google.android.material.shape.o) oVar2.f74280m.getF87262a();
            }
            ObservableBoolean observableBoolean = oVar2 != null ? oVar2.f74278k : null;
            R(0, observableBoolean);
            boolean z = observableBoolean != null ? observableBoolean.b : false;
            if (j5 != 0) {
                j2 |= z ? 80L : 40L;
            }
            int i6 = z ? 8 : 0;
            i4 = z ? 0 : 8;
            drawable = drawable2;
            i2 = i6;
            str2 = str3;
            cVar2 = cVar;
        } else {
            j3 = 0;
            j4 = 7;
            oVar = null;
            str = null;
            str2 = null;
            drawable = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if ((6 & j2) != j3) {
            com.facebook.appevents.c.o0((MaterialCardView) this.A, cVar2);
            ((MaterialCardView) this.A).setShapeAppearanceModel(oVar);
            androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.B, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.B, i5);
            AppCompatImageView appCompatImageView = (AppCompatImageView) this.B;
            float f2 = i3;
            float f3 = i5;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_LOW;
            com.google.android.play.core.splitinstall.l.E(appCompatImageView, str2, f2, f3, drawable, drawable, bucketKey$BucketKeyValue);
            androidx.compose.foundation.text.contextmenu.internal.z.U((AppCompatImageView) this.x, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R((AppCompatImageView) this.x, i5);
            com.google.android.play.core.splitinstall.l.E((AppCompatImageView) this.x, str, f2, f3, drawable, drawable, bucketKey$BucketKeyValue);
        }
        if ((4 & j2) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.h((MaterialCardView) this.A, false);
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.d((AppCompatImageView) this.B, i2);
            kotlin.jvm.internal.m.d((AppCompatImageView) this.x, i4);
        }
    }

    private final void l0() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        String str;
        in.swiggy.android.widget.instamart.item.grid.viewModel.s sVar;
        boolean z;
        int i3;
        int i4;
        int i5;
        Drawable drawable;
        String str2;
        Boolean bool;
        String str3;
        String str4;
        in.swiggy.android.widget.instamart.item.grid.viewModel.s sVar2;
        String str5;
        Boolean bool2;
        Drawable drawable2;
        String str6;
        int i6;
        boolean z2;
        int i7;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.widget.instamart.item.grid.viewModel.t tVar = (in.swiggy.android.widget.instamart.item.grid.viewModel.t) this.C;
        if ((15 & j2) != 0) {
            if ((j2 & 14) != 0) {
                if (tVar != null) {
                    str5 = tVar.f74279l;
                    str6 = tVar.t;
                    sVar2 = tVar.w;
                    str = tVar.s;
                    j4 = 12;
                    observableField = tVar.u;
                    drawable2 = (Drawable) tVar.v.getF87262a();
                } else {
                    j4 = 12;
                    sVar2 = null;
                    str = null;
                    str5 = null;
                    observableField = null;
                    drawable2 = null;
                    str6 = null;
                }
                j5 = 13;
                R(1, observableField);
                bool2 = observableField != null ? (Boolean) observableField.e() : null;
            } else {
                j3 = 0;
                j4 = 12;
                j5 = 13;
                sVar2 = null;
                str = null;
                str5 = null;
                bool2 = null;
                drawable2 = null;
                str6 = null;
            }
            long j6 = j2 & j5;
            if (j6 != j3) {
                ObservableBoolean observableBoolean = tVar != null ? tVar.f74278k : null;
                R(0, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j6 != j3) {
                    j2 |= z2 ? 160L : 80L;
                }
                i6 = 8;
                i7 = z2 ? 8 : 0;
                if (z2) {
                    i6 = 0;
                }
            } else {
                i6 = 0;
                z2 = false;
                i7 = 0;
            }
            if ((j2 & j4) == j3 || tVar == null) {
                str2 = str5;
                bool = bool2;
                drawable = drawable2;
                i2 = i6;
                z = z2;
                str3 = str6;
                i5 = i7;
                i3 = 0;
                i4 = 0;
                sVar = sVar2;
                cVar = null;
            } else {
                int i8 = tVar.n;
                int i9 = tVar.o;
                in.swiggy.android.splash_revamped.databinding.c cVar2 = (in.swiggy.android.splash_revamped.databinding.c) this.y;
                if (cVar2 == null) {
                    cVar2 = new in.swiggy.android.splash_revamped.databinding.c(27);
                    this.y = cVar2;
                }
                cVar2.b = tVar;
                boolean z3 = z2;
                sVar = sVar2;
                cVar = cVar2;
                i4 = i9;
                i3 = i8;
                z = z3;
                str2 = str5;
                bool = bool2;
                drawable = drawable2;
                i2 = i6;
                str3 = str6;
                i5 = i7;
            }
        } else {
            j3 = 0;
            j4 = 12;
            j5 = 13;
            i2 = 0;
            cVar = null;
            str = null;
            sVar = null;
            z = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            drawable = null;
            str2 = null;
            bool = null;
            str3 = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.o0((ConstraintLayout) this.x, cVar);
            androidx.compose.foundation.text.contextmenu.internal.z.U((DLSLottieAnimationView) this.A, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R((DLSLottieAnimationView) this.A, i4);
            com.facebook.appevents.c.W((DLSLottieAnimationView) this.A, str, null, null, null, null);
            androidx.compose.foundation.text.contextmenu.internal.z.U((DLSLottieAnimationView) this.B, i3);
            androidx.compose.foundation.text.contextmenu.internal.z.R((DLSLottieAnimationView) this.B, i4);
            com.facebook.appevents.c.W((DLSLottieAnimationView) this.B, str3, null, null, null, null);
            str4 = str3;
            if (androidx.databinding.z.p >= 4) {
                ((DLSLottieAnimationView) this.A).setContentDescription(str);
                ((DLSLottieAnimationView) this.B).setContentDescription(str4);
            }
        } else {
            str4 = str3;
        }
        if ((j2 & j5) != j3) {
            kotlin.jvm.internal.m.d((DLSLottieAnimationView) this.A, i5);
            kotlin.jvm.internal.m.d((DLSLottieAnimationView) this.B, i2);
            in.swiggy.android.commonsui.bindingadapters.u.a((DLSLottieAnimationView) this.B, null, Boolean.valueOf(z), false, false);
        }
        if ((j2 & 14) != j3) {
            DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) this.A;
            Boolean bool3 = Boolean.TRUE;
            in.swiggy.android.commonsui.bindingadapters.u.v(dLSLottieAnimationView, str, -1, 0, drawable, str2, null, null, bool, null, null, bool3);
            in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.B, str4, -1, 0, drawable, str2, sVar, null, bool, null, null, bool3);
        }
        if ((j2 & 8) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.a((DLSLottieAnimationView) this.A, null, Boolean.TRUE, false, false);
        }
    }

    private final void m0() {
        long j2;
        long j3;
        String str;
        String str2;
        Drawable drawableQ;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str3;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        Context context;
        int i2;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        DealRushOfferDataModel dealRushOfferDataModel = (DealRushOfferDataModel) this.y;
        long j4 = j2 & 3;
        String str4 = null;
        boolean z5 = false;
        if (j4 != 0) {
            z2 = dealRushOfferDataModel != null;
            if (dealRushOfferDataModel != null) {
                String str5 = dealRushOfferDataModel.f80926d;
                z3 = dealRushOfferDataModel.f80927e;
                str2 = dealRushOfferDataModel.b;
                str4 = dealRushOfferDataModel.f80925c;
                str3 = str5;
            } else {
                str3 = null;
                str2 = null;
                z3 = false;
            }
            if (str4 != null) {
                zIsEmpty = str4.isEmpty();
                zIsEmpty2 = str4.isEmpty();
            } else {
                zIsEmpty = false;
                zIsEmpty2 = false;
            }
            if (j4 != 0) {
                j2 |= zIsEmpty ? 32L : 16L;
            }
            DlsTextView dlsTextView = (DlsTextView) this.A;
            if (zIsEmpty) {
                context = dlsTextView.getContext();
                i2 = in.swiggy.dls.componentkit.f.dls_ck_price_crash_without_comms_bg;
            } else {
                context = dlsTextView.getContext();
                i2 = in.swiggy.dls.componentkit.f.dls_ck_price_crash_with_comms_bg;
            }
            drawableQ = com.bumptech.glide.e.q(context, i2);
            z = !zIsEmpty2;
            if ((j2 & 3) != j3) {
                j2 = !zIsEmpty2 ? j2 | 8 : j2 | 4;
            }
            String str6 = str4;
            str4 = str3;
            str = str6;
        } else {
            j3 = 0;
            str = null;
            str2 = null;
            drawableQ = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((8 & j2) != j3) {
            z4 = !(str4 != null ? str4.isEmpty() : false);
        } else {
            z4 = false;
        }
        long j5 = j2 & 3;
        if (j5 != j3 && z) {
            z5 = z4;
        }
        if (j5 != j3) {
            ((DlsTextView) this.A).setBackground(drawableQ);
            com.bumptech.glide.d.y0((DlsTextView) this.A, str2);
            in.swiggy.android.discovery.services.b0.Y((DlsTextView) this.A, z3);
            com.google.android.gms.common.wrappers.b.e((ConstraintLayout) this.x, z2);
            com.bumptech.glide.d.y0((AppCompatTextView) this.B, str);
            com.google.android.gms.common.wrappers.b.e((AppCompatTextView) this.B, z5);
            com.bumptech.glide.d.y0((AppCompatTextView) this.C, str4);
            com.google.android.gms.common.wrappers.b.e((AppCompatTextView) this.C, z5);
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
                            this.z |= 1;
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
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 5:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 6:
                return false;
            case 7:
                switch (i2) {
                    case 0:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 1;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 1:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 2;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 2:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 4;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 3:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 8;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 4:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 16;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 5:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 32;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 6:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 64;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 7:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 128;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 8:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 256;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 9:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= 512;
                                break;
                            }
                            return true;
                        }
                        return false;
                    case 10:
                        if (i3 == 0) {
                            synchronized (this) {
                                this.z |= FileUtils.ONE_KB;
                                break;
                            }
                            return true;
                        }
                        return false;
                    default:
                        return false;
                }
            case 8:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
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
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 8;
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
                            this.z |= 1;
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
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 8;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 12:
                return false;
            case 13:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 8;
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
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 15:
                return false;
            case 16:
                return false;
            case 17:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 18:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return false;
            default:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 1) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 2) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 4;
                            break;
                        }
                        return true;
                    }
                } else if (i2 == 3) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.z |= 8;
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
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.menupage.widgetviewmodel.h) obj;
                synchronized (this) {
                    this.z |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.menupage.widgetviewmodel.h) obj;
                synchronized (this) {
                    this.z |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 3:
                if (225 != i2) {
                    return false;
                }
                this.A = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (225 == i2) {
                    this.B = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) obj;
                    synchronized (this) {
                        this.z |= 4;
                        break;
                    }
                    c(225);
                    C();
                    return true;
                }
                if (96 != i2) {
                    return false;
                }
                this.A = (Boolean) obj;
                synchronized (this) {
                    this.z = 8 | this.z;
                    break;
                }
                c(96);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.orderdetails.viewmodel.l) obj;
                synchronized (this) {
                    this.z |= 256;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.print.b) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.searchcommons.tabs.k) obj;
                synchronized (this) {
                    this.z |= 2048;
                    break;
                }
                c(225);
                C();
                return true;
            case 8:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.z |= 2;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 9:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.track.v4.viewmodels.widgetvm.j) obj;
                synchronized (this) {
                    this.z |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 10:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.track.v4.viewmodels.widgetvm.k) obj;
                synchronized (this) {
                    this.z |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 11:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.widget.clustercard.itemwidget.tab.d) obj;
                synchronized (this) {
                    this.z |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 12:
                if (225 != i2) {
                    return false;
                }
                this.B = (in.swiggy.android.widget.clustercard.l) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 13:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.item.expandable.cta.a) obj;
                synchronized (this) {
                    this.z |= 16;
                    break;
                }
                c(225);
                C();
                return true;
            case 14:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.widget.item.label.g) obj;
                synchronized (this) {
                    this.z |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 15:
                if (225 != i2) {
                    return false;
                }
                this.y = (in.swiggy.android.widget.rxcards.viewmodels.item.r) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 16:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.widget.rxcards.viewmodels.item.s) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            case 17:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.widget.instamart.item.grid.viewModel.o) obj;
                synchronized (this) {
                    this.z |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 18:
                if (225 != i2) {
                    return false;
                }
                this.C = (in.swiggy.android.widget.instamart.item.grid.viewModel.t) obj;
                synchronized (this) {
                    this.z |= 4;
                    break;
                }
                c(225);
                C();
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (225 != i2) {
                    return false;
                }
                this.y = (DealRushOfferDataModel) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.dish.dishviewmodels.f) obj;
                synchronized (this) {
                    this.z |= 16;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:145:0x0202  */
    /* JADX WARN: Code duplicated, block: B:159:0x0227  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f A[PHI: r10
  0x005f: PHI (r10v28 long) = (r10v26 long), (r10v30 long) binds: [B:10:0x003f, B:22:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:305:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:322:0x04cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:324:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:327:0x04da  */
    /* JADX WARN: Code duplicated, block: B:328:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:331:0x04e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:332:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:333:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:336:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:337:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:340:0x04fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:342:0x0502  */
    /* JADX WARN: Code duplicated, block: B:345:0x0508  */
    /* JADX WARN: Code duplicated, block: B:346:0x050f  */
    /* JADX WARN: Code duplicated, block: B:348:0x0512  */
    /* JADX WARN: Code duplicated, block: B:349:0x0519  */
    /* JADX WARN: Code duplicated, block: B:352:0x0523 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:353:0x0525  */
    /* JADX WARN: Code duplicated, block: B:355:0x052a  */
    /* JADX WARN: Code duplicated, block: B:358:0x0532  */
    /* JADX WARN: Code duplicated, block: B:359:0x0535  */
    /* JADX WARN: Code duplicated, block: B:363:0x053e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x0540  */
    /* JADX WARN: Code duplicated, block: B:365:0x0543  */
    /* JADX WARN: Code duplicated, block: B:368:0x054a  */
    /* JADX WARN: Code duplicated, block: B:369:0x0551  */
    /* JADX WARN: Code duplicated, block: B:372:0x0558 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x055a  */
    /* JADX WARN: Code duplicated, block: B:374:0x055d  */
    /* JADX WARN: Code duplicated, block: B:377:0x0564  */
    /* JADX WARN: Code duplicated, block: B:378:0x056b  */
    /* JADX WARN: Code duplicated, block: B:380:0x0589  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:438:0x06b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:439:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:441:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:444:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:445:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:467:0x0729 A[PHI: r2
  0x0729: PHI (r2v36 long) = (r2v35 long), (r2v39 long) binds: [B:458:0x0714, B:464:0x0723] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:550:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        String str;
        in.swiggy.android.menupage.widgetviewmodel.g gVar;
        String str2;
        long j3;
        TextColor textColor;
        TextStyle textStyle;
        TextColor textColor2;
        String str3;
        String str4;
        in.swiggy.android.menupage.widgetviewmodel.g gVar2;
        boolean z2;
        TextColor textColor3;
        long j4;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar;
        in.swiggy.android.mxn.feature.home.video.f fVar;
        in.swiggy.android.mxn.databinding.e eVar;
        in.swiggy.android.mxn.databinding.e eVar2;
        in.swiggy.android.mxn.databinding.e eVar3;
        long j5;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVar2;
        in.swiggy.android.mxn.feature.home.video.f fVar2;
        in.swiggy.android.mxn.databinding.j jVar;
        in.swiggy.android.mxn.databinding.j jVar2;
        in.swiggy.android.mxn.databinding.j jVar3;
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z3;
        String str5;
        int i2;
        int i3;
        Map map;
        String str6;
        int i4;
        int i5;
        Drawable drawable;
        String str7;
        int i6;
        int i7;
        int i8;
        String str8;
        int i9;
        Drawable drawable2;
        String str9;
        String str10;
        ObservableBoolean observableBoolean;
        in.swiggy.android.widget.multisizemxn.item.d dVarQ0;
        long j10;
        long j11;
        long j12;
        long j13;
        String str11;
        String str12;
        String string;
        int i10;
        Font font;
        int i11;
        String str13;
        int i12;
        int i13;
        Font font2;
        Font font3;
        int i14;
        int i15;
        int i16;
        Font font4;
        int i17;
        int i18;
        ObservableField observableField;
        String str14;
        ObservableField observableField2;
        ObservableInt observableInt;
        ObservableField observableField3;
        in.swiggy.android.orderdetails.utils.a aVar;
        ObservableField observableField4;
        ObservableInt observableInt2;
        long j14;
        String str15;
        Drawable drawableQ;
        int i19;
        String str16;
        boolean z4;
        boolean z5;
        long j15;
        String string2;
        long j16;
        IconColor iconColor;
        in.swiggy.android.dls.span.e eVar4;
        in.swiggy.android.dls.span.e eVar5;
        int i20;
        long j17;
        String str17;
        in.swiggy.android.dls.imageloading.g gVar3;
        in.swiggy.android.dls.imageloading.h hVar;
        int i21;
        long j18;
        String str18;
        String str19;
        in.swiggy.android.dish.dishviewmodels.e eVar6;
        in.swiggy.dls.common_component_kit.model.j jVar4;
        in.swiggy.android.dish.dishviewmodels.e eVar7;
        int i22;
        int i23;
        int i24;
        ObservableField observableField5;
        int i25 = 2;
        int i26 = 1;
        String str20 = null;
        in.swiggy.android.splash_revamped.databinding.c cVar = null;
        icon = null;
        Icon icon = null;
        String fileName = null;
        int i27 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.menupage.widgetviewmodel.h hVar2 = (in.swiggy.android.menupage.widgetviewmodel.h) this.y;
                long j19 = j2 & 7;
                if (j19 != 0) {
                    if ((j2 & 6) == 0 || hVar2 == null) {
                        str = null;
                        gVar = null;
                        str2 = null;
                    } else {
                        str = hVar2.f57026i;
                        gVar = hVar2.f57027j;
                        str2 = hVar2.f57019a;
                    }
                    ObservableBoolean observableBoolean2 = hVar2 != null ? hVar2.f57025h : null;
                    R(0, observableBoolean2);
                    z = observableBoolean2 != null ? observableBoolean2.b : false;
                } else {
                    z = false;
                    str = null;
                    gVar = null;
                    str2 = null;
                }
                if ((j2 & 6) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.A, str);
                    com.bumptech.glide.d.y0((SwiggyTextView) this.B, str2);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.x, gVar);
                }
                if (j19 != 0) {
                    SwiggyTextView swiggyTextView = (SwiggyTextView) this.A;
                    WeakHashMap weakHashMap = in.swiggy.android.menupage.bindingadapters.e.f56197a;
                    swiggyTextView.getClass();
                    if (z) {
                        swiggyTextView.setTextAppearance(swiggyTextView.getContext(), in.swiggy.android.commonsui.ui.o.TextSemiBold16spBlackGrape90);
                    } else {
                        swiggyTextView.setTextAppearance(swiggyTextView.getContext(), in.swiggy.android.commonsui.ui.o.TextRegular16spBlackGrape90);
                    }
                    SwiggyTextView swiggyTextView2 = (SwiggyTextView) this.B;
                    swiggyTextView2.getClass();
                    if (z) {
                        swiggyTextView2.setTextAppearance(swiggyTextView2.getContext(), in.swiggy.android.commonsui.ui.o.TextSemiBold16spBlackGrape90);
                    } else {
                        swiggyTextView2.setTextAppearance(swiggyTextView2.getContext(), in.swiggy.android.commonsui.ui.o.TextRegular16spBlackGrape90);
                    }
                    com.facebook.appevents.c.z0((View) this.C, z);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.menupage.widgetviewmodel.h hVar3 = (in.swiggy.android.menupage.widgetviewmodel.h) this.y;
                if ((15 & j3) != 0) {
                    if ((j3 & 13) == 0) {
                        textColor3 = null;
                    } else {
                        ObservableField observableField6 = hVar3 != null ? hVar3.f57024g : null;
                        R(0, observableField6);
                        if (observableField6 != null) {
                            textColor3 = (TextColor) observableField6.e();
                        } else {
                            textColor3 = null;
                        }
                    }
                    if ((j3 & 12) == 0 || hVar3 == null) {
                        str3 = null;
                        str4 = null;
                        gVar2 = null;
                        z2 = false;
                    } else {
                        str3 = hVar3.f57019a;
                        str4 = hVar3.f57026i;
                        gVar2 = hVar3.f57027j;
                        z2 = hVar3.f57023f;
                    }
                    long j20 = j3 & 14;
                    if (j20 != 0) {
                        ObservableBoolean observableBoolean3 = hVar3 != null ? hVar3.f57025h : null;
                        R(1, observableBoolean3);
                        boolean z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                        if (j20 != 0) {
                            j3 |= z6 ? 160L : 80L;
                        }
                        textStyle = z6 ? TextStyle.SUBHEADER1_BOLD : TextStyle.BODY1_REGULAR;
                        TextColor textColor4 = textColor3;
                        textColor2 = z6 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                        textColor = textColor4;
                    } else {
                        textColor = textColor3;
                        textStyle = null;
                        textColor2 = null;
                    }
                } else {
                    textColor = null;
                    textStyle = null;
                    textColor2 = null;
                    str3 = null;
                    str4 = null;
                    gVar2 = null;
                    z2 = false;
                }
                if ((14 & j3) != 0) {
                    ((DlsTextView) this.A).setTextColor(textColor2);
                    ((DlsTextView) this.B).setTextStyle(textStyle);
                    ((DlsTextView) this.C).setTextStyle(textStyle);
                }
                if ((j3 & 12) != 0) {
                    com.facebook.appevents.c.z0((DlsTextView) this.A, z2);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str4);
                    com.bumptech.glide.d.y0((DlsTextView) this.C, str3);
                    androidx.transition.h.S((ConstraintLayout) this.x, Haptic.Weak, gVar2);
                }
                if ((j3 & 13) != 0) {
                    ((DlsTextView) this.B).setTextColor(textColor);
                    ((DlsTextView) this.C).setTextColor(textColor);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l lVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.l) this.A;
                long j21 = j4 & 3;
                if (j21 == 0 || lVar == null) {
                    bVar = null;
                    fVar = null;
                    eVar = null;
                    eVar2 = null;
                    eVar3 = null;
                } else {
                    in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVarF0 = lVar.F0();
                    in.swiggy.android.mxn.databinding.e eVar8 = (in.swiggy.android.mxn.databinding.e) this.x;
                    if (eVar8 == null) {
                        eVar8 = new in.swiggy.android.mxn.databinding.e(i25);
                        this.x = eVar8;
                    }
                    eVar8.b = lVar;
                    fVar = lVar.E;
                    eVar2 = (in.swiggy.android.mxn.databinding.e) this.C;
                    if (eVar2 == null) {
                        eVar2 = new in.swiggy.android.mxn.databinding.e(0);
                        this.C = eVar2;
                    }
                    eVar2.b = lVar;
                    eVar3 = (in.swiggy.android.mxn.databinding.e) this.y;
                    if (eVar3 == null) {
                        eVar3 = new in.swiggy.android.mxn.databinding.e(i26);
                        this.y = eVar3;
                    }
                    eVar3.b = lVar;
                    bVar = bVarF0;
                    eVar = eVar8;
                }
                if (j21 != 0) {
                    ((EntityMastHeadWidgetItem) this.B).setDialerClickListener(eVar);
                    ((EntityMastHeadWidgetItem) this.B).setDirectionClickListener(eVar2);
                    ((EntityMastHeadWidgetItem) this.B).setVideoFullScreenClickListener(eVar3);
                    ((EntityMastHeadWidgetItem) this.B).setDataModel(bVar);
                    ((EntityMastHeadWidgetItem) this.B).setVideoViewModel(fVar);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j5 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i iVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.i) this.A;
                long j22 = j5 & 3;
                if (j22 == 0 || iVar == null) {
                    bVar2 = null;
                    fVar2 = null;
                    jVar = null;
                    jVar2 = null;
                    jVar3 = null;
                } else {
                    in.swiggy.dls.componentkit.rdpmasthead.datamodels.b bVarF1 = iVar.F0();
                    in.swiggy.android.mxn.databinding.j jVar5 = (in.swiggy.android.mxn.databinding.j) this.x;
                    if (jVar5 == null) {
                        jVar5 = new in.swiggy.android.mxn.databinding.j(i25);
                        this.x = jVar5;
                    }
                    jVar5.b = iVar;
                    fVar2 = iVar.E;
                    jVar2 = (in.swiggy.android.mxn.databinding.j) this.C;
                    if (jVar2 == null) {
                        jVar2 = new in.swiggy.android.mxn.databinding.j(0);
                        this.C = jVar2;
                    }
                    jVar2.b = iVar;
                    jVar3 = (in.swiggy.android.mxn.databinding.j) this.y;
                    if (jVar3 == null) {
                        jVar3 = new in.swiggy.android.mxn.databinding.j(i26);
                        this.y = jVar3;
                    }
                    jVar3.b = iVar;
                    bVar2 = bVarF1;
                    jVar = jVar5;
                }
                if (j22 != 0) {
                    ((EdpEntityMastHeadWidgetItem) this.B).setDialerClickListener(jVar);
                    ((EdpEntityMastHeadWidgetItem) this.B).setDirectionClickListener(jVar2);
                    ((EdpEntityMastHeadWidgetItem) this.B).setVideoFullScreenClickListener(jVar3);
                    ((EdpEntityMastHeadWidgetItem) this.B).setDataModel(bVar2);
                    ((EdpEntityMastHeadWidgetItem) this.B).setVideoViewModel(fVar2);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.b bVar3 = (in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) this.B;
                Boolean bool = (Boolean) this.A;
                if ((23 & j6) != 0) {
                    if ((j6 & 20) == 0 || bVar3 == null) {
                        j8 = 21;
                        j9 = 22;
                        i8 = 0;
                        i2 = 0;
                        i3 = 0;
                        str8 = null;
                        i9 = 0;
                        drawable2 = null;
                        str9 = null;
                        str10 = null;
                    } else {
                        i8 = bVar3.e2;
                        i2 = bVar3.f59696m;
                        i3 = bVar3.f59695l;
                        str10 = (String) bVar3.A0.getF87262a();
                        j8 = 21;
                        str8 = bVar3.s2;
                        i9 = bVar3.f2;
                        j9 = 22;
                        drawable2 = (Drawable) bVar3.p0.getF87262a();
                        str9 = bVar3.G;
                    }
                    if ((j6 & j9) != 0) {
                        if (bVar3 != null) {
                            dVarQ0 = bVar3.Q0();
                            j7 = 20;
                        } else {
                            j7 = 20;
                            dVarQ0 = null;
                        }
                        ObservableField observableField7 = dVarQ0 != null ? dVarQ0.f75923i : null;
                        R(1, observableField7);
                        map = observableField7 != null ? (Map) observableField7.e() : null;
                        if ((j6 & j8) == 0) {
                            i5 = i8;
                            str5 = str8;
                            i4 = i9;
                            drawable = drawable2;
                            str7 = str9;
                            str6 = str10;
                            z3 = false;
                        } else {
                            if (bVar3 != null) {
                                observableBoolean = bVar3.c0;
                            } else {
                                observableBoolean = null;
                            }
                            R(0, observableBoolean);
                            if (observableBoolean != null) {
                                z3 = observableBoolean.b;
                                i5 = i8;
                                str5 = str8;
                                i4 = i9;
                                drawable = drawable2;
                                str7 = str9;
                                str6 = str10;
                            } else {
                                i5 = i8;
                                str5 = str8;
                                i4 = i9;
                                drawable = drawable2;
                                str7 = str9;
                                str6 = str10;
                                z3 = false;
                            }
                        }
                    } else {
                        j7 = 20;
                    }
                    if ((j6 & j8) == 0) {
                        i5 = i8;
                        str5 = str8;
                        i4 = i9;
                        drawable = drawable2;
                        str7 = str9;
                        str6 = str10;
                        z3 = false;
                    } else {
                        if (bVar3 != null) {
                            observableBoolean = bVar3.c0;
                        } else {
                            observableBoolean = null;
                        }
                        R(0, observableBoolean);
                        if (observableBoolean != null) {
                            z3 = observableBoolean.b;
                            i5 = i8;
                            str5 = str8;
                            i4 = i9;
                            drawable = drawable2;
                            str7 = str9;
                            str6 = str10;
                        } else {
                            i5 = i8;
                            str5 = str8;
                            i4 = i9;
                            drawable = drawable2;
                            str7 = str9;
                            str6 = str10;
                            z3 = false;
                        }
                    }
                } else {
                    j7 = 20;
                    j8 = 21;
                    j9 = 22;
                    z3 = false;
                    str5 = null;
                    i2 = 0;
                    i3 = 0;
                    map = null;
                    str6 = null;
                    i4 = 0;
                    i5 = 0;
                    drawable = null;
                    str7 = null;
                }
                long j23 = j6 & 24;
                if (j23 != 0) {
                    i26 = bool == null ? 0 : 1;
                    if (j23 != 0) {
                        j6 = i26 != 0 ? j6 | 256 : j6 | 128;
                    }
                } else {
                    i26 = 0;
                }
                long j24 = j6 & 256;
                if (j24 != 0) {
                    boolean zG = androidx.databinding.z.G(bool);
                    if (j24 != 0) {
                        j6 = zG ? j6 | 64 : j6 | 32;
                    }
                    if (zG) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                } else {
                    i6 = 0;
                }
                long j25 = 24 & j6;
                if (j25 != 0) {
                    i7 = i26 != 0 ? i6 : 8;
                } else {
                    i7 = 0;
                }
                if (j25 != 0) {
                    kotlin.jvm.internal.m.d((ConstraintLayout) this.x, i7);
                }
                if ((j6 & j7) != 0) {
                    com.facebook.appevents.c.k0((AppCompatImageView) this.C, i2);
                    com.facebook.appevents.c.l0((AppCompatImageView) this.C, i3);
                    com.facebook.appevents.c.F((AppCompatImageView) this.C, str5, BucketKey$BucketKeyValue.PASSIVE);
                    com.facebook.appevents.c.k0((DLSLottieAnimationView) this.y, i2);
                    com.facebook.appevents.c.l0((DLSLottieAnimationView) this.y, i3);
                    in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, str6, i4, i5, drawable, str7, null, null, null, null, null, Boolean.TRUE);
                }
                if ((j6 & j8) != 0) {
                    ((DLSLottieAnimationView) this.y).setIsInForeground(z3);
                }
                if ((j6 & j9) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.x((DLSLottieAnimationView) this.y, map);
                    return;
                }
                return;
            case 5:
                synchronized (this) {
                    j10 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.orderdetails.viewmodel.l lVar2 = (in.swiggy.android.orderdetails.viewmodel.l) this.C;
                if ((1023 & j10) != 0) {
                    if ((j10 & 769) == 0) {
                        i15 = 0;
                        font2 = null;
                    } else {
                        ObservableField observableField8 = lVar2 != null ? lVar2.f61248h : null;
                        R(0, observableField8);
                        in.swiggy.android.orderdetails.utils.a aVar2 = observableField8 != null ? (in.swiggy.android.orderdetails.utils.a) observableField8.e() : null;
                        if (aVar2 != null) {
                            i15 = aVar2.f61196a;
                            font2 = aVar2.b;
                        } else {
                            i15 = 0;
                            font2 = null;
                        }
                    }
                    if ((j10 & 770) != 0) {
                        j12 = 896;
                        ObservableField observableField9 = lVar2 != null ? lVar2.f61249i : null;
                        R(1, observableField9);
                        in.swiggy.android.orderdetails.utils.a aVar3 = observableField9 != null ? (in.swiggy.android.orderdetails.utils.a) observableField9.e() : null;
                        if (aVar3 != null) {
                            i16 = aVar3.f61196a;
                            font4 = aVar3.b;
                        }
                        if ((j10 & 772) == 0) {
                            i17 = 0;
                        } else {
                            if (lVar2 != null) {
                                observableInt2 = lVar2.f61247g;
                            } else {
                                observableInt2 = null;
                            }
                            R(2, observableInt2);
                            if (observableInt2 != null) {
                                i17 = observableInt2.b;
                            } else {
                                i17 = 0;
                            }
                        }
                        if ((j10 & 776) == 0) {
                            str12 = null;
                        } else {
                            if (lVar2 != null) {
                                observableField4 = lVar2.f61245e;
                            } else {
                                observableField4 = null;
                            }
                            R(3, observableField4);
                            if (observableField4 != null) {
                                str12 = (String) observableField4.e();
                            } else {
                                str12 = null;
                            }
                        }
                        if ((j10 & 784) == 0) {
                            j13 = 832;
                            i14 = 0;
                            font3 = null;
                        } else {
                            if (lVar2 != null) {
                                observableField3 = lVar2.f61250j;
                            } else {
                                observableField3 = null;
                            }
                            R(4, observableField3);
                            if (observableField3 != null) {
                                aVar = (in.swiggy.android.orderdetails.utils.a) observableField3.e();
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                j13 = 832;
                                i14 = aVar.f61196a;
                                font3 = aVar.b;
                            } else {
                                j13 = 832;
                                i14 = 0;
                                font3 = null;
                            }
                        }
                        if ((j10 & 800) != 0) {
                            if (lVar2 != null) {
                                observableInt = lVar2.f61246f;
                            } else {
                                observableInt = null;
                            }
                            j11 = 0;
                            R(5, observableInt);
                            i18 = observableInt != null ? observableInt.b : 0;
                            if ((j10 & j13) == j11) {
                                str13 = null;
                            } else {
                                if (lVar2 != null) {
                                    observableField2 = lVar2.f61243c;
                                } else {
                                    observableField2 = null;
                                }
                                R(6, observableField2);
                                if (observableField2 != null) {
                                    str13 = (String) observableField2.e();
                                } else {
                                    str13 = null;
                                }
                            }
                            if ((j10 & j12) != j11) {
                                if (lVar2 != null) {
                                    observableField = lVar2.f61244d;
                                } else {
                                    observableField = null;
                                }
                                R(7, observableField);
                                if (observableField != null) {
                                    str14 = (String) observableField.e();
                                } else {
                                    str14 = null;
                                }
                                String str21 = str14;
                                i12 = i15;
                                i11 = i18;
                                i13 = i16;
                                font = font4;
                                i10 = i17;
                                string = ((SwiggyTextView) this.x).getResources().getString(in.swiggy.android.orderdetails.i.price_content_description, str21);
                                str11 = str21;
                            } else {
                                i12 = i15;
                                i11 = i18;
                                i13 = i16;
                                str11 = null;
                                font = font4;
                                i10 = i17;
                                string = null;
                            }
                        } else {
                            j11 = 0;
                        }
                        if ((j10 & j13) == j11) {
                            str13 = null;
                        } else {
                            if (lVar2 != null) {
                                observableField2 = lVar2.f61243c;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str13 = (String) observableField2.e();
                            } else {
                                str13 = null;
                            }
                        }
                        if ((j10 & j12) != j11) {
                            if (lVar2 != null) {
                                observableField = lVar2.f61244d;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                str14 = (String) observableField.e();
                            } else {
                                str14 = null;
                            }
                            String str22 = str14;
                            i12 = i15;
                            i11 = i18;
                            i13 = i16;
                            font = font4;
                            i10 = i17;
                            string = ((SwiggyTextView) this.x).getResources().getString(in.swiggy.android.orderdetails.i.price_content_description, str22);
                            str11 = str22;
                        } else {
                            i12 = i15;
                            i11 = i18;
                            i13 = i16;
                            str11 = null;
                            font = font4;
                            i10 = i17;
                            string = null;
                        }
                    } else {
                        j12 = 896;
                    }
                    i16 = 0;
                    font4 = null;
                    if ((j10 & 772) == 0) {
                        i17 = 0;
                    } else {
                        if (lVar2 != null) {
                            observableInt2 = lVar2.f61247g;
                        } else {
                            observableInt2 = null;
                        }
                        R(2, observableInt2);
                        if (observableInt2 != null) {
                            i17 = observableInt2.b;
                        } else {
                            i17 = 0;
                        }
                    }
                    if ((j10 & 776) == 0) {
                        str12 = null;
                    } else {
                        if (lVar2 != null) {
                            observableField4 = lVar2.f61245e;
                        } else {
                            observableField4 = null;
                        }
                        R(3, observableField4);
                        if (observableField4 != null) {
                            str12 = (String) observableField4.e();
                        } else {
                            str12 = null;
                        }
                    }
                    if ((j10 & 784) == 0) {
                        j13 = 832;
                        i14 = 0;
                        font3 = null;
                    } else {
                        if (lVar2 != null) {
                            observableField3 = lVar2.f61250j;
                        } else {
                            observableField3 = null;
                        }
                        R(4, observableField3);
                        if (observableField3 != null) {
                            aVar = (in.swiggy.android.orderdetails.utils.a) observableField3.e();
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            j13 = 832;
                            i14 = aVar.f61196a;
                            font3 = aVar.b;
                        } else {
                            j13 = 832;
                            i14 = 0;
                            font3 = null;
                        }
                    }
                    if ((j10 & 800) != 0) {
                        if (lVar2 != null) {
                            observableInt = lVar2.f61246f;
                        } else {
                            observableInt = null;
                        }
                        j11 = 0;
                        R(5, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j10 & j13) == j11) {
                            str13 = null;
                        } else {
                            if (lVar2 != null) {
                                observableField2 = lVar2.f61243c;
                            } else {
                                observableField2 = null;
                            }
                            R(6, observableField2);
                            if (observableField2 != null) {
                                str13 = (String) observableField2.e();
                            } else {
                                str13 = null;
                            }
                        }
                        if ((j10 & j12) != j11) {
                            if (lVar2 != null) {
                                observableField = lVar2.f61244d;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                str14 = (String) observableField.e();
                            } else {
                                str14 = null;
                            }
                            String str23 = str14;
                            i12 = i15;
                            i11 = i18;
                            i13 = i16;
                            font = font4;
                            i10 = i17;
                            string = ((SwiggyTextView) this.x).getResources().getString(in.swiggy.android.orderdetails.i.price_content_description, str23);
                            str11 = str23;
                        } else {
                            i12 = i15;
                            i11 = i18;
                            i13 = i16;
                            str11 = null;
                            font = font4;
                            i10 = i17;
                            string = null;
                        }
                    } else {
                        j11 = 0;
                    }
                    if ((j10 & j13) == j11) {
                        str13 = null;
                    } else {
                        if (lVar2 != null) {
                            observableField2 = lVar2.f61243c;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str13 = (String) observableField2.e();
                        } else {
                            str13 = null;
                        }
                    }
                    if ((j10 & j12) != j11) {
                        if (lVar2 != null) {
                            observableField = lVar2.f61244d;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str14 = (String) observableField.e();
                        } else {
                            str14 = null;
                        }
                        String str24 = str14;
                        i12 = i15;
                        i11 = i18;
                        i13 = i16;
                        font = font4;
                        i10 = i17;
                        string = ((SwiggyTextView) this.x).getResources().getString(in.swiggy.android.orderdetails.i.price_content_description, str24);
                        str11 = str24;
                    } else {
                        i12 = i15;
                        i11 = i18;
                        i13 = i16;
                        str11 = null;
                        font = font4;
                        i10 = i17;
                        string = null;
                    }
                } else {
                    j11 = 0;
                    j12 = 896;
                    j13 = 832;
                    str11 = null;
                    str12 = null;
                    string = null;
                    i10 = 0;
                    font = null;
                    i11 = 0;
                    str13 = null;
                    i12 = 0;
                    i13 = 0;
                    font2 = null;
                    font3 = null;
                    i14 = 0;
                }
                if ((j10 & 770) != j11) {
                    androidx.compose.foundation.text.contextmenu.internal.z.Q((SwiggyTextView) this.A, font);
                    ((SwiggyTextView) this.A).setTextColor(i13);
                }
                if ((j10 & 776) != j11) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.A, str12);
                }
                if ((j10 & 784) != j11) {
                    androidx.compose.foundation.text.contextmenu.internal.z.Q((SwiggyTextView) this.B, font3);
                    ((SwiggyTextView) this.B).setTextColor(i14);
                }
                if ((j10 & j13) != j11) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.B, str13);
                }
                if ((j10 & 772) != j11) {
                    in.swiggy.android.network.interceptors.v.A((RelativeLayout) this.y, i10);
                }
                if ((j10 & 800) != j11) {
                    in.swiggy.android.network.interceptors.v.F((RelativeLayout) this.y, i11);
                }
                if ((j10 & 769) != j11) {
                    androidx.compose.foundation.text.contextmenu.internal.z.Q((SwiggyTextView) this.x, font2);
                    ((SwiggyTextView) this.x).setTextColor(i12);
                }
                if ((j10 & j12) != j11) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.x, str11);
                    if (androidx.databinding.z.p >= 4) {
                        ((SwiggyTextView) this.x).setContentDescription(string);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                synchronized (this) {
                    j14 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.print.b bVar4 = (in.swiggy.android.print.b) this.y;
                long j26 = j14 & 3;
                if (j26 != 0) {
                    if (bVar4 != null) {
                        DocumentUploadStatus documentUploadStatus = bVar4.f62315d;
                        boolean z7 = documentUploadStatus.b == DocumentUploadStatus.Status.SUCCESS;
                        fileName = documentUploadStatus.f62249a.getFileName();
                        DocumentUploadStatus documentUploadStatus2 = bVar4.f62315d;
                        str16 = documentUploadStatus2.f62250c;
                        if (str16 == null) {
                            str16 = "";
                        }
                        i26 = documentUploadStatus2.b != DocumentUploadStatus.Status.ERROR ? 0 : 1;
                        z4 = bVar4.f62316e;
                        z5 = z7;
                    } else {
                        str16 = null;
                        z4 = false;
                        i26 = 0;
                        z5 = false;
                    }
                    if (j26 != 0) {
                        j14 = z5 ? j14 | 32 : j14 | 16;
                    }
                    if ((j14 & 3) != 0) {
                        j14 = i26 != 0 ? j14 | 128 : j14 | 64;
                    }
                    if ((j14 & 3) != 0) {
                        j14 = z4 ? j14 | 8 : j14 | 4;
                    }
                    drawableQ = com.bumptech.glide.e.q(((AppCompatImageView) this.x).getContext(), z5 ? in.swiggy.android.apputils.u.green_tick_circular : in.swiggy.android.print.r.ic_error_circle);
                    i19 = i26 != 0 ? 0 : 8;
                    int i28 = z4 ? 0 : 8;
                    str15 = fileName;
                    str20 = str16;
                    i27 = i28;
                } else {
                    str15 = null;
                    drawableQ = null;
                    i19 = 0;
                }
                if ((j14 & 3) != 0) {
                    kotlin.jvm.internal.m.d((View) this.C, i27);
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str20);
                    kotlin.jvm.internal.m.d((DlsTextView) this.A, i19);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str15);
                    ((AppCompatImageView) this.x).setImageDrawable(drawableQ);
                    return;
                }
                return;
            case 7:
                Z();
                return;
            case 8:
                synchronized (this) {
                    j15 = this.z;
                    this.z = 0L;
                    break;
                }
                long j27 = j15 & 7;
                float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (j27 != 0) {
                    long j28 = j15 & 6;
                    if (j28 != 0) {
                        if (j28 != 0) {
                            j15 |= 8;
                        }
                        string2 = ((SwiggyRoundImageView) this.B).getResources().getString(in.swiggy.android.searchsuggestion.l.search_suggestion_image, null);
                        dimension = ((ConstraintLayout) this.x).getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        string2 = null;
                    }
                    R(0, null);
                } else {
                    string2 = null;
                }
                if ((j15 & 6) != 0) {
                    if (androidx.databinding.z.p >= 4) {
                        ((DlsTextView) this.A).setContentDescription(null);
                        ((SwiggyRoundImageView) this.B).setContentDescription(string2);
                        ((TextView) this.C).setContentDescription(null);
                        ((DlsTextView) this.y).setContentDescription(null);
                    }
                    com.bumptech.glide.d.y0((DlsTextView) this.A, null);
                    com.facebook.appevents.c.z0((DlsTextView) this.A, false);
                    com.facebook.appevents.c.e0((DlsTextView) this.A, null);
                    kotlin.jvm.internal.m.e0((ConstraintLayout) this.x, dimension);
                    com.facebook.appevents.c.Z((SwiggyRoundImageView) this.B, 0);
                    ((SwiggyRoundImageView) this.B).setCornerRadius(0);
                    com.google.android.play.core.splitinstall.l.J((SwiggyRoundImageView) this.B, null, null, BucketKey$BucketKeyValue.AGGRESSIVE);
                    com.bumptech.glide.d.y0((TextView) this.C, null);
                    com.facebook.appevents.c.z0((TextView) this.C, false);
                    TextView textView = (TextView) this.C;
                    textView.getClass();
                    TypedArray typedArrayObtainStyledAttributes = textView.getContext().getTheme().obtainStyledAttributes(new int[]{0});
                    typedArrayObtainStyledAttributes.getClass();
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes.recycle();
                    if (resourceId != 0) {
                        textView.setTextAppearance(resourceId);
                    }
                    com.bumptech.glide.d.y0((DlsTextView) this.y, null);
                }
                if ((j15 & 4) != 0) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.x;
                    com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.mxn.n.action_open), null, null, null, null);
                }
                if ((j15 & 7) != 0) {
                    ((TextView) this.C).setTextColor(0);
                    return;
                }
                return;
            case 9:
                synchronized (this) {
                    j16 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.widgetvm.j jVar6 = (in.swiggy.android.track.v4.viewmodels.widgetvm.j) this.y;
                if ((j16 & 63) != 0) {
                    if ((j16 & 49) == 0) {
                        eVar4 = null;
                    } else {
                        ObservableField observableField10 = jVar6 != null ? jVar6.f67727h : null;
                        R(0, observableField10);
                        if (observableField10 != null) {
                            eVar4 = (in.swiggy.android.dls.span.e) observableField10.e();
                        } else {
                            eVar4 = null;
                        }
                    }
                    if ((j16 & 50) == 0) {
                        eVar5 = null;
                    } else {
                        ObservableField observableField11 = jVar6 != null ? jVar6.f67726g : null;
                        R(1, observableField11);
                        if (observableField11 != null) {
                            eVar5 = (in.swiggy.android.dls.span.e) observableField11.e();
                        } else {
                            eVar5 = null;
                        }
                    }
                    i20 = ((j16 & 48) == 0 || jVar6 == null) ? 0 : jVar6.f67723d;
                    if ((j16 & 52) == 0) {
                        iconColor = null;
                    } else {
                        ObservableField observableField12 = jVar6 != null ? jVar6.f67725f : null;
                        R(2, observableField12);
                        if (observableField12 != null) {
                            iconColor = (IconColor) observableField12.e();
                        } else {
                            iconColor = null;
                        }
                    }
                    long j29 = j16 & 56;
                    if (j29 != 0) {
                        ObservableField observableField13 = jVar6 != null ? jVar6.f67724e : null;
                        R(3, observableField13);
                        icon = observableField13 != null ? (Icon) observableField13.e() : null;
                        i26 = icon == null ? 0 : 1;
                        if (j29 != 0) {
                            j16 = i26 != 0 ? j16 | 128 : j16 | 64;
                        }
                        i27 = i26 != 0 ? 0 : 8;
                    }
                } else {
                    iconColor = null;
                    eVar4 = null;
                    eVar5 = null;
                    i20 = 0;
                }
                if ((j16 & 56) != 0) {
                    kotlin.jvm.internal.m.d((DlsIcon) this.A, i27);
                    DlsIcon dlsIcon = (DlsIcon) this.A;
                    dlsIcon.getClass();
                    if (icon != null) {
                        dlsIcon.setIcon(icon);
                    }
                }
                if ((j16 & 52) != 0) {
                    com.facebook.appevents.c.d0((DlsIcon) this.A, iconColor);
                }
                if ((j16 & 48) != 0) {
                    kotlin.jvm.internal.m.X((ConstraintLayout) this.x, i20);
                }
                if ((j16 & 49) != 0) {
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.B, eVar4);
                }
                if ((j16 & 50) != 0) {
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.C, eVar5);
                    return;
                }
                return;
            case 10:
                a0();
                return;
            case 11:
                c0();
                return;
            case 12:
                synchronized (this) {
                    j17 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.widget.clustercard.l lVar3 = (in.swiggy.android.widget.clustercard.l) this.B;
                long j30 = j17 & 3;
                if (j30 == 0 || lVar3 == null) {
                    str17 = null;
                    gVar3 = null;
                    hVar = null;
                    i21 = 0;
                } else {
                    int i29 = lVar3.b;
                    gVar3 = (in.swiggy.android.dls.imageloading.g) lVar3.f69466g.getF87262a();
                    hVar = (in.swiggy.android.dls.imageloading.h) lVar3.f69467h.getF87262a();
                    int i30 = lVar3.f69461a;
                    in.swiggy.android.splash_revamped.databinding.c cVar2 = (in.swiggy.android.splash_revamped.databinding.c) this.y;
                    if (cVar2 == null) {
                        cVar2 = new in.swiggy.android.splash_revamped.databinding.c(14);
                        this.y = cVar2;
                    }
                    cVar2.b = lVar3;
                    i27 = i30;
                    i21 = i29;
                    str17 = "Error%20state/Out%20of%20service.png";
                    cVar = cVar2;
                }
                if (j30 != 0) {
                    com.facebook.appevents.c.o0((CardView) this.A, cVar);
                    kotlin.jvm.internal.m.c0(i27, (CardView) this.x);
                    kotlin.jvm.internal.m.k0(i21, (CardView) this.x);
                    androidx.transition.o.B((AppCompatImageView) this.C, str17, hVar, gVar3);
                    return;
                }
                return;
            case 13:
                d0();
                return;
            case 14:
                e0();
                return;
            case 15:
                f0();
                return;
            case 16:
                i0();
                return;
            case 17:
                j0();
                return;
            case 18:
                l0();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                m0();
                return;
            default:
                synchronized (this) {
                    j18 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.dish.dishviewmodels.f fVar3 = (in.swiggy.android.dish.dishviewmodels.f) this.x;
                if ((j18 & 63) != 0) {
                    long j31 = j18 & 49;
                    if (j31 == 0) {
                        i24 = 0;
                    } else {
                        ObservableBoolean observableBoolean4 = fVar3 != null ? fVar3.f43549d : null;
                        R(0, observableBoolean4);
                        boolean z8 = observableBoolean4 != null ? observableBoolean4.b : false;
                        if (j31 != 0) {
                            j18 = z8 ? j18 | 128 : j18 | 64;
                        }
                        if (z8) {
                            i24 = 0;
                        } else {
                            i24 = 8;
                        }
                    }
                    if ((j18 & 48) == 0 || fVar3 == null) {
                        eVar6 = null;
                        jVar4 = null;
                    } else {
                        eVar6 = fVar3.s;
                        jVar4 = (in.swiggy.dls.common_component_kit.model.j) fVar3.p.getF87262a();
                    }
                    if ((j18 & 50) == 0) {
                        i23 = 0;
                    } else {
                        ObservableInt observableInt3 = fVar3 != null ? fVar3.f43550e : null;
                        R(1, observableInt3);
                        if (observableInt3 != null) {
                            i23 = observableInt3.b;
                        } else {
                            i23 = 0;
                        }
                    }
                    if ((j18 & 52) != 0) {
                        if (fVar3 != null) {
                            observableField5 = fVar3.f43548c;
                            eVar7 = fVar3.f43552g;
                        } else {
                            observableField5 = null;
                            eVar7 = null;
                        }
                        R(2, observableField5);
                        str19 = observableField5 != null ? (String) observableField5.e() : null;
                    } else {
                        str19 = null;
                        eVar7 = null;
                    }
                    if ((j18 & 56) == 0) {
                        str18 = null;
                    } else {
                        ObservableField observableField14 = fVar3 != null ? fVar3.b : null;
                        R(3, observableField14);
                        if (observableField14 != null) {
                            str18 = (String) observableField14.e();
                        } else {
                            str18 = null;
                        }
                    }
                    i22 = i24;
                } else {
                    str18 = null;
                    str19 = null;
                    eVar6 = null;
                    jVar4 = null;
                    eVar7 = null;
                    i22 = 0;
                    i23 = 0;
                }
                if ((j18 & 48) != 0) {
                    DoMenuMastheadView doMenuMastheadView = (DoMenuMastheadView) this.A;
                    doMenuMastheadView.b = eVar6;
                    doMenuMastheadView.setDataModel(jVar4);
                }
                if ((j18 & 56) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.C, str18);
                }
                if ((j18 & 52) != 0) {
                    AppCompatImageButton appCompatImageButton = (AppCompatImageButton) this.y;
                    WeakHashMap weakHashMap2 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    appCompatImageButton.getClass();
                    appCompatImageButton.setOnClickListener(new in.swiggy.android.dodigitalmenu.bindings.a(appCompatImageButton, str19, eVar7, i27));
                }
                if ((j18 & 49) != 0) {
                    kotlin.jvm.internal.m.d((LinearLayout) this.B, i22);
                }
                if ((j18 & 50) != 0) {
                    LinearLayout linearLayout = (LinearLayout) this.B;
                    WeakHashMap weakHashMap3 = in.swiggy.android.dodigitalmenu.bindings.d.f45837a;
                    linearLayout.getClass();
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams == null || marginLayoutParams.bottomMargin == i23) {
                        return;
                    }
                    marginLayoutParams.bottomMargin = i23;
                    linearLayout.setLayoutParams(marginLayoutParams);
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
                        return this.z != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            case 5:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            case 6:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 7:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 8:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th9) {
                        throw th9;
                    }
                }
            case 9:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
            case 10:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th11) {
                        throw th11;
                    }
                }
            case 11:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th12) {
                        throw th12;
                    }
                }
            case 12:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th13) {
                        throw th13;
                    }
                }
            case 13:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th14) {
                        throw th14;
                    }
                }
            case 14:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th15) {
                        throw th15;
                    }
                }
            case 15:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th16) {
                        throw th16;
                    }
                }
            case 16:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th17) {
                        throw th17;
                    }
                }
            case 17:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th18) {
                        throw th18;
                    }
                }
            case 18:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th19) {
                        throw th19;
                    }
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th20) {
                        throw th20;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th21) {
                        throw th21;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.z = 4L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.z = 8L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.z = 16L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.z = 512L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.z = 4096L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.z = 4L;
                    break;
                }
                C();
                return;
            case 9:
                synchronized (this) {
                    this.z = 32L;
                    break;
                }
                C();
                return;
            case 10:
                synchronized (this) {
                    this.z = 4L;
                    break;
                }
                C();
                return;
            case 11:
                synchronized (this) {
                    this.z = 32L;
                    break;
                }
                C();
                return;
            case 12:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            case 13:
                synchronized (this) {
                    this.z = 32L;
                    break;
                }
                C();
                return;
            case 14:
                synchronized (this) {
                    this.z = 16L;
                    break;
                }
                C();
                return;
            case 15:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            case 16:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            case 17:
                synchronized (this) {
                    this.z = 4L;
                    break;
                }
                C();
                return;
            case 18:
                synchronized (this) {
                    this.z = 8L;
                    break;
                }
                C();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.z = 32L;
                    break;
                }
                C();
                return;
        }
    }
}
