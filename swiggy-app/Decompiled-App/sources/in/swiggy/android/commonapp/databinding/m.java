package in.swiggy.android.commonapp.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.common.MlKitException;
import com.swiggy.android.dw.renderer.view.DynamicWidget;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.commonsui.ui.view.ZoomableShapeableImageView;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.track.views.TopCropImageView;
import in.swiggy.android.view.SwiggyRoundImageView;
import in.swiggy.android.view.SwiggyTextView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends androidx.databinding.z {
    public final View A;
    public final View B;
    public final View C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public Object H;
    public final /* synthetic */ int w;
    public Object x;
    public long y;
    public final View z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view, int i2) {
        super(8, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, null);
                DlsTextView dlsTextView = (DlsTextView) objArrX[1];
                DlsIcon dlsIcon = (DlsIcon) objArrX[9];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[8];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX[10];
                DlsIcon dlsIcon2 = (DlsIcon) objArrX[3];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
                DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
                DlsIcon dlsIcon3 = (DlsIcon) objArrX[6];
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[5];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX[7];
                super(3, view, gVar);
                this.z = dlsTextView;
                this.x = dlsIcon;
                this.A = constraintLayout;
                this.B = dlsTextView2;
                this.C = dlsIcon2;
                this.D = constraintLayout2;
                this.E = dlsTextView3;
                this.F = dlsIcon3;
                this.G = constraintLayout4;
                this.H = dlsTextView4;
                this.y = -1L;
                dlsTextView.setTag(null);
                dlsIcon.setTag(null);
                constraintLayout.setTag(null);
                dlsTextView2.setTag(null);
                dlsIcon2.setTag(null);
                constraintLayout2.setTag(null);
                dlsTextView3.setTag(null);
                constraintLayout3.setTag(null);
                dlsIcon3.setTag(null);
                constraintLayout4.setTag(null);
                dlsTextView4.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 8, null, null);
                DlsTextView dlsTextView5 = (DlsTextView) objArrX2[6];
                DlsIcon dlsIcon4 = (DlsIcon) objArrX2[5];
                DlsTextView dlsTextView6 = (DlsTextView) objArrX2[4];
                DlsTextView dlsTextView7 = (DlsTextView) objArrX2[3];
                View view2 = (View) objArrX2[7];
                LinearLayout linearLayout = (LinearLayout) objArrX2[0];
                View view3 = (View) objArrX2[1];
                super(3, view, gVar);
                this.z = dlsTextView5;
                this.x = dlsIcon4;
                this.A = dlsTextView6;
                this.B = dlsTextView7;
                this.H = view2;
                this.G = linearLayout;
                this.C = view3;
                this.y = -1L;
                dlsTextView5.setTag(null);
                dlsIcon4.setTag(null);
                dlsTextView6.setTag(null);
                dlsTextView7.setTag(null);
                view2.setTag(null);
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrX2[2];
                this.E = constraintLayout5;
                constraintLayout5.setTag(null);
                linearLayout.setTag(null);
                view3.setTag(null);
                K(view);
                t();
                break;
            case 3:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 7, null, null);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX3[2];
                ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrX3[0];
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX3[1];
                NormalButton normalButton = (NormalButton) objArrX3[5];
                TextButton textButton = (TextButton) objArrX3[6];
                DlsTextView dlsTextView8 = (DlsTextView) objArrX3[4];
                DlsTextView dlsTextView9 = (DlsTextView) objArrX3[3];
                super(1, view, gVar);
                this.z = appCompatImageView;
                this.A = constraintLayout6;
                this.B = appCompatImageView2;
                this.C = normalButton;
                this.D = textButton;
                this.E = dlsTextView8;
                this.F = dlsTextView9;
                this.y = -1L;
                appCompatImageView.setTag(null);
                constraintLayout6.setTag(null);
                appCompatImageView2.setTag(null);
                normalButton.setTag(null);
                textButton.setTag(null);
                dlsTextView8.setTag(null);
                dlsTextView9.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 4, null, null);
                NormalButton normalButton2 = (NormalButton) objArrX4[3];
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrX4[0];
                DlsTextView dlsTextView10 = (DlsTextView) objArrX4[2];
                DlsTextView dlsTextView11 = (DlsTextView) objArrX4[1];
                super(0, view, gVar);
                this.z = normalButton2;
                this.A = constraintLayout7;
                this.B = dlsTextView10;
                this.C = dlsTextView11;
                this.y = -1L;
                normalButton2.setTag(null);
                constraintLayout7.setTag(null);
                dlsTextView10.setTag(null);
                dlsTextView11.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 8, null, null);
                CardView cardView = (CardView) objArrX5[1];
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX5[2];
                View view4 = (View) objArrX5[6];
                View view5 = (View) objArrX5[7];
                DlsTextView dlsTextView12 = (DlsTextView) objArrX5[5];
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrX5[0];
                FrameLayout frameLayout = (FrameLayout) objArrX5[3];
                AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX5[4];
                super(10, view, gVar);
                this.z = cardView;
                this.A = appCompatImageView3;
                this.H = view4;
                this.B = view5;
                this.C = dlsTextView12;
                this.D = constraintLayout8;
                this.E = frameLayout;
                this.F = appCompatImageView4;
                this.y = -1L;
                cardView.setTag(null);
                appCompatImageView3.setTag(null);
                view4.setTag(null);
                view5.setTag(null);
                dlsTextView12.setTag(null);
                constraintLayout8.setTag(null);
                frameLayout.setTag(null);
                appCompatImageView4.setTag(null);
                K(view);
                t();
                break;
            case 6:
                Object[] objArrX6 = androidx.databinding.z.x(gVar, view, 8, null, null);
                CardView cardView2 = (CardView) objArrX6[1];
                AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX6[2];
                View view6 = (View) objArrX6[6];
                View view7 = (View) objArrX6[7];
                DlsTextView dlsTextView13 = (DlsTextView) objArrX6[5];
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrX6[0];
                FrameLayout frameLayout2 = (FrameLayout) objArrX6[3];
                AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrX6[4];
                super(10, view, gVar);
                this.z = cardView2;
                this.A = appCompatImageView5;
                this.H = view6;
                this.B = view7;
                this.C = dlsTextView13;
                this.D = constraintLayout9;
                this.E = frameLayout2;
                this.F = appCompatImageView6;
                this.y = -1L;
                cardView2.setTag(null);
                appCompatImageView5.setTag(null);
                view6.setTag(null);
                view7.setTag(null);
                dlsTextView13.setTag(null);
                constraintLayout9.setTag(null);
                frameLayout2.setTag(null);
                appCompatImageView6.setTag(null);
                K(view);
                t();
                break;
            case 7:
                Object[] objArrX7 = androidx.databinding.z.x(gVar, view, 10, null, null);
                AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrX7[9];
                DlsTextView dlsTextView14 = (DlsTextView) objArrX7[4];
                ConstraintLayout constraintLayout10 = (ConstraintLayout) objArrX7[0];
                AppCompatImageView appCompatImageView8 = (AppCompatImageView) objArrX7[3];
                SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX7[1];
                ConstraintLayout constraintLayout11 = (ConstraintLayout) objArrX7[2];
                DlsTextView dlsTextView15 = (DlsTextView) objArrX7[8];
                ConstraintLayout constraintLayout12 = (ConstraintLayout) objArrX7[7];
                TextView textView = (TextView) objArrX7[6];
                DlsTextView dlsTextView16 = (DlsTextView) objArrX7[5];
                super(3, view, gVar);
                this.z = appCompatImageView7;
                this.A = dlsTextView14;
                this.B = constraintLayout10;
                this.C = appCompatImageView8;
                this.D = swiggyRoundImageView;
                this.E = constraintLayout11;
                this.F = dlsTextView15;
                this.x = constraintLayout12;
                this.G = textView;
                this.H = dlsTextView16;
                this.y = -1L;
                appCompatImageView7.setTag(null);
                dlsTextView14.setTag(null);
                constraintLayout10.setTag(null);
                appCompatImageView8.setTag(null);
                swiggyRoundImageView.setTag(null);
                constraintLayout11.setTag(null);
                dlsTextView15.setTag(null);
                constraintLayout12.setTag(null);
                textView.setTag(null);
                dlsTextView16.setTag(null);
                K(view);
                t();
                break;
            case 8:
                Object[] objArrX8 = androidx.databinding.z.x(gVar, view, 9, null, null);
                ComposeView composeView = (ComposeView) objArrX8[7];
                DlsTextView dlsTextView17 = (DlsTextView) objArrX8[6];
                DlsTextView dlsTextView18 = (DlsTextView) objArrX8[2];
                View view8 = (View) objArrX8[8];
                ImageView imageView = (ImageView) objArrX8[5];
                ImageView imageView2 = (ImageView) objArrX8[3];
                LinearLayout linearLayout2 = (LinearLayout) objArrX8[4];
                LinearLayout linearLayout3 = (LinearLayout) objArrX8[1];
                super(0, view, gVar);
                this.z = composeView;
                this.A = dlsTextView17;
                this.B = dlsTextView18;
                this.H = view8;
                this.C = imageView;
                this.D = imageView2;
                this.G = linearLayout2;
                this.E = linearLayout3;
                this.y = -1L;
                composeView.setTag(null);
                dlsTextView17.setTag(null);
                dlsTextView18.setTag(null);
                view8.setTag(null);
                ((ConstraintLayout) objArrX8[0]).setTag(null);
                imageView.setTag(null);
                imageView2.setTag(null);
                linearLayout2.setTag(null);
                linearLayout3.setTag(null);
                K(view);
                t();
                break;
            case 9:
                Object[] objArrX9 = androidx.databinding.z.x(gVar, view, 9, null, null);
                DlsTextView dlsTextView19 = (DlsTextView) objArrX9[6];
                DlsTextView dlsTextView20 = (DlsTextView) objArrX9[7];
                DlsTextView dlsTextView21 = (DlsTextView) objArrX9[8];
                DynamicWidget dynamicWidget = (DynamicWidget) objArrX9[4];
                ZoomableShapeableImageView zoomableShapeableImageView = (ZoomableShapeableImageView) objArrX9[5];
                TopCropImageView topCropImageView = (TopCropImageView) objArrX9[3];
                ConstraintLayout constraintLayout13 = (ConstraintLayout) objArrX9[0];
                ImageView imageView3 = (ImageView) objArrX9[1];
                super(9, view, gVar);
                this.z = dlsTextView19;
                this.A = dlsTextView20;
                this.B = dlsTextView21;
                this.C = dynamicWidget;
                this.D = zoomableShapeableImageView;
                this.E = topCropImageView;
                this.F = imageView3;
                this.y = -1L;
                dlsTextView19.setTag(null);
                dlsTextView20.setTag(null);
                dlsTextView21.setTag(null);
                dynamicWidget.setTag(null);
                zoomableShapeableImageView.setTag(null);
                topCropImageView.setTag(null);
                constraintLayout13.setTag(null);
                ImageView imageView4 = (ImageView) objArrX9[2];
                this.G = imageView4;
                imageView4.setTag(null);
                imageView3.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX10 = androidx.databinding.z.x(gVar, view, 10, null, null);
                SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX10[4];
                SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX10[8];
                this.z = swiggyTextView;
                this.A = swiggyTextView2;
                this.y = -1L;
                swiggyTextView.setTag(null);
                ((LinearLayout) objArrX10[0]).setTag(null);
                DlsIcon dlsIcon5 = (DlsIcon) objArrX10[1];
                this.x = dlsIcon5;
                dlsIcon5.setTag(null);
                SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX10[2];
                this.B = swiggyTextView3;
                swiggyTextView3.setTag(null);
                SwiggyTextView swiggyTextView4 = (SwiggyTextView) objArrX10[3];
                this.C = swiggyTextView4;
                swiggyTextView4.setTag(null);
                LinearLayout linearLayout4 = (LinearLayout) objArrX10[5];
                this.G = linearLayout4;
                linearLayout4.setTag(null);
                SwiggyTextView swiggyTextView5 = (SwiggyTextView) objArrX10[6];
                this.D = swiggyTextView5;
                swiggyTextView5.setTag(null);
                SwiggyTextView swiggyTextView6 = (SwiggyTextView) objArrX10[7];
                this.E = swiggyTextView6;
                swiggyTextView6.setTag(null);
                View view9 = (View) objArrX10[9];
                this.H = view9;
                view9.setTag(null);
                swiggyTextView2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x018b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0190  */
    /* JADX WARN: Code duplicated, block: B:107:0x0198  */
    /* JADX WARN: Code duplicated, block: B:108:0x019f  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:123:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:127:0x01db  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0201 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0203  */
    /* JADX WARN: Code duplicated, block: B:145:0x020a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0211  */
    /* JADX WARN: Code duplicated, block: B:149:0x0218  */
    /* JADX WARN: Code duplicated, block: B:153:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0225  */
    /* JADX WARN: Code duplicated, block: B:155:0x0228  */
    /* JADX WARN: Code duplicated, block: B:158:0x0230  */
    /* JADX WARN: Code duplicated, block: B:160:0x0252  */
    /* JADX WARN: Code duplicated, block: B:190:0x02ee A[PHI: r54
  0x02ee: PHI (r54v2 long) = (r54v1 long), (r54v8 long) binds: [B:178:0x02d2, B:187:0x02e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:210:0x031b A[PHI: r54
  0x031b: PHI (r54v4 long) = (r54v3 long), (r54v6 long) binds: [B:198:0x0301, B:207:0x0315] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x010d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x012e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:80:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x013f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x014b  */
    /* JADX WARN: Code duplicated, block: B:86:0x014d  */
    /* JADX WARN: Code duplicated, block: B:88:0x015a  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:97:0x0179  */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    private final void Z() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int iM;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str;
        String str2;
        int i8;
        Drawable drawable;
        boolean z;
        Drawable drawable2;
        int iE;
        in.swiggy.android.mxn.databinding.c1 c1Var;
        int i9;
        TextColor textColor;
        boolean z2;
        String str3;
        String str4;
        boolean z3;
        ColorStateList colorStateList;
        TextStyleV2 textStyleV2;
        boolean z4;
        boolean z5;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z6;
        long j8;
        long j9;
        String str5;
        long j10;
        long j11;
        long j12;
        TextStyleV2 textStyleV3;
        int i15;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableInt observableIntF;
        ObservableField observableField2;
        ObservableField observableField3;
        String str6;
        boolean z7;
        ObservableField observableField4;
        ObservableField observableField5;
        in.swiggy.android.searchcommons.tabs.d dVar;
        int i16;
        Drawable drawable3;
        String str7;
        boolean z8;
        int i17;
        long j13;
        ObservableField observableField6;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.searchcommons.tabs.g gVar = (in.swiggy.android.searchcommons.tabs.g) this.x;
        boolean z9 = true;
        if ((4095 & j2) != 0) {
            long j14 = j2 & 3073;
            j3 = 3328;
            if (j14 != 0) {
                if (gVar != null) {
                    observableBoolean = gVar.q;
                    z = gVar.A;
                } else {
                    z = false;
                    observableBoolean = null;
                }
                R(0, observableBoolean);
                if (j14 != 0) {
                    j2 = z ? j2 | 2097152 : j2 | FileUtils.ONE_MB;
                }
                z2 = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & 3073) != 0) {
                    j2 |= z2 ? 32768L : 16384L;
                }
                if ((j2 & FileUtils.ONE_MB) != 0) {
                    j2 |= z2 ? 524288L : 262144L;
                }
            } else {
                z2 = false;
                z = false;
            }
            if ((j2 & 3074) != 0) {
                if (gVar != null) {
                    drawable2 = (Drawable) gVar.Y.getF87262a();
                    observableField6 = gVar.G;
                    i8 = gVar.i();
                } else {
                    observableField6 = null;
                    drawable2 = null;
                    i8 = 0;
                }
                R(1, observableField6);
                str3 = observableField6 != null ? (String) observableField6.e() : null;
            } else {
                str3 = null;
                drawable2 = null;
                i8 = 0;
            }
            if ((j2 & 3076) != 0) {
                ObservableInt observableIntG = gVar != null ? gVar.g() : null;
                j4 = 3200;
                R(2, observableIntG);
                i7 = observableIntG != null ? observableIntG.b : 0;
                if ((j2 & 3072) != 0 || gVar == null) {
                    j5 = 3136;
                    j6 = 8192;
                    iE = 0;
                    c1Var = null;
                    iM = 0;
                    i2 = 0;
                    i3 = 0;
                } else {
                    iE = gVar.e();
                    c1Var = (in.swiggy.android.mxn.databinding.c1) this.G;
                    if (c1Var == null) {
                        j5 = 3136;
                        c1Var = new in.swiggy.android.mxn.databinding.c1(20);
                        this.G = c1Var;
                    } else {
                        j5 = 3136;
                    }
                    c1Var.b = gVar;
                    iM = gVar.m();
                    i2 = gVar.J.b;
                    j6 = 8192;
                    i3 = gVar.K.b;
                }
                j8 = j2 & 3080;
                if (j8 != 0) {
                    if (gVar != null) {
                        observableField5 = gVar.N;
                    } else {
                        observableField5 = null;
                    }
                    R(3, observableField5);
                    if (observableField5 != null) {
                        dVar = (in.swiggy.android.searchcommons.tabs.d) observableField5.e();
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        str7 = dVar.f63534a;
                        ColorStateList colorStateList2 = dVar.f63536d;
                        drawable3 = dVar.f63535c;
                        colorStateList = colorStateList2;
                        i16 = dVar.b;
                    } else {
                        i16 = 0;
                        drawable3 = null;
                        str7 = null;
                        colorStateList = null;
                    }
                    if (dVar != null) {
                        z8 = z9;
                    } else {
                        z8 = false;
                    }
                    if (j8 != 0) {
                        if (z8) {
                            j13 = 131072;
                        } else {
                            j13 = 65536;
                        }
                        j2 |= j13;
                    }
                    if (z8) {
                        i17 = 0;
                    } else {
                        i17 = 8;
                    }
                    i6 = i17;
                    i5 = i16;
                    String str8 = str7;
                    drawable = drawable3;
                    j2 = j2;
                    str4 = str8;
                } else {
                    i5 = 0;
                    drawable = null;
                    i6 = 0;
                    str4 = null;
                    colorStateList = null;
                }
                j9 = j2;
                if ((j2 & 3088) == 0) {
                    str5 = null;
                } else {
                    if (gVar != null) {
                        observableField4 = gVar.H;
                    } else {
                        observableField4 = null;
                    }
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str5 = (String) observableField4.e();
                    } else {
                        str5 = null;
                    }
                }
                j10 = j9 & 3104;
                str2 = str5;
                if (j10 != 0) {
                    if (gVar != null) {
                        observableField3 = gVar.r;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        str6 = (String) observableField3.e();
                    } else {
                        str6 = null;
                    }
                    if (str6 != null) {
                        z7 = z9;
                    } else {
                        z7 = false;
                    }
                    if (j10 != 0) {
                        if (z7) {
                            j9 |= j6;
                        } else {
                            j9 |= 4096;
                        }
                    }
                    long j15 = j9;
                    str = str6;
                    z3 = z7;
                    j11 = j15;
                } else {
                    j11 = j9;
                    str = null;
                    z3 = false;
                }
                if ((j11 & j5) != 0) {
                    j12 = j11;
                    if (gVar != null) {
                        observableField2 = gVar.M;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    textStyleV3 = observableField2 != null ? (TextStyleV2) observableField2.e() : null;
                    if ((j12 & j4) != 0) {
                        if (gVar != null) {
                            observableIntF = gVar.f();
                        } else {
                            observableIntF = null;
                        }
                        textStyleV2 = textStyleV3;
                        R(7, observableIntF);
                        i15 = observableIntF != null ? observableIntF.b : 0;
                        if ((j12 & 3328) != 0) {
                            if (gVar != null) {
                                observableField = gVar.f63557i;
                            } else {
                                observableField = null;
                            }
                            i4 = i15;
                            R(8, observableField);
                            textColor = observableField != null ? (TextColor) observableField.e() : null;
                            if ((j12 & 3584) == 0) {
                                i9 = 0;
                            } else {
                                if (gVar != null) {
                                    observableInt = gVar.I;
                                } else {
                                    observableInt = null;
                                }
                                R(9, observableInt);
                                if (observableInt != null) {
                                    i9 = observableInt.b;
                                } else {
                                    i9 = 0;
                                }
                            }
                            j7 = j12;
                        } else {
                            i4 = i15;
                        }
                        if ((j12 & 3584) == 0) {
                            i9 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = gVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        j7 = j12;
                    } else {
                        textStyleV2 = textStyleV3;
                    }
                    if ((j12 & 3328) != 0) {
                        if (gVar != null) {
                            observableField = gVar.f63557i;
                        } else {
                            observableField = null;
                        }
                        i4 = i15;
                        R(8, observableField);
                        if (observableField != null) {
                        }
                        if ((j12 & 3584) == 0) {
                            i9 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = gVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        j7 = j12;
                    } else {
                        i4 = i15;
                    }
                    if ((j12 & 3584) == 0) {
                        i9 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = gVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    j7 = j12;
                } else {
                    j12 = j11;
                }
                if ((j12 & j4) != 0) {
                    if (gVar != null) {
                        observableIntF = gVar.f();
                    } else {
                        observableIntF = null;
                    }
                    textStyleV2 = textStyleV3;
                    R(7, observableIntF);
                    if (observableIntF != null) {
                    }
                    if ((j12 & 3328) != 0) {
                        if (gVar != null) {
                            observableField = gVar.f63557i;
                        } else {
                            observableField = null;
                        }
                        i4 = i15;
                        R(8, observableField);
                        if (observableField != null) {
                        }
                        if ((j12 & 3584) == 0) {
                            i9 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = gVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        j7 = j12;
                    } else {
                        i4 = i15;
                    }
                    if ((j12 & 3584) == 0) {
                        i9 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = gVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    j7 = j12;
                } else {
                    textStyleV2 = textStyleV3;
                }
                if ((j12 & 3328) != 0) {
                    if (gVar != null) {
                        observableField = gVar.f63557i;
                    } else {
                        observableField = null;
                    }
                    i4 = i15;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    if ((j12 & 3584) == 0) {
                        i9 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = gVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    j7 = j12;
                } else {
                    i4 = i15;
                }
                if ((j12 & 3584) == 0) {
                    i9 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = gVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                j7 = j12;
            } else {
                z9 = true;
                j4 = 3200;
            }
            if ((j2 & 3072) != 0) {
                j5 = 3136;
                j6 = 8192;
                iE = 0;
                c1Var = null;
                iM = 0;
                i2 = 0;
                i3 = 0;
            } else {
                j5 = 3136;
                j6 = 8192;
                iE = 0;
                c1Var = null;
                iM = 0;
                i2 = 0;
                i3 = 0;
            }
            j8 = j2 & 3080;
            if (j8 != 0) {
                if (gVar != null) {
                    observableField5 = gVar.N;
                } else {
                    observableField5 = null;
                }
                R(3, observableField5);
                if (observableField5 != null) {
                    dVar = (in.swiggy.android.searchcommons.tabs.d) observableField5.e();
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    str7 = dVar.f63534a;
                    ColorStateList colorStateList3 = dVar.f63536d;
                    drawable3 = dVar.f63535c;
                    colorStateList = colorStateList3;
                    i16 = dVar.b;
                } else {
                    i16 = 0;
                    drawable3 = null;
                    str7 = null;
                    colorStateList = null;
                }
                if (dVar != null) {
                    z8 = z9;
                } else {
                    z8 = false;
                }
                if (j8 != 0) {
                    if (z8) {
                        j13 = 131072;
                    } else {
                        j13 = 65536;
                    }
                    j2 |= j13;
                }
                if (z8) {
                    i17 = 0;
                } else {
                    i17 = 8;
                }
                i6 = i17;
                i5 = i16;
                String str9 = str7;
                drawable = drawable3;
                j2 = j2;
                str4 = str9;
            } else {
                i5 = 0;
                drawable = null;
                i6 = 0;
                str4 = null;
                colorStateList = null;
            }
            j9 = j2;
            if ((j2 & 3088) == 0) {
                str5 = null;
            } else {
                if (gVar != null) {
                    observableField4 = gVar.H;
                } else {
                    observableField4 = null;
                }
                R(4, observableField4);
                if (observableField4 != null) {
                    str5 = (String) observableField4.e();
                } else {
                    str5 = null;
                }
            }
            j10 = j9 & 3104;
            str2 = str5;
            if (j10 != 0) {
                if (gVar != null) {
                    observableField3 = gVar.r;
                } else {
                    observableField3 = null;
                }
                R(5, observableField3);
                if (observableField3 != null) {
                    str6 = (String) observableField3.e();
                } else {
                    str6 = null;
                }
                if (str6 != null) {
                    z7 = z9;
                } else {
                    z7 = false;
                }
                if (j10 != 0) {
                    if (z7) {
                        j9 |= j6;
                    } else {
                        j9 |= 4096;
                    }
                }
                long j16 = j9;
                str = str6;
                z3 = z7;
                j11 = j16;
            } else {
                j11 = j9;
                str = null;
                z3 = false;
            }
            if ((j11 & j5) != 0) {
                j12 = j11;
                if (gVar != null) {
                    observableField2 = gVar.M;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                }
                if ((j12 & j4) != 0) {
                    if (gVar != null) {
                        observableIntF = gVar.f();
                    } else {
                        observableIntF = null;
                    }
                    textStyleV2 = textStyleV3;
                    R(7, observableIntF);
                    if (observableIntF != null) {
                    }
                    if ((j12 & 3328) != 0) {
                        if (gVar != null) {
                            observableField = gVar.f63557i;
                        } else {
                            observableField = null;
                        }
                        i4 = i15;
                        R(8, observableField);
                        if (observableField != null) {
                        }
                        if ((j12 & 3584) == 0) {
                            i9 = 0;
                        } else {
                            if (gVar != null) {
                                observableInt = gVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                i9 = observableInt.b;
                            } else {
                                i9 = 0;
                            }
                        }
                        j7 = j12;
                    } else {
                        i4 = i15;
                    }
                    if ((j12 & 3584) == 0) {
                        i9 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = gVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    j7 = j12;
                } else {
                    textStyleV2 = textStyleV3;
                }
                if ((j12 & 3328) != 0) {
                    if (gVar != null) {
                        observableField = gVar.f63557i;
                    } else {
                        observableField = null;
                    }
                    i4 = i15;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    if ((j12 & 3584) == 0) {
                        i9 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = gVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    j7 = j12;
                } else {
                    i4 = i15;
                }
                if ((j12 & 3584) == 0) {
                    i9 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = gVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                j7 = j12;
            } else {
                j12 = j11;
            }
            if ((j12 & j4) != 0) {
                if (gVar != null) {
                    observableIntF = gVar.f();
                } else {
                    observableIntF = null;
                }
                textStyleV2 = textStyleV3;
                R(7, observableIntF);
                if (observableIntF != null) {
                }
                if ((j12 & 3328) != 0) {
                    if (gVar != null) {
                        observableField = gVar.f63557i;
                    } else {
                        observableField = null;
                    }
                    i4 = i15;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    if ((j12 & 3584) == 0) {
                        i9 = 0;
                    } else {
                        if (gVar != null) {
                            observableInt = gVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            i9 = observableInt.b;
                        } else {
                            i9 = 0;
                        }
                    }
                    j7 = j12;
                } else {
                    i4 = i15;
                }
                if ((j12 & 3584) == 0) {
                    i9 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = gVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                j7 = j12;
            } else {
                textStyleV2 = textStyleV3;
            }
            if ((j12 & 3328) != 0) {
                if (gVar != null) {
                    observableField = gVar.f63557i;
                } else {
                    observableField = null;
                }
                i4 = i15;
                R(8, observableField);
                if (observableField != null) {
                }
                if ((j12 & 3584) == 0) {
                    i9 = 0;
                } else {
                    if (gVar != null) {
                        observableInt = gVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        i9 = observableInt.b;
                    } else {
                        i9 = 0;
                    }
                }
                j7 = j12;
            } else {
                i4 = i15;
            }
            if ((j12 & 3584) == 0) {
                i9 = 0;
            } else {
                if (gVar != null) {
                    observableInt = gVar.I;
                } else {
                    observableInt = null;
                }
                R(9, observableInt);
                if (observableInt != null) {
                    i9 = observableInt.b;
                } else {
                    i9 = 0;
                }
            }
            j7 = j12;
        } else {
            z9 = true;
            j3 = 3328;
            j4 = 3200;
            j5 = 3136;
            j6 = 8192;
            j7 = j2;
            iM = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            str = null;
            str2 = null;
            i8 = 0;
            drawable = null;
            z = false;
            drawable2 = null;
            iE = 0;
            c1Var = null;
            i9 = 0;
            textColor = null;
            z2 = false;
            str3 = null;
            str4 = null;
            z3 = false;
            colorStateList = null;
            textStyleV2 = null;
        }
        if ((j7 & j6) != 0) {
            if (str != null) {
                int length = str.length();
                z4 = z;
                int iCharCount = 0;
                while (true) {
                    if (iCharCount >= length) {
                        z6 = z9;
                        break;
                    } else {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (Character.isWhitespace(iCodePointAt)) {
                            iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                        }
                    }
                }
                z5 = !z6;
            } else {
                z4 = z;
            }
            z6 = false;
            z5 = !z6;
        } else {
            z4 = z;
            z5 = false;
        }
        long j17 = j7 & 3073;
        if (j17 == 0) {
            i10 = 0;
        } else {
            boolean z10 = z2 ? z4 : false;
            if (j17 != 0) {
                j7 |= z10 ? 8388608L : 4194304L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 4;
            }
        }
        int i18 = ((j7 & FileUtils.ONE_MB) == 0 || z2) ? 0 : 4;
        long j18 = j7 & 3104;
        if (j18 == 0) {
            i11 = 0;
        } else {
            if (!z3) {
                z5 = false;
            }
            if (j18 != 0) {
                j7 |= z5 ? 33554432L : 16777216L;
            }
            if (z5) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        long j19 = j7 & 3073;
        if (j19 != 0) {
            i12 = z4 ? 8 : i18;
        } else {
            i12 = 0;
        }
        if ((j7 & 3076) != 0) {
            kotlin.jvm.internal.m.k0(i7, (CardView) this.z);
            kotlin.jvm.internal.m.c0(i7, (CardView) this.z);
        }
        if ((j7 & j4) != 0) {
            ((CardView) this.z).setRadius(i4);
        }
        if ((j7 & 3088) != 0 && androidx.databinding.z.p >= 4) {
            ((AppCompatImageView) this.A).setContentDescription(str2);
        }
        if ((j7 & 3074) != 0) {
            float f2 = i8;
            i14 = iE;
            i13 = i10;
            com.google.android.play.core.splitinstall.l.F((AppCompatImageView) this.A, str3, f2, f2, drawable2, BucketKey$BucketKeyValue.AGGRESSIVE);
        } else {
            i13 = i10;
            i14 = iE;
        }
        if ((j7 & 3072) != 0) {
            com.facebook.appevents.c.k0((View) this.H, iM);
            com.facebook.appevents.c.l0(this.B, iM);
            com.facebook.appevents.c.l0((ConstraintLayout) this.D, i14);
            in.swiggy.android.widget.grid.rxcards.view.di.b.l0((ConstraintLayout) this.D, z4);
            com.facebook.appevents.c.o0((ConstraintLayout) this.D, c1Var);
            androidx.compose.foundation.text.contextmenu.internal.z.T((ConstraintLayout) this.D, i2);
            kotlin.jvm.internal.m.f0((ConstraintLayout) this.D, i3);
        }
        if ((j7 & 3584) != 0 && androidx.databinding.z.p >= 21) {
            ((View) this.H).setBackgroundTintList(ColorStateList.valueOf(i9));
            this.B.setBackgroundTintList(ColorStateList.valueOf(i9));
        }
        if (j19 != 0) {
            kotlin.jvm.internal.m.d((View) this.H, i12);
            kotlin.jvm.internal.m.d(this.B, i13);
        }
        if ((j7 & 3104) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
            kotlin.jvm.internal.m.d((DlsTextView) this.C, i11);
        }
        if ((j7 & j5) != 0) {
            ((DlsTextView) this.C).setTextStyleV2(textStyleV2);
        }
        if ((j7 & j3) != 0) {
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor);
        }
        if ((j7 & 3080) != 0) {
            kotlin.jvm.internal.m.c0(i5, (FrameLayout) this.E);
            ((FrameLayout) this.E).setBackground(drawable);
            kotlin.jvm.internal.m.d((FrameLayout) this.E, i6);
            androidx.compose.foundation.text.contextmenu.internal.z.D((AppCompatImageView) this.F, str4);
            if (androidx.databinding.z.p >= 21) {
                ((AppCompatImageView) this.F).setImageTintList(colorStateList);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0189  */
    /* JADX WARN: Code duplicated, block: B:103:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:106:0x0199  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01be  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:122:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:140:0x0201  */
    /* JADX WARN: Code duplicated, block: B:144:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x020c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0213  */
    /* JADX WARN: Code duplicated, block: B:150:0x021a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0221  */
    /* JADX WARN: Code duplicated, block: B:155:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x022e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0231  */
    /* JADX WARN: Code duplicated, block: B:160:0x0239  */
    /* JADX WARN: Code duplicated, block: B:161:0x0256  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ed A[PHI: r48
  0x02ed: PHI (r48v2 long) = (r48v1 long), (r48v8 long) binds: [B:179:0x02d1, B:188:0x02e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:211:0x031a A[PHI: r48
  0x031a: PHI (r48v4 long) = (r48v3 long), (r48v6 long) binds: [B:199:0x0300, B:208:0x0314] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:68:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:73:0x0120  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0137  */
    /* JADX WARN: Code duplicated, block: B:79:0x0140  */
    /* JADX WARN: Code duplicated, block: B:80:0x0143  */
    /* JADX WARN: Code duplicated, block: B:82:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x014e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0154  */
    /* JADX WARN: Code duplicated, block: B:88:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163  */
    /* JADX WARN: Code duplicated, block: B:93:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0177  */
    /* JADX WARN: Code duplicated, block: B:96:0x017b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0182  */
    private final void a0() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iIntValue;
        int i8;
        String str;
        String str2;
        String str3;
        in.swiggy.android.mxn.databinding.c1 c1Var;
        Drawable drawable;
        Drawable drawable2;
        boolean z;
        TextColor textColor;
        int i9;
        String str4;
        boolean z2;
        ColorStateList colorStateList;
        boolean z3;
        TextStyleV2 textStyleV2;
        int i10;
        in.swiggy.android.mxn.databinding.c1 c1Var2;
        boolean z4;
        char c2;
        int i11;
        int i12;
        Drawable drawable3;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String str5;
        Drawable drawable4;
        int i13;
        int iM;
        int i14;
        int i15;
        long j7;
        int i16;
        Drawable drawable5;
        int i17;
        long j8;
        String str6;
        long j9;
        String str7;
        long j10;
        String str8;
        long j11;
        TextStyleV2 textStyleV3;
        int i18;
        int i19;
        TextColor textColor2;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableInt observableIntF;
        ObservableField observableField2;
        ObservableField observableField3;
        String str9;
        boolean z9;
        ObservableField observableField4;
        ObservableField observableField5;
        in.swiggy.android.searchcommons.tabs.d dVar;
        int i20;
        Drawable drawable6;
        String str10;
        boolean z10;
        int i21;
        long j12;
        ObservableField observableField6;
        ObservableBoolean observableBoolean;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.searchcommons.tabs.i iVar = (in.swiggy.android.searchcommons.tabs.i) this.x;
        int i22 = 21;
        boolean z11 = true;
        if ((4095 & j2) != 0) {
            long j13 = j2 & 3073;
            j3 = 3328;
            if (j13 != 0) {
                if (iVar != null) {
                    observableBoolean = iVar.q;
                    z8 = iVar.A;
                } else {
                    z8 = false;
                    observableBoolean = null;
                }
                R(0, observableBoolean);
                if (j13 != 0) {
                    j2 = z8 ? j2 | 2097152 : j2 | FileUtils.ONE_MB;
                }
                z7 = observableBoolean != null ? observableBoolean.b : false;
                if ((j2 & 3073) != 0) {
                    j2 |= z7 ? 32768L : 16384L;
                }
                if ((j2 & FileUtils.ONE_MB) != 0) {
                    j2 |= z7 ? 524288L : 262144L;
                }
            } else {
                z7 = false;
                z8 = false;
            }
            if ((j2 & 3074) != 0) {
                if (iVar != null) {
                    drawable4 = (Drawable) iVar.Y.getF87262a();
                    observableField6 = iVar.G;
                    i13 = iVar.i();
                } else {
                    observableField6 = null;
                    drawable4 = null;
                    i13 = 0;
                }
                R(1, observableField6);
                str5 = observableField6 != null ? (String) observableField6.e() : null;
            } else {
                str5 = null;
                drawable4 = null;
                i13 = 0;
            }
            if ((j2 & 3076) != 0) {
                ObservableInt observableIntG = iVar != null ? iVar.g() : null;
                j4 = 3200;
                R(2, observableIntG);
                i8 = observableIntG != null ? observableIntG.b : 0;
                if ((j2 & 3072) != 0 || iVar == null) {
                    j5 = 3136;
                    iIntValue = 0;
                    c1Var = null;
                    iM = 0;
                    i14 = 0;
                    i15 = 0;
                } else {
                    c1Var = (in.swiggy.android.mxn.databinding.c1) this.G;
                    if (c1Var == null) {
                        c1Var = new in.swiggy.android.mxn.databinding.c1(i22);
                        this.G = c1Var;
                    }
                    c1Var.b = iVar;
                    iM = iVar.m();
                    j5 = 3136;
                    i14 = iVar.J.b;
                    i15 = iVar.K.b;
                    iIntValue = iVar.A ? ((Number) iVar.T.getF87262a()).intValue() : 0;
                }
                j7 = j2 & 3080;
                if (j7 != 0) {
                    if (iVar != null) {
                        observableField5 = iVar.N;
                    } else {
                        observableField5 = null;
                    }
                    R(3, observableField5);
                    if (observableField5 != null) {
                        dVar = (in.swiggy.android.searchcommons.tabs.d) observableField5.e();
                    } else {
                        dVar = null;
                    }
                    if (dVar != null) {
                        str10 = dVar.f63534a;
                        ColorStateList colorStateList2 = dVar.f63536d;
                        drawable6 = dVar.f63535c;
                        colorStateList = colorStateList2;
                        i20 = dVar.b;
                    } else {
                        i20 = 0;
                        drawable6 = null;
                        str10 = null;
                        colorStateList = null;
                    }
                    if (dVar != null) {
                        z10 = z11;
                    } else {
                        z10 = false;
                    }
                    if (j7 != 0) {
                        if (z10) {
                            j12 = 131072;
                        } else {
                            j12 = 65536;
                        }
                        j2 |= j12;
                    }
                    if (z10) {
                        i21 = 0;
                    } else {
                        i21 = 8;
                    }
                    i17 = i21;
                    i16 = i20;
                    String str11 = str10;
                    drawable5 = drawable6;
                    j2 = j2;
                    str4 = str11;
                } else {
                    i16 = 0;
                    drawable5 = null;
                    i17 = 0;
                    str4 = null;
                    colorStateList = null;
                }
                j8 = j2;
                if ((j2 & 3088) == 0) {
                    str6 = null;
                } else {
                    if (iVar != null) {
                        observableField4 = iVar.H;
                    } else {
                        observableField4 = null;
                    }
                    R(4, observableField4);
                    if (observableField4 != null) {
                        str6 = (String) observableField4.e();
                    } else {
                        str6 = null;
                    }
                }
                j9 = j8 & 3104;
                str7 = str6;
                if (j9 != 0) {
                    if (iVar != null) {
                        observableField3 = iVar.r;
                    } else {
                        observableField3 = null;
                    }
                    R(5, observableField3);
                    if (observableField3 != null) {
                        str9 = (String) observableField3.e();
                    } else {
                        str9 = null;
                    }
                    if (str9 != null) {
                        z9 = z11;
                    } else {
                        z9 = false;
                    }
                    if (j9 != 0) {
                        if (z9) {
                            j8 |= 8192;
                        } else {
                            j8 |= 4096;
                        }
                    }
                    long j14 = j8;
                    str8 = str9;
                    z3 = z9;
                    j10 = j14;
                } else {
                    j10 = j8;
                    str8 = null;
                    z3 = false;
                }
                if ((j10 & j5) != 0) {
                    j11 = j10;
                    if (iVar != null) {
                        observableField2 = iVar.M;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    textStyleV3 = observableField2 != null ? (TextStyleV2) observableField2.e() : null;
                    if ((j11 & j4) != 0) {
                        if (iVar != null) {
                            observableIntF = iVar.f();
                        } else {
                            observableIntF = null;
                        }
                        textStyleV2 = textStyleV3;
                        R(7, observableIntF);
                        i18 = observableIntF != null ? observableIntF.b : 0;
                        if ((j11 & 3328) != 0) {
                            if (iVar != null) {
                                observableField = iVar.f63557i;
                            } else {
                                observableField = null;
                            }
                            i19 = i18;
                            R(8, observableField);
                            textColor2 = observableField != null ? (TextColor) observableField.e() : null;
                            if ((j11 & 3584) == 0) {
                                textColor = textColor2;
                                i2 = iM;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable = drawable5;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                i6 = i16;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                i5 = i19;
                                str = str8;
                                j6 = j11;
                                i9 = 0;
                            } else {
                                if (iVar != null) {
                                    observableInt = iVar.I;
                                } else {
                                    observableInt = null;
                                }
                                R(9, observableInt);
                                if (observableInt != null) {
                                    textColor = textColor2;
                                    i3 = i14;
                                    i4 = i15;
                                    i10 = i17;
                                    drawable2 = drawable4;
                                    z = z8;
                                    str2 = str7;
                                    z2 = z7;
                                    str3 = str5;
                                    i7 = i13;
                                    str = str8;
                                    i9 = observableInt.b;
                                    i2 = iM;
                                    drawable = drawable5;
                                    i6 = i16;
                                    i5 = i19;
                                    j6 = j11;
                                } else {
                                    textColor = textColor2;
                                    i2 = iM;
                                    i3 = i14;
                                    i4 = i15;
                                    i10 = i17;
                                    drawable = drawable5;
                                    drawable2 = drawable4;
                                    z = z8;
                                    str2 = str7;
                                    i6 = i16;
                                    z2 = z7;
                                    str3 = str5;
                                    i7 = i13;
                                    i5 = i19;
                                    str = str8;
                                    j6 = j11;
                                    i9 = 0;
                                }
                            }
                        } else {
                            i19 = i18;
                        }
                        if ((j11 & 3584) == 0) {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        } else {
                            if (iVar != null) {
                                observableInt = iVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                textColor = textColor2;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                str = str8;
                                i9 = observableInt.b;
                                i2 = iM;
                                drawable = drawable5;
                                i6 = i16;
                                i5 = i19;
                                j6 = j11;
                            } else {
                                textColor = textColor2;
                                i2 = iM;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable = drawable5;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                i6 = i16;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                i5 = i19;
                                str = str8;
                                j6 = j11;
                                i9 = 0;
                            }
                        }
                    } else {
                        textStyleV2 = textStyleV3;
                    }
                    if ((j11 & 3328) != 0) {
                        if (iVar != null) {
                            observableField = iVar.f63557i;
                        } else {
                            observableField = null;
                        }
                        i19 = i18;
                        R(8, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & 3584) == 0) {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        } else {
                            if (iVar != null) {
                                observableInt = iVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                textColor = textColor2;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                str = str8;
                                i9 = observableInt.b;
                                i2 = iM;
                                drawable = drawable5;
                                i6 = i16;
                                i5 = i19;
                                j6 = j11;
                            } else {
                                textColor = textColor2;
                                i2 = iM;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable = drawable5;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                i6 = i16;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                i5 = i19;
                                str = str8;
                                j6 = j11;
                                i9 = 0;
                            }
                        }
                    } else {
                        i19 = i18;
                    }
                    if ((j11 & 3584) == 0) {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt = iVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            textColor = textColor2;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            str = str8;
                            i9 = observableInt.b;
                            i2 = iM;
                            drawable = drawable5;
                            i6 = i16;
                            i5 = i19;
                            j6 = j11;
                        } else {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        }
                    }
                } else {
                    j11 = j10;
                }
                if ((j11 & j4) != 0) {
                    if (iVar != null) {
                        observableIntF = iVar.f();
                    } else {
                        observableIntF = null;
                    }
                    textStyleV2 = textStyleV3;
                    R(7, observableIntF);
                    if (observableIntF != null) {
                    }
                    if ((j11 & 3328) != 0) {
                        if (iVar != null) {
                            observableField = iVar.f63557i;
                        } else {
                            observableField = null;
                        }
                        i19 = i18;
                        R(8, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & 3584) == 0) {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        } else {
                            if (iVar != null) {
                                observableInt = iVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                textColor = textColor2;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                str = str8;
                                i9 = observableInt.b;
                                i2 = iM;
                                drawable = drawable5;
                                i6 = i16;
                                i5 = i19;
                                j6 = j11;
                            } else {
                                textColor = textColor2;
                                i2 = iM;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable = drawable5;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                i6 = i16;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                i5 = i19;
                                str = str8;
                                j6 = j11;
                                i9 = 0;
                            }
                        }
                    } else {
                        i19 = i18;
                    }
                    if ((j11 & 3584) == 0) {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt = iVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            textColor = textColor2;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            str = str8;
                            i9 = observableInt.b;
                            i2 = iM;
                            drawable = drawable5;
                            i6 = i16;
                            i5 = i19;
                            j6 = j11;
                        } else {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        }
                    }
                } else {
                    textStyleV2 = textStyleV3;
                }
                if ((j11 & 3328) != 0) {
                    if (iVar != null) {
                        observableField = iVar.f63557i;
                    } else {
                        observableField = null;
                    }
                    i19 = i18;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & 3584) == 0) {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt = iVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            textColor = textColor2;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            str = str8;
                            i9 = observableInt.b;
                            i2 = iM;
                            drawable = drawable5;
                            i6 = i16;
                            i5 = i19;
                            j6 = j11;
                        } else {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        }
                    }
                } else {
                    i19 = i18;
                }
                if ((j11 & 3584) == 0) {
                    textColor = textColor2;
                    i2 = iM;
                    i3 = i14;
                    i4 = i15;
                    i10 = i17;
                    drawable = drawable5;
                    drawable2 = drawable4;
                    z = z8;
                    str2 = str7;
                    i6 = i16;
                    z2 = z7;
                    str3 = str5;
                    i7 = i13;
                    i5 = i19;
                    str = str8;
                    j6 = j11;
                    i9 = 0;
                } else {
                    if (iVar != null) {
                        observableInt = iVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        textColor = textColor2;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        str = str8;
                        i9 = observableInt.b;
                        i2 = iM;
                        drawable = drawable5;
                        i6 = i16;
                        i5 = i19;
                        j6 = j11;
                    } else {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    }
                }
            } else {
                z11 = true;
                j4 = 3200;
            }
            if ((j2 & 3072) != 0) {
                j5 = 3136;
                iIntValue = 0;
                c1Var = null;
                iM = 0;
                i14 = 0;
                i15 = 0;
            } else {
                j5 = 3136;
                iIntValue = 0;
                c1Var = null;
                iM = 0;
                i14 = 0;
                i15 = 0;
            }
            j7 = j2 & 3080;
            if (j7 != 0) {
                if (iVar != null) {
                    observableField5 = iVar.N;
                } else {
                    observableField5 = null;
                }
                R(3, observableField5);
                if (observableField5 != null) {
                    dVar = (in.swiggy.android.searchcommons.tabs.d) observableField5.e();
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    str10 = dVar.f63534a;
                    ColorStateList colorStateList3 = dVar.f63536d;
                    drawable6 = dVar.f63535c;
                    colorStateList = colorStateList3;
                    i20 = dVar.b;
                } else {
                    i20 = 0;
                    drawable6 = null;
                    str10 = null;
                    colorStateList = null;
                }
                if (dVar != null) {
                    z10 = z11;
                } else {
                    z10 = false;
                }
                if (j7 != 0) {
                    if (z10) {
                        j12 = 131072;
                    } else {
                        j12 = 65536;
                    }
                    j2 |= j12;
                }
                if (z10) {
                    i21 = 0;
                } else {
                    i21 = 8;
                }
                i17 = i21;
                i16 = i20;
                String str12 = str10;
                drawable5 = drawable6;
                j2 = j2;
                str4 = str12;
            } else {
                i16 = 0;
                drawable5 = null;
                i17 = 0;
                str4 = null;
                colorStateList = null;
            }
            j8 = j2;
            if ((j2 & 3088) == 0) {
                str6 = null;
            } else {
                if (iVar != null) {
                    observableField4 = iVar.H;
                } else {
                    observableField4 = null;
                }
                R(4, observableField4);
                if (observableField4 != null) {
                    str6 = (String) observableField4.e();
                } else {
                    str6 = null;
                }
            }
            j9 = j8 & 3104;
            str7 = str6;
            if (j9 != 0) {
                if (iVar != null) {
                    observableField3 = iVar.r;
                } else {
                    observableField3 = null;
                }
                R(5, observableField3);
                if (observableField3 != null) {
                    str9 = (String) observableField3.e();
                } else {
                    str9 = null;
                }
                if (str9 != null) {
                    z9 = z11;
                } else {
                    z9 = false;
                }
                if (j9 != 0) {
                    if (z9) {
                        j8 |= 8192;
                    } else {
                        j8 |= 4096;
                    }
                }
                long j15 = j8;
                str8 = str9;
                z3 = z9;
                j10 = j15;
            } else {
                j10 = j8;
                str8 = null;
                z3 = false;
            }
            if ((j10 & j5) != 0) {
                j11 = j10;
                if (iVar != null) {
                    observableField2 = iVar.M;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                }
                if ((j11 & j4) != 0) {
                    if (iVar != null) {
                        observableIntF = iVar.f();
                    } else {
                        observableIntF = null;
                    }
                    textStyleV2 = textStyleV3;
                    R(7, observableIntF);
                    if (observableIntF != null) {
                    }
                    if ((j11 & 3328) != 0) {
                        if (iVar != null) {
                            observableField = iVar.f63557i;
                        } else {
                            observableField = null;
                        }
                        i19 = i18;
                        R(8, observableField);
                        if (observableField != null) {
                        }
                        if ((j11 & 3584) == 0) {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        } else {
                            if (iVar != null) {
                                observableInt = iVar.I;
                            } else {
                                observableInt = null;
                            }
                            R(9, observableInt);
                            if (observableInt != null) {
                                textColor = textColor2;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                str = str8;
                                i9 = observableInt.b;
                                i2 = iM;
                                drawable = drawable5;
                                i6 = i16;
                                i5 = i19;
                                j6 = j11;
                            } else {
                                textColor = textColor2;
                                i2 = iM;
                                i3 = i14;
                                i4 = i15;
                                i10 = i17;
                                drawable = drawable5;
                                drawable2 = drawable4;
                                z = z8;
                                str2 = str7;
                                i6 = i16;
                                z2 = z7;
                                str3 = str5;
                                i7 = i13;
                                i5 = i19;
                                str = str8;
                                j6 = j11;
                                i9 = 0;
                            }
                        }
                    } else {
                        i19 = i18;
                    }
                    if ((j11 & 3584) == 0) {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt = iVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            textColor = textColor2;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            str = str8;
                            i9 = observableInt.b;
                            i2 = iM;
                            drawable = drawable5;
                            i6 = i16;
                            i5 = i19;
                            j6 = j11;
                        } else {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        }
                    }
                } else {
                    textStyleV2 = textStyleV3;
                }
                if ((j11 & 3328) != 0) {
                    if (iVar != null) {
                        observableField = iVar.f63557i;
                    } else {
                        observableField = null;
                    }
                    i19 = i18;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & 3584) == 0) {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt = iVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            textColor = textColor2;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            str = str8;
                            i9 = observableInt.b;
                            i2 = iM;
                            drawable = drawable5;
                            i6 = i16;
                            i5 = i19;
                            j6 = j11;
                        } else {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        }
                    }
                } else {
                    i19 = i18;
                }
                if ((j11 & 3584) == 0) {
                    textColor = textColor2;
                    i2 = iM;
                    i3 = i14;
                    i4 = i15;
                    i10 = i17;
                    drawable = drawable5;
                    drawable2 = drawable4;
                    z = z8;
                    str2 = str7;
                    i6 = i16;
                    z2 = z7;
                    str3 = str5;
                    i7 = i13;
                    i5 = i19;
                    str = str8;
                    j6 = j11;
                    i9 = 0;
                } else {
                    if (iVar != null) {
                        observableInt = iVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        textColor = textColor2;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        str = str8;
                        i9 = observableInt.b;
                        i2 = iM;
                        drawable = drawable5;
                        i6 = i16;
                        i5 = i19;
                        j6 = j11;
                    } else {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    }
                }
            } else {
                j11 = j10;
            }
            if ((j11 & j4) != 0) {
                if (iVar != null) {
                    observableIntF = iVar.f();
                } else {
                    observableIntF = null;
                }
                textStyleV2 = textStyleV3;
                R(7, observableIntF);
                if (observableIntF != null) {
                }
                if ((j11 & 3328) != 0) {
                    if (iVar != null) {
                        observableField = iVar.f63557i;
                    } else {
                        observableField = null;
                    }
                    i19 = i18;
                    R(8, observableField);
                    if (observableField != null) {
                    }
                    if ((j11 & 3584) == 0) {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    } else {
                        if (iVar != null) {
                            observableInt = iVar.I;
                        } else {
                            observableInt = null;
                        }
                        R(9, observableInt);
                        if (observableInt != null) {
                            textColor = textColor2;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            str = str8;
                            i9 = observableInt.b;
                            i2 = iM;
                            drawable = drawable5;
                            i6 = i16;
                            i5 = i19;
                            j6 = j11;
                        } else {
                            textColor = textColor2;
                            i2 = iM;
                            i3 = i14;
                            i4 = i15;
                            i10 = i17;
                            drawable = drawable5;
                            drawable2 = drawable4;
                            z = z8;
                            str2 = str7;
                            i6 = i16;
                            z2 = z7;
                            str3 = str5;
                            i7 = i13;
                            i5 = i19;
                            str = str8;
                            j6 = j11;
                            i9 = 0;
                        }
                    }
                } else {
                    i19 = i18;
                }
                if ((j11 & 3584) == 0) {
                    textColor = textColor2;
                    i2 = iM;
                    i3 = i14;
                    i4 = i15;
                    i10 = i17;
                    drawable = drawable5;
                    drawable2 = drawable4;
                    z = z8;
                    str2 = str7;
                    i6 = i16;
                    z2 = z7;
                    str3 = str5;
                    i7 = i13;
                    i5 = i19;
                    str = str8;
                    j6 = j11;
                    i9 = 0;
                } else {
                    if (iVar != null) {
                        observableInt = iVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        textColor = textColor2;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        str = str8;
                        i9 = observableInt.b;
                        i2 = iM;
                        drawable = drawable5;
                        i6 = i16;
                        i5 = i19;
                        j6 = j11;
                    } else {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    }
                }
            } else {
                textStyleV2 = textStyleV3;
            }
            if ((j11 & 3328) != 0) {
                if (iVar != null) {
                    observableField = iVar.f63557i;
                } else {
                    observableField = null;
                }
                i19 = i18;
                R(8, observableField);
                if (observableField != null) {
                }
                if ((j11 & 3584) == 0) {
                    textColor = textColor2;
                    i2 = iM;
                    i3 = i14;
                    i4 = i15;
                    i10 = i17;
                    drawable = drawable5;
                    drawable2 = drawable4;
                    z = z8;
                    str2 = str7;
                    i6 = i16;
                    z2 = z7;
                    str3 = str5;
                    i7 = i13;
                    i5 = i19;
                    str = str8;
                    j6 = j11;
                    i9 = 0;
                } else {
                    if (iVar != null) {
                        observableInt = iVar.I;
                    } else {
                        observableInt = null;
                    }
                    R(9, observableInt);
                    if (observableInt != null) {
                        textColor = textColor2;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        str = str8;
                        i9 = observableInt.b;
                        i2 = iM;
                        drawable = drawable5;
                        i6 = i16;
                        i5 = i19;
                        j6 = j11;
                    } else {
                        textColor = textColor2;
                        i2 = iM;
                        i3 = i14;
                        i4 = i15;
                        i10 = i17;
                        drawable = drawable5;
                        drawable2 = drawable4;
                        z = z8;
                        str2 = str7;
                        i6 = i16;
                        z2 = z7;
                        str3 = str5;
                        i7 = i13;
                        i5 = i19;
                        str = str8;
                        j6 = j11;
                        i9 = 0;
                    }
                }
            } else {
                i19 = i18;
            }
            if ((j11 & 3584) == 0) {
                textColor = textColor2;
                i2 = iM;
                i3 = i14;
                i4 = i15;
                i10 = i17;
                drawable = drawable5;
                drawable2 = drawable4;
                z = z8;
                str2 = str7;
                i6 = i16;
                z2 = z7;
                str3 = str5;
                i7 = i13;
                i5 = i19;
                str = str8;
                j6 = j11;
                i9 = 0;
            } else {
                if (iVar != null) {
                    observableInt = iVar.I;
                } else {
                    observableInt = null;
                }
                R(9, observableInt);
                if (observableInt != null) {
                    textColor = textColor2;
                    i3 = i14;
                    i4 = i15;
                    i10 = i17;
                    drawable2 = drawable4;
                    z = z8;
                    str2 = str7;
                    z2 = z7;
                    str3 = str5;
                    i7 = i13;
                    str = str8;
                    i9 = observableInt.b;
                    i2 = iM;
                    drawable = drawable5;
                    i6 = i16;
                    i5 = i19;
                    j6 = j11;
                } else {
                    textColor = textColor2;
                    i2 = iM;
                    i3 = i14;
                    i4 = i15;
                    i10 = i17;
                    drawable = drawable5;
                    drawable2 = drawable4;
                    z = z8;
                    str2 = str7;
                    i6 = i16;
                    z2 = z7;
                    str3 = str5;
                    i7 = i13;
                    i5 = i19;
                    str = str8;
                    j6 = j11;
                    i9 = 0;
                }
            }
        } else {
            z11 = true;
            j3 = 3328;
            j4 = 3200;
            j5 = 3136;
            j6 = j2;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            iIntValue = 0;
            i8 = 0;
            str = null;
            str2 = null;
            str3 = null;
            c1Var = null;
            drawable = null;
            drawable2 = null;
            z = false;
            textColor = null;
            i9 = 0;
            str4 = null;
            z2 = false;
            colorStateList = null;
            z3 = false;
            textStyleV2 = null;
            i10 = 0;
        }
        if ((j6 & 8192) != 0) {
            if (str != null) {
                int length = str.length();
                c1Var2 = c1Var;
                int iCharCount = 0;
                while (true) {
                    if (iCharCount >= length) {
                        z6 = z11;
                        break;
                    } else {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if (Character.isWhitespace(iCodePointAt)) {
                            iCharCount = Character.charCount(iCodePointAt) + iCharCount;
                        }
                    }
                }
                z4 = !z6;
            } else {
                c1Var2 = c1Var;
            }
            z6 = false;
            z4 = !z6;
        } else {
            c1Var2 = c1Var;
            z4 = false;
        }
        long j16 = j6 & 3073;
        if (j16 == 0) {
            c2 = 0;
        } else {
            boolean z12 = z2 ? z : false;
            if (j16 != 0) {
                j6 |= z12 ? 8388608L : 4194304L;
            }
            if (z12) {
                c2 = 0;
            } else {
                c2 = 4;
            }
        }
        int i23 = ((j6 & FileUtils.ONE_MB) == 0 || z2) ? 0 : 4;
        long j17 = j6 & 3104;
        if (j17 == 0) {
            i11 = 0;
        } else {
            if (!z3) {
                z4 = false;
            }
            if (j17 != 0) {
                j6 |= z4 ? 33554432L : 16777216L;
            }
            if (z4) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        long j18 = j6 & 3073;
        if (j18 != 0) {
            i12 = z ? 8 : i23;
        } else {
            i12 = 0;
        }
        if ((j6 & 3076) != 0) {
            kotlin.jvm.internal.m.k0(i8, (CardView) this.z);
            kotlin.jvm.internal.m.c0(i8, (CardView) this.z);
        }
        if ((j6 & j4) != 0) {
            ((CardView) this.z).setRadius(i5);
        }
        if ((j6 & 3088) != 0 && androidx.databinding.z.p >= 4) {
            ((AppCompatImageView) this.A).setContentDescription(str2);
        }
        if ((j6 & 3074) != 0) {
            float f2 = i7;
            drawable3 = drawable;
            z5 = z;
            com.google.android.play.core.splitinstall.l.F((AppCompatImageView) this.A, str3, f2, f2, drawable2, BucketKey$BucketKeyValue.AGGRESSIVE);
        } else {
            drawable3 = drawable;
            z5 = z;
        }
        if ((j6 & 3072) != 0) {
            com.facebook.appevents.c.k0((View) this.H, i2);
            com.facebook.appevents.c.l0(this.B, i2);
            ((ConstraintLayout) this.D).setMinWidth(iIntValue);
            in.swiggy.android.widget.grid.rxcards.view.di.b.l0((ConstraintLayout) this.D, z5);
            com.facebook.appevents.c.o0((ConstraintLayout) this.D, c1Var2);
            androidx.compose.foundation.text.contextmenu.internal.z.T((ConstraintLayout) this.D, i3);
            kotlin.jvm.internal.m.f0((ConstraintLayout) this.D, i4);
        }
        if ((j6 & 3584) != 0 && androidx.databinding.z.p >= 21) {
            ((View) this.H).setBackgroundTintList(ColorStateList.valueOf(i9));
            this.B.setBackgroundTintList(ColorStateList.valueOf(i9));
        }
        if (j18 != 0) {
            kotlin.jvm.internal.m.d((View) this.H, i12);
            kotlin.jvm.internal.m.d(this.B, c2);
        }
        if ((j6 & 3104) != 0) {
            com.bumptech.glide.d.y0((DlsTextView) this.C, str);
            kotlin.jvm.internal.m.d((DlsTextView) this.C, i11);
        }
        if ((j6 & j5) != 0) {
            ((DlsTextView) this.C).setTextStyleV2(textStyleV2);
        }
        if ((j6 & j3) != 0) {
            com.facebook.appevents.c.e0((DlsTextView) this.C, textColor);
        }
        if ((j6 & 3080) != 0) {
            kotlin.jvm.internal.m.c0(i6, (FrameLayout) this.E);
            ((FrameLayout) this.E).setBackground(drawable3);
            kotlin.jvm.internal.m.d((FrameLayout) this.E, i10);
            androidx.compose.foundation.text.contextmenu.internal.z.D((AppCompatImageView) this.F, str4);
            if (androidx.databinding.z.p >= 21) {
                ((AppCompatImageView) this.F).setImageTintList(colorStateList);
            }
        }
    }

    private final void c0() {
        long j2;
        int i2;
        boolean z;
        int i3;
        int i4;
        boolean z2;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        String str;
        String str2;
        in.swiggy.android.dls.span.e eVar2;
        String str3;
        in.swiggy.android.dls.compose.superbutton.y yVar;
        in.swiggy.android.track.v4.data.pharma.model.c cVar2;
        StylizedText stylizedText;
        StylizedText stylizedText2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.b bVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.b) this.F;
        long j3 = j2 & 3;
        int i5 = 0;
        in.swiggy.android.dls.compose.superbutton.y yVar2 = null;
        if (j3 != 0) {
            if (bVar != null) {
                eVar = bVar.f67653j;
                str3 = bVar.f67655l;
                cVar = (in.swiggy.android.splash_revamped.databinding.c) this.x;
                if (cVar == null) {
                    cVar = new in.swiggy.android.splash_revamped.databinding.c(3);
                    this.x = cVar;
                }
                cVar.b = bVar;
                str = bVar.f67656m;
                yVar = bVar.p;
                i3 = bVar.o;
                i4 = bVar.n;
                cVar2 = bVar.f67647d;
                eVar2 = bVar.f67654k;
                i2 = bVar.q;
            } else {
                i2 = 0;
                i3 = 0;
                i4 = 0;
                eVar = null;
                str3 = null;
                cVar = null;
                str = null;
                yVar = null;
                cVar2 = null;
                eVar2 = null;
            }
            if (cVar2 != null) {
                stylizedText2 = cVar2.b;
                stylizedText = cVar2.f66574a;
            } else {
                stylizedText = null;
                stylizedText2 = null;
            }
            String start_image_id = stylizedText2 != null ? stylizedText2.getStart_image_id() : null;
            String end_image_id = stylizedText != null ? stylizedText.getEnd_image_id() : null;
            z2 = !(start_image_id != null ? start_image_id.isEmpty() : false);
            String str4 = str3;
            z = !(end_image_id != null ? end_image_id.isEmpty() : false);
            yVar2 = yVar;
            str2 = str4;
        } else {
            i2 = 0;
            z = false;
            i3 = 0;
            i4 = 0;
            z2 = false;
            eVar = null;
            cVar = null;
            str = null;
            str2 = null;
            eVar2 = null;
        }
        if (j3 != 0) {
            ComposeView composeView = (ComposeView) this.z;
            composeView.getClass();
            composeView.setVisibility(yVar2 != null ? 0 : 8);
            if (yVar2 != null) {
                composeView.setViewCompositionStrategy(androidx.compose.ui.platform.n2.f8101a);
                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.track.v4.utils.a(yVar2, i5), true, 1692825929));
            }
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.A, eVar2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H((DlsTextView) this.B, eVar);
            kotlin.jvm.internal.m.d((View) this.H, i2);
            com.facebook.appevents.c.z0((ImageView) this.C, z2);
            androidx.compose.foundation.text.contextmenu.internal.z.D((ImageView) this.C, str);
            com.facebook.appevents.c.z0((ImageView) this.D, z);
            com.facebook.appevents.c.o0((ImageView) this.D, cVar);
            androidx.compose.foundation.text.contextmenu.internal.z.D((ImageView) this.D, str2);
            kotlin.jvm.internal.m.d((LinearLayout) this.G, i3);
            kotlin.jvm.internal.m.d((LinearLayout) this.E, i4);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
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
                    default:
                        return false;
                }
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
                }
                return false;
            case 4:
                return false;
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
            case 6:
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
                }
                return false;
            case 8:
                return false;
            default:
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
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                in.swiggy.android.mvvm.viewmodels.account.k kVar = (in.swiggy.android.mvvm.viewmodels.account.k) obj;
                R(3, kVar);
                this.F = kVar;
                synchronized (this) {
                    this.y |= 8;
                    break;
                }
                c(225);
                C();
                return true;
            case 1:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 2:
                if (225 != i2) {
                    return false;
                }
                this.D = (in.swiggy.android.menu.category.j) obj;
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
                this.x = (in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c) obj;
                synchronized (this) {
                    this.y |= 2;
                    break;
                }
                c(225);
                C();
                return true;
            case 4:
                if (140 == i2) {
                    this.D = (View.OnClickListener) obj;
                    synchronized (this) {
                        this.y |= 1;
                        break;
                    }
                    c(140);
                    C();
                    return true;
                }
                if (202 == i2) {
                    this.E = (ThemeType) obj;
                    synchronized (this) {
                        this.y |= 2;
                        break;
                    }
                    c(MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED);
                    C();
                    return true;
                }
                if (142 == i2) {
                    this.F = (String) obj;
                    synchronized (this) {
                        this.y |= 4;
                        break;
                    }
                    c(142);
                    C();
                    return true;
                }
                if (141 == i2) {
                    this.x = (String) obj;
                    synchronized (this) {
                        this.y |= 8;
                        break;
                    }
                    c(141);
                    C();
                    return true;
                }
                if (38 == i2) {
                    this.H = (String) obj;
                    synchronized (this) {
                        this.y |= 16;
                        break;
                    }
                    c(38);
                    C();
                    return true;
                }
                if (195 != i2) {
                    return false;
                }
                this.G = (Boolean) obj;
                synchronized (this) {
                    this.y |= 32;
                    break;
                }
                c(195);
                C();
                return true;
            case 5:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.searchcommons.tabs.g) obj;
                synchronized (this) {
                    this.y |= FileUtils.ONE_KB;
                    break;
                }
                c(225);
                C();
                return true;
            case 6:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.searchcommons.tabs.i) obj;
                synchronized (this) {
                    this.y |= FileUtils.ONE_KB;
                    break;
                }
                c(225);
                C();
                return true;
            case 7:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.y |= 8;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 8:
                if (225 != i2) {
                    return false;
                }
                this.F = (in.swiggy.android.track.v4.viewmodels.widgetvm.b) obj;
                synchronized (this) {
                    this.y |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.track.v4.viewmodels.immersiveads.c) obj;
                synchronized (this) {
                    this.y |= 512;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0197  */
    /* JADX WARN: Code duplicated, block: B:113:0x019d  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:469:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:472:0x0a1c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:473:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:474:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:477:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:480:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:482:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:485:0x0a40 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:486:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:488:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:492:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:495:0x0a5e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:496:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a66  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a74  */
    /* JADX WARN: Code duplicated, block: B:506:0x0a7f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:507:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:509:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:512:0x0a8c  */
    /* JADX WARN: Code duplicated, block: B:513:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a9c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:517:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:519:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:522:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:523:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:527:0x0abd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:528:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:530:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:533:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:534:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        Boolean bool;
        Icon icon;
        in.swiggy.android.mvvm.viewmodels.account.j jVar;
        in.swiggy.android.mvvm.viewmodels.account.j jVar2;
        Boolean bool2;
        String str;
        in.swiggy.android.mvvm.viewmodels.account.j jVar3;
        String str2;
        String str3;
        Boolean bool3;
        boolean zIsEmpty;
        String str4;
        Boolean bool4;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        long j5;
        String str5;
        boolean z2;
        long j6;
        long j7;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        String str6;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        int i2;
        String str7;
        boolean z3;
        boolean z4;
        TextColor textColor;
        float f9;
        LabelFont labelFont;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        String str8;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        boolean z8;
        float fFloatValue;
        LabelFont labelFont2;
        float f10;
        int i4;
        float f11;
        float f12;
        TextColor textColor2;
        long j8;
        in.swiggy.android.menupage.databinding.d dVar;
        String str9;
        Drawable drawable;
        TextColor textColor3;
        String str10;
        in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.a aVar;
        String str11;
        String str12;
        String str13;
        int i5;
        String str14;
        in.swiggy.android.menupage.databinding.d dVar2;
        TextColor textColor4;
        TextColor textColor5;
        String str15;
        String str16;
        int i6;
        long j9;
        long j10;
        Drawable drawableQ;
        Context context;
        int i7;
        long j11;
        float dimension;
        boolean z9;
        String string;
        androidx.databinding.n nVar;
        long j12;
        long j13;
        in.swiggy.android.splash_revamped.databinding.c cVar;
        String str17;
        float f13;
        String str18;
        Drawable drawableQ2;
        com.swiggy.android.dw.schema.model.v2.l lVar;
        int i8;
        int i9;
        int i10;
        Drawable drawableQ3;
        String str19;
        in.swiggy.android.mxn.feature.dynamicwidget.i iVar;
        int i11;
        int i12;
        String str20;
        int iF;
        int i13;
        int iF2;
        float fD;
        String str21;
        long j14;
        ObservableBoolean observableBoolean;
        boolean z10;
        int i14;
        int i15;
        long j15;
        ObservableField observableField;
        boolean zD;
        Context context2;
        int i16;
        long j16 = 28;
        int i17 = 5;
        long j17 = 0;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.mvvm.viewmodels.account.k kVar = (in.swiggy.android.mvvm.viewmodels.account.k) this.F;
                if ((511 & j2) != 0) {
                    if ((j2 & 265) != 0) {
                        MutableLiveData mutableLiveData7 = kVar != null ? kVar.C : null;
                        zIsEmpty = false;
                        O(0, mutableLiveData7);
                        if (mutableLiveData7 != null) {
                            icon = (Icon) mutableLiveData7.getValue();
                        }
                        if ((j2 & 264) != 0 || kVar == null) {
                            jVar = null;
                            jVar2 = null;
                            jVar3 = null;
                        } else {
                            jVar = kVar.I;
                            jVar2 = kVar.J;
                            jVar3 = kVar.K;
                        }
                        if ((j2 & 266) != 0) {
                            if (kVar != null) {
                                mutableLiveData6 = kVar.B;
                            } else {
                                mutableLiveData6 = null;
                            }
                            O(1, mutableLiveData6);
                            if (mutableLiveData6 != null) {
                                str4 = (String) mutableLiveData6.getValue();
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                zIsEmpty = str4.isEmpty();
                            }
                            zIsEmpty = !zIsEmpty;
                        } else {
                            str4 = null;
                        }
                        if ((j2 & 268) == 0) {
                            str2 = null;
                        } else {
                            if (kVar != null) {
                                mutableLiveData5 = kVar.A;
                            } else {
                                mutableLiveData5 = null;
                            }
                            O(2, mutableLiveData5);
                            if (mutableLiveData5 != null) {
                                str2 = (String) mutableLiveData5.getValue();
                            } else {
                                str2 = null;
                            }
                        }
                        if ((j2 & 280) != 0) {
                            if (kVar != null) {
                                mutableLiveData4 = kVar.z;
                            } else {
                                mutableLiveData4 = null;
                            }
                            j4 = 392;
                            O(4, mutableLiveData4);
                            str = mutableLiveData4 != null ? (String) mutableLiveData4.getValue() : null;
                            if ((j2 & 296) == 0) {
                                bool4 = null;
                            } else {
                                if (kVar != null) {
                                    mutableLiveData3 = kVar.F;
                                } else {
                                    mutableLiveData3 = null;
                                }
                                O(5, mutableLiveData3);
                                if (mutableLiveData3 != null) {
                                    bool4 = (Boolean) mutableLiveData3.getValue();
                                } else {
                                    bool4 = null;
                                }
                            }
                            if ((j2 & 328) != 0) {
                                if (kVar != null) {
                                    mutableLiveData2 = kVar.G;
                                } else {
                                    mutableLiveData2 = null;
                                }
                                j3 = 328;
                                O(6, mutableLiveData2);
                                bool3 = mutableLiveData2 != null ? (Boolean) mutableLiveData2.getValue() : null;
                                if ((j2 & j4) == 0) {
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                    bool = null;
                                } else {
                                    if (kVar != null) {
                                        mutableLiveData = kVar.E;
                                    } else {
                                        mutableLiveData = null;
                                    }
                                    O(7, mutableLiveData);
                                    if (mutableLiveData != null) {
                                        bool = (Boolean) mutableLiveData.getValue();
                                        z = zIsEmpty;
                                        bool2 = bool4;
                                        str3 = str4;
                                    } else {
                                        z = zIsEmpty;
                                        bool2 = bool4;
                                        str3 = str4;
                                        bool = null;
                                    }
                                }
                            } else {
                                j3 = 328;
                            }
                            if ((j2 & j4) == 0) {
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                                bool = null;
                            } else {
                                if (kVar != null) {
                                    mutableLiveData = kVar.E;
                                } else {
                                    mutableLiveData = null;
                                }
                                O(7, mutableLiveData);
                                if (mutableLiveData != null) {
                                    bool = (Boolean) mutableLiveData.getValue();
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                } else {
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                    bool = null;
                                }
                            }
                        } else {
                            j4 = 392;
                        }
                        if ((j2 & 296) == 0) {
                            bool4 = null;
                        } else {
                            if (kVar != null) {
                                mutableLiveData3 = kVar.F;
                            } else {
                                mutableLiveData3 = null;
                            }
                            O(5, mutableLiveData3);
                            if (mutableLiveData3 != null) {
                                bool4 = (Boolean) mutableLiveData3.getValue();
                            } else {
                                bool4 = null;
                            }
                        }
                        if ((j2 & 328) != 0) {
                            if (kVar != null) {
                                mutableLiveData2 = kVar.G;
                            } else {
                                mutableLiveData2 = null;
                            }
                            j3 = 328;
                            O(6, mutableLiveData2);
                            if (mutableLiveData2 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                                bool = null;
                            } else {
                                if (kVar != null) {
                                    mutableLiveData = kVar.E;
                                } else {
                                    mutableLiveData = null;
                                }
                                O(7, mutableLiveData);
                                if (mutableLiveData != null) {
                                    bool = (Boolean) mutableLiveData.getValue();
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                } else {
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                    bool = null;
                                }
                            }
                        } else {
                            j3 = 328;
                        }
                        if ((j2 & j4) == 0) {
                            z = zIsEmpty;
                            bool2 = bool4;
                            str3 = str4;
                            bool = null;
                        } else {
                            if (kVar != null) {
                                mutableLiveData = kVar.E;
                            } else {
                                mutableLiveData = null;
                            }
                            O(7, mutableLiveData);
                            if (mutableLiveData != null) {
                                bool = (Boolean) mutableLiveData.getValue();
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                            } else {
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                                bool = null;
                            }
                        }
                    } else {
                        zIsEmpty = false;
                    }
                    icon = null;
                    if ((j2 & 264) != 0) {
                        jVar = null;
                        jVar2 = null;
                        jVar3 = null;
                    } else {
                        jVar = null;
                        jVar2 = null;
                        jVar3 = null;
                    }
                    if ((j2 & 266) != 0) {
                        if (kVar != null) {
                            mutableLiveData6 = kVar.B;
                        } else {
                            mutableLiveData6 = null;
                        }
                        O(1, mutableLiveData6);
                        if (mutableLiveData6 != null) {
                            str4 = (String) mutableLiveData6.getValue();
                        } else {
                            str4 = null;
                        }
                        if (str4 != null) {
                            zIsEmpty = str4.isEmpty();
                        }
                        zIsEmpty = !zIsEmpty;
                    } else {
                        str4 = null;
                    }
                    if ((j2 & 268) == 0) {
                        str2 = null;
                    } else {
                        if (kVar != null) {
                            mutableLiveData5 = kVar.A;
                        } else {
                            mutableLiveData5 = null;
                        }
                        O(2, mutableLiveData5);
                        if (mutableLiveData5 != null) {
                            str2 = (String) mutableLiveData5.getValue();
                        } else {
                            str2 = null;
                        }
                    }
                    if ((j2 & 280) != 0) {
                        if (kVar != null) {
                            mutableLiveData4 = kVar.z;
                        } else {
                            mutableLiveData4 = null;
                        }
                        j4 = 392;
                        O(4, mutableLiveData4);
                        if (mutableLiveData4 != null) {
                        }
                        if ((j2 & 296) == 0) {
                            bool4 = null;
                        } else {
                            if (kVar != null) {
                                mutableLiveData3 = kVar.F;
                            } else {
                                mutableLiveData3 = null;
                            }
                            O(5, mutableLiveData3);
                            if (mutableLiveData3 != null) {
                                bool4 = (Boolean) mutableLiveData3.getValue();
                            } else {
                                bool4 = null;
                            }
                        }
                        if ((j2 & 328) != 0) {
                            if (kVar != null) {
                                mutableLiveData2 = kVar.G;
                            } else {
                                mutableLiveData2 = null;
                            }
                            j3 = 328;
                            O(6, mutableLiveData2);
                            if (mutableLiveData2 != null) {
                            }
                            if ((j2 & j4) == 0) {
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                                bool = null;
                            } else {
                                if (kVar != null) {
                                    mutableLiveData = kVar.E;
                                } else {
                                    mutableLiveData = null;
                                }
                                O(7, mutableLiveData);
                                if (mutableLiveData != null) {
                                    bool = (Boolean) mutableLiveData.getValue();
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                } else {
                                    z = zIsEmpty;
                                    bool2 = bool4;
                                    str3 = str4;
                                    bool = null;
                                }
                            }
                        } else {
                            j3 = 328;
                        }
                        if ((j2 & j4) == 0) {
                            z = zIsEmpty;
                            bool2 = bool4;
                            str3 = str4;
                            bool = null;
                        } else {
                            if (kVar != null) {
                                mutableLiveData = kVar.E;
                            } else {
                                mutableLiveData = null;
                            }
                            O(7, mutableLiveData);
                            if (mutableLiveData != null) {
                                bool = (Boolean) mutableLiveData.getValue();
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                            } else {
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                                bool = null;
                            }
                        }
                    } else {
                        j4 = 392;
                    }
                    if ((j2 & 296) == 0) {
                        bool4 = null;
                    } else {
                        if (kVar != null) {
                            mutableLiveData3 = kVar.F;
                        } else {
                            mutableLiveData3 = null;
                        }
                        O(5, mutableLiveData3);
                        if (mutableLiveData3 != null) {
                            bool4 = (Boolean) mutableLiveData3.getValue();
                        } else {
                            bool4 = null;
                        }
                    }
                    if ((j2 & 328) != 0) {
                        if (kVar != null) {
                            mutableLiveData2 = kVar.G;
                        } else {
                            mutableLiveData2 = null;
                        }
                        j3 = 328;
                        O(6, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                        }
                        if ((j2 & j4) == 0) {
                            z = zIsEmpty;
                            bool2 = bool4;
                            str3 = str4;
                            bool = null;
                        } else {
                            if (kVar != null) {
                                mutableLiveData = kVar.E;
                            } else {
                                mutableLiveData = null;
                            }
                            O(7, mutableLiveData);
                            if (mutableLiveData != null) {
                                bool = (Boolean) mutableLiveData.getValue();
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                            } else {
                                z = zIsEmpty;
                                bool2 = bool4;
                                str3 = str4;
                                bool = null;
                            }
                        }
                    } else {
                        j3 = 328;
                    }
                    if ((j2 & j4) == 0) {
                        z = zIsEmpty;
                        bool2 = bool4;
                        str3 = str4;
                        bool = null;
                    } else {
                        if (kVar != null) {
                            mutableLiveData = kVar.E;
                        } else {
                            mutableLiveData = null;
                        }
                        O(7, mutableLiveData);
                        if (mutableLiveData != null) {
                            bool = (Boolean) mutableLiveData.getValue();
                            z = zIsEmpty;
                            bool2 = bool4;
                            str3 = str4;
                        } else {
                            z = zIsEmpty;
                            bool2 = bool4;
                            str3 = str4;
                            bool = null;
                        }
                    }
                } else {
                    j3 = 328;
                    j4 = 392;
                    z = false;
                    bool = null;
                    icon = null;
                    jVar = null;
                    jVar2 = null;
                    bool2 = null;
                    str = null;
                    jVar3 = null;
                    str2 = null;
                    str3 = null;
                    bool3 = null;
                }
                if ((j2 & 266) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.z, str3);
                    com.facebook.appevents.c.z0((SwiggyTextView) this.z, z);
                }
                if ((j2 & 256) != 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.W((SwiggyTextView) this.z);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.W((SwiggyTextView) this.B);
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.W((SwiggyTextView) this.C);
                }
                if ((j2 & 265) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.d.d((DlsIcon) this.x, icon);
                }
                if ((j2 & 280) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.B, str);
                }
                if ((j2 & 268) != 0) {
                    com.bumptech.glide.d.y0((SwiggyTextView) this.C, str2);
                }
                if ((j2 & j3) != 0) {
                    kotlin.jvm.internal.m.e((LinearLayout) this.G, bool3);
                }
                if ((j2 & 264) != 0) {
                    kotlin.jvm.internal.m.m0((SwiggyTextView) this.D, jVar);
                    kotlin.jvm.internal.m.m0((SwiggyTextView) this.E, jVar2);
                    kotlin.jvm.internal.m.m0((SwiggyTextView) this.A, jVar3);
                }
                if ((j2 & j4) != 0) {
                    kotlin.jvm.internal.m.e((View) this.H, bool);
                }
                if ((j2 & 296) != 0) {
                    kotlin.jvm.internal.m.e((SwiggyTextView) this.A, bool2);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j5 = this.y;
                    this.y = 0L;
                    break;
                }
                if ((j5 & 31) != 0) {
                    str5 = null;
                    if ((j5 & 25) != 0) {
                        R(0, null);
                    }
                    if ((j5 & 26) != 0) {
                        R(1, null);
                    }
                    if ((j5 & 28) != 0) {
                        R(2, null);
                    }
                } else {
                    str5 = null;
                }
                if ((j5 & 26) != 0) {
                    in.swiggy.android.discovery.viewmodels.l.H((DlsTextView) this.z, str5);
                }
                if ((j5 & 16) != 0) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.o.W((DlsTextView) this.z);
                    in.swiggy.android.mvvm.bindingadapters.d.d((DlsIcon) this.x, Icon.GENERIC_DELETE_20_DP);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, "Delete");
                    in.swiggy.android.mvvm.bindingadapters.d.d((DlsIcon) this.C, Icon.OUTLINED_EDIT_16_DP);
                    com.bumptech.glide.d.y0((DlsTextView) this.E, "Edit");
                    in.swiggy.android.mvvm.bindingadapters.d.d((DlsIcon) this.F, Icon.GENERIC_SHARE_VARIANT_2_16_DP);
                    com.bumptech.glide.d.y0((DlsTextView) this.H, "Share");
                }
                if ((j5 & 24) != 0) {
                    com.facebook.appevents.c.o0((ConstraintLayout) this.A, null);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.D, null);
                    com.facebook.appevents.c.o0((ConstraintLayout) this.G, null);
                }
                if ((j5 & 28) != 0) {
                    z2 = false;
                    kotlin.jvm.internal.m.X((ConstraintLayout) this.D, 0);
                } else {
                    z2 = false;
                }
                if ((j5 & 25) != 0) {
                    com.facebook.appevents.c.z0((ConstraintLayout) this.G, z2);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j6 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menu.category.j jVar4 = (in.swiggy.android.menu.category.j) this.D;
                if ((j6 & 31) != 0) {
                    long j18 = j6 & 24;
                    if (j18 != 0) {
                        if (jVar4 != null) {
                            str8 = jVar4.p;
                            gVar2 = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.g) this.F;
                            if (gVar2 == null) {
                                gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(10);
                                this.F = gVar2;
                            }
                            gVar2.b = jVar4;
                            z8 = jVar4.f55705i;
                            fFloatValue = ((Number) jVar4.u.getF87262a()).floatValue();
                            z5 = jVar4.f55704h;
                            str7 = jVar4.q;
                        } else {
                            str8 = null;
                            gVar2 = null;
                            z8 = false;
                            fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z5 = false;
                            str7 = null;
                        }
                        z3 = !(str7 != null ? str7.isEmpty() : false);
                    } else {
                        str8 = null;
                        gVar2 = null;
                        z8 = false;
                        fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z5 = false;
                        str7 = null;
                        z3 = false;
                    }
                    j7 = 26;
                    if ((j6 & 26) != 0) {
                        ObservableBoolean observableBoolean2 = jVar4 != null ? jVar4.r : null;
                        R(1, observableBoolean2);
                        z6 = observableBoolean2 != null ? observableBoolean2.b : false;
                        z7 = !z6;
                    } else {
                        z6 = false;
                        z7 = false;
                    }
                    if ((j6 & 28) != 0) {
                        in.swiggy.android.widget.commons.b bVar = jVar4 != null ? (in.swiggy.android.widget.commons.b) jVar4.t.getF87262a() : null;
                        if (j18 == 0 || bVar == null) {
                            f12 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            textColor2 = null;
                            f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            f9 = bVar.b;
                            f8 = bVar.f69514a;
                            f12 = bVar.f69515c;
                            textColor2 = bVar.f69517e;
                        }
                        ObservableField observableField2 = bVar != null ? bVar.f69518f : null;
                        float f14 = f12;
                        R(2, observableField2);
                        if (observableField2 != null) {
                            LabelFont labelFont3 = (LabelFont) observableField2.e();
                            textColor = textColor2;
                            labelFont2 = labelFont3;
                            f2 = f14;
                        } else {
                            textColor = textColor2;
                            f2 = f14;
                            labelFont2 = null;
                        }
                    } else {
                        j6 = j6;
                        j16 = 28;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        labelFont2 = null;
                        f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        textColor = null;
                        f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j6 & 25) != 0) {
                        in.swiggy.android.widget.commons.i iVar2 = jVar4 != null ? (in.swiggy.android.widget.commons.i) jVar4.s.getF87262a() : null;
                        if (j18 == 0 || iVar2 == null) {
                            f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            i4 = 0;
                            f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            float f15 = iVar2.f69586g;
                            i4 = iVar2.f69583d;
                            float f16 = iVar2.f69588i;
                            f3 = iVar2.f69585f;
                            f7 = iVar2.f69587h;
                            f10 = f16;
                            f11 = f15;
                        }
                        ObservableInt observableInt = iVar2 != null ? iVar2.f69584e : null;
                        float f17 = f10;
                        R(0, observableInt);
                        i3 = observableInt != null ? observableInt.b : 0;
                        labelFont = labelFont2;
                        str6 = str8;
                        z4 = z8;
                        f4 = fFloatValue;
                        i2 = i4;
                        f5 = f17;
                        gVar = gVar2;
                        f6 = f11;
                    } else {
                        z6 = z6;
                        z5 = z5;
                        str7 = str7;
                        z7 = z7;
                        f2 = f2;
                        z3 = z3;
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i3 = 0;
                        labelFont = labelFont2;
                        str6 = str8;
                        z4 = z8;
                        f4 = fFloatValue;
                        f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i2 = 0;
                        gVar = gVar2;
                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                } else {
                    j6 = j6;
                    j7 = 26;
                    j16 = 28;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    str6 = null;
                    gVar = null;
                    i2 = 0;
                    str7 = null;
                    z3 = false;
                    z4 = false;
                    textColor = null;
                    f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    labelFont = null;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    i3 = 0;
                }
                if ((j6 & 24) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str7);
                    com.facebook.appevents.c.z0((DlsTextView) this.z, z3);
                    kotlin.jvm.internal.m.f0((DlsIcon) this.x, f4);
                    com.facebook.appevents.c.z0((DlsTextView) this.A, z4);
                    kotlin.jvm.internal.m.j0((DlsTextView) this.B, f8);
                    kotlin.jvm.internal.m.g0((DlsTextView) this.B, f2);
                    com.facebook.appevents.c.e0((DlsTextView) this.B, textColor);
                    ((DlsTextView) this.B).setText(str6);
                    kotlin.jvm.internal.m.g0((View) this.H, f7);
                    kotlin.jvm.internal.m.j0((View) this.H, f3);
                    kotlin.jvm.internal.m.h0((View) this.H, f5);
                    kotlin.jvm.internal.m.e0((View) this.H, f6);
                    ((View) this.H).setBackgroundColor(i2);
                    in.swiggy.android.network.interceptors.v.A((ConstraintLayout) this.E, f9);
                    com.facebook.appevents.c.o0((LinearLayout) this.G, gVar);
                    kotlin.jvm.internal.m.g0(this.C, f7);
                    kotlin.jvm.internal.m.j0(this.C, f3);
                    kotlin.jvm.internal.m.h0(this.C, f5);
                    kotlin.jvm.internal.m.e0(this.C, f6);
                    this.C.setBackgroundColor(i2);
                    com.facebook.appevents.c.z0(this.C, z5);
                }
                if ((j6 & 16) != 0) {
                    ((DlsIcon) this.x).setIcon(Icon.GENERIC_CHEVRON_UP_16_DP);
                }
                if ((j6 & j7) != 0) {
                    in.swiggy.android.menu.adapter.h.f((DlsIcon) this.x, z6);
                    com.facebook.appevents.c.z0((View) this.H, z7);
                }
                if ((j6 & j16) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.l0((DlsTextView) this.B, labelFont);
                }
                if ((j6 & 25) != 0) {
                    int i18 = i3;
                    com.facebook.appevents.c.k0((View) this.H, i18);
                    com.facebook.appevents.c.k0(this.C, i18);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j8 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c cVar2 = (in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.c) this.x;
                long j19 = 7;
                long j20 = 6;
                if ((j8 & 7) != 0) {
                    long j21 = j8 & 6;
                    if (j21 != 0) {
                        if (cVar2 != null) {
                            textColor5 = (TextColor) cVar2.s.getF87262a();
                            drawable = (Drawable) cVar2.q.getF87262a();
                            str14 = (String) cVar2.w.getF87262a();
                            dVar2 = (in.swiggy.android.menupage.databinding.d) this.G;
                            if (dVar2 == null) {
                                dVar2 = new in.swiggy.android.menupage.databinding.d(1);
                                this.G = dVar2;
                            }
                            dVar2.b = cVar2;
                            aVar = cVar2.y;
                            textColor4 = (TextColor) cVar2.u.getF87262a();
                            str11 = (String) cVar2.v.getF87262a();
                            str12 = (String) cVar2.r.getF87262a();
                            str15 = (String) cVar2.t.getF87262a();
                            str16 = (String) cVar2.p.getF87262a();
                            dVar = (in.swiggy.android.menupage.databinding.d) this.H;
                            if (dVar == null) {
                                dVar = new in.swiggy.android.menupage.databinding.d(0);
                                this.H = dVar;
                            }
                            dVar.b = cVar2;
                        } else {
                            j8 = j8;
                            dVar = null;
                            textColor5 = null;
                            drawable = null;
                            aVar = null;
                            str11 = null;
                            str12 = null;
                            str15 = null;
                            str16 = null;
                            str14 = null;
                            dVar2 = null;
                            textColor4 = null;
                        }
                        boolean zIsEmpty2 = str14 != null ? str14.isEmpty() : false;
                        if (j21 != 0) {
                            j9 = zIsEmpty2 ? j8 | 16 : j8 | 8;
                        } else {
                            j9 = j8;
                        }
                        i6 = zIsEmpty2 ? 8 : 0;
                        j8 = j9;
                    } else {
                        j19 = 7;
                        j20 = 6;
                        dVar = null;
                        textColor5 = null;
                        drawable = null;
                        aVar = null;
                        str11 = null;
                        str12 = null;
                        str15 = null;
                        str16 = null;
                        str14 = null;
                        dVar2 = null;
                        textColor4 = null;
                        i6 = 0;
                    }
                    ObservableField observableField3 = cVar2 != null ? (ObservableField) cVar2.z.getF87262a() : null;
                    R(0, observableField3);
                    if (observableField3 != null) {
                        str10 = (String) observableField3.e();
                        textColor3 = textColor5;
                        str9 = str15;
                        str13 = str16;
                        i5 = i6;
                    } else {
                        textColor3 = textColor5;
                        str9 = str15;
                        str13 = str16;
                        i5 = i6;
                        str10 = null;
                    }
                } else {
                    j19 = 7;
                    j20 = 6;
                    dVar = null;
                    str9 = null;
                    drawable = null;
                    textColor3 = null;
                    str10 = null;
                    aVar = null;
                    str11 = null;
                    str12 = null;
                    str13 = null;
                    i5 = 0;
                    str14 = null;
                    dVar2 = null;
                    textColor4 = null;
                }
                if ((j8 & j20) != 0) {
                    com.google.android.play.core.splitinstall.l.J((AppCompatImageView) this.z, str13, drawable, BucketKey$BucketKeyValue.MODERATE_LOW);
                    com.facebook.appevents.c.o0((AppCompatImageView) this.B, aVar);
                    com.bumptech.glide.d.y0((NormalButton) this.C, str11);
                    com.facebook.appevents.c.o0((NormalButton) this.C, dVar);
                    kotlin.jvm.internal.m.d((TextButton) this.D, i5);
                    com.bumptech.glide.d.y0((TextButton) this.D, str14);
                    com.facebook.appevents.c.o0((TextButton) this.D, dVar2);
                    com.bumptech.glide.d.y0((DlsTextView) this.E, str9);
                    in.swiggy.android.commonsui.bindingadapters.u.n((DlsTextView) this.E, textColor4);
                    com.bumptech.glide.d.y0((DlsTextView) this.F, str12);
                    in.swiggy.android.commonsui.bindingadapters.u.n((DlsTextView) this.F, textColor3);
                }
                if ((j8 & j19) != 0 && androidx.databinding.z.p >= 4) {
                    ((ConstraintLayout) this.A).setContentDescription(str10);
                }
                if ((j8 & 4) != 0) {
                    ((NormalButton) this.C).setButtonSize(NormalButtonSize.Large);
                    ((NormalButton) this.C).setButtonType(ButtonType.Primary);
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j10 = this.y;
                    this.y = 0L;
                    break;
                }
                View.OnClickListener onClickListener = (View.OnClickListener) this.D;
                ThemeType themeType = (ThemeType) this.E;
                String str22 = (String) this.F;
                String str23 = (String) this.x;
                String str24 = (String) this.H;
                Boolean bool5 = (Boolean) this.G;
                long j22 = j10 & 66;
                if (j22 != 0) {
                    boolean z11 = themeType == ThemeType.LIGHT;
                    if (j22 != 0) {
                        j10 = z11 ? j10 | 256 : j10 | 128;
                    }
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.A;
                    if (z11) {
                        context = constraintLayout.getContext();
                        i7 = in.swiggy.android.mxn.j.grid_overlay_blur_gradient_light;
                    } else {
                        context = constraintLayout.getContext();
                        i7 = in.swiggy.android.mxn.j.grid_overlay_blur_gradient_dark;
                    }
                    drawableQ = com.bumptech.glide.e.q(context, i7);
                } else {
                    drawableQ = null;
                }
                long j23 = 68 & j10;
                long j24 = 72 & j10;
                long j25 = 80 & j10;
                long j26 = 96 & j10;
                if ((j10 & 65) != 0) {
                    ((NormalButton) this.z).setOnClickListener(onClickListener);
                }
                if (j25 != 0) {
                    com.bumptech.glide.d.y0((NormalButton) this.z, str24);
                }
                if ((64 & j10) != 0) {
                    ((NormalButton) this.z).setButtonSize(NormalButtonSize.Small);
                    ((NormalButton) this.z).setButtonType(ButtonType.Primary);
                }
                if ((j10 & 66) != 0) {
                    ((ConstraintLayout) this.A).setBackground(drawableQ);
                    com.facebook.appevents.cloudbridge.c.b0((DlsTextView) this.B, themeType);
                    com.facebook.appevents.cloudbridge.c.b0((DlsTextView) this.C, themeType);
                }
                if (j24 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str23);
                }
                if (j26 != 0) {
                    kotlin.jvm.internal.m.e((DlsTextView) this.B, bool5);
                }
                if (j23 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.C, str22);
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
                    j11 = this.y;
                    this.y = 0L;
                    break;
                }
                if ((j11 & 31) != 0) {
                    if ((j11 & 24) != 0) {
                        nVar = null;
                        z9 = true;
                        string = ((ConstraintLayout) this.B).getResources().getString(in.swiggy.android.mxn.n.search_suggestions_content_desc, null, null, null);
                    } else {
                        nVar = null;
                        string = null;
                        z9 = false;
                    }
                    if ((j11 & 25) != 0) {
                        R(0, nVar);
                    }
                    if ((j11 & 26) != 0) {
                        R(1, nVar);
                    }
                    long j27 = j11 & 28;
                    if (j27 != 0) {
                        R(2, nVar);
                        if (j27 != 0) {
                            j11 |= 32;
                        }
                        dimension = ((DlsTextView) this.A).getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                    } else {
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                } else {
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z9 = false;
                    string = null;
                }
                if ((j11 & 26) != 0) {
                    androidx.compose.foundation.text.contextmenu.internal.z.X((AppCompatImageView) this.z, 0);
                    com.facebook.appevents.c.e0((DlsTextView) this.F, null);
                }
                if ((j11 & 28) != 0) {
                    kotlin.jvm.internal.m.i0((DlsTextView) this.A, dimension);
                    com.facebook.appevents.c.z0((AppCompatImageView) this.C, false);
                }
                if ((j11 & 24) != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.A, null);
                    com.facebook.appevents.c.e0((DlsTextView) this.A, null);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) this.C;
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
                    com.google.android.play.core.splitinstall.l.J(appCompatImageView, null, null, bucketKey$BucketKeyValue);
                    com.facebook.appevents.c.Z((SwiggyRoundImageView) this.D, 0);
                    ((SwiggyRoundImageView) this.D).setCornerRadius(0);
                    com.google.android.play.core.splitinstall.l.J((SwiggyRoundImageView) this.D, null, null, bucketKey$BucketKeyValue);
                    com.facebook.appevents.c.z0((ConstraintLayout) this.E, false);
                    com.bumptech.glide.d.y0((TextView) this.G, null);
                    com.facebook.appevents.c.z0((TextView) this.G, z9);
                    com.bumptech.glide.d.y0((DlsTextView) this.H, null);
                    if (androidx.databinding.z.p >= 4) {
                        ((ConstraintLayout) this.B).setContentDescription(string);
                    }
                }
                if ((j11 & 16) != 0) {
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) this.B;
                    com.facebook.appevents.c.W(constraintLayout2, constraintLayout2.getResources().getString(in.swiggy.android.mxn.n.action_select), null, null, null, null);
                }
                if ((j11 & 25) != 0) {
                    com.facebook.appevents.c.z0((ConstraintLayout) this.x, false);
                    return;
                }
                return;
            case 8:
                c0();
                return;
            default:
                synchronized (this) {
                    j12 = this.y;
                    this.y = 0L;
                    break;
                }
                in.swiggy.android.track.v4.viewmodels.immersiveads.c cVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.c) this.x;
                if ((2047 & j12) != 0) {
                    if ((j12 & 1537) == 0) {
                        str20 = null;
                    } else {
                        ObservableField observableField4 = cVar3 != null ? cVar3.L : null;
                        R(0, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                    }
                    if ((j12 & 1538) != 0) {
                        ObservableField observableField5 = cVar3 != null ? cVar3.n : null;
                        R(1, observableField5);
                        iF = androidx.databinding.z.F(observableField5 != null ? (Integer) observableField5.e() : null);
                    } else {
                        iF = 0;
                    }
                    long j28 = j12 & 1536;
                    if (j28 != 0) {
                        if (cVar3 != null) {
                            cVar = (in.swiggy.android.splash_revamped.databinding.c) this.H;
                            if (cVar == null) {
                                cVar = new in.swiggy.android.splash_revamped.databinding.c(i17);
                                this.H = cVar;
                            }
                            cVar.b = cVar3;
                            i10 = cVar3.f67543j;
                            zD = cVar3.d();
                            i13 = cVar3.I;
                        } else {
                            i13 = 0;
                            i10 = 0;
                            zD = false;
                            cVar = null;
                        }
                        if (j28 != 0) {
                            j12 |= zD ? 20480L : 10240L;
                        }
                        ImageView imageView = (ImageView) this.F;
                        drawableQ2 = zD ? com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.track.i.immersive_top_gradient) : com.bumptech.glide.e.q(imageView.getContext(), in.swiggy.android.track.i.immersive_top_gradient_light);
                        DlsTextView dlsTextView = (DlsTextView) this.B;
                        if (zD) {
                            context2 = dlsTextView.getContext();
                            i16 = in.swiggy.android.track.i.rounded_background_cta_light;
                        } else {
                            context2 = dlsTextView.getContext();
                            i16 = in.swiggy.android.track.i.rounded_background_cta_dark;
                        }
                        drawableQ3 = com.bumptech.glide.e.q(context2, i16);
                    } else {
                        j17 = 0;
                        i13 = 0;
                        drawableQ2 = null;
                        i10 = 0;
                        drawableQ3 = null;
                        cVar = null;
                    }
                    if ((j12 & 1540) == j17) {
                        str19 = null;
                    } else {
                        ObservableField observableField6 = cVar3 != null ? cVar3.K : null;
                        R(2, observableField6);
                        if (observableField6 != null) {
                            str19 = (String) observableField6.e();
                        } else {
                            str19 = null;
                        }
                    }
                    if ((j12 & 1544) != j17) {
                        ObservableField observableField7 = cVar3 != null ? cVar3.f67546m : null;
                        R(3, observableField7);
                        iF2 = androidx.databinding.z.F(observableField7 != null ? (Integer) observableField7.e() : null);
                    } else {
                        iF2 = 0;
                    }
                    if ((j12 & 1552) != j17) {
                        ObservableField observableField8 = cVar3 != null ? cVar3.f67545l : null;
                        R(4, observableField8);
                        fD = androidx.databinding.z.D(observableField8 != null ? (Float) observableField8.e() : null);
                    } else {
                        fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j12 & 1792) != j17) {
                        iVar = cVar3 != null ? (in.swiggy.android.mxn.feature.dynamicwidget.i) cVar3.J.getF87262a() : null;
                        ObservableField observableField9 = iVar != null ? iVar.B : null;
                        f13 = fD;
                        R(8, observableField9);
                        lVar = observableField9 != null ? (com.swiggy.android.dw.schema.model.v2.l) observableField9.e() : null;
                    } else {
                        f13 = fD;
                        lVar = null;
                        iVar = null;
                    }
                    if ((j12 & 1568) != j17) {
                        ObservableField observableField10 = cVar3 != null ? cVar3.N : null;
                        i12 = iF2;
                        R(5, observableField10);
                        str21 = observableField10 != null ? (String) observableField10.e() : null;
                        if ((j12 & 1600) != j17) {
                            if (cVar3 != null) {
                                observableField = cVar3.M;
                            } else {
                                observableField = null;
                            }
                            str17 = str21;
                            R(6, observableField);
                            String str25 = observableField != null ? (String) observableField.e() : null;
                            j14 = j12 & 1664;
                            if (j14 != j17) {
                                if (cVar3 != null) {
                                    observableBoolean = cVar3.f67544k;
                                } else {
                                    observableBoolean = null;
                                }
                                R(7, observableBoolean);
                                if (observableBoolean != null) {
                                    z10 = observableBoolean.b;
                                } else {
                                    z10 = false;
                                }
                                if (j14 != j17) {
                                    if (z10) {
                                        j15 = 327680;
                                    } else {
                                        j15 = 163840;
                                    }
                                    j12 = j15 | j12;
                                }
                                if (z10) {
                                    i14 = 0;
                                } else {
                                    i14 = 8;
                                }
                                if (z10) {
                                    i15 = 8;
                                } else {
                                    i15 = 0;
                                }
                                i9 = i14;
                                i8 = i15;
                                j13 = j12;
                            } else {
                                i9 = 0;
                                j13 = j12;
                                i8 = 0;
                            }
                            i11 = i13;
                            str18 = str25;
                        } else {
                            str17 = str21;
                        }
                        j14 = j12 & 1664;
                        if (j14 != j17) {
                            if (cVar3 != null) {
                                observableBoolean = cVar3.f67544k;
                            } else {
                                observableBoolean = null;
                            }
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z10 = observableBoolean.b;
                            } else {
                                z10 = false;
                            }
                            if (j14 != j17) {
                                if (z10) {
                                    j15 = 327680;
                                } else {
                                    j15 = 163840;
                                }
                                j12 = j15 | j12;
                            }
                            if (z10) {
                                i14 = 0;
                            } else {
                                i14 = 8;
                            }
                            if (z10) {
                                i15 = 8;
                            } else {
                                i15 = 0;
                            }
                            i9 = i14;
                            i8 = i15;
                            j13 = j12;
                        } else {
                            i9 = 0;
                            j13 = j12;
                            i8 = 0;
                        }
                        i11 = i13;
                        str18 = str25;
                    } else {
                        i12 = iF2;
                    }
                    if ((j12 & 1600) != j17) {
                        if (cVar3 != null) {
                            observableField = cVar3.M;
                        } else {
                            observableField = null;
                        }
                        str17 = str21;
                        R(6, observableField);
                        if (observableField != null) {
                        }
                        j14 = j12 & 1664;
                        if (j14 != j17) {
                            if (cVar3 != null) {
                                observableBoolean = cVar3.f67544k;
                            } else {
                                observableBoolean = null;
                            }
                            R(7, observableBoolean);
                            if (observableBoolean != null) {
                                z10 = observableBoolean.b;
                            } else {
                                z10 = false;
                            }
                            if (j14 != j17) {
                                if (z10) {
                                    j15 = 327680;
                                } else {
                                    j15 = 163840;
                                }
                                j12 = j15 | j12;
                            }
                            if (z10) {
                                i14 = 0;
                            } else {
                                i14 = 8;
                            }
                            if (z10) {
                                i15 = 8;
                            } else {
                                i15 = 0;
                            }
                            i9 = i14;
                            i8 = i15;
                            j13 = j12;
                        } else {
                            i9 = 0;
                            j13 = j12;
                            i8 = 0;
                        }
                        i11 = i13;
                        str18 = str25;
                    } else {
                        str17 = str21;
                    }
                    j14 = j12 & 1664;
                    if (j14 != j17) {
                        if (cVar3 != null) {
                            observableBoolean = cVar3.f67544k;
                        } else {
                            observableBoolean = null;
                        }
                        R(7, observableBoolean);
                        if (observableBoolean != null) {
                            z10 = observableBoolean.b;
                        } else {
                            z10 = false;
                        }
                        if (j14 != j17) {
                            if (z10) {
                                j15 = 327680;
                            } else {
                                j15 = 163840;
                            }
                            j12 = j15 | j12;
                        }
                        if (z10) {
                            i14 = 0;
                        } else {
                            i14 = 8;
                        }
                        if (z10) {
                            i15 = 8;
                        } else {
                            i15 = 0;
                        }
                        i9 = i14;
                        i8 = i15;
                        j13 = j12;
                    } else {
                        i9 = 0;
                        j13 = j12;
                        i8 = 0;
                    }
                    i11 = i13;
                    str18 = str25;
                } else {
                    j17 = 0;
                    j13 = j12;
                    cVar = null;
                    str17 = null;
                    f13 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    str18 = null;
                    drawableQ2 = null;
                    lVar = null;
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    drawableQ3 = null;
                    str19 = null;
                    iVar = null;
                    i11 = 0;
                    i12 = 0;
                    str20 = null;
                    iF = 0;
                }
                if ((j13 & 1540) != j17) {
                    com.bumptech.glide.d.y0((DlsTextView) this.z, str19);
                }
                if ((j13 & 1664) != j17) {
                    kotlin.jvm.internal.m.d((DlsTextView) this.z, i8);
                    kotlin.jvm.internal.m.d((DlsTextView) this.A, i8);
                    kotlin.jvm.internal.m.d((DlsTextView) this.B, i9);
                    kotlin.jvm.internal.m.d((ZoomableShapeableImageView) this.D, i8);
                }
                if ((j13 & 1552) != j17) {
                    kotlin.jvm.internal.m.e0((DlsTextView) this.A, f13);
                    kotlin.jvm.internal.m.e0((DlsTextView) this.B, f13);
                }
                if ((j13 & 1536) != j17) {
                    com.facebook.appevents.c.o0((DlsTextView) this.A, cVar);
                    ((DlsTextView) this.B).setBackground(drawableQ3);
                    com.facebook.appevents.c.o0((DlsTextView) this.B, cVar);
                    in.swiggy.android.widgetlist.menufooter.di.a.N((DlsTextView) this.B, i10);
                    kotlin.jvm.internal.m.c0(i11, (DynamicWidget) this.C);
                    ((ImageView) this.F).setImageDrawable(drawableQ2);
                }
                if ((j13 & 1568) != j17) {
                    com.bumptech.glide.d.y0((DlsTextView) this.A, str17);
                    com.bumptech.glide.d.y0((DlsTextView) this.B, str17);
                }
                if ((j13 & 1792) != j17) {
                    in.swiggy.android.menu.header.s.G((DynamicWidget) this.C, lVar, iVar);
                }
                if ((j13 & 1537) != j17) {
                    ZoomableShapeableImageView zoomableShapeableImageView = (ZoomableShapeableImageView) this.D;
                    com.google.android.play.core.splitinstall.l.J(zoomableShapeableImageView, str20, com.bumptech.glide.e.q(zoomableShapeableImageView.getContext(), in.swiggy.android.track.i.bg_circle_gray), BucketKey$BucketKeyValue.PASSIVE);
                }
                if ((j13 & 1600) != j17) {
                    in.swiggy.android.widgetlist.menufooter.di.a.C((TopCropImageView) this.E, str18, BucketKey$BucketKeyValue.MODERATE_HIGH);
                }
                if ((j13 & 1544) != j17) {
                    com.facebook.appevents.c.k0((ImageView) this.G, i12);
                }
                if ((j13 & 1538) != j17) {
                    com.facebook.appevents.c.k0((ImageView) this.F, iF);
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
            default:
                synchronized (this) {
                    try {
                        return this.y != 0;
                    } catch (Throwable th10) {
                        throw th10;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.y = 256L;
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
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.y = 4L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.y = 64L;
                    break;
                }
                C();
                return;
            case 5:
                synchronized (this) {
                    this.y = 2048L;
                    break;
                }
                C();
                return;
            case 6:
                synchronized (this) {
                    this.y = 2048L;
                    break;
                }
                C();
                return;
            case 7:
                synchronized (this) {
                    this.y = 16L;
                    break;
                }
                C();
                return;
            case 8:
                synchronized (this) {
                    this.y = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.y = FileUtils.ONE_KB;
                    break;
                }
                C();
                return;
        }
    }
}
