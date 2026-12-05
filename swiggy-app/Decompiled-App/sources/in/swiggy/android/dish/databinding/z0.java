package in.swiggy.android.dish.databinding;

import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z p1;
    public static final SparseIntArray x1;
    public final LinearLayout A;
    public w0 A0;
    public final LinearLayout B;
    public final LinearLayout C;
    public w0 C0;
    public final View D;
    public final DlsTextView E;
    public final LinearLayout F;
    public final RecyclerView G;
    public final c1 H;
    public final androidx.compose.runtime.internal.b I;
    public final ConstraintLayout J;
    public final DlsTextView K;
    public final LinearLayout L;
    public final DlsTextView M;
    public final View N;
    public final View O;
    public in.swiggy.android.dish.customisation.viewmodels.y P;
    public boolean Q;
    public final CardView R;
    public final DlsTextView S;
    public final NormalButton T;
    public final DlsTextView U;
    public final DlsStrikethroughTextView V;
    public final DlsTextView W;
    public final NormalButton X;
    public final LinearLayout Y;
    public final NormalButton Z;
    public final DlsTextView c0;
    public w0 c1;
    public w0 e1;
    public long g1;
    public final y0 p0;
    public final LinearLayout w;
    public final AddItemButtonV2 x;
    public final LinearLayout y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(35);
        p1 = zVar;
        zVar.Q(2, new String[]{"v4_repeat_customization_layout"}, new int[]{28}, new int[]{in.swiggy.android.dish.h.v4_repeat_customization_layout});
        zVar.Q(9, new String[]{"v4_last_variant_item"}, new int[]{27}, new int[]{in.swiggy.android.dish.h.v4_last_variant_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        x1 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.right_pane_repeat_stub, 26);
        sparseIntArray.put(in.swiggy.android.dish.g.root_layout, 29);
        sparseIntArray.put(in.swiggy.android.dish.g.title_layout, 30);
        sparseIntArray.put(in.swiggy.android.dish.g.view, 31);
        sparseIntArray.put(in.swiggy.android.dish.g.customization_container, 32);
        sparseIntArray.put(in.swiggy.android.dish.g.view3, 33);
        sparseIntArray.put(in.swiggy.android.dish.g.price_container, 34);
    }

    public z0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 35, p1, x1);
        LinearLayout linearLayout = (LinearLayout) objArrX[8];
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[24];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[18];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[2];
        LinearLayout linearLayout4 = (LinearLayout) objArrX[12];
        LinearLayout linearLayout5 = (LinearLayout) objArrX[3];
        View view2 = (View) objArrX[7];
        DlsTextView dlsTextView = (DlsTextView) objArrX[16];
        LinearLayout linearLayout6 = (LinearLayout) objArrX[9];
        LinearLayout linearLayout7 = (LinearLayout) objArrX[17];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[10];
        c1 c1Var = (c1) objArrX[28];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[26]);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[29];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        LinearLayout linearLayout8 = (LinearLayout) objArrX[15];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        View view3 = (View) objArrX[31];
        View view4 = (View) objArrX[33];
        super(24, view, gVar);
        this.w = linearLayout;
        this.x = addItemButtonV2;
        this.y = linearLayout2;
        this.z = appCompatImageView;
        this.A = linearLayout3;
        this.B = linearLayout4;
        this.C = linearLayout5;
        this.D = view2;
        this.E = dlsTextView;
        this.F = linearLayout7;
        this.G = recyclerView;
        this.H = c1Var;
        this.I = bVar;
        this.J = constraintLayout2;
        this.K = dlsTextView2;
        this.L = linearLayout8;
        this.M = dlsTextView3;
        this.N = view3;
        this.O = view4;
        this.g1 = -1L;
        linearLayout.setTag(null);
        addItemButtonV2.setTag(null);
        linearLayout2.setTag(null);
        appCompatImageView.setTag(null);
        linearLayout3.setTag(null);
        linearLayout4.setTag(null);
        linearLayout5.setTag(null);
        view2.setTag(null);
        dlsTextView.setTag(null);
        linearLayout6.setTag(null);
        linearLayout7.setTag(null);
        constraintLayout.setTag(null);
        CardView cardView = (CardView) objArrX[11];
        this.R = cardView;
        cardView.setTag(null);
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[13];
        this.S = dlsTextView4;
        dlsTextView4.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[14];
        this.T = normalButton;
        normalButton.setTag(null);
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[19];
        this.U = dlsTextView5;
        dlsTextView5.setTag(null);
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[20];
        this.V = dlsStrikethroughTextView;
        dlsStrikethroughTextView.setTag(null);
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[21];
        this.W = dlsTextView6;
        dlsTextView6.setTag(null);
        NormalButton normalButton2 = (NormalButton) objArrX[22];
        this.X = normalButton2;
        normalButton2.setTag(null);
        LinearLayout linearLayout9 = (LinearLayout) objArrX[23];
        this.Y = linearLayout9;
        linearLayout9.setTag(null);
        NormalButton normalButton3 = (NormalButton) objArrX[25];
        this.Z = normalButton3;
        normalButton3.setTag(null);
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[5];
        this.c0 = dlsTextView7;
        dlsTextView7.setTag(null);
        y0 y0Var = (y0) objArrX[27];
        this.p0 = y0Var;
        if (y0Var != null) {
            y0Var.f10148k = this;
        }
        recyclerView.setTag(null);
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        bVar.f6555e = this;
        dlsTextView2.setTag(null);
        linearLayout8.setTag(null);
        dlsTextView3.setTag(null);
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
                    this.g1 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 == 0) {
                    synchronized (this) {
                        this.g1 |= 4;
                        break;
                    }
                    return true;
                }
                if (i3 == 214) {
                    synchronized (this) {
                        this.g1 |= 33554432;
                        break;
                    }
                    return true;
                }
                if (i3 == 13) {
                    synchronized (this) {
                        this.g1 |= 67108864;
                        break;
                    }
                    return true;
                }
                if (i3 != 113) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 134217728;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.g1 |= 8388608;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.p0.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (159 != i2) {
                return false;
            }
            Z(((Boolean) obj).booleanValue());
            return true;
        }
        in.swiggy.android.dish.customisation.viewmodels.y yVar = (in.swiggy.android.dish.customisation.viewmodels.y) obj;
        R(2, yVar);
        this.P = yVar;
        synchronized (this) {
            this.g1 |= 4;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(boolean z) {
        this.Q = z;
        synchronized (this) {
            this.g1 |= 16777216;
        }
        c(159);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:246:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x0418  */
    /* JADX WARN: Code duplicated, block: B:249:0x041e  */
    /* JADX WARN: Code duplicated, block: B:250:0x042c  */
    /* JADX WARN: Code duplicated, block: B:254:0x043a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0454  */
    /* JADX WARN: Code duplicated, block: B:259:0x045e  */
    /* JADX WARN: Code duplicated, block: B:261:0x0466  */
    /* JADX WARN: Code duplicated, block: B:267:0x049e  */
    /* JADX WARN: Code duplicated, block: B:270:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:271:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:272:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:275:0x04e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:278:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:281:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:282:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:286:0x0504 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:287:0x0506  */
    /* JADX WARN: Code duplicated, block: B:288:0x0509  */
    /* JADX WARN: Code duplicated, block: B:291:0x0511  */
    /* JADX WARN: Code duplicated, block: B:292:0x0518  */
    /* JADX WARN: Code duplicated, block: B:295:0x051f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:296:0x0521  */
    /* JADX WARN: Code duplicated, block: B:298:0x0526  */
    /* JADX WARN: Code duplicated, block: B:300:0x052e  */
    /* JADX WARN: Code duplicated, block: B:303:0x0537 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:304:0x0539  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0547  */
    /* JADX WARN: Code duplicated, block: B:310:0x054a  */
    /* JADX WARN: Code duplicated, block: B:314:0x0553 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:315:0x0555  */
    /* JADX WARN: Code duplicated, block: B:317:0x055e  */
    /* JADX WARN: Code duplicated, block: B:320:0x056f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0572  */
    /* JADX WARN: Code duplicated, block: B:323:0x0575  */
    /* JADX WARN: Code duplicated, block: B:324:0x0578  */
    /* JADX WARN: Code duplicated, block: B:326:0x0596  */
    /* JADX WARN: Code duplicated, block: B:329:0x05a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:331:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:334:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:336:0x0601  */
    /* JADX WARN: Code duplicated, block: B:382:0x0720  */
    /* JADX WARN: Code duplicated, block: B:384:0x0724  */
    /* JADX WARN: Code duplicated, block: B:386:0x0729  */
    /* JADX WARN: Code duplicated, block: B:388:0x0734  */
    /* JADX WARN: Code duplicated, block: B:451:0x0808 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:453:0x080b  */
    /* JADX WARN: Code duplicated, block: B:455:0x080e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:456:0x0810  */
    /* JADX WARN: Code duplicated, block: B:458:0x0815  */
    /* JADX WARN: Code duplicated, block: B:460:0x081a  */
    /* JADX WARN: Code duplicated, block: B:462:0x081f  */
    /* JADX WARN: Code duplicated, block: B:465:0x0829  */
    /* JADX WARN: Code duplicated, block: B:467:0x0836  */
    /* JADX WARN: Code duplicated, block: B:468:0x084a  */
    /* JADX WARN: Code duplicated, block: B:471:0x0852  */
    /* JADX WARN: Code duplicated, block: B:473:0x0893  */
    /* JADX WARN: Code duplicated, block: B:476:0x089e  */
    /* JADX WARN: Code duplicated, block: B:479:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:482:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:484:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:488:0x090f  */
    /* JADX WARN: Code duplicated, block: B:491:0x091c  */
    /* JADX WARN: Code duplicated, block: B:494:0x0929  */
    /* JADX WARN: Code duplicated, block: B:496:0x0935  */
    /* JADX WARN: Code duplicated, block: B:499:0x0945  */
    /* JADX WARN: Code duplicated, block: B:502:0x0959  */
    /* JADX WARN: Code duplicated, block: B:505:0x096d  */
    /* JADX WARN: Code duplicated, block: B:508:0x097a  */
    /* JADX WARN: Code duplicated, block: B:511:0x0991  */
    /* JADX WARN: Code duplicated, block: B:514:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:517:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:520:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:523:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:526:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:529:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:532:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:535:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:538:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:541:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:544:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:546:0x0a3e  */
    /* JADX WARN: Code duplicated, block: B:549:0x0a4f  */
    /* JADX WARN: Code duplicated, block: B:552:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:567:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x044e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c3  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        long j4;
        String string;
        w0 w0Var;
        int i3;
        int iF;
        String str;
        boolean z;
        w0 w0Var2;
        w0 w0Var3;
        ButtonType buttonType;
        w0 w0Var4;
        String str2;
        String string2;
        boolean z2;
        String str3;
        String str4;
        in.swiggy.android.dish.customisation.viewmodels.b0 b0Var;
        int i4;
        boolean z3;
        androidx.databinding.q qVar;
        boolean zIsEmpty;
        SpannableString spannableString;
        String str5;
        String str6;
        ObservableBoolean observableBoolean;
        boolean z4;
        boolean z5;
        in.swiggy.android.dls.button.a aVar;
        ThemeType themeType;
        String string3;
        ObservableField observableField;
        boolean z6;
        androidx.databinding.n nVar;
        boolean z7;
        String str7;
        in.swiggy.android.dls.addbutton.g gVar;
        String str8;
        boolean z8;
        boolean z9;
        androidx.databinding.q qVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i5;
        androidx.databinding.q qVar3;
        androidx.databinding.q qVar4;
        boolean z14;
        long j5;
        int i6;
        androidx.databinding.z zVar;
        in.swiggy.android.dish.customisation.viewmodels.b0 b0Var2;
        String str9;
        long j6;
        boolean z15;
        boolean z16;
        androidx.databinding.q qVar5;
        SpannableString spannableString2;
        String strQ;
        String str10;
        w0 w0Var5;
        long j7;
        ObservableField observableField2;
        boolean z17;
        androidx.databinding.n nVar2;
        boolean zV3;
        long j8;
        long j9;
        long j10;
        String str11;
        String str12;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        int i7;
        int i8;
        ObservableInt observableInt3;
        ObservableField observableField3;
        ObservableField observableField4;
        String strQ2;
        String string4;
        String str13;
        double dB;
        double dB2;
        in.swiggy.android.dish.customisation.viewmodels.v vVar;
        in.swiggy.android.dish.customisation.viewmodels.v vVar2;
        in.swiggy.android.dish.customisation.viewmodels.f fVar;
        MenuItem menuItem;
        boolean z18;
        boolean z19;
        w0 w0Var6;
        String str14;
        String strR;
        w0 w0Var7;
        synchronized (this) {
            j2 = this.g1;
            this.g1 = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.y yVar = this.P;
        boolean z20 = this.Q;
        long j11 = 520093631 & j2;
        int i9 = 1;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j11 != 0) {
            long j12 = j2 & 268517381;
            j3 = 268697604;
            if (j12 != 0) {
                qVar = yVar != null ? yVar.r : null;
                T(0, qVar);
                zIsEmpty = qVar != null ? qVar.isEmpty() : false;
                if (j12 != 0) {
                    j2 = zIsEmpty ? j2 | FileUtils.ONE_TB : j2 | 549755813888L;
                }
            } else {
                zIsEmpty = false;
                qVar = null;
            }
            long j13 = j2 & 268435462;
            if (j13 != 0) {
                ObservableBoolean observableBoolean3 = yVar != null ? yVar.c0 : null;
                R(1, observableBoolean3);
                z6 = observableBoolean3 != null ? observableBoolean3.b : false;
                if (j13 != 0) {
                    j2 |= z6 ? 17592186044416L : 8796093022208L;
                }
                CardView cardView = this.R;
                dimension = z6 ? cardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_20dp) : cardView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp);
            } else {
                z6 = false;
            }
            if ((j2 & 402653188) == 0 || yVar == null) {
                string2 = null;
            } else {
                String strM = "";
                Iterator it = yVar.f43498g.values().iterator();
                while (it.hasNext()) {
                    strM = defpackage.w.m(strM, ((in.swiggy.android.dish.customisation.viewmodels.i0) it.next()).f43449f.mName, ", ");
                }
                Iterator it2 = yVar.f43497f.values().iterator();
                int i10 = 0;
                while (it2.hasNext()) {
                    for (in.swiggy.android.dish.customisation.viewmodels.e eVar : (List) it2.next()) {
                        i10++;
                        if (yVar.A.b) {
                            strM = defpackage.w.m(strM, eVar.f43414f.mName, ", ");
                        }
                    }
                }
                yVar.z.f(i10);
                String string5 = StringsKt.u0(strM).toString();
                string2 = string5.length() == 0 ? yVar.O.getString(in.swiggy.android.dish.j.no_extras) : defpackage.w.f(1, 0, string5);
            }
            if ((j2 & 268435468) == 0) {
                spannableString2 = null;
            } else {
                ObservableField observableField5 = yVar != null ? yVar.x : null;
                R(3, observableField5);
                if (observableField5 != null) {
                    spannableString2 = (SpannableString) observableField5.e();
                } else {
                    spannableString2 = null;
                }
            }
            long j14 = j2 & 268435476;
            if (j14 != 0) {
                ObservableDouble observableDouble = yVar != null ? yVar.u : null;
                R(4, observableDouble);
                strQ = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble != null ? observableDouble.b : 0.0d);
                if (j14 != 0) {
                    j2 |= 34359738368L;
                }
            } else {
                strQ = null;
            }
            if ((j2 & 268435492) == 0) {
                aVar = null;
            } else {
                ObservableField observableField6 = yVar != null ? yVar.C0 : null;
                R(5, observableField6);
                if (observableField6 != null) {
                    aVar = (in.swiggy.android.dls.button.a) observableField6.e();
                } else {
                    aVar = null;
                }
            }
            if ((j2 & 268435588) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt4 = yVar != null ? yVar.y : null;
                R(7, observableInt4);
                if (observableInt4 != null) {
                    i4 = observableInt4.b;
                } else {
                    i4 = 0;
                }
            }
            long j15 = j2 & 268435460;
            if (j15 != 0) {
                if (yVar != null) {
                    in.swiggy.android.dish.customisation.viewmodels.v vVar3 = new in.swiggy.android.dish.customisation.viewmodels.v(yVar, i9);
                    in.swiggy.android.dls.addbutton.g gVar2 = (in.swiggy.android.dls.addbutton.g) yVar.g1.getF87262a();
                    in.swiggy.android.dish.customisation.viewmodels.v vVar4 = new in.swiggy.android.dish.customisation.viewmodels.v(yVar, 2);
                    boolean z21 = yVar.L;
                    boolean zBooleanValue = ((Boolean) yVar.x1.getF87262a()).booleanValue();
                    z19 = z21;
                    String string6 = yVar.O.getString((!yVar.f43502k || yVar.f43501j == null) ? in.swiggy.android.dish.j.add_item_to_cart : in.swiggy.android.dish.j.update_item_to_cart);
                    MenuItem menuItem2 = yVar.f43503l;
                    str = string6;
                    in.swiggy.android.dish.customisation.viewmodels.f fVar2 = new in.swiggy.android.dish.customisation.viewmodels.f(yVar, 1);
                    w0 w0Var8 = this.e1;
                    if (w0Var8 == null) {
                        w0Var8 = new w0(5);
                        this.e1 = w0Var8;
                    }
                    w0Var8.b = yVar;
                    w0Var5 = w0Var8;
                    vVar = vVar3;
                    vVar2 = vVar4;
                    z18 = zBooleanValue;
                    fVar = fVar2;
                    gVar = gVar2;
                    menuItem = menuItem2;
                } else {
                    vVar = null;
                    vVar2 = null;
                    fVar = null;
                    menuItem = null;
                    w0Var5 = null;
                    z18 = false;
                    gVar = null;
                    z19 = false;
                    str = null;
                }
                if (j15 != 0) {
                    j2 |= z18 ? 4398046511104L : 2199023255552L;
                }
                if (vVar != null) {
                    w0Var = this.c1;
                    if (w0Var == null) {
                        w0Var = new w0(4);
                        this.c1 = w0Var;
                    }
                    w0Var.b = vVar;
                } else {
                    string2 = string2;
                    w0Var = null;
                }
                if (vVar2 != null) {
                    w0Var6 = this.A0;
                    if (w0Var6 == null) {
                        w0Var6 = new w0(6);
                        this.A0 = w0Var6;
                    }
                    w0Var6.b = vVar2;
                } else {
                    w0Var6 = null;
                }
                boolean z22 = !z19;
                buttonType = z18 ? ButtonType.Primary : ButtonType.Positive;
                w0Var3 = w0Var6;
                if (menuItem != null) {
                    str14 = menuItem.mName;
                    strR = menuItem.r();
                } else {
                    str14 = null;
                    strR = null;
                }
                z = z22;
                if (fVar != null) {
                    w0Var7 = this.C0;
                    if (w0Var7 == null) {
                        w0Var7 = new w0(3);
                        this.C0 = w0Var7;
                    }
                    w0Var7.b = fVar;
                } else {
                    buttonType = buttonType;
                    w0Var7 = null;
                }
                w0Var4 = w0Var7;
                string = this.C.getResources().getString(in.swiggy.android.dish.j.menu_customization_heading_content_description, strR, str14);
                str10 = str14;
                j2 = j2;
            } else {
                string2 = string2;
                str10 = null;
                w0Var4 = null;
                string = null;
                w0Var = null;
                w0Var5 = null;
                w0Var3 = null;
                gVar = null;
                z = false;
                str = null;
                buttonType = null;
            }
            long j16 = j2;
            if ((j2 & 268435716) != 0) {
                ObservableField observableField7 = yVar != null ? yVar.e1 : null;
                R(8, observableField7);
                iF = androidx.databinding.z.F(observableField7 != null ? (Integer) observableField7.e() : null);
            } else {
                iF = 0;
            }
            long j17 = j16 & 268435972;
            if (j17 != 0) {
                ObservableDouble observableDouble2 = yVar != null ? yVar.v : null;
                R(9, observableDouble2);
                String strQ3 = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2 != null ? observableDouble2.b : 0.0d);
                if (j17 != 0) {
                    j16 |= 8589934592L;
                }
                str5 = strQ3;
                j7 = j16;
            } else {
                j7 = j16;
                str5 = null;
            }
            long j18 = j7 & 270535684;
            long j19 = j7;
            if (j18 != 0) {
                ObservableBoolean observableBoolean4 = yVar != null ? yVar.B : null;
                R(10, observableBoolean4);
                boolean z23 = observableBoolean4 != null ? observableBoolean4.b : false;
                if (j18 != 0) {
                    observableBoolean = observableBoolean4;
                    z4 = z23;
                    j7 = z23 ? j19 | 274877906944L : j19 | 137438953472L;
                } else {
                    observableBoolean = observableBoolean4;
                    z4 = z23;
                    j7 = j19;
                }
            } else {
                observableBoolean = null;
                z4 = false;
            }
            if ((j7 & 270534660) != 0) {
                ObservableField observableField8 = yVar != null ? yVar.o : null;
                R(11, observableField8);
                androidx.databinding.n nVar3 = observableField8 != null ? (in.swiggy.android.dish.customisation.viewmodels.i0) observableField8.e() : null;
                ObservableField observableField9 = observableField8;
                R(21, nVar3);
                androidx.databinding.n nVar4 = nVar3;
                z17 = nVar3 != null;
                observableField2 = observableField9;
                nVar2 = nVar4;
            } else {
                observableField2 = null;
                z17 = false;
                nVar2 = null;
            }
            long j20 = j7 & 335548420;
            if (j20 != 0) {
                zV3 = yVar != null ? yVar.V3() : false;
                if (j20 != 0) {
                    j7 = zV3 ? j7 | 1125900980584448L : j7 | 562950490292224L;
                }
                z2 = (j7 & 335544324) != 0 ? !zV3 : false;
            } else {
                z2 = false;
                zV3 = false;
            }
            if ((j7 & 268443652) != 0) {
                observableField = observableField2;
                ObservableField observableField10 = yVar != null ? yVar.c1 : null;
                z3 = z17;
                R(13, observableField10);
                themeType = observableField10 != null ? (ThemeType) observableField10.e() : null;
                j8 = j7 & 301989892;
                if (j8 != 0) {
                    if (yVar != null) {
                        strQ2 = null;
                    } else if (yVar.V3()) {
                        strQ2 = in.swiggy.android.dish.dishviewmodels.s.q(yVar.u.b);
                    } else {
                        str13 = yVar.D;
                        if (str13 != null || str13.isEmpty()) {
                            dB = 0.0d;
                            dB2 = 0.0d;
                            for (CombinationalPricingModel combinationalPricingModel : yVar.f43503l.mVariantsV2.a().values()) {
                                if (dB != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || combinationalPricingModel.b() < dB) {
                                    dB = combinationalPricingModel.b();
                                }
                                if (combinationalPricingModel.b() > dB2) {
                                    dB2 = combinationalPricingModel.b();
                                }
                            }
                            yVar.D = in.swiggy.android.dish.dishviewmodels.s.q(dB / 100.0d) + " - " + in.swiggy.android.dish.dishviewmodels.s.q(dB2 / 100.0d);
                        }
                        strQ2 = yVar.D;
                    }
                    StringBuilder sb = new StringBuilder();
                    str2 = str10;
                    spannableString = spannableString2;
                    sb.append(this.c0.getResources().getString(in.swiggy.android.dish.j.dot_separator));
                    sb.append(strQ2);
                    string4 = sb.toString();
                    if (j8 != 0) {
                        str7 = string4;
                        j9 = j7 | 35184372088832L;
                    } else {
                        str7 = string4;
                        j9 = j7;
                    }
                } else {
                    themeType = themeType;
                    str2 = str10;
                    spannableString = spannableString2;
                    j9 = j7;
                    str7 = null;
                }
                if ((j9 & 268468228) != 0) {
                    if (yVar != null) {
                        observableField4 = yVar.Z;
                    } else {
                        observableField4 = null;
                    }
                    j10 = j9;
                    R(15, observableField4);
                    str6 = observableField4 != null ? (String) observableField4.e() : null;
                    if ((j10 & 268566532) == 0) {
                        str11 = null;
                    } else {
                        if (yVar != null) {
                            observableField3 = yVar.Y;
                        } else {
                            observableField3 = null;
                        }
                        R(17, observableField3);
                        if (observableField3 != null) {
                            str11 = (String) observableField3.e();
                        } else {
                            str11 = null;
                        }
                    }
                    if ((j10 & 268697604) != 0) {
                        if (yVar != null) {
                            b0Var = yVar.C;
                        } else {
                            b0Var = null;
                        }
                        R(18, b0Var);
                    } else {
                        b0Var = null;
                    }
                    if ((j10 & 268959748) != 0) {
                        if (yVar != null) {
                            observableInt3 = yVar.G;
                        } else {
                            observableInt3 = null;
                        }
                        str12 = str11;
                        R(19, observableInt3);
                        i3 = observableInt3 != null ? observableInt3.b : 0;
                        if ((j10 & 277872644) != 0) {
                            if (yVar != null) {
                                observableInt2 = yVar.s;
                                observableInt = yVar.K;
                            } else {
                                observableInt = null;
                                observableInt2 = null;
                            }
                            R(20, observableInt2);
                            R(23, observableInt);
                            if (observableInt2 != null) {
                                i7 = observableInt2.b;
                            } else {
                                i7 = 0;
                            }
                            if (observableInt != null) {
                                i8 = observableInt.b;
                            } else {
                                i8 = 0;
                            }
                            string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                        } else {
                            i3 = i3;
                            string3 = null;
                        }
                        if ((j10 & 272629764) == 0) {
                            nVar = nVar2;
                            i2 = 8;
                            j4 = j10;
                            z5 = false;
                        } else {
                            if (yVar != null) {
                                observableBoolean2 = yVar.w;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(22, observableBoolean2);
                            if (observableBoolean2 != null) {
                                nVar = nVar2;
                                i2 = 8;
                                z5 = observableBoolean2.b;
                                j4 = j10;
                            } else {
                                nVar = nVar2;
                                i2 = 8;
                                j4 = j10;
                                z5 = false;
                            }
                        }
                        str3 = strQ;
                        w0Var2 = w0Var5;
                        str4 = str12;
                        z7 = zV3;
                    } else {
                        str12 = str11;
                    }
                    if ((j10 & 277872644) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.s;
                            observableInt = yVar.K;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        R(20, observableInt2);
                        R(23, observableInt);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (observableInt != null) {
                            i8 = observableInt.b;
                        } else {
                            i8 = 0;
                        }
                        string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                    } else {
                        i3 = i3;
                        string3 = null;
                    }
                    if ((j10 & 272629764) == 0) {
                        nVar = nVar2;
                        i2 = 8;
                        j4 = j10;
                        z5 = false;
                    } else {
                        if (yVar != null) {
                            observableBoolean2 = yVar.w;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(22, observableBoolean2);
                        if (observableBoolean2 != null) {
                            nVar = nVar2;
                            i2 = 8;
                            z5 = observableBoolean2.b;
                            j4 = j10;
                        } else {
                            nVar = nVar2;
                            i2 = 8;
                            j4 = j10;
                            z5 = false;
                        }
                    }
                    str3 = strQ;
                    w0Var2 = w0Var5;
                    str4 = str12;
                    z7 = zV3;
                } else {
                    j10 = j9;
                }
                if ((j10 & 268566532) == 0) {
                    str11 = null;
                } else {
                    if (yVar != null) {
                        observableField3 = yVar.Y;
                    } else {
                        observableField3 = null;
                    }
                    R(17, observableField3);
                    if (observableField3 != null) {
                        str11 = (String) observableField3.e();
                    } else {
                        str11 = null;
                    }
                }
                if ((j10 & 268697604) != 0) {
                    if (yVar != null) {
                        b0Var = yVar.C;
                    } else {
                        b0Var = null;
                    }
                    R(18, b0Var);
                } else {
                    b0Var = null;
                }
                if ((j10 & 268959748) != 0) {
                    if (yVar != null) {
                        observableInt3 = yVar.G;
                    } else {
                        observableInt3 = null;
                    }
                    str12 = str11;
                    R(19, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j10 & 277872644) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.s;
                            observableInt = yVar.K;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        R(20, observableInt2);
                        R(23, observableInt);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (observableInt != null) {
                            i8 = observableInt.b;
                        } else {
                            i8 = 0;
                        }
                        string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                    } else {
                        i3 = i3;
                        string3 = null;
                    }
                    if ((j10 & 272629764) == 0) {
                        nVar = nVar2;
                        i2 = 8;
                        j4 = j10;
                        z5 = false;
                    } else {
                        if (yVar != null) {
                            observableBoolean2 = yVar.w;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(22, observableBoolean2);
                        if (observableBoolean2 != null) {
                            nVar = nVar2;
                            i2 = 8;
                            z5 = observableBoolean2.b;
                            j4 = j10;
                        } else {
                            nVar = nVar2;
                            i2 = 8;
                            j4 = j10;
                            z5 = false;
                        }
                    }
                    str3 = strQ;
                    w0Var2 = w0Var5;
                    str4 = str12;
                    z7 = zV3;
                } else {
                    str12 = str11;
                }
                if ((j10 & 277872644) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.s;
                        observableInt = yVar.K;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    R(20, observableInt2);
                    R(23, observableInt);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    } else {
                        i8 = 0;
                    }
                    string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                } else {
                    i3 = i3;
                    string3 = null;
                }
                if ((j10 & 272629764) == 0) {
                    nVar = nVar2;
                    i2 = 8;
                    j4 = j10;
                    z5 = false;
                } else {
                    if (yVar != null) {
                        observableBoolean2 = yVar.w;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(22, observableBoolean2);
                    if (observableBoolean2 != null) {
                        nVar = nVar2;
                        i2 = 8;
                        z5 = observableBoolean2.b;
                        j4 = j10;
                    } else {
                        nVar = nVar2;
                        i2 = 8;
                        j4 = j10;
                        z5 = false;
                    }
                }
                str3 = strQ;
                w0Var2 = w0Var5;
                str4 = str12;
                z7 = zV3;
            } else {
                observableField = observableField2;
                z3 = z17;
            }
            j8 = j7 & 301989892;
            if (j8 != 0) {
                if (yVar != null) {
                    strQ2 = null;
                } else if (yVar.V3()) {
                    strQ2 = in.swiggy.android.dish.dishviewmodels.s.q(yVar.u.b);
                } else {
                    str13 = yVar.D;
                    if (str13 != null) {
                        dB = 0.0d;
                        dB2 = 0.0d;
                        while (r2.hasNext()) {
                            if (dB != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                dB = combinationalPricingModel.b();
                            } else {
                                dB = combinationalPricingModel.b();
                            }
                            if (combinationalPricingModel.b() > dB2) {
                                dB2 = combinationalPricingModel.b();
                            }
                        }
                        yVar.D = in.swiggy.android.dish.dishviewmodels.s.q(dB / 100.0d) + " - " + in.swiggy.android.dish.dishviewmodels.s.q(dB2 / 100.0d);
                    } else {
                        dB = 0.0d;
                        dB2 = 0.0d;
                        while (r2.hasNext()) {
                            if (dB != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                dB = combinationalPricingModel.b();
                            } else {
                                dB = combinationalPricingModel.b();
                            }
                            if (combinationalPricingModel.b() > dB2) {
                                dB2 = combinationalPricingModel.b();
                            }
                        }
                        yVar.D = in.swiggy.android.dish.dishviewmodels.s.q(dB / 100.0d) + " - " + in.swiggy.android.dish.dishviewmodels.s.q(dB2 / 100.0d);
                    }
                    strQ2 = yVar.D;
                }
                StringBuilder sb2 = new StringBuilder();
                str2 = str10;
                spannableString = spannableString2;
                sb2.append(this.c0.getResources().getString(in.swiggy.android.dish.j.dot_separator));
                sb2.append(strQ2);
                string4 = sb2.toString();
                if (j8 != 0) {
                    str7 = string4;
                    j9 = j7 | 35184372088832L;
                } else {
                    str7 = string4;
                    j9 = j7;
                }
            } else {
                themeType = themeType;
                str2 = str10;
                spannableString = spannableString2;
                j9 = j7;
                str7 = null;
            }
            if ((j9 & 268468228) != 0) {
                if (yVar != null) {
                    observableField4 = yVar.Z;
                } else {
                    observableField4 = null;
                }
                j10 = j9;
                R(15, observableField4);
                if (observableField4 != null) {
                }
                if ((j10 & 268566532) == 0) {
                    str11 = null;
                } else {
                    if (yVar != null) {
                        observableField3 = yVar.Y;
                    } else {
                        observableField3 = null;
                    }
                    R(17, observableField3);
                    if (observableField3 != null) {
                        str11 = (String) observableField3.e();
                    } else {
                        str11 = null;
                    }
                }
                if ((j10 & 268697604) != 0) {
                    if (yVar != null) {
                        b0Var = yVar.C;
                    } else {
                        b0Var = null;
                    }
                    R(18, b0Var);
                } else {
                    b0Var = null;
                }
                if ((j10 & 268959748) != 0) {
                    if (yVar != null) {
                        observableInt3 = yVar.G;
                    } else {
                        observableInt3 = null;
                    }
                    str12 = str11;
                    R(19, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j10 & 277872644) != 0) {
                        if (yVar != null) {
                            observableInt2 = yVar.s;
                            observableInt = yVar.K;
                        } else {
                            observableInt = null;
                            observableInt2 = null;
                        }
                        R(20, observableInt2);
                        R(23, observableInt);
                        if (observableInt2 != null) {
                            i7 = observableInt2.b;
                        } else {
                            i7 = 0;
                        }
                        if (observableInt != null) {
                            i8 = observableInt.b;
                        } else {
                            i8 = 0;
                        }
                        string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                    } else {
                        i3 = i3;
                        string3 = null;
                    }
                    if ((j10 & 272629764) == 0) {
                        nVar = nVar2;
                        i2 = 8;
                        j4 = j10;
                        z5 = false;
                    } else {
                        if (yVar != null) {
                            observableBoolean2 = yVar.w;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(22, observableBoolean2);
                        if (observableBoolean2 != null) {
                            nVar = nVar2;
                            i2 = 8;
                            z5 = observableBoolean2.b;
                            j4 = j10;
                        } else {
                            nVar = nVar2;
                            i2 = 8;
                            j4 = j10;
                            z5 = false;
                        }
                    }
                    str3 = strQ;
                    w0Var2 = w0Var5;
                    str4 = str12;
                    z7 = zV3;
                } else {
                    str12 = str11;
                }
                if ((j10 & 277872644) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.s;
                        observableInt = yVar.K;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    R(20, observableInt2);
                    R(23, observableInt);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    } else {
                        i8 = 0;
                    }
                    string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                } else {
                    i3 = i3;
                    string3 = null;
                }
                if ((j10 & 272629764) == 0) {
                    nVar = nVar2;
                    i2 = 8;
                    j4 = j10;
                    z5 = false;
                } else {
                    if (yVar != null) {
                        observableBoolean2 = yVar.w;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(22, observableBoolean2);
                    if (observableBoolean2 != null) {
                        nVar = nVar2;
                        i2 = 8;
                        z5 = observableBoolean2.b;
                        j4 = j10;
                    } else {
                        nVar = nVar2;
                        i2 = 8;
                        j4 = j10;
                        z5 = false;
                    }
                }
                str3 = strQ;
                w0Var2 = w0Var5;
                str4 = str12;
                z7 = zV3;
            } else {
                j10 = j9;
            }
            if ((j10 & 268566532) == 0) {
                str11 = null;
            } else {
                if (yVar != null) {
                    observableField3 = yVar.Y;
                } else {
                    observableField3 = null;
                }
                R(17, observableField3);
                if (observableField3 != null) {
                    str11 = (String) observableField3.e();
                } else {
                    str11 = null;
                }
            }
            if ((j10 & 268697604) != 0) {
                if (yVar != null) {
                    b0Var = yVar.C;
                } else {
                    b0Var = null;
                }
                R(18, b0Var);
            } else {
                b0Var = null;
            }
            if ((j10 & 268959748) != 0) {
                if (yVar != null) {
                    observableInt3 = yVar.G;
                } else {
                    observableInt3 = null;
                }
                str12 = str11;
                R(19, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j10 & 277872644) != 0) {
                    if (yVar != null) {
                        observableInt2 = yVar.s;
                        observableInt = yVar.K;
                    } else {
                        observableInt = null;
                        observableInt2 = null;
                    }
                    R(20, observableInt2);
                    R(23, observableInt);
                    if (observableInt2 != null) {
                        i7 = observableInt2.b;
                    } else {
                        i7 = 0;
                    }
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    } else {
                        i8 = 0;
                    }
                    string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
                } else {
                    i3 = i3;
                    string3 = null;
                }
                if ((j10 & 272629764) == 0) {
                    nVar = nVar2;
                    i2 = 8;
                    j4 = j10;
                    z5 = false;
                } else {
                    if (yVar != null) {
                        observableBoolean2 = yVar.w;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(22, observableBoolean2);
                    if (observableBoolean2 != null) {
                        nVar = nVar2;
                        i2 = 8;
                        z5 = observableBoolean2.b;
                        j4 = j10;
                    } else {
                        nVar = nVar2;
                        i2 = 8;
                        j4 = j10;
                        z5 = false;
                    }
                }
                str3 = strQ;
                w0Var2 = w0Var5;
                str4 = str12;
                z7 = zV3;
            } else {
                str12 = str11;
            }
            if ((j10 & 277872644) != 0) {
                if (yVar != null) {
                    observableInt2 = yVar.s;
                    observableInt = yVar.K;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                R(20, observableInt2);
                R(23, observableInt);
                if (observableInt2 != null) {
                    i7 = observableInt2.b;
                } else {
                    i7 = 0;
                }
                if (observableInt != null) {
                    i8 = observableInt.b;
                } else {
                    i8 = 0;
                }
                string3 = this.S.getResources().getString(in.swiggy.android.dish.j.customization_step, Integer.valueOf(i7), Integer.valueOf(i8));
            } else {
                i3 = i3;
                string3 = null;
            }
            if ((j10 & 272629764) == 0) {
                nVar = nVar2;
                i2 = 8;
                j4 = j10;
                z5 = false;
            } else {
                if (yVar != null) {
                    observableBoolean2 = yVar.w;
                } else {
                    observableBoolean2 = null;
                }
                R(22, observableBoolean2);
                if (observableBoolean2 != null) {
                    nVar = nVar2;
                    i2 = 8;
                    z5 = observableBoolean2.b;
                    j4 = j10;
                } else {
                    nVar = nVar2;
                    i2 = 8;
                    j4 = j10;
                    z5 = false;
                }
            }
            str3 = strQ;
            w0Var2 = w0Var5;
            str4 = str12;
            z7 = zV3;
        } else {
            j3 = 268697604;
            i2 = 8;
            j4 = j2;
            dimension = 0.0f;
            string = null;
            w0Var = null;
            i3 = 0;
            iF = 0;
            str = null;
            z = false;
            w0Var2 = null;
            w0Var3 = null;
            buttonType = null;
            w0Var4 = null;
            str2 = null;
            string2 = null;
            z2 = false;
            str3 = null;
            str4 = null;
            b0Var = null;
            i4 = 0;
            z3 = false;
            qVar = null;
            zIsEmpty = false;
            spannableString = null;
            str5 = null;
            str6 = null;
            observableBoolean = null;
            z4 = false;
            z5 = false;
            aVar = null;
            themeType = null;
            string3 = null;
            observableField = null;
            z6 = false;
            nVar = null;
            z7 = false;
            str7 = null;
            z20 = z20;
            gVar = null;
        }
        HashMap map = (j4 & 268435456) != 0 ? (HashMap) in.swiggy.android.dish.viewprovider.a.f43850c.getF87262a() : null;
        long j21 = j4 & 285213700;
        if (j21 != 0 && j21 != 0) {
            j4 = z20 ? j4 | 4294967296L : j4 | 2147483648L;
        }
        if ((j4 & 1127002639695872L) != 0) {
            if ((j4 & 2147483648L) != 0) {
                str8 = string2;
                ObservableBoolean observableBoolean5 = yVar != null ? yVar.B : observableBoolean;
                z8 = z2;
                R(10, observableBoolean5);
                if (observableBoolean5 != null) {
                    z4 = observableBoolean5.b;
                }
                if ((j4 & 270535684) != 0) {
                    j4 = z4 ? j4 | 274877906944L : j4 | 137438953472L;
                }
            } else {
                str8 = string2;
                z8 = z2;
            }
            if ((j4 & 1125900980584448L) != 0) {
                ObservableBoolean observableBoolean6 = yVar != null ? yVar.p0 : null;
                R(12, observableBoolean6);
                z15 = observableBoolean6 != null ? observableBoolean6.b : false;
                z16 = (j4 & FileUtils.ONE_PB) != 0 ? !z15 : false;
                if ((j4 & FileUtils.ONE_TB) != 0) {
                    z10 = z15;
                    if (yVar != null) {
                        qVar5 = yVar.f43504m;
                    } else {
                        qVar5 = null;
                    }
                    z11 = z16;
                    T(16, qVar5);
                    qVar2 = qVar5;
                    z9 = z4;
                } else {
                    z10 = z15;
                    z11 = z16;
                    z9 = z4;
                    qVar2 = null;
                }
            } else {
                z15 = false;
            }
            if ((j4 & FileUtils.ONE_TB) != 0) {
                z10 = z15;
                if (yVar != null) {
                    qVar5 = yVar.f43504m;
                } else {
                    qVar5 = null;
                }
                z11 = z16;
                T(16, qVar5);
                qVar2 = qVar5;
                z9 = z4;
            } else {
                z10 = z15;
                z11 = z16;
                z9 = z4;
                qVar2 = null;
            }
        } else {
            str8 = string2;
            z8 = z2;
            z9 = z4;
            qVar2 = null;
            z10 = false;
            z11 = false;
        }
        String str15 = (j4 & 268435972) != 0 ? str5 : null;
        String str16 = (j4 & 268435476) != 0 ? str3 : null;
        String str17 = (j4 & 301989892) != 0 ? str7 : null;
        if ((j4 & 335548420) != 0) {
            if (!z7) {
                z10 = false;
            }
            if (!z7) {
                z11 = false;
            }
            z12 = z11;
            z13 = z10;
        } else {
            z12 = false;
            z13 = false;
        }
        long j22 = j4 & 285213700;
        if (j22 != 0) {
            boolean z24 = z20 ? true : z9;
            if (j22 != 0) {
                j4 |= z24 ? 281474976710656L : 140737488355328L;
            }
            i5 = z24 ? i2 : 0;
        } else {
            i5 = 0;
        }
        if ((j4 & 268517381) != 0) {
            qVar3 = zIsEmpty ? qVar2 : qVar;
            T(14, qVar3);
        } else {
            z12 = z12;
            qVar3 = null;
        }
        if ((j4 & 274877906944L) != 0) {
            ObservableField observableField11 = yVar != null ? yVar.o : observableField;
            qVar4 = qVar3;
            R(11, observableField11);
            if (observableField11 != null) {
                nVar = (in.swiggy.android.dish.customisation.viewmodels.i0) observableField11.e();
            }
            androidx.databinding.n nVar5 = nVar;
            R(21, nVar5);
            z14 = nVar5 == null;
            j5 = j4 & 270535684;
            if (j5 != 0) {
                if (!z9) {
                    z14 = false;
                }
                if (j5 != 0) {
                    if (z14) {
                        j6 = 4503599627370496L;
                    } else {
                        j6 = 2251799813685248L;
                    }
                    j4 |= j6;
                }
                if (z14) {
                    i2 = 0;
                }
                i6 = i2;
            } else {
                i6 = 0;
            }
            if ((j4 & 268436484) != 0) {
                com.facebook.appevents.c.z0(this.w, z9);
                if (this.I.m()) {
                    ((androidx.databinding.z) this.I.b).N(177, Boolean.valueOf(z9));
                }
            }
            if ((j4 & 268435460) != 0) {
                this.x.setDataModel(gVar);
                com.facebook.appevents.c.z0(this.x, z);
                com.facebook.appevents.c.o0(this.y, w0Var4);
                com.facebook.appevents.c.o0(this.z, w0Var2);
                com.facebook.appevents.c.o0(this.T, w0Var);
                this.T.setButtonType(buttonType);
                com.facebook.appevents.c.o0(this.X, w0Var3);
                com.bumptech.glide.d.y0(this.X, str);
                this.X.setButtonType(buttonType);
                com.facebook.appevents.c.o0(this.Z, w0Var3);
                this.p0.Z(yVar);
                com.bumptech.glide.d.y0(this.M, str2);
                if (androidx.databinding.z.p >= 4) {
                    this.C.setContentDescription(string);
                }
            }
            if ((j4 & 268959748) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.x, i3);
            }
            if ((j4 & 268435716) != 0) {
                kotlin.jvm.internal.m.d(this.z, iF);
            }
            if ((j4 & 268435456) != 0) {
                if (androidx.databinding.z.p >= 4) {
                    AppCompatImageView appCompatImageView = this.z;
                    appCompatImageView.setContentDescription(appCompatImageView.getResources().getString(in.swiggy.android.composer.d.close));
                }
                AppCompatImageView appCompatImageView2 = this.z;
                com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.composer.d.close), null, null, null, null);
                this.Z.setButtonType(ButtonType.Positive);
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.G, false);
                com.facebook.appevents.c.n0(this.G, true);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.G, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j4 & 335544324) != 0) {
                com.facebook.appevents.c.z0(this.B, z8);
            }
            if ((j4 & 270535684) != 0) {
                kotlin.jvm.internal.m.d(this.D, i6);
            }
            if ((j4 & 402653188) != 0) {
                str9 = str8;
                com.bumptech.glide.d.y0(this.E, str9);
                if (androidx.databinding.z.p >= 4) {
                    this.E.setContentDescription(str9);
                    this.L.setContentDescription(str9);
                }
            }
            if ((j4 & 335548420) != 0) {
                com.facebook.appevents.c.z0(this.F, z12);
                com.facebook.appevents.c.z0(this.Y, z13);
            }
            if ((j4 & 268435462) != 0) {
                this.R.setRadius(dimension);
                com.facebook.appevents.c.z0(this.L, z6);
            }
            if ((j4 & 277872644) != 0) {
                com.bumptech.glide.d.y0(this.S, string3);
            }
            if ((j4 & 268443652) != 0) {
                ThemeType themeType2 = themeType;
                com.bumptech.glide.e.S(this.T, themeType2);
                com.bumptech.glide.e.S(this.X, themeType2);
                com.bumptech.glide.e.S(this.Z, themeType2);
            }
            if ((j4 & 268435492) != 0) {
                in.swiggy.android.dls.button.a aVar2 = aVar;
                in.swiggy.android.feature.home.bookinghud.f.R(this.T, aVar2, null);
                in.swiggy.android.feature.home.bookinghud.f.R(this.X, aVar2, null);
                in.swiggy.android.feature.home.bookinghud.f.R(this.Z, aVar2, null);
            }
            if ((j4 & 268435476) != 0) {
                com.bumptech.glide.d.y0(this.U, str16);
            }
            if ((j4 & 268435972) != 0) {
                com.bumptech.glide.d.y0(this.V, str15);
            }
            if ((j4 & 272629764) != 0) {
                com.facebook.appevents.c.z0(this.V, z5);
            }
            if ((j4 & 268468228) != 0) {
                com.bumptech.glide.d.y0(this.W, str6);
            }
            if ((j4 & 268435468) != 0) {
                com.bumptech.glide.d.y0(this.Z, spannableString);
            }
            if ((j4 & 301989892) != 0) {
                com.bumptech.glide.d.y0(this.c0, str17);
            }
            if ((j4 & 270534660) != 0) {
                com.facebook.appevents.c.z0(this.p0.f10142e, z3);
            }
            if ((j4 & 268517381) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.G, qVar4);
            }
            if ((j4 & 268435588) != 0) {
                in.swiggy.android.feature.home.bookinghud.f.P(this.G, i4);
            }
            if ((j4 & 285213700) != 0) {
                kotlin.jvm.internal.m.d(this.H.f10142e, i5);
            }
            if ((j4 & j3) != 0) {
                b0Var2 = b0Var;
                this.H.Z(b0Var2);
                if (this.I.m()) {
                    ((androidx.databinding.z) this.I.b).N(225, b0Var2);
                }
            }
            if ((j4 & 268566532) != 0) {
                com.bumptech.glide.d.y0(this.K, str4);
            }
            this.p0.h();
            this.H.h();
            zVar = (androidx.databinding.z) this.I.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        qVar4 = qVar3;
        j5 = j4 & 270535684;
        if (j5 != 0) {
            if (!z9) {
                z14 = false;
            }
            if (j5 != 0) {
                if (z14) {
                    j6 = 4503599627370496L;
                } else {
                    j6 = 2251799813685248L;
                }
                j4 |= j6;
            }
            if (z14) {
                i2 = 0;
            }
            i6 = i2;
        } else {
            i6 = 0;
        }
        if ((j4 & 268436484) != 0) {
            com.facebook.appevents.c.z0(this.w, z9);
            if (this.I.m()) {
                ((androidx.databinding.z) this.I.b).N(177, Boolean.valueOf(z9));
            }
        }
        if ((j4 & 268435460) != 0) {
            this.x.setDataModel(gVar);
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.o0(this.y, w0Var4);
            com.facebook.appevents.c.o0(this.z, w0Var2);
            com.facebook.appevents.c.o0(this.T, w0Var);
            this.T.setButtonType(buttonType);
            com.facebook.appevents.c.o0(this.X, w0Var3);
            com.bumptech.glide.d.y0(this.X, str);
            this.X.setButtonType(buttonType);
            com.facebook.appevents.c.o0(this.Z, w0Var3);
            this.p0.Z(yVar);
            com.bumptech.glide.d.y0(this.M, str2);
            if (androidx.databinding.z.p >= 4) {
                this.C.setContentDescription(string);
            }
        }
        if ((j4 & 268959748) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.x, i3);
        }
        if ((j4 & 268435716) != 0) {
            kotlin.jvm.internal.m.d(this.z, iF);
        }
        if ((j4 & 268435456) != 0) {
            if (androidx.databinding.z.p >= 4) {
                AppCompatImageView appCompatImageView3 = this.z;
                appCompatImageView3.setContentDescription(appCompatImageView3.getResources().getString(in.swiggy.android.composer.d.close));
            }
            AppCompatImageView appCompatImageView4 = this.z;
            com.facebook.appevents.c.W(appCompatImageView4, appCompatImageView4.getResources().getString(in.swiggy.android.composer.d.close), null, null, null, null);
            this.Z.setButtonType(ButtonType.Positive);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.G, false);
            com.facebook.appevents.c.n0(this.G, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.G, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j4 & 335544324) != 0) {
            com.facebook.appevents.c.z0(this.B, z8);
        }
        if ((j4 & 270535684) != 0) {
            kotlin.jvm.internal.m.d(this.D, i6);
        }
        if ((j4 & 402653188) != 0) {
            str9 = str8;
            com.bumptech.glide.d.y0(this.E, str9);
            if (androidx.databinding.z.p >= 4) {
                this.E.setContentDescription(str9);
                this.L.setContentDescription(str9);
            }
        }
        if ((j4 & 335548420) != 0) {
            com.facebook.appevents.c.z0(this.F, z12);
            com.facebook.appevents.c.z0(this.Y, z13);
        }
        if ((j4 & 268435462) != 0) {
            this.R.setRadius(dimension);
            com.facebook.appevents.c.z0(this.L, z6);
        }
        if ((j4 & 277872644) != 0) {
            com.bumptech.glide.d.y0(this.S, string3);
        }
        if ((j4 & 268443652) != 0) {
            ThemeType themeType3 = themeType;
            com.bumptech.glide.e.S(this.T, themeType3);
            com.bumptech.glide.e.S(this.X, themeType3);
            com.bumptech.glide.e.S(this.Z, themeType3);
        }
        if ((j4 & 268435492) != 0) {
            in.swiggy.android.dls.button.a aVar3 = aVar;
            in.swiggy.android.feature.home.bookinghud.f.R(this.T, aVar3, null);
            in.swiggy.android.feature.home.bookinghud.f.R(this.X, aVar3, null);
            in.swiggy.android.feature.home.bookinghud.f.R(this.Z, aVar3, null);
        }
        if ((j4 & 268435476) != 0) {
            com.bumptech.glide.d.y0(this.U, str16);
        }
        if ((j4 & 268435972) != 0) {
            com.bumptech.glide.d.y0(this.V, str15);
        }
        if ((j4 & 272629764) != 0) {
            com.facebook.appevents.c.z0(this.V, z5);
        }
        if ((j4 & 268468228) != 0) {
            com.bumptech.glide.d.y0(this.W, str6);
        }
        if ((j4 & 268435468) != 0) {
            com.bumptech.glide.d.y0(this.Z, spannableString);
        }
        if ((j4 & 301989892) != 0) {
            com.bumptech.glide.d.y0(this.c0, str17);
        }
        if ((j4 & 270534660) != 0) {
            com.facebook.appevents.c.z0(this.p0.f10142e, z3);
        }
        if ((j4 & 268517381) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.G, qVar4);
        }
        if ((j4 & 268435588) != 0) {
            in.swiggy.android.feature.home.bookinghud.f.P(this.G, i4);
        }
        if ((j4 & 285213700) != 0) {
            kotlin.jvm.internal.m.d(this.H.f10142e, i5);
        }
        if ((j4 & j3) != 0) {
            b0Var2 = b0Var;
            this.H.Z(b0Var2);
            if (this.I.m()) {
                ((androidx.databinding.z) this.I.b).N(225, b0Var2);
            }
        }
        if ((j4 & 268566532) != 0) {
            com.bumptech.glide.d.y0(this.K, str4);
        }
        this.p0.h();
        this.H.h();
        zVar = (androidx.databinding.z) this.I.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.g1 != 0) {
                    return true;
                }
                return this.p0.p() || this.H.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.g1 = 268435456L;
        }
        this.p0.t();
        this.H.t();
        C();
    }
}
