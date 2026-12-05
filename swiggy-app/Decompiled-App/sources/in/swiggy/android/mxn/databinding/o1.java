package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.searchsuggestion.view.GradientBackgroundConstraintLayout;
import in.swiggy.android.view.SwiggyRoundImageView;
import in.swiggy.dls.componentkit.rating.RestaurantRatingComponent;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends androidx.databinding.z {
    public static final SparseIntArray g1;
    public final GradientBackgroundConstraintLayout A;
    public final DlsTextView A0;
    public final DlsTextView B;
    public final DlsTextView C;
    public final DlsTextView C0;
    public final LinearLayout D;
    public final View E;
    public final AppCompatImageView F;
    public final SwiggyRoundImageView G;
    public final SwiggyRoundImageView H;
    public final RestaurantRatingComponent I;
    public final DlsTextView J;
    public final DlsTextView K;
    public final ConstraintLayout L;
    public final FrameLayout M;
    public final AppCompatImageView N;
    public final DlsTextView O;
    public final DlsTextView P;
    public final DlsTextView Q;
    public final DlsTextView R;
    public final DlsTextView S;
    public final DlsTextView T;
    public final AppCompatImageView U;
    public final ConstraintLayout V;
    public final DlsTextView W;
    public final DlsIcon X;
    public final DlsTextView Y;
    public final AppCompatImageView Z;
    public final LinearLayout c0;
    public in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i c1;
    public long e1;
    public final DlsTextView p0;
    public final DlsTextView w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g1 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.layout_suggestion_data, 34);
        sparseIntArray.put(in.swiggy.android.mxn.k.similar_rest, 35);
        sparseIntArray.put(in.swiggy.android.mxn.k.chevron, 36);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(androidx.databinding.g gVar, View view) {
        super(48, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 37, null, g1);
        DlsTextView dlsTextView = (DlsTextView) objArrX[25];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[6];
        GradientBackgroundConstraintLayout gradientBackgroundConstraintLayout = (GradientBackgroundConstraintLayout) objArrX[0];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[24];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[23];
        LinearLayout linearLayout = (LinearLayout) objArrX[30];
        View view2 = (View) objArrX[29];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[5];
        SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX[1];
        SwiggyRoundImageView swiggyRoundImageView2 = (SwiggyRoundImageView) objArrX[2];
        RestaurantRatingComponent restaurantRatingComponent = (RestaurantRatingComponent) objArrX[10];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[22];
        DlsTextView dlsTextView8 = (DlsTextView) objArrX[21];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[4];
        FrameLayout frameLayout = (FrameLayout) objArrX[28];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[31];
        DlsTextView dlsTextView9 = (DlsTextView) objArrX[32];
        DlsTextView dlsTextView10 = (DlsTextView) objArrX[33];
        DlsTextView dlsTextView11 = (DlsTextView) objArrX[20];
        DlsTextView dlsTextView12 = (DlsTextView) objArrX[19];
        DlsTextView dlsTextView13 = (DlsTextView) objArrX[12];
        DlsTextView dlsTextView14 = (DlsTextView) objArrX[11];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[26];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[27];
        DlsTextView dlsTextView15 = (DlsTextView) objArrX[18];
        DlsIcon dlsIcon = (DlsIcon) objArrX[17];
        DlsTextView dlsTextView16 = (DlsTextView) objArrX[16];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[14];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[7];
        DlsTextView dlsTextView17 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView18 = (DlsTextView) objArrX[15];
        DlsTextView dlsTextView19 = (DlsTextView) objArrX[13];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = dlsTextView3;
        this.z = dlsTextView4;
        this.A = gradientBackgroundConstraintLayout;
        this.B = dlsTextView5;
        this.C = dlsTextView6;
        this.D = linearLayout;
        this.E = view2;
        this.F = appCompatImageView;
        this.G = swiggyRoundImageView;
        this.H = swiggyRoundImageView2;
        this.I = restaurantRatingComponent;
        this.J = dlsTextView7;
        this.K = dlsTextView8;
        this.L = constraintLayout;
        this.M = frameLayout;
        this.N = appCompatImageView2;
        this.O = dlsTextView9;
        this.P = dlsTextView10;
        this.Q = dlsTextView11;
        this.R = dlsTextView12;
        this.S = dlsTextView13;
        this.T = dlsTextView14;
        this.U = appCompatImageView3;
        this.V = constraintLayout2;
        this.W = dlsTextView15;
        this.X = dlsIcon;
        this.Y = dlsTextView16;
        this.Z = appCompatImageView4;
        this.c0 = linearLayout2;
        this.p0 = dlsTextView17;
        this.A0 = dlsTextView18;
        this.C0 = dlsTextView19;
        this.e1 = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        gradientBackgroundConstraintLayout.setTag(null);
        dlsTextView5.setTag(null);
        dlsTextView6.setTag(null);
        linearLayout.setTag(null);
        view2.setTag(null);
        appCompatImageView.setTag(null);
        swiggyRoundImageView.setTag(null);
        swiggyRoundImageView2.setTag(null);
        restaurantRatingComponent.setTag(null);
        dlsTextView7.setTag(null);
        dlsTextView8.setTag(null);
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        appCompatImageView2.setTag(null);
        dlsTextView9.setTag(null);
        dlsTextView10.setTag(null);
        dlsTextView11.setTag(null);
        dlsTextView12.setTag(null);
        dlsTextView13.setTag(null);
        dlsTextView14.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView15.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView16.setTag(null);
        appCompatImageView4.setTag(null);
        linearLayout2.setTag(null);
        dlsTextView17.setTag(null);
        dlsTextView18.setTag(null);
        dlsTextView19.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 8589934592L;
                    break;
                }
                return true;
            case 34:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 17179869184L;
                    break;
                }
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 34359738368L;
                    break;
                }
                return true;
            case 36:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 68719476736L;
                    break;
                }
                return true;
            case 37:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 137438953472L;
                    break;
                }
                return true;
            case 38:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 274877906944L;
                    break;
                }
                return true;
            case 39:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 549755813888L;
                    break;
                }
                return true;
            case 40:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= FileUtils.ONE_TB;
                    break;
                }
                return true;
            case RequestError.NO_DEV_KEY /* 41 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 2199023255552L;
                    break;
                }
                return true;
            case 42:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 4398046511104L;
                    break;
                }
                return true;
            case 43:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 8796093022208L;
                    break;
                }
                return true;
            case 44:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 17592186044416L;
                    break;
                }
                return true;
            case 45:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 35184372088832L;
                    break;
                }
                return true;
            case 46:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 70368744177664L;
                    break;
                }
                return true;
            case 47:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.e1 |= 140737488355328L;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.c1 = (in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i) obj;
        synchronized (this) {
            this.e1 |= 281474976710656L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:349:0x04b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:350:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:352:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:355:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:356:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:360:0x04d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:363:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:366:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:367:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:371:0x04f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:374:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:377:0x0507  */
    /* JADX WARN: Code duplicated, block: B:378:0x050a  */
    /* JADX WARN: Code duplicated, block: B:382:0x0518 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:383:0x051a  */
    /* JADX WARN: Code duplicated, block: B:385:0x051f  */
    /* JADX WARN: Code duplicated, block: B:388:0x0528  */
    /* JADX WARN: Code duplicated, block: B:389:0x052b  */
    /* JADX WARN: Code duplicated, block: B:390:0x052d  */
    /* JADX WARN: Code duplicated, block: B:393:0x053c  */
    /* JADX WARN: Code duplicated, block: B:395:0x0540  */
    /* JADX WARN: Code duplicated, block: B:397:0x0545  */
    /* JADX WARN: Code duplicated, block: B:400:0x054e  */
    /* JADX WARN: Code duplicated, block: B:401:0x0551  */
    /* JADX WARN: Code duplicated, block: B:405:0x0563 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:406:0x0565  */
    /* JADX WARN: Code duplicated, block: B:408:0x056a  */
    /* JADX WARN: Code duplicated, block: B:411:0x0573  */
    /* JADX WARN: Code duplicated, block: B:412:0x0576  */
    /* JADX WARN: Code duplicated, block: B:414:0x0579 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:415:0x057b  */
    /* JADX WARN: Code duplicated, block: B:417:0x0580  */
    /* JADX WARN: Code duplicated, block: B:420:0x0587  */
    /* JADX WARN: Code duplicated, block: B:421:0x0594  */
    /* JADX WARN: Code duplicated, block: B:423:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:426:0x05ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:427:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:428:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:431:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:432:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:435:0x05da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:436:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:438:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:441:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:442:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:446:0x05ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:447:0x0601  */
    /* JADX WARN: Code duplicated, block: B:449:0x0606  */
    /* JADX WARN: Code duplicated, block: B:452:0x060f  */
    /* JADX WARN: Code duplicated, block: B:453:0x0612  */
    /* JADX WARN: Code duplicated, block: B:457:0x0620 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:458:0x0622  */
    /* JADX WARN: Code duplicated, block: B:460:0x062d  */
    /* JADX WARN: Code duplicated, block: B:463:0x0636  */
    /* JADX WARN: Code duplicated, block: B:464:0x063d  */
    /* JADX WARN: Code duplicated, block: B:468:0x064b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:469:0x064d  */
    /* JADX WARN: Code duplicated, block: B:471:0x0652  */
    /* JADX WARN: Code duplicated, block: B:474:0x065b  */
    /* JADX WARN: Code duplicated, block: B:475:0x065e  */
    /* JADX WARN: Code duplicated, block: B:479:0x066c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:480:0x066e  */
    /* JADX WARN: Code duplicated, block: B:482:0x0673  */
    /* JADX WARN: Code duplicated, block: B:485:0x067c  */
    /* JADX WARN: Code duplicated, block: B:486:0x0683  */
    /* JADX WARN: Code duplicated, block: B:490:0x0691 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:491:0x0693  */
    /* JADX WARN: Code duplicated, block: B:493:0x0698  */
    /* JADX WARN: Code duplicated, block: B:496:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:497:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:501:0x06b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:502:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:504:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:507:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:508:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:512:0x06d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:513:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:515:0x06de  */
    /* JADX WARN: Code duplicated, block: B:518:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:519:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:523:0x06f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:524:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:526:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:529:0x0708  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:530:0x070b  */
    /* JADX WARN: Code duplicated, block: B:534:0x0719 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:535:0x071b  */
    /* JADX WARN: Code duplicated, block: B:537:0x0720  */
    /* JADX WARN: Code duplicated, block: B:540:0x0729  */
    /* JADX WARN: Code duplicated, block: B:541:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:89:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0198  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:537:0x0720
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 3261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.databinding.o1.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.e1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.e1 = 562949953421312L;
        }
        C();
    }
}
