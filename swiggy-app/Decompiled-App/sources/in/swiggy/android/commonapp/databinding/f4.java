package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.commonsui.view.NeonCometBorderView;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import in.swiggy.dls.componentkit.vegmode.VegModeView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class f4 extends androidx.databinding.z {
    public static final SparseIntArray N;
    public final ConstraintLayout A;
    public final View B;
    public final DlsIcon C;
    public final ShimmerFrameLayout D;
    public final SearchQueryHintLayout E;
    public final AppCompatImageView F;
    public final VegModeView G;
    public in.swiggy.android.searchpagecommons.o H;
    public d4 I;
    public d4 J;
    public d4 K;
    public final com.google.android.gms.dynamic.d L;
    public long M;
    public final NeonCometBorderView w;
    public final AppCompatImageView x;
    public final SwiggyEditTextView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_query_container, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.search_icon_iv, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(androidx.databinding.g gVar, View view) {
        super(19, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, N);
        NeonCometBorderView neonCometBorderView = (NeonCometBorderView) objArrX[9];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[6];
        DlsIcon dlsIcon = (DlsIcon) objArrX[7];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[8];
        SearchQueryHintLayout searchQueryHintLayout = (SearchQueryHintLayout) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        VegModeView vegModeView = (VegModeView) objArrX[10];
        this.w = neonCometBorderView;
        this.x = appCompatImageView;
        this.y = swiggyEditTextView;
        this.z = linearLayout;
        this.A = constraintLayout;
        this.B = view2;
        this.C = dlsIcon;
        this.D = shimmerFrameLayout;
        this.E = searchQueryHintLayout;
        this.F = appCompatImageView2;
        this.G = vegModeView;
        this.L = new com.google.android.gms.dynamic.d(this, 15);
        this.M = -1L;
        neonCometBorderView.setTag(null);
        appCompatImageView.setTag(null);
        swiggyEditTextView.setTag(null);
        linearLayout.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        dlsIcon.setTag(null);
        shimmerFrameLayout.setTag(null);
        searchQueryHintLayout.setTag(null);
        appCompatImageView2.setTag(null);
        vegModeView.setTag(null);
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
                    this.M |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 262144;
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
        this.H = (in.swiggy.android.searchpagecommons.o) obj;
        synchronized (this) {
            this.M |= 524288;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:110:0x0200  */
    /* JADX WARN: Code duplicated, block: B:113:0x0207  */
    /* JADX WARN: Code duplicated, block: B:115:0x020b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0218  */
    /* JADX WARN: Code duplicated, block: B:120:0x0225  */
    /* JADX WARN: Code duplicated, block: B:121:0x0228  */
    /* JADX WARN: Code duplicated, block: B:122:0x022a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0239 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x023e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0245  */
    /* JADX WARN: Code duplicated, block: B:132:0x0249  */
    /* JADX WARN: Code duplicated, block: B:134:0x024e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0256  */
    /* JADX WARN: Code duplicated, block: B:138:0x0259  */
    /* JADX WARN: Code duplicated, block: B:142:0x0264 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0266  */
    /* JADX WARN: Code duplicated, block: B:144:0x0269  */
    /* JADX WARN: Code duplicated, block: B:147:0x0271  */
    /* JADX WARN: Code duplicated, block: B:148:0x027b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0280  */
    /* JADX WARN: Code duplicated, block: B:152:0x0293  */
    /* JADX WARN: Code duplicated, block: B:154:0x0297  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:162:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:167:0x02d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:170:0x02df  */
    /* JADX WARN: Code duplicated, block: B:173:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:181:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:184:0x0306  */
    /* JADX WARN: Code duplicated, block: B:185:0x030d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0313  */
    /* JADX WARN: Code duplicated, block: B:190:0x031c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x031e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0323  */
    /* JADX WARN: Code duplicated, block: B:196:0x032c  */
    /* JADX WARN: Code duplicated, block: B:197:0x032f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0338 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x033a  */
    /* JADX WARN: Code duplicated, block: B:204:0x033f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0348  */
    /* JADX WARN: Code duplicated, block: B:208:0x034f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0352  */
    /* JADX WARN: Code duplicated, block: B:211:0x0357  */
    /* JADX WARN: Code duplicated, block: B:214:0x035e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x0360  */
    /* JADX WARN: Code duplicated, block: B:217:0x0366  */
    /* JADX WARN: Code duplicated, block: B:220:0x0370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0372  */
    /* JADX WARN: Code duplicated, block: B:222:0x0375  */
    /* JADX WARN: Code duplicated, block: B:225:0x037d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0383  */
    /* JADX WARN: Code duplicated, block: B:229:0x0390  */
    /* JADX WARN: Code duplicated, block: B:231:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:232:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:235:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:237:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:240:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:241:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:244:0x03d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:247:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:250:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:251:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:255:0x03f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:258:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:261:0x0401  */
    /* JADX WARN: Code duplicated, block: B:263:0x0446  */
    /* JADX WARN: Code duplicated, block: B:284:0x0504 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x0506  */
    /* JADX WARN: Code duplicated, block: B:286:0x0509  */
    /* JADX WARN: Code duplicated, block: B:289:0x0511  */
    /* JADX WARN: Code duplicated, block: B:290:0x0518  */
    /* JADX WARN: Code duplicated, block: B:292:0x052e  */
    /* JADX WARN: Code duplicated, block: B:297:0x053c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0543 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x0546  */
    /* JADX WARN: Code duplicated, block: B:303:0x0549  */
    /* JADX WARN: Code duplicated, block: B:306:0x0550  */
    /* JADX WARN: Code duplicated, block: B:307:0x0558  */
    /* JADX WARN: Code duplicated, block: B:309:0x055c  */
    /* JADX WARN: Code duplicated, block: B:321:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:323:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:326:0x0654  */
    /* JADX WARN: Code duplicated, block: B:329:0x0661  */
    /* JADX WARN: Code duplicated, block: B:332:0x066e  */
    /* JADX WARN: Code duplicated, block: B:335:0x067d  */
    /* JADX WARN: Code duplicated, block: B:338:0x068a  */
    /* JADX WARN: Code duplicated, block: B:341:0x069f  */
    /* JADX WARN: Code duplicated, block: B:344:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:347:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:349:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:353:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:361:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:364:0x070a  */
    /* JADX WARN: Code duplicated, block: B:367:0x0717  */
    /* JADX WARN: Code duplicated, block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x014c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:53:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0161  */
    /* JADX WARN: Code duplicated, block: B:56:0x0167  */
    /* JADX WARN: Code duplicated, block: B:58:0x016d  */
    /* JADX WARN: Code duplicated, block: B:59:0x016f  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x018a  */
    /* JADX WARN: Code duplicated, block: B:67:0x018e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0195  */
    /* JADX WARN: Code duplicated, block: B:71:0x0198  */
    /* JADX WARN: Code duplicated, block: B:73:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x019d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01be  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x01df  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float fFloatValue;
        float f2;
        float f3;
        boolean z;
        in.swiggy.android.searchpagecommons.j jVar;
        d4 d4Var;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar;
        int i2;
        d4 d4Var2;
        in.swiggy.android.searchpagecommons.j jVar2;
        in.swiggy.android.searchpagecommons.j jVar3;
        in.swiggy.android.searchpagecommons.j jVar4;
        d4 d4Var3;
        in.swiggy.dls.componentkit.vegmode.a aVar;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        int i3;
        Boolean bool;
        boolean z5;
        int i4;
        String string;
        int iIntValue;
        boolean z6;
        boolean z7;
        boolean z8;
        int i5;
        ThemeType themeType;
        boolean z9;
        int i6;
        boolean z10;
        boolean z11;
        in.swiggy.android.pageconfigs.b bVar2;
        boolean z12;
        Integer num;
        String str2;
        in.swiggy.android.searchpagecommons.j jVar5;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar3;
        String str3;
        String string2;
        long j8;
        boolean z13;
        long j9;
        ObservableField observableField;
        String str4;
        in.swiggy.android.searchpagecommons.j jVar6;
        d4 d4Var4;
        boolean z14;
        long j10;
        long j11;
        long j12;
        boolean z15;
        long j13;
        long j14;
        long j15;
        Boolean bool2;
        boolean z16;
        in.swiggy.dls.componentkit.vegmode.a aVar2;
        boolean z17;
        boolean z18;
        in.swiggy.android.pageconfigs.b bVar4;
        boolean z19;
        int iF;
        int i7;
        long j16;
        long j17;
        boolean z20;
        boolean z21;
        boolean z22;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField2;
        String str5;
        boolean zIsEmpty;
        SwiggyEditTextView swiggyEditTextView;
        Resources resources;
        int i8;
        long j18;
        ObservableInt observableInt;
        ObservableField observableField3;
        Integer num2;
        ObservableField observableField4;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean4;
        int i9;
        in.swiggy.android.pageconfigs.d dVar;
        boolean z23;
        Integer num3;
        boolean z24;
        boolean z25;
        ObservableField observableField5;
        ObservableBoolean observableBoolean5;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableField observableField6;
        ObservableBoolean observableBoolean8;
        boolean z26;
        long j19;
        int i10;
        long j20;
        ObservableBoolean observableBoolean9;
        boolean z27;
        int i11;
        long j21;
        float fFloatValue2;
        in.swiggy.android.searchpagecommons.j jVar7;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar5;
        d4 d4Var5;
        boolean z28;
        boolean z29;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.searchpagecommons.o oVar = this.H;
        long j22 = 2097151 & j2;
        float fFloatValue3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j22 != 0) {
            long j23 = j2 & 1572864;
            j4 = 1703936;
            if (j23 != 0) {
                if (oVar != null) {
                    d4Var3 = this.I;
                    if (d4Var3 == null) {
                        d4Var3 = new d4(5);
                        this.I = d4Var3;
                    }
                    d4Var3.b = oVar;
                    j5 = 1638400;
                    jVar4 = oVar.N0;
                    fFloatValue3 = ((Number) oVar.Z.getF87262a()).floatValue();
                    d4Var2 = this.J;
                    if (d4Var2 == null) {
                        d4Var2 = new d4(3);
                        this.J = d4Var2;
                    }
                    d4Var2.b = oVar;
                    j6 = 33554432;
                    z29 = oVar.O;
                    fFloatValue = ((Number) oVar.u0.getF87262a()).floatValue();
                    j7 = 67108864;
                    jVar3 = oVar.H0;
                    iIntValue = ((Number) oVar.Q.getF87262a()).intValue();
                    jVar = oVar.M0;
                    d4Var5 = this.K;
                    if (d4Var5 == null) {
                        d4Var5 = new d4(4);
                        this.K = d4Var5;
                    }
                    d4Var5.b = oVar;
                    z28 = oVar.O;
                    fFloatValue2 = ((Number) oVar.t0.getF87262a()).floatValue();
                    float fFloatValue4 = ((Number) oVar.v0.getF87262a()).floatValue();
                    bVar5 = oVar.s0;
                    f2 = fFloatValue4;
                    jVar7 = oVar.G0;
                } else {
                    j5 = 1638400;
                    j6 = 33554432;
                    j7 = 67108864;
                    fFloatValue2 = 0.0f;
                    fFloatValue = 0.0f;
                    f2 = 0.0f;
                    jVar7 = null;
                    bVar5 = null;
                    d4Var5 = null;
                    z28 = false;
                    iIntValue = 0;
                    jVar = null;
                    d4Var3 = null;
                    jVar4 = null;
                    d4Var2 = null;
                    z29 = false;
                    jVar3 = null;
                }
                z14 = !z29;
                if (j23 != 0) {
                    j2 |= !z29 ? FileUtils.ONE_GB : 536870912L;
                }
                d4Var4 = d4Var5;
                f3 = fFloatValue2;
                jVar6 = jVar7;
                z = z28;
                bVar = bVar5;
                j2 = j2;
            } else {
                j5 = 1638400;
                j6 = 33554432;
                j7 = 67108864;
                f3 = 0.0f;
                fFloatValue = 0.0f;
                f2 = 0.0f;
                jVar6 = null;
                bVar = null;
                d4Var4 = null;
                z = false;
                iIntValue = 0;
                jVar = null;
                d4Var3 = null;
                jVar4 = null;
                d4Var2 = null;
                jVar3 = null;
                z14 = false;
            }
            if ((j2 & 1572865) != 0) {
                j10 = j2;
                ObservableField observableField7 = oVar != null ? oVar.l0 : null;
                R(0, observableField7);
                String str6 = observableField7 != null ? (String) observableField7.e() : null;
                j11 = j10 & 1572868;
                String str7 = str6;
                if (j11 != 0) {
                    if (oVar != null) {
                        observableBoolean9 = oVar.A0;
                    } else {
                        observableBoolean9 = null;
                    }
                    R(2, observableBoolean9);
                    if (observableBoolean9 != null) {
                        z27 = observableBoolean9.b;
                    } else {
                        z27 = false;
                    }
                    if (j11 != 0) {
                        if (z27) {
                            j21 = 16777216;
                        } else {
                            j21 = 8388608;
                        }
                        j10 |= j21;
                    }
                    if (z27) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    long j24 = j10;
                    i3 = i11;
                    z15 = z27;
                    j12 = j24;
                } else {
                    j12 = j10;
                    i3 = 0;
                    z15 = false;
                }
                j13 = j12 & 1572872;
                j14 = j12;
                if (j13 != 0) {
                    if (oVar != null) {
                        observableBoolean8 = oVar.B0;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(3, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z26 = observableBoolean8.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j20 = 268435456;
                        } else {
                            j20 = 134217728;
                        }
                        j19 = j14 | j20;
                    } else {
                        j19 = j14;
                    }
                    if (z26) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    long j25 = j19;
                    i2 = i10;
                    j12 = j25;
                } else {
                    i2 = 0;
                }
                if ((j12 & 1572880) != 0) {
                    j15 = j12;
                    if (oVar != null) {
                        observableField6 = oVar.J0;
                    } else {
                        observableField6 = null;
                    }
                    R(4, observableField6);
                    bool2 = observableField6 != null ? (Boolean) observableField6.e() : null;
                    if ((j15 & 1572896) != 0) {
                        if (oVar != null) {
                            observableBoolean7 = oVar.W;
                        } else {
                            observableBoolean7 = null;
                        }
                        bool = bool2;
                        R(5, observableBoolean7);
                        z16 = observableBoolean7 != null ? observableBoolean7.b : false;
                        if ((j15 & 1585280) != 0) {
                            if (oVar != null) {
                                dVar = oVar.f63865k;
                            } else {
                                dVar = null;
                            }
                            if ((j15 & 1581056) != 0) {
                                z11 = z16;
                                if (dVar != null) {
                                    z2 = dVar.n;
                                    bVar4 = dVar.u;
                                    observableBoolean6 = dVar.o;
                                } else {
                                    observableBoolean6 = null;
                                    z2 = false;
                                    bVar4 = null;
                                }
                                jVar2 = jVar6;
                                R(13, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z23 = observableBoolean6.b;
                                } else {
                                    z23 = false;
                                }
                            } else {
                                z11 = z16;
                                jVar2 = jVar6;
                                z23 = false;
                                z2 = false;
                                bVar4 = null;
                            }
                            if ((j15 & 1572864) != 0 || dVar == null) {
                                num3 = null;
                            } else {
                                num3 = dVar.f61598m;
                            }
                            if ((j15 & 1572992) != 0) {
                                z24 = z23;
                                if (dVar != null) {
                                    observableBoolean5 = dVar.p;
                                } else {
                                    observableBoolean5 = null;
                                }
                                num = num3;
                                R(7, observableBoolean5);
                                z25 = observableBoolean5 != null ? observableBoolean5.b : false;
                                if ((j15 & 1576960) == 0) {
                                    z18 = z25;
                                    z17 = z24;
                                    aVar2 = null;
                                } else {
                                    if (dVar != null) {
                                        observableField5 = dVar.v;
                                    } else {
                                        observableField5 = null;
                                    }
                                    R(12, observableField5);
                                    if (observableField5 != null) {
                                        aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                        z18 = z25;
                                        z17 = z24;
                                    } else {
                                        z18 = z25;
                                        z17 = z24;
                                        aVar2 = null;
                                    }
                                }
                            } else {
                                z24 = z23;
                                num = num3;
                            }
                            if ((j15 & 1576960) == 0) {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            } else {
                                if (dVar != null) {
                                    observableField5 = dVar.v;
                                } else {
                                    observableField5 = null;
                                }
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    z18 = z25;
                                    z17 = z24;
                                } else {
                                    z18 = z25;
                                    z17 = z24;
                                    aVar2 = null;
                                }
                            }
                        } else {
                            z11 = z16;
                            jVar2 = jVar6;
                            aVar2 = null;
                            z17 = false;
                            z18 = false;
                            z2 = false;
                            bVar4 = null;
                            num = null;
                        }
                        if ((j15 & 1573952) != 0) {
                            aVar = aVar2;
                            if (oVar != null) {
                                ObservableInt observableInt3 = oVar.Y;
                                boolean z30 = z17;
                                observableBoolean4 = oVar.X;
                                observableInt2 = observableInt3;
                                z8 = z30;
                            } else {
                                z8 = z17;
                                observableInt2 = null;
                                observableBoolean4 = null;
                            }
                            z12 = z18;
                            R(6, observableInt2);
                            R(10, observableBoolean4);
                            if (observableInt2 != null) {
                                i9 = observableInt2.b;
                            } else {
                                i9 = 0;
                            }
                            if (observableBoolean4 != null) {
                                boolean z31 = observableBoolean4.b;
                                i6 = i9;
                                z19 = z31;
                            } else {
                                i6 = i9;
                                z19 = false;
                            }
                        } else {
                            aVar = aVar2;
                            z8 = z17;
                            z12 = z18;
                            z19 = false;
                            i6 = 0;
                        }
                        if ((j15 & 1573120) != 0) {
                            if (oVar != null) {
                                observableField4 = oVar.F0;
                            } else {
                                observableField4 = null;
                            }
                            z9 = z19;
                            R(8, observableField4);
                            themeType = observableField4 != null ? (ThemeType) observableField4.e() : null;
                            if ((j15 & 1574912) != 0) {
                                if (oVar != null) {
                                    observableField3 = oVar.k0;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    num2 = (Integer) observableField3.e();
                                } else {
                                    num2 = null;
                                }
                                iF = androidx.databinding.z.F(num2);
                            } else {
                                iF = 0;
                            }
                            if ((j15 & 1589248) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.R;
                                } else {
                                    observableInt = null;
                                }
                                i4 = iF;
                                R(14, observableInt);
                                i7 = observableInt != null ? observableInt.b : 0;
                                if ((j15 & 1606146) != 0) {
                                    if (oVar != null) {
                                        observableField2 = oVar.V;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i5 = i7;
                                    R(15, observableField2);
                                    if (observableField2 != null) {
                                        str5 = (String) observableField2.e();
                                    } else {
                                        str5 = null;
                                    }
                                    if (str5 != null) {
                                        zIsEmpty = str5.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    if ((j15 & 1605632) != 0) {
                                        if (zIsEmpty) {
                                            j18 = 4194304;
                                        } else {
                                            j18 = 2097152;
                                        }
                                        j15 |= j18;
                                    }
                                    if ((j15 & 1606146) != 0) {
                                        if (zIsEmpty) {
                                            j15 |= j7;
                                        } else {
                                            j15 |= j6;
                                        }
                                    }
                                    if ((j15 & 1605632) != 0) {
                                        str2 = str5;
                                        swiggyEditTextView = this.y;
                                        if (zIsEmpty) {
                                            resources = swiggyEditTextView.getResources();
                                            i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                        } else {
                                            resources = swiggyEditTextView.getResources();
                                            i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                        }
                                        boolean z32 = zIsEmpty;
                                        string = resources.getString(i8);
                                        j16 = j15;
                                        z5 = z32;
                                    } else {
                                        str2 = str5;
                                        i6 = i6;
                                        j16 = j15;
                                        z5 = zIsEmpty;
                                        string = null;
                                    }
                                } else {
                                    i5 = i7;
                                    i6 = i6;
                                    j16 = j15;
                                    string = null;
                                    z5 = false;
                                    str2 = null;
                                }
                                j17 = j16;
                                if ((j16 & j5) == 0) {
                                    z20 = false;
                                } else {
                                    if (oVar != null) {
                                        observableBoolean3 = oVar.T;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(16, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z20 = observableBoolean3.b;
                                    } else {
                                        z20 = false;
                                    }
                                }
                                if ((j17 & 1703936) != 0) {
                                    if (oVar != null) {
                                        observableBoolean2 = oVar.I0;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z10 = z20;
                                    R(17, observableBoolean2);
                                    z21 = observableBoolean2 != null ? observableBoolean2.b : false;
                                    if ((j17 & 1835008) != 0) {
                                        if (oVar != null) {
                                            observableBoolean = oVar.n0;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z22 = z21;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            d4Var = d4Var4;
                                            z7 = observableBoolean.b;
                                            z3 = z22;
                                        }
                                        z4 = z15;
                                        j3 = j17;
                                        bVar2 = bVar4;
                                        z6 = z14;
                                        str = str7;
                                    } else {
                                        z22 = z21;
                                    }
                                    d4Var = d4Var4;
                                    z7 = false;
                                    z3 = z22;
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str7;
                                } else {
                                    z10 = z20;
                                }
                                if ((j17 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z22 = z21;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        d4Var = d4Var4;
                                        z7 = observableBoolean.b;
                                        z3 = z22;
                                    }
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str7;
                                } else {
                                    z22 = z21;
                                }
                                d4Var = d4Var4;
                                z7 = false;
                                z3 = z22;
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                i4 = iF;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i5 = i7;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str5 = (String) observableField2.e();
                                } else {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    zIsEmpty = str5.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j15 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j18 = 4194304;
                                    } else {
                                        j18 = 2097152;
                                    }
                                    j15 |= j18;
                                }
                                if ((j15 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j15 |= j7;
                                    } else {
                                        j15 |= j6;
                                    }
                                }
                                if ((j15 & 1605632) != 0) {
                                    str2 = str5;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z33 = zIsEmpty;
                                    string = resources.getString(i8);
                                    j16 = j15;
                                    z5 = z33;
                                } else {
                                    str2 = str5;
                                    i6 = i6;
                                    j16 = j15;
                                    z5 = zIsEmpty;
                                    string = null;
                                }
                            } else {
                                i5 = i7;
                                i6 = i6;
                                j16 = j15;
                                string = null;
                                z5 = false;
                                str2 = null;
                            }
                            j17 = j16;
                            if ((j16 & j5) == 0) {
                                z20 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z20 = observableBoolean3.b;
                                } else {
                                    z20 = false;
                                }
                            }
                            if ((j17 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z20;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j17 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z22 = z21;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        d4Var = d4Var4;
                                        z7 = observableBoolean.b;
                                        z3 = z22;
                                    }
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str7;
                                } else {
                                    z22 = z21;
                                }
                                d4Var = d4Var4;
                                z7 = false;
                                z3 = z22;
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z10 = z20;
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z9 = z19;
                        }
                        if ((j15 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            iF = androidx.databinding.z.F(num2);
                        } else {
                            iF = 0;
                        }
                        if ((j15 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i4 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j15 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i5 = i7;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str5 = (String) observableField2.e();
                                } else {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    zIsEmpty = str5.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j15 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j18 = 4194304;
                                    } else {
                                        j18 = 2097152;
                                    }
                                    j15 |= j18;
                                }
                                if ((j15 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j15 |= j7;
                                    } else {
                                        j15 |= j6;
                                    }
                                }
                                if ((j15 & 1605632) != 0) {
                                    str2 = str5;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z34 = zIsEmpty;
                                    string = resources.getString(i8);
                                    j16 = j15;
                                    z5 = z34;
                                } else {
                                    str2 = str5;
                                    i6 = i6;
                                    j16 = j15;
                                    z5 = zIsEmpty;
                                    string = null;
                                }
                            } else {
                                i5 = i7;
                                i6 = i6;
                                j16 = j15;
                                string = null;
                                z5 = false;
                                str2 = null;
                            }
                            j17 = j16;
                            if ((j16 & j5) == 0) {
                                z20 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z20 = observableBoolean3.b;
                                } else {
                                    z20 = false;
                                }
                            }
                            if ((j17 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z20;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j17 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z22 = z21;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        d4Var = d4Var4;
                                        z7 = observableBoolean.b;
                                        z3 = z22;
                                    }
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str7;
                                } else {
                                    z22 = z21;
                                }
                                d4Var = d4Var4;
                                z7 = false;
                                z3 = z22;
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z10 = z20;
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            i4 = iF;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z35 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z35;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        bool = bool2;
                    }
                    if ((j15 & 1585280) != 0) {
                        if (oVar != null) {
                            dVar = oVar.f63865k;
                        } else {
                            dVar = null;
                        }
                        if ((j15 & 1581056) != 0) {
                            z11 = z16;
                            if (dVar != null) {
                                z2 = dVar.n;
                                bVar4 = dVar.u;
                                observableBoolean6 = dVar.o;
                            } else {
                                observableBoolean6 = null;
                                z2 = false;
                                bVar4 = null;
                            }
                            jVar2 = jVar6;
                            R(13, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z23 = observableBoolean6.b;
                            } else {
                                z23 = false;
                            }
                        } else {
                            z11 = z16;
                            jVar2 = jVar6;
                            z23 = false;
                            z2 = false;
                            bVar4 = null;
                        }
                        if ((j15 & 1572864) != 0) {
                            num3 = null;
                        } else {
                            num3 = null;
                        }
                        if ((j15 & 1572992) != 0) {
                            z24 = z23;
                            if (dVar != null) {
                                observableBoolean5 = dVar.p;
                            } else {
                                observableBoolean5 = null;
                            }
                            num = num3;
                            R(7, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j15 & 1576960) == 0) {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            } else {
                                if (dVar != null) {
                                    observableField5 = dVar.v;
                                } else {
                                    observableField5 = null;
                                }
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    z18 = z25;
                                    z17 = z24;
                                } else {
                                    z18 = z25;
                                    z17 = z24;
                                    aVar2 = null;
                                }
                            }
                        } else {
                            z24 = z23;
                            num = num3;
                        }
                        if ((j15 & 1576960) == 0) {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        } else {
                            if (dVar != null) {
                                observableField5 = dVar.v;
                            } else {
                                observableField5 = null;
                            }
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                z18 = z25;
                                z17 = z24;
                            } else {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            }
                        }
                    } else {
                        z11 = z16;
                        jVar2 = jVar6;
                        aVar2 = null;
                        z17 = false;
                        z18 = false;
                        z2 = false;
                        bVar4 = null;
                        num = null;
                    }
                    if ((j15 & 1573952) != 0) {
                        aVar = aVar2;
                        if (oVar != null) {
                            ObservableInt observableInt4 = oVar.Y;
                            boolean z36 = z17;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt4;
                            z8 = z36;
                        } else {
                            z8 = z17;
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        z12 = z18;
                        R(6, observableInt2);
                        R(10, observableBoolean4);
                        if (observableInt2 != null) {
                            i9 = observableInt2.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z37 = observableBoolean4.b;
                            i6 = i9;
                            z19 = z37;
                        } else {
                            i6 = i9;
                            z19 = false;
                        }
                    } else {
                        aVar = aVar2;
                        z8 = z17;
                        z12 = z18;
                        z19 = false;
                        i6 = 0;
                    }
                    if ((j15 & 1573120) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.F0;
                        } else {
                            observableField4 = null;
                        }
                        z9 = z19;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j15 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            iF = androidx.databinding.z.F(num2);
                        } else {
                            iF = 0;
                        }
                        if ((j15 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i4 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j15 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i5 = i7;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str5 = (String) observableField2.e();
                                } else {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    zIsEmpty = str5.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j15 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j18 = 4194304;
                                    } else {
                                        j18 = 2097152;
                                    }
                                    j15 |= j18;
                                }
                                if ((j15 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j15 |= j7;
                                    } else {
                                        j15 |= j6;
                                    }
                                }
                                if ((j15 & 1605632) != 0) {
                                    str2 = str5;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z38 = zIsEmpty;
                                    string = resources.getString(i8);
                                    j16 = j15;
                                    z5 = z38;
                                } else {
                                    str2 = str5;
                                    i6 = i6;
                                    j16 = j15;
                                    z5 = zIsEmpty;
                                    string = null;
                                }
                            } else {
                                i5 = i7;
                                i6 = i6;
                                j16 = j15;
                                string = null;
                                z5 = false;
                                str2 = null;
                            }
                            j17 = j16;
                            if ((j16 & j5) == 0) {
                                z20 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z20 = observableBoolean3.b;
                                } else {
                                    z20 = false;
                                }
                            }
                            if ((j17 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z20;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j17 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z22 = z21;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        d4Var = d4Var4;
                                        z7 = observableBoolean.b;
                                        z3 = z22;
                                    }
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str7;
                                } else {
                                    z22 = z21;
                                }
                                d4Var = d4Var4;
                                z7 = false;
                                z3 = z22;
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z10 = z20;
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            i4 = iF;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z39 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z39;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z9 = z19;
                    }
                    if ((j15 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j15 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i4 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z310 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z310;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        i4 = iF;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z311 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z311;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str7;
                } else {
                    j15 = j12;
                }
                if ((j15 & 1572896) != 0) {
                    if (oVar != null) {
                        observableBoolean7 = oVar.W;
                    } else {
                        observableBoolean7 = null;
                    }
                    bool = bool2;
                    R(5, observableBoolean7);
                    if (observableBoolean7 != null) {
                    }
                    if ((j15 & 1585280) != 0) {
                        if (oVar != null) {
                            dVar = oVar.f63865k;
                        } else {
                            dVar = null;
                        }
                        if ((j15 & 1581056) != 0) {
                            z11 = z16;
                            if (dVar != null) {
                                z2 = dVar.n;
                                bVar4 = dVar.u;
                                observableBoolean6 = dVar.o;
                            } else {
                                observableBoolean6 = null;
                                z2 = false;
                                bVar4 = null;
                            }
                            jVar2 = jVar6;
                            R(13, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z23 = observableBoolean6.b;
                            } else {
                                z23 = false;
                            }
                        } else {
                            z11 = z16;
                            jVar2 = jVar6;
                            z23 = false;
                            z2 = false;
                            bVar4 = null;
                        }
                        if ((j15 & 1572864) != 0) {
                            num3 = null;
                        } else {
                            num3 = null;
                        }
                        if ((j15 & 1572992) != 0) {
                            z24 = z23;
                            if (dVar != null) {
                                observableBoolean5 = dVar.p;
                            } else {
                                observableBoolean5 = null;
                            }
                            num = num3;
                            R(7, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j15 & 1576960) == 0) {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            } else {
                                if (dVar != null) {
                                    observableField5 = dVar.v;
                                } else {
                                    observableField5 = null;
                                }
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    z18 = z25;
                                    z17 = z24;
                                } else {
                                    z18 = z25;
                                    z17 = z24;
                                    aVar2 = null;
                                }
                            }
                        } else {
                            z24 = z23;
                            num = num3;
                        }
                        if ((j15 & 1576960) == 0) {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        } else {
                            if (dVar != null) {
                                observableField5 = dVar.v;
                            } else {
                                observableField5 = null;
                            }
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                z18 = z25;
                                z17 = z24;
                            } else {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            }
                        }
                    } else {
                        z11 = z16;
                        jVar2 = jVar6;
                        aVar2 = null;
                        z17 = false;
                        z18 = false;
                        z2 = false;
                        bVar4 = null;
                        num = null;
                    }
                    if ((j15 & 1573952) != 0) {
                        aVar = aVar2;
                        if (oVar != null) {
                            ObservableInt observableInt5 = oVar.Y;
                            boolean z312 = z17;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt5;
                            z8 = z312;
                        } else {
                            z8 = z17;
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        z12 = z18;
                        R(6, observableInt2);
                        R(10, observableBoolean4);
                        if (observableInt2 != null) {
                            i9 = observableInt2.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z313 = observableBoolean4.b;
                            i6 = i9;
                            z19 = z313;
                        } else {
                            i6 = i9;
                            z19 = false;
                        }
                    } else {
                        aVar = aVar2;
                        z8 = z17;
                        z12 = z18;
                        z19 = false;
                        i6 = 0;
                    }
                    if ((j15 & 1573120) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.F0;
                        } else {
                            observableField4 = null;
                        }
                        z9 = z19;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j15 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            iF = androidx.databinding.z.F(num2);
                        } else {
                            iF = 0;
                        }
                        if ((j15 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i4 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j15 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i5 = i7;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str5 = (String) observableField2.e();
                                } else {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    zIsEmpty = str5.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j15 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j18 = 4194304;
                                    } else {
                                        j18 = 2097152;
                                    }
                                    j15 |= j18;
                                }
                                if ((j15 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j15 |= j7;
                                    } else {
                                        j15 |= j6;
                                    }
                                }
                                if ((j15 & 1605632) != 0) {
                                    str2 = str5;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z314 = zIsEmpty;
                                    string = resources.getString(i8);
                                    j16 = j15;
                                    z5 = z314;
                                } else {
                                    str2 = str5;
                                    i6 = i6;
                                    j16 = j15;
                                    z5 = zIsEmpty;
                                    string = null;
                                }
                            } else {
                                i5 = i7;
                                i6 = i6;
                                j16 = j15;
                                string = null;
                                z5 = false;
                                str2 = null;
                            }
                            j17 = j16;
                            if ((j16 & j5) == 0) {
                                z20 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z20 = observableBoolean3.b;
                                } else {
                                    z20 = false;
                                }
                            }
                            if ((j17 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z20;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j17 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z22 = z21;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        d4Var = d4Var4;
                                        z7 = observableBoolean.b;
                                        z3 = z22;
                                    }
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str7;
                                } else {
                                    z22 = z21;
                                }
                                d4Var = d4Var4;
                                z7 = false;
                                z3 = z22;
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z10 = z20;
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            i4 = iF;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z315 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z315;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z9 = z19;
                    }
                    if ((j15 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j15 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i4 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z316 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z316;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        i4 = iF;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z317 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z317;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str7;
                } else {
                    bool = bool2;
                }
                if ((j15 & 1585280) != 0) {
                    if (oVar != null) {
                        dVar = oVar.f63865k;
                    } else {
                        dVar = null;
                    }
                    if ((j15 & 1581056) != 0) {
                        z11 = z16;
                        if (dVar != null) {
                            z2 = dVar.n;
                            bVar4 = dVar.u;
                            observableBoolean6 = dVar.o;
                        } else {
                            observableBoolean6 = null;
                            z2 = false;
                            bVar4 = null;
                        }
                        jVar2 = jVar6;
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z23 = observableBoolean6.b;
                        } else {
                            z23 = false;
                        }
                    } else {
                        z11 = z16;
                        jVar2 = jVar6;
                        z23 = false;
                        z2 = false;
                        bVar4 = null;
                    }
                    if ((j15 & 1572864) != 0) {
                        num3 = null;
                    } else {
                        num3 = null;
                    }
                    if ((j15 & 1572992) != 0) {
                        z24 = z23;
                        if (dVar != null) {
                            observableBoolean5 = dVar.p;
                        } else {
                            observableBoolean5 = null;
                        }
                        num = num3;
                        R(7, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j15 & 1576960) == 0) {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        } else {
                            if (dVar != null) {
                                observableField5 = dVar.v;
                            } else {
                                observableField5 = null;
                            }
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                z18 = z25;
                                z17 = z24;
                            } else {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            }
                        }
                    } else {
                        z24 = z23;
                        num = num3;
                    }
                    if ((j15 & 1576960) == 0) {
                        z18 = z25;
                        z17 = z24;
                        aVar2 = null;
                    } else {
                        if (dVar != null) {
                            observableField5 = dVar.v;
                        } else {
                            observableField5 = null;
                        }
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            z18 = z25;
                            z17 = z24;
                        } else {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        }
                    }
                } else {
                    z11 = z16;
                    jVar2 = jVar6;
                    aVar2 = null;
                    z17 = false;
                    z18 = false;
                    z2 = false;
                    bVar4 = null;
                    num = null;
                }
                if ((j15 & 1573952) != 0) {
                    aVar = aVar2;
                    if (oVar != null) {
                        ObservableInt observableInt6 = oVar.Y;
                        boolean z318 = z17;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt6;
                        z8 = z318;
                    } else {
                        z8 = z17;
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    z12 = z18;
                    R(6, observableInt2);
                    R(10, observableBoolean4);
                    if (observableInt2 != null) {
                        i9 = observableInt2.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z319 = observableBoolean4.b;
                        i6 = i9;
                        z19 = z319;
                    } else {
                        i6 = i9;
                        z19 = false;
                    }
                } else {
                    aVar = aVar2;
                    z8 = z17;
                    z12 = z18;
                    z19 = false;
                    i6 = 0;
                }
                if ((j15 & 1573120) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.F0;
                    } else {
                        observableField4 = null;
                    }
                    z9 = z19;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j15 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j15 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i4 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z3110 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z3110;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str7;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        i4 = iF;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3111 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z3111;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str7;
                } else {
                    z9 = z19;
                }
                if ((j15 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j15 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i4 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3112 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z3112;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str7;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str7;
                } else {
                    i4 = iF;
                }
                if ((j15 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i5 = i7;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j15 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j18 = 4194304;
                        } else {
                            j18 = 2097152;
                        }
                        j15 |= j18;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j15 |= j7;
                        } else {
                            j15 |= j6;
                        }
                    }
                    if ((j15 & 1605632) != 0) {
                        str2 = str5;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z3113 = zIsEmpty;
                        string = resources.getString(i8);
                        j16 = j15;
                        z5 = z3113;
                    } else {
                        str2 = str5;
                        i6 = i6;
                        j16 = j15;
                        z5 = zIsEmpty;
                        string = null;
                    }
                } else {
                    i5 = i7;
                    i6 = i6;
                    j16 = j15;
                    string = null;
                    z5 = false;
                    str2 = null;
                }
                j17 = j16;
                if ((j16 & j5) == 0) {
                    z20 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z20 = observableBoolean3.b;
                    } else {
                        z20 = false;
                    }
                }
                if ((j17 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z20;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str7;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str7;
                } else {
                    z10 = z20;
                }
                if ((j17 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z22 = z21;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        d4Var = d4Var4;
                        z7 = observableBoolean.b;
                        z3 = z22;
                    }
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str7;
                } else {
                    z22 = z21;
                }
                d4Var = d4Var4;
                z7 = false;
                z3 = z22;
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str7;
            } else {
                j10 = j2;
            }
            j11 = j10 & 1572868;
            String str8 = str6;
            if (j11 != 0) {
                if (oVar != null) {
                    observableBoolean9 = oVar.A0;
                } else {
                    observableBoolean9 = null;
                }
                R(2, observableBoolean9);
                if (observableBoolean9 != null) {
                    z27 = observableBoolean9.b;
                } else {
                    z27 = false;
                }
                if (j11 != 0) {
                    if (z27) {
                        j21 = 16777216;
                    } else {
                        j21 = 8388608;
                    }
                    j10 |= j21;
                }
                if (z27) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                long j26 = j10;
                i3 = i11;
                z15 = z27;
                j12 = j26;
            } else {
                j12 = j10;
                i3 = 0;
                z15 = false;
            }
            j13 = j12 & 1572872;
            j14 = j12;
            if (j13 != 0) {
                if (oVar != null) {
                    observableBoolean8 = oVar.B0;
                } else {
                    observableBoolean8 = null;
                }
                R(3, observableBoolean8);
                if (observableBoolean8 != null) {
                    z26 = observableBoolean8.b;
                } else {
                    z26 = false;
                }
                if (j13 != 0) {
                    if (z26) {
                        j20 = 268435456;
                    } else {
                        j20 = 134217728;
                    }
                    j19 = j14 | j20;
                } else {
                    j19 = j14;
                }
                if (z26) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                long j27 = j19;
                i2 = i10;
                j12 = j27;
            } else {
                i2 = 0;
            }
            if ((j12 & 1572880) != 0) {
                j15 = j12;
                if (oVar != null) {
                    observableField6 = oVar.J0;
                } else {
                    observableField6 = null;
                }
                R(4, observableField6);
                if (observableField6 != null) {
                }
                if ((j15 & 1572896) != 0) {
                    if (oVar != null) {
                        observableBoolean7 = oVar.W;
                    } else {
                        observableBoolean7 = null;
                    }
                    bool = bool2;
                    R(5, observableBoolean7);
                    if (observableBoolean7 != null) {
                    }
                    if ((j15 & 1585280) != 0) {
                        if (oVar != null) {
                            dVar = oVar.f63865k;
                        } else {
                            dVar = null;
                        }
                        if ((j15 & 1581056) != 0) {
                            z11 = z16;
                            if (dVar != null) {
                                z2 = dVar.n;
                                bVar4 = dVar.u;
                                observableBoolean6 = dVar.o;
                            } else {
                                observableBoolean6 = null;
                                z2 = false;
                                bVar4 = null;
                            }
                            jVar2 = jVar6;
                            R(13, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z23 = observableBoolean6.b;
                            } else {
                                z23 = false;
                            }
                        } else {
                            z11 = z16;
                            jVar2 = jVar6;
                            z23 = false;
                            z2 = false;
                            bVar4 = null;
                        }
                        if ((j15 & 1572864) != 0) {
                            num3 = null;
                        } else {
                            num3 = null;
                        }
                        if ((j15 & 1572992) != 0) {
                            z24 = z23;
                            if (dVar != null) {
                                observableBoolean5 = dVar.p;
                            } else {
                                observableBoolean5 = null;
                            }
                            num = num3;
                            R(7, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j15 & 1576960) == 0) {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            } else {
                                if (dVar != null) {
                                    observableField5 = dVar.v;
                                } else {
                                    observableField5 = null;
                                }
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    z18 = z25;
                                    z17 = z24;
                                } else {
                                    z18 = z25;
                                    z17 = z24;
                                    aVar2 = null;
                                }
                            }
                        } else {
                            z24 = z23;
                            num = num3;
                        }
                        if ((j15 & 1576960) == 0) {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        } else {
                            if (dVar != null) {
                                observableField5 = dVar.v;
                            } else {
                                observableField5 = null;
                            }
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                z18 = z25;
                                z17 = z24;
                            } else {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            }
                        }
                    } else {
                        z11 = z16;
                        jVar2 = jVar6;
                        aVar2 = null;
                        z17 = false;
                        z18 = false;
                        z2 = false;
                        bVar4 = null;
                        num = null;
                    }
                    if ((j15 & 1573952) != 0) {
                        aVar = aVar2;
                        if (oVar != null) {
                            ObservableInt observableInt7 = oVar.Y;
                            boolean z3114 = z17;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt7;
                            z8 = z3114;
                        } else {
                            z8 = z17;
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        z12 = z18;
                        R(6, observableInt2);
                        R(10, observableBoolean4);
                        if (observableInt2 != null) {
                            i9 = observableInt2.b;
                        } else {
                            i9 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z3115 = observableBoolean4.b;
                            i6 = i9;
                            z19 = z3115;
                        } else {
                            i6 = i9;
                            z19 = false;
                        }
                    } else {
                        aVar = aVar2;
                        z8 = z17;
                        z12 = z18;
                        z19 = false;
                        i6 = 0;
                    }
                    if ((j15 & 1573120) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.F0;
                        } else {
                            observableField4 = null;
                        }
                        z9 = z19;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j15 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            iF = androidx.databinding.z.F(num2);
                        } else {
                            iF = 0;
                        }
                        if ((j15 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i4 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j15 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i5 = i7;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str5 = (String) observableField2.e();
                                } else {
                                    str5 = null;
                                }
                                if (str5 != null) {
                                    zIsEmpty = str5.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j15 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j18 = 4194304;
                                    } else {
                                        j18 = 2097152;
                                    }
                                    j15 |= j18;
                                }
                                if ((j15 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j15 |= j7;
                                    } else {
                                        j15 |= j6;
                                    }
                                }
                                if ((j15 & 1605632) != 0) {
                                    str2 = str5;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z3116 = zIsEmpty;
                                    string = resources.getString(i8);
                                    j16 = j15;
                                    z5 = z3116;
                                } else {
                                    str2 = str5;
                                    i6 = i6;
                                    j16 = j15;
                                    z5 = zIsEmpty;
                                    string = null;
                                }
                            } else {
                                i5 = i7;
                                i6 = i6;
                                j16 = j15;
                                string = null;
                                z5 = false;
                                str2 = null;
                            }
                            j17 = j16;
                            if ((j16 & j5) == 0) {
                                z20 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z20 = observableBoolean3.b;
                                } else {
                                    z20 = false;
                                }
                            }
                            if ((j17 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z10 = z20;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j17 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z22 = z21;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        d4Var = d4Var4;
                                        z7 = observableBoolean.b;
                                        z3 = z22;
                                    }
                                    z4 = z15;
                                    j3 = j17;
                                    bVar2 = bVar4;
                                    z6 = z14;
                                    str = str8;
                                } else {
                                    z22 = z21;
                                }
                                d4Var = d4Var4;
                                z7 = false;
                                z3 = z22;
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str8;
                            } else {
                                z10 = z20;
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str8;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            i4 = iF;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z3117 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z3117;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str8;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z9 = z19;
                    }
                    if ((j15 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j15 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i4 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z3118 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z3118;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str8;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        i4 = iF;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3119 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z3119;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    bool = bool2;
                }
                if ((j15 & 1585280) != 0) {
                    if (oVar != null) {
                        dVar = oVar.f63865k;
                    } else {
                        dVar = null;
                    }
                    if ((j15 & 1581056) != 0) {
                        z11 = z16;
                        if (dVar != null) {
                            z2 = dVar.n;
                            bVar4 = dVar.u;
                            observableBoolean6 = dVar.o;
                        } else {
                            observableBoolean6 = null;
                            z2 = false;
                            bVar4 = null;
                        }
                        jVar2 = jVar6;
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z23 = observableBoolean6.b;
                        } else {
                            z23 = false;
                        }
                    } else {
                        z11 = z16;
                        jVar2 = jVar6;
                        z23 = false;
                        z2 = false;
                        bVar4 = null;
                    }
                    if ((j15 & 1572864) != 0) {
                        num3 = null;
                    } else {
                        num3 = null;
                    }
                    if ((j15 & 1572992) != 0) {
                        z24 = z23;
                        if (dVar != null) {
                            observableBoolean5 = dVar.p;
                        } else {
                            observableBoolean5 = null;
                        }
                        num = num3;
                        R(7, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j15 & 1576960) == 0) {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        } else {
                            if (dVar != null) {
                                observableField5 = dVar.v;
                            } else {
                                observableField5 = null;
                            }
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                z18 = z25;
                                z17 = z24;
                            } else {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            }
                        }
                    } else {
                        z24 = z23;
                        num = num3;
                    }
                    if ((j15 & 1576960) == 0) {
                        z18 = z25;
                        z17 = z24;
                        aVar2 = null;
                    } else {
                        if (dVar != null) {
                            observableField5 = dVar.v;
                        } else {
                            observableField5 = null;
                        }
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            z18 = z25;
                            z17 = z24;
                        } else {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        }
                    }
                } else {
                    z11 = z16;
                    jVar2 = jVar6;
                    aVar2 = null;
                    z17 = false;
                    z18 = false;
                    z2 = false;
                    bVar4 = null;
                    num = null;
                }
                if ((j15 & 1573952) != 0) {
                    aVar = aVar2;
                    if (oVar != null) {
                        ObservableInt observableInt8 = oVar.Y;
                        boolean z31110 = z17;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt8;
                        z8 = z31110;
                    } else {
                        z8 = z17;
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    z12 = z18;
                    R(6, observableInt2);
                    R(10, observableBoolean4);
                    if (observableInt2 != null) {
                        i9 = observableInt2.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z31111 = observableBoolean4.b;
                        i6 = i9;
                        z19 = z31111;
                    } else {
                        i6 = i9;
                        z19 = false;
                    }
                } else {
                    aVar = aVar2;
                    z8 = z17;
                    z12 = z18;
                    z19 = false;
                    i6 = 0;
                }
                if ((j15 & 1573120) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.F0;
                    } else {
                        observableField4 = null;
                    }
                    z9 = z19;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j15 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j15 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i4 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z31112 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z31112;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str8;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        i4 = iF;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z31113 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z31113;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z9 = z19;
                }
                if ((j15 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j15 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i4 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z31114 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z31114;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    i4 = iF;
                }
                if ((j15 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i5 = i7;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j15 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j18 = 4194304;
                        } else {
                            j18 = 2097152;
                        }
                        j15 |= j18;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j15 |= j7;
                        } else {
                            j15 |= j6;
                        }
                    }
                    if ((j15 & 1605632) != 0) {
                        str2 = str5;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z31115 = zIsEmpty;
                        string = resources.getString(i8);
                        j16 = j15;
                        z5 = z31115;
                    } else {
                        str2 = str5;
                        i6 = i6;
                        j16 = j15;
                        z5 = zIsEmpty;
                        string = null;
                    }
                } else {
                    i5 = i7;
                    i6 = i6;
                    j16 = j15;
                    string = null;
                    z5 = false;
                    str2 = null;
                }
                j17 = j16;
                if ((j16 & j5) == 0) {
                    z20 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z20 = observableBoolean3.b;
                    } else {
                        z20 = false;
                    }
                }
                if ((j17 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z20;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z10 = z20;
                }
                if ((j17 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z22 = z21;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        d4Var = d4Var4;
                        z7 = observableBoolean.b;
                        z3 = z22;
                    }
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z22 = z21;
                }
                d4Var = d4Var4;
                z7 = false;
                z3 = z22;
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str8;
            } else {
                j15 = j12;
            }
            if ((j15 & 1572896) != 0) {
                if (oVar != null) {
                    observableBoolean7 = oVar.W;
                } else {
                    observableBoolean7 = null;
                }
                bool = bool2;
                R(5, observableBoolean7);
                if (observableBoolean7 != null) {
                }
                if ((j15 & 1585280) != 0) {
                    if (oVar != null) {
                        dVar = oVar.f63865k;
                    } else {
                        dVar = null;
                    }
                    if ((j15 & 1581056) != 0) {
                        z11 = z16;
                        if (dVar != null) {
                            z2 = dVar.n;
                            bVar4 = dVar.u;
                            observableBoolean6 = dVar.o;
                        } else {
                            observableBoolean6 = null;
                            z2 = false;
                            bVar4 = null;
                        }
                        jVar2 = jVar6;
                        R(13, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z23 = observableBoolean6.b;
                        } else {
                            z23 = false;
                        }
                    } else {
                        z11 = z16;
                        jVar2 = jVar6;
                        z23 = false;
                        z2 = false;
                        bVar4 = null;
                    }
                    if ((j15 & 1572864) != 0) {
                        num3 = null;
                    } else {
                        num3 = null;
                    }
                    if ((j15 & 1572992) != 0) {
                        z24 = z23;
                        if (dVar != null) {
                            observableBoolean5 = dVar.p;
                        } else {
                            observableBoolean5 = null;
                        }
                        num = num3;
                        R(7, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j15 & 1576960) == 0) {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        } else {
                            if (dVar != null) {
                                observableField5 = dVar.v;
                            } else {
                                observableField5 = null;
                            }
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                z18 = z25;
                                z17 = z24;
                            } else {
                                z18 = z25;
                                z17 = z24;
                                aVar2 = null;
                            }
                        }
                    } else {
                        z24 = z23;
                        num = num3;
                    }
                    if ((j15 & 1576960) == 0) {
                        z18 = z25;
                        z17 = z24;
                        aVar2 = null;
                    } else {
                        if (dVar != null) {
                            observableField5 = dVar.v;
                        } else {
                            observableField5 = null;
                        }
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            z18 = z25;
                            z17 = z24;
                        } else {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        }
                    }
                } else {
                    z11 = z16;
                    jVar2 = jVar6;
                    aVar2 = null;
                    z17 = false;
                    z18 = false;
                    z2 = false;
                    bVar4 = null;
                    num = null;
                }
                if ((j15 & 1573952) != 0) {
                    aVar = aVar2;
                    if (oVar != null) {
                        ObservableInt observableInt9 = oVar.Y;
                        boolean z31116 = z17;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt9;
                        z8 = z31116;
                    } else {
                        z8 = z17;
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    z12 = z18;
                    R(6, observableInt2);
                    R(10, observableBoolean4);
                    if (observableInt2 != null) {
                        i9 = observableInt2.b;
                    } else {
                        i9 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z31117 = observableBoolean4.b;
                        i6 = i9;
                        z19 = z31117;
                    } else {
                        i6 = i9;
                        z19 = false;
                    }
                } else {
                    aVar = aVar2;
                    z8 = z17;
                    z12 = z18;
                    z19 = false;
                    i6 = 0;
                }
                if ((j15 & 1573120) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.F0;
                    } else {
                        observableField4 = null;
                    }
                    z9 = z19;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j15 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        iF = androidx.databinding.z.F(num2);
                    } else {
                        iF = 0;
                    }
                    if ((j15 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i4 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j15 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i5 = i7;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str5 = (String) observableField2.e();
                            } else {
                                str5 = null;
                            }
                            if (str5 != null) {
                                zIsEmpty = str5.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j15 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j18 = 4194304;
                                } else {
                                    j18 = 2097152;
                                }
                                j15 |= j18;
                            }
                            if ((j15 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j15 |= j7;
                                } else {
                                    j15 |= j6;
                                }
                            }
                            if ((j15 & 1605632) != 0) {
                                str2 = str5;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z31118 = zIsEmpty;
                                string = resources.getString(i8);
                                j16 = j15;
                                z5 = z31118;
                            } else {
                                str2 = str5;
                                i6 = i6;
                                j16 = j15;
                                z5 = zIsEmpty;
                                string = null;
                            }
                        } else {
                            i5 = i7;
                            i6 = i6;
                            j16 = j15;
                            string = null;
                            z5 = false;
                            str2 = null;
                        }
                        j17 = j16;
                        if ((j16 & j5) == 0) {
                            z20 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z20 = observableBoolean3.b;
                            } else {
                                z20 = false;
                            }
                        }
                        if ((j17 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z10 = z20;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j17 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z22 = z21;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    d4Var = d4Var4;
                                    z7 = observableBoolean.b;
                                    z3 = z22;
                                }
                                z4 = z15;
                                j3 = j17;
                                bVar2 = bVar4;
                                z6 = z14;
                                str = str8;
                            } else {
                                z22 = z21;
                            }
                            d4Var = d4Var4;
                            z7 = false;
                            z3 = z22;
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z10 = z20;
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        i4 = iF;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z31119 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z31119;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z9 = z19;
                }
                if ((j15 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j15 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i4 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z311110 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z311110;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    i4 = iF;
                }
                if ((j15 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i5 = i7;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j15 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j18 = 4194304;
                        } else {
                            j18 = 2097152;
                        }
                        j15 |= j18;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j15 |= j7;
                        } else {
                            j15 |= j6;
                        }
                    }
                    if ((j15 & 1605632) != 0) {
                        str2 = str5;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z311111 = zIsEmpty;
                        string = resources.getString(i8);
                        j16 = j15;
                        z5 = z311111;
                    } else {
                        str2 = str5;
                        i6 = i6;
                        j16 = j15;
                        z5 = zIsEmpty;
                        string = null;
                    }
                } else {
                    i5 = i7;
                    i6 = i6;
                    j16 = j15;
                    string = null;
                    z5 = false;
                    str2 = null;
                }
                j17 = j16;
                if ((j16 & j5) == 0) {
                    z20 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z20 = observableBoolean3.b;
                    } else {
                        z20 = false;
                    }
                }
                if ((j17 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z20;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z10 = z20;
                }
                if ((j17 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z22 = z21;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        d4Var = d4Var4;
                        z7 = observableBoolean.b;
                        z3 = z22;
                    }
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z22 = z21;
                }
                d4Var = d4Var4;
                z7 = false;
                z3 = z22;
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str8;
            } else {
                bool = bool2;
            }
            if ((j15 & 1585280) != 0) {
                if (oVar != null) {
                    dVar = oVar.f63865k;
                } else {
                    dVar = null;
                }
                if ((j15 & 1581056) != 0) {
                    z11 = z16;
                    if (dVar != null) {
                        z2 = dVar.n;
                        bVar4 = dVar.u;
                        observableBoolean6 = dVar.o;
                    } else {
                        observableBoolean6 = null;
                        z2 = false;
                        bVar4 = null;
                    }
                    jVar2 = jVar6;
                    R(13, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z23 = observableBoolean6.b;
                    } else {
                        z23 = false;
                    }
                } else {
                    z11 = z16;
                    jVar2 = jVar6;
                    z23 = false;
                    z2 = false;
                    bVar4 = null;
                }
                if ((j15 & 1572864) != 0) {
                    num3 = null;
                } else {
                    num3 = null;
                }
                if ((j15 & 1572992) != 0) {
                    z24 = z23;
                    if (dVar != null) {
                        observableBoolean5 = dVar.p;
                    } else {
                        observableBoolean5 = null;
                    }
                    num = num3;
                    R(7, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j15 & 1576960) == 0) {
                        z18 = z25;
                        z17 = z24;
                        aVar2 = null;
                    } else {
                        if (dVar != null) {
                            observableField5 = dVar.v;
                        } else {
                            observableField5 = null;
                        }
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            z18 = z25;
                            z17 = z24;
                        } else {
                            z18 = z25;
                            z17 = z24;
                            aVar2 = null;
                        }
                    }
                } else {
                    z24 = z23;
                    num = num3;
                }
                if ((j15 & 1576960) == 0) {
                    z18 = z25;
                    z17 = z24;
                    aVar2 = null;
                } else {
                    if (dVar != null) {
                        observableField5 = dVar.v;
                    } else {
                        observableField5 = null;
                    }
                    R(12, observableField5);
                    if (observableField5 != null) {
                        aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                        z18 = z25;
                        z17 = z24;
                    } else {
                        z18 = z25;
                        z17 = z24;
                        aVar2 = null;
                    }
                }
            } else {
                z11 = z16;
                jVar2 = jVar6;
                aVar2 = null;
                z17 = false;
                z18 = false;
                z2 = false;
                bVar4 = null;
                num = null;
            }
            if ((j15 & 1573952) != 0) {
                aVar = aVar2;
                if (oVar != null) {
                    ObservableInt observableInt10 = oVar.Y;
                    boolean z311112 = z17;
                    observableBoolean4 = oVar.X;
                    observableInt2 = observableInt10;
                    z8 = z311112;
                } else {
                    z8 = z17;
                    observableInt2 = null;
                    observableBoolean4 = null;
                }
                z12 = z18;
                R(6, observableInt2);
                R(10, observableBoolean4);
                if (observableInt2 != null) {
                    i9 = observableInt2.b;
                } else {
                    i9 = 0;
                }
                if (observableBoolean4 != null) {
                    boolean z311113 = observableBoolean4.b;
                    i6 = i9;
                    z19 = z311113;
                } else {
                    i6 = i9;
                    z19 = false;
                }
            } else {
                aVar = aVar2;
                z8 = z17;
                z12 = z18;
                z19 = false;
                i6 = 0;
            }
            if ((j15 & 1573120) != 0) {
                if (oVar != null) {
                    observableField4 = oVar.F0;
                } else {
                    observableField4 = null;
                }
                z9 = z19;
                R(8, observableField4);
                if (observableField4 != null) {
                }
                if ((j15 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    iF = androidx.databinding.z.F(num2);
                } else {
                    iF = 0;
                }
                if ((j15 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i4 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j15 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i5 = i7;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str5 = (String) observableField2.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty = str5.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j15 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j18 = 4194304;
                            } else {
                                j18 = 2097152;
                            }
                            j15 |= j18;
                        }
                        if ((j15 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j15 |= j7;
                            } else {
                                j15 |= j6;
                            }
                        }
                        if ((j15 & 1605632) != 0) {
                            str2 = str5;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z311114 = zIsEmpty;
                            string = resources.getString(i8);
                            j16 = j15;
                            z5 = z311114;
                        } else {
                            str2 = str5;
                            i6 = i6;
                            j16 = j15;
                            z5 = zIsEmpty;
                            string = null;
                        }
                    } else {
                        i5 = i7;
                        i6 = i6;
                        j16 = j15;
                        string = null;
                        z5 = false;
                        str2 = null;
                    }
                    j17 = j16;
                    if ((j16 & j5) == 0) {
                        z20 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z20 = observableBoolean3.b;
                        } else {
                            z20 = false;
                        }
                    }
                    if ((j17 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z10 = z20;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j17 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z22 = z21;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                d4Var = d4Var4;
                                z7 = observableBoolean.b;
                                z3 = z22;
                            }
                            z4 = z15;
                            j3 = j17;
                            bVar2 = bVar4;
                            z6 = z14;
                            str = str8;
                        } else {
                            z22 = z21;
                        }
                        d4Var = d4Var4;
                        z7 = false;
                        z3 = z22;
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z10 = z20;
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    i4 = iF;
                }
                if ((j15 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i5 = i7;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j15 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j18 = 4194304;
                        } else {
                            j18 = 2097152;
                        }
                        j15 |= j18;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j15 |= j7;
                        } else {
                            j15 |= j6;
                        }
                    }
                    if ((j15 & 1605632) != 0) {
                        str2 = str5;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z311115 = zIsEmpty;
                        string = resources.getString(i8);
                        j16 = j15;
                        z5 = z311115;
                    } else {
                        str2 = str5;
                        i6 = i6;
                        j16 = j15;
                        z5 = zIsEmpty;
                        string = null;
                    }
                } else {
                    i5 = i7;
                    i6 = i6;
                    j16 = j15;
                    string = null;
                    z5 = false;
                    str2 = null;
                }
                j17 = j16;
                if ((j16 & j5) == 0) {
                    z20 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z20 = observableBoolean3.b;
                    } else {
                        z20 = false;
                    }
                }
                if ((j17 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z20;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z10 = z20;
                }
                if ((j17 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z22 = z21;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        d4Var = d4Var4;
                        z7 = observableBoolean.b;
                        z3 = z22;
                    }
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z22 = z21;
                }
                d4Var = d4Var4;
                z7 = false;
                z3 = z22;
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str8;
            } else {
                z9 = z19;
            }
            if ((j15 & 1574912) != 0) {
                if (oVar != null) {
                    observableField3 = oVar.k0;
                } else {
                    observableField3 = null;
                }
                R(11, observableField3);
                if (observableField3 != null) {
                    num2 = (Integer) observableField3.e();
                } else {
                    num2 = null;
                }
                iF = androidx.databinding.z.F(num2);
            } else {
                iF = 0;
            }
            if ((j15 & 1589248) != 0) {
                if (oVar != null) {
                    observableInt = oVar.R;
                } else {
                    observableInt = null;
                }
                i4 = iF;
                R(14, observableInt);
                if (observableInt != null) {
                }
                if ((j15 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i5 = i7;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str5 = (String) observableField2.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty = str5.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j15 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j18 = 4194304;
                        } else {
                            j18 = 2097152;
                        }
                        j15 |= j18;
                    }
                    if ((j15 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j15 |= j7;
                        } else {
                            j15 |= j6;
                        }
                    }
                    if ((j15 & 1605632) != 0) {
                        str2 = str5;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z311116 = zIsEmpty;
                        string = resources.getString(i8);
                        j16 = j15;
                        z5 = z311116;
                    } else {
                        str2 = str5;
                        i6 = i6;
                        j16 = j15;
                        z5 = zIsEmpty;
                        string = null;
                    }
                } else {
                    i5 = i7;
                    i6 = i6;
                    j16 = j15;
                    string = null;
                    z5 = false;
                    str2 = null;
                }
                j17 = j16;
                if ((j16 & j5) == 0) {
                    z20 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z20 = observableBoolean3.b;
                    } else {
                        z20 = false;
                    }
                }
                if ((j17 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z10 = z20;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j17 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z22 = z21;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            d4Var = d4Var4;
                            z7 = observableBoolean.b;
                            z3 = z22;
                        }
                        z4 = z15;
                        j3 = j17;
                        bVar2 = bVar4;
                        z6 = z14;
                        str = str8;
                    } else {
                        z22 = z21;
                    }
                    d4Var = d4Var4;
                    z7 = false;
                    z3 = z22;
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z10 = z20;
                }
                if ((j17 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z22 = z21;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        d4Var = d4Var4;
                        z7 = observableBoolean.b;
                        z3 = z22;
                    }
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z22 = z21;
                }
                d4Var = d4Var4;
                z7 = false;
                z3 = z22;
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str8;
            } else {
                i4 = iF;
            }
            if ((j15 & 1606146) != 0) {
                if (oVar != null) {
                    observableField2 = oVar.V;
                } else {
                    observableField2 = null;
                }
                i5 = i7;
                R(15, observableField2);
                if (observableField2 != null) {
                    str5 = (String) observableField2.e();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    zIsEmpty = str5.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if ((j15 & 1605632) != 0) {
                    if (zIsEmpty) {
                        j18 = 4194304;
                    } else {
                        j18 = 2097152;
                    }
                    j15 |= j18;
                }
                if ((j15 & 1606146) != 0) {
                    if (zIsEmpty) {
                        j15 |= j7;
                    } else {
                        j15 |= j6;
                    }
                }
                if ((j15 & 1605632) != 0) {
                    str2 = str5;
                    swiggyEditTextView = this.y;
                    if (zIsEmpty) {
                        resources = swiggyEditTextView.getResources();
                        i8 = in.swiggy.android.searchsuggestion.l.action_search;
                    } else {
                        resources = swiggyEditTextView.getResources();
                        i8 = in.swiggy.android.searchpagecommons.f.action_edit;
                    }
                    boolean z311117 = zIsEmpty;
                    string = resources.getString(i8);
                    j16 = j15;
                    z5 = z311117;
                } else {
                    str2 = str5;
                    i6 = i6;
                    j16 = j15;
                    z5 = zIsEmpty;
                    string = null;
                }
            } else {
                i5 = i7;
                i6 = i6;
                j16 = j15;
                string = null;
                z5 = false;
                str2 = null;
            }
            j17 = j16;
            if ((j16 & j5) == 0) {
                z20 = false;
            } else {
                if (oVar != null) {
                    observableBoolean3 = oVar.T;
                } else {
                    observableBoolean3 = null;
                }
                R(16, observableBoolean3);
                if (observableBoolean3 != null) {
                    z20 = observableBoolean3.b;
                } else {
                    z20 = false;
                }
            }
            if ((j17 & 1703936) != 0) {
                if (oVar != null) {
                    observableBoolean2 = oVar.I0;
                } else {
                    observableBoolean2 = null;
                }
                z10 = z20;
                R(17, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j17 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z22 = z21;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        d4Var = d4Var4;
                        z7 = observableBoolean.b;
                        z3 = z22;
                    }
                    z4 = z15;
                    j3 = j17;
                    bVar2 = bVar4;
                    z6 = z14;
                    str = str8;
                } else {
                    z22 = z21;
                }
                d4Var = d4Var4;
                z7 = false;
                z3 = z22;
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str8;
            } else {
                z10 = z20;
            }
            if ((j17 & 1835008) != 0) {
                if (oVar != null) {
                    observableBoolean = oVar.n0;
                } else {
                    observableBoolean = null;
                }
                z22 = z21;
                R(18, observableBoolean);
                if (observableBoolean != null) {
                    d4Var = d4Var4;
                    z7 = observableBoolean.b;
                    z3 = z22;
                }
                z4 = z15;
                j3 = j17;
                bVar2 = bVar4;
                z6 = z14;
                str = str8;
            } else {
                z22 = z21;
            }
            d4Var = d4Var4;
            z7 = false;
            z3 = z22;
            z4 = z15;
            j3 = j17;
            bVar2 = bVar4;
            z6 = z14;
            str = str8;
        } else {
            j3 = j2;
            j4 = 1703936;
            j5 = 1638400;
            j6 = 33554432;
            j7 = 67108864;
            fFloatValue = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            fFloatValue3 = 0.0f;
            z = false;
            jVar = null;
            d4Var = null;
            bVar = null;
            i2 = 0;
            d4Var2 = null;
            jVar2 = null;
            jVar3 = null;
            jVar4 = null;
            d4Var3 = null;
            aVar = null;
            z2 = false;
            z3 = false;
            str = null;
            z4 = false;
            i3 = 0;
            bool = null;
            z5 = false;
            i4 = 0;
            string = null;
            iIntValue = 0;
            z6 = false;
            z7 = false;
            z8 = false;
            i5 = 0;
            themeType = null;
            z9 = false;
            i6 = 0;
            z10 = false;
            z11 = false;
            bVar2 = null;
            z12 = false;
            num = null;
            str2 = null;
        }
        long j28 = j3 & FileUtils.ONE_MB;
        int i12 = j28 != 0 ? in.swiggy.android.dls.f.textAppearanceBody2Regular : 0;
        if ((j3 & j6) != 0) {
            jVar5 = jVar;
            ObservableField observableField8 = oVar != null ? oVar.U : null;
            bVar3 = bVar;
            R(1, observableField8);
            str3 = observableField8 != null ? (String) observableField8.e() : null;
            if ((j3 & j7) != 0) {
                if (oVar != null) {
                    observableField = oVar.q0;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    str4 = (String) observableField.e();
                } else {
                    str4 = null;
                }
                string2 = this.y.getResources().getString(in.swiggy.android.searchpagecommons.f.search_bar_content_desc, str4);
            } else {
                string2 = null;
            }
            j8 = j3 & 1572864;
            if (j8 == 0 && z6) {
                z13 = z2;
            } else {
                z13 = false;
            }
            j9 = j3 & 1606146;
            if (j9 != 0) {
                string2 = null;
            } else if (!z5) {
                string2 = str3;
            }
            if ((j3 & 1572872) != 0) {
                kotlin.jvm.internal.m.d(this.w, i2);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.o0(this.x, jVar4);
                com.facebook.appevents.c.z0(this.x, z);
                kotlin.jvm.internal.m.i0(this.y, f3);
                com.facebook.appevents.c.o0(this.y, jVar3);
                in.swiggy.android.network.interceptors.v.E(this.y, f2);
                this.y.setTextSize(0, fFloatValue3);
                androidx.compose.foundation.text.contextmenu.internal.z.V(this.y, jVar2);
                in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.y, d4Var2, d4Var3);
                com.facebook.appevents.c.z0(this.A, z13);
                androidx.transition.h.S(this.C, Haptic.Weak, d4Var);
                in.swiggy.android.network.interceptors.v.E(this.E, fFloatValue);
                this.E.setDataModel(bVar3);
                com.facebook.appevents.c.o0(this.F, jVar5);
                in.swiggy.android.network.interceptors.v.B(this.F, iIntValue);
                in.swiggy.android.widget.grid.rxcards.view.di.b.x0(this.G, num);
            }
            if (j9 != 0 && androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(string2);
            }
            if ((j3 & 1574912) != 0 && androidx.databinding.z.p >= 3) {
                this.y.setImeOptions(i4);
            }
            if ((j3 & 1605632) != 0) {
                com.bumptech.glide.d.y0(this.y, str2);
                com.facebook.appevents.c.W(this.y, string, null, null, null, null);
            }
            if (j28 != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i12);
                in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.y);
                com.bumptech.glide.d.z0(this.y, null, this.L);
                ConstraintLayout constraintLayout = this.A;
                in.swiggy.android.network.interceptors.v.B(constraintLayout, constraintLayout.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp));
                DlsIcon dlsIcon = this.C;
                com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.C.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
                AppCompatImageView appCompatImageView = this.F;
                com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.commonapp.m.action_clear_edit_box), this.F.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            }
            if ((j3 & 1572896) != 0) {
                in.swiggy.android.discovery.b.I(this.y, z11);
            }
            if ((j3 & j5) != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.y, z10);
            }
            if ((j3 & 1573952) != 0) {
                in.swiggy.android.instamart_widgets_kit.bindingadapters.n.c(this.y, z9, i6);
            }
            if ((j3 & 1589248) != 0) {
                com.facebook.appevents.c.Z(this.z, i5);
            }
            if ((j3 & 1581056) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.x(this.A, z8, in.swiggy.android.commonapp.h.layout_search_query, in.swiggy.android.commonapp.h.veg_mode_view, bVar2, z2);
            }
            if ((j3 & 1835008) != 0) {
                boolean z40 = z7;
                com.facebook.appevents.c.z0(this.B, z40);
                com.facebook.appevents.c.z0(this.C, z40);
            }
            if ((j3 & 1572880) != 0) {
                Boolean bool3 = bool;
                com.facebook.appevents.ml.g.p(this.B, bool3);
                com.facebook.appevents.ml.g.p(this.F, bool3);
            }
            if ((j3 & 1573120) != 0) {
                DlsIcon dlsIcon2 = this.C;
                dlsIcon2.getClass();
                if (themeType == null) {
                    themeType = ThemeType.DEFAULT;
                }
                dlsIcon2.d(themeType);
            }
            if ((j3 & 1572868) != 0) {
                kotlin.jvm.internal.m.d(this.D, i3);
                com.facebook.appevents.c.s0(this.D, z4);
            }
            if ((j3 & 1572865) != 0 && androidx.databinding.z.p >= 4) {
                this.E.setContentDescription(str);
            }
            if ((j3 & j4) != 0) {
                com.facebook.appevents.c.z0(this.F, z3);
            }
            if ((j3 & 1576960) != 0) {
                this.G.setDataModel(aVar);
            }
            if ((j3 & 1572992) != 0) {
                this.G.m(z12);
            }
        }
        jVar5 = jVar;
        bVar3 = bVar;
        if ((j3 & j7) != 0) {
            if (oVar != null) {
                observableField = oVar.q0;
            } else {
                observableField = null;
            }
            R(9, observableField);
            if (observableField != null) {
                str4 = (String) observableField.e();
            } else {
                str4 = null;
            }
            string2 = this.y.getResources().getString(in.swiggy.android.searchpagecommons.f.search_bar_content_desc, str4);
        } else {
            string2 = null;
        }
        j8 = j3 & 1572864;
        if (j8 == 0) {
            z13 = false;
        } else {
            z13 = false;
        }
        j9 = j3 & 1606146;
        if (j9 != 0) {
            string2 = null;
        } else if (!z5) {
            string2 = str3;
        }
        if ((j3 & 1572872) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.o0(this.x, jVar4);
            com.facebook.appevents.c.z0(this.x, z);
            kotlin.jvm.internal.m.i0(this.y, f3);
            com.facebook.appevents.c.o0(this.y, jVar3);
            in.swiggy.android.network.interceptors.v.E(this.y, f2);
            this.y.setTextSize(0, fFloatValue3);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.y, jVar2);
            in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.y, d4Var2, d4Var3);
            com.facebook.appevents.c.z0(this.A, z13);
            androidx.transition.h.S(this.C, Haptic.Weak, d4Var);
            in.swiggy.android.network.interceptors.v.E(this.E, fFloatValue);
            this.E.setDataModel(bVar3);
            com.facebook.appevents.c.o0(this.F, jVar5);
            in.swiggy.android.network.interceptors.v.B(this.F, iIntValue);
            in.swiggy.android.widget.grid.rxcards.view.di.b.x0(this.G, num);
        }
        if (j9 != 0) {
            this.y.setContentDescription(string2);
        }
        if ((j3 & 1574912) != 0) {
            this.y.setImeOptions(i4);
        }
        if ((j3 & 1605632) != 0) {
            com.bumptech.glide.d.y0(this.y, str2);
            com.facebook.appevents.c.W(this.y, string, null, null, null, null);
        }
        if (j28 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i12);
            in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.y);
            com.bumptech.glide.d.z0(this.y, null, this.L);
            ConstraintLayout constraintLayout2 = this.A;
            in.swiggy.android.network.interceptors.v.B(constraintLayout2, constraintLayout2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp));
            DlsIcon dlsIcon3 = this.C;
            com.facebook.appevents.c.W(dlsIcon3, dlsIcon3.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.C.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView2 = this.F;
            com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.commonapp.m.action_clear_edit_box), this.F.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
        }
        if ((j3 & 1572896) != 0) {
            in.swiggy.android.discovery.b.I(this.y, z11);
        }
        if ((j3 & j5) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.y, z10);
        }
        if ((j3 & 1573952) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.n.c(this.y, z9, i6);
        }
        if ((j3 & 1589248) != 0) {
            com.facebook.appevents.c.Z(this.z, i5);
        }
        if ((j3 & 1581056) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.x(this.A, z8, in.swiggy.android.commonapp.h.layout_search_query, in.swiggy.android.commonapp.h.veg_mode_view, bVar2, z2);
        }
        if ((j3 & 1835008) != 0) {
            boolean z41 = z7;
            com.facebook.appevents.c.z0(this.B, z41);
            com.facebook.appevents.c.z0(this.C, z41);
        }
        if ((j3 & 1572880) != 0) {
            Boolean bool4 = bool;
            com.facebook.appevents.ml.g.p(this.B, bool4);
            com.facebook.appevents.ml.g.p(this.F, bool4);
        }
        if ((j3 & 1573120) != 0) {
            DlsIcon dlsIcon4 = this.C;
            dlsIcon4.getClass();
            if (themeType == null) {
                themeType = ThemeType.DEFAULT;
            }
            dlsIcon4.d(themeType);
        }
        if ((j3 & 1572868) != 0) {
            kotlin.jvm.internal.m.d(this.D, i3);
            com.facebook.appevents.c.s0(this.D, z4);
        }
        if ((j3 & 1572865) != 0) {
            this.E.setContentDescription(str);
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.z0(this.F, z3);
        }
        if ((j3 & 1576960) != 0) {
            this.G.setDataModel(aVar);
        }
        if ((j3 & 1572992) != 0) {
            this.G.m(z12);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = FileUtils.ONE_MB;
        }
        C();
    }
}
