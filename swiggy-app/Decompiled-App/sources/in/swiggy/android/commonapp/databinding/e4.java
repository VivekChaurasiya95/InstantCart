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
public final class e4 extends androidx.databinding.z {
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
    public final com.google.android.exoplayer2.text.cea.i L;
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
    public e4(androidx.databinding.g gVar, View view) {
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
        this.L = new com.google.android.exoplayer2.text.cea.i(this, 21);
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

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:106:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0221  */
    /* JADX WARN: Code duplicated, block: B:108:0x0224  */
    /* JADX WARN: Code duplicated, block: B:111:0x022b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x0232  */
    /* JADX WARN: Code duplicated, block: B:116:0x023b  */
    /* JADX WARN: Code duplicated, block: B:118:0x023f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0244  */
    /* JADX WARN: Code duplicated, block: B:123:0x024c  */
    /* JADX WARN: Code duplicated, block: B:124:0x024f  */
    /* JADX WARN: Code duplicated, block: B:128:0x025a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x025c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0265  */
    /* JADX WARN: Code duplicated, block: B:133:0x0271  */
    /* JADX WARN: Code duplicated, block: B:134:0x0276  */
    /* JADX WARN: Code duplicated, block: B:135:0x027a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0284  */
    /* JADX WARN: Code duplicated, block: B:140:0x0288  */
    /* JADX WARN: Code duplicated, block: B:142:0x028d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0296  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:155:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:158:0x02df  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:166:0x02fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0300  */
    /* JADX WARN: Code duplicated, block: B:169:0x0307  */
    /* JADX WARN: Code duplicated, block: B:172:0x030e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0315  */
    /* JADX WARN: Code duplicated, block: B:177:0x031e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0320  */
    /* JADX WARN: Code duplicated, block: B:180:0x0325  */
    /* JADX WARN: Code duplicated, block: B:183:0x032e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0335  */
    /* JADX WARN: Code duplicated, block: B:186:0x033b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0344 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0346  */
    /* JADX WARN: Code duplicated, block: B:192:0x034b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0354  */
    /* JADX WARN: Code duplicated, block: B:196:0x0357  */
    /* JADX WARN: Code duplicated, block: B:200:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0362  */
    /* JADX WARN: Code duplicated, block: B:203:0x0367  */
    /* JADX WARN: Code duplicated, block: B:206:0x0370  */
    /* JADX WARN: Code duplicated, block: B:207:0x0377  */
    /* JADX WARN: Code duplicated, block: B:209:0x037a  */
    /* JADX WARN: Code duplicated, block: B:210:0x037f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0386 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0388  */
    /* JADX WARN: Code duplicated, block: B:216:0x038e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0398 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x039a  */
    /* JADX WARN: Code duplicated, block: B:221:0x039d  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:226:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:228:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:230:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:231:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:234:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:236:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:239:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:240:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:243:0x03fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:246:0x0404  */
    /* JADX WARN: Code duplicated, block: B:249:0x040d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0410  */
    /* JADX WARN: Code duplicated, block: B:254:0x0419 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:255:0x041b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0420  */
    /* JADX WARN: Code duplicated, block: B:260:0x0429  */
    /* JADX WARN: Code duplicated, block: B:261:0x046f  */
    /* JADX WARN: Code duplicated, block: B:289:0x054b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:290:0x054d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0550  */
    /* JADX WARN: Code duplicated, block: B:294:0x0558  */
    /* JADX WARN: Code duplicated, block: B:295:0x055f  */
    /* JADX WARN: Code duplicated, block: B:297:0x0575  */
    /* JADX WARN: Code duplicated, block: B:300:0x057e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x0581  */
    /* JADX WARN: Code duplicated, block: B:304:0x0586  */
    /* JADX WARN: Code duplicated, block: B:307:0x058d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:309:0x0590  */
    /* JADX WARN: Code duplicated, block: B:310:0x0593  */
    /* JADX WARN: Code duplicated, block: B:313:0x059a  */
    /* JADX WARN: Code duplicated, block: B:314:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:316:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:328:0x0621  */
    /* JADX WARN: Code duplicated, block: B:330:0x0639  */
    /* JADX WARN: Code duplicated, block: B:333:0x069e  */
    /* JADX WARN: Code duplicated, block: B:336:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:339:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:342:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:345:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:348:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:351:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:354:0x070b  */
    /* JADX WARN: Code duplicated, block: B:356:0x0712  */
    /* JADX WARN: Code duplicated, block: B:360:0x071f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0745  */
    /* JADX WARN: Code duplicated, block: B:371:0x0752  */
    /* JADX WARN: Code duplicated, block: B:374:0x075f  */
    /* JADX WARN: Code duplicated, block: B:381:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0172 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0174  */
    /* JADX WARN: Code duplicated, block: B:46:0x017a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0181  */
    /* JADX WARN: Code duplicated, block: B:50:0x0184  */
    /* JADX WARN: Code duplicated, block: B:52:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0189  */
    /* JADX WARN: Code duplicated, block: B:55:0x018f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0195  */
    /* JADX WARN: Code duplicated, block: B:58:0x0197  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01da  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0201 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0203  */
    /* JADX WARN: Code duplicated, block: B:98:0x0208  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        d4 d4Var;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar;
        in.swiggy.android.pageconfigs.d dVar;
        d4 d4Var2;
        in.swiggy.android.searchpagecommons.j jVar;
        int i2;
        in.swiggy.android.searchpagecommons.j jVar2;
        d4 d4Var3;
        boolean z;
        float f2;
        float f3;
        float f4;
        float f5;
        in.swiggy.android.searchpagecommons.j jVar3;
        boolean z2;
        String str;
        int i3;
        boolean z3;
        boolean z4;
        int i4;
        in.swiggy.android.pageconfigs.b bVar2;
        boolean z5;
        boolean z6;
        int i5;
        String str2;
        int i6;
        in.swiggy.android.searchpagecommons.j jVar4;
        boolean z7;
        boolean z8;
        int i7;
        ThemeType themeType;
        Boolean bool;
        boolean z9;
        boolean z10;
        in.swiggy.dls.componentkit.vegmode.a aVar;
        boolean z11;
        Integer num;
        String str3;
        boolean z12;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar3;
        boolean z13;
        String str4;
        String string;
        long j7;
        boolean z14;
        long j8;
        ObservableField observableField;
        String str5;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar4;
        in.swiggy.android.searchpagecommons.j jVar5;
        int i8;
        in.swiggy.android.searchpagecommons.j jVar6;
        d4 d4Var4;
        float f6;
        float f7;
        in.swiggy.android.searchpagecommons.j jVar7;
        d4 d4Var5;
        in.swiggy.android.searchpagecommons.j jVar8;
        d4 d4Var6;
        float f8;
        boolean z15;
        boolean z16;
        long j9;
        long j10;
        String str6;
        long j11;
        int i9;
        boolean z17;
        long j12;
        long j13;
        int i10;
        long j14;
        Boolean bool2;
        Boolean bool3;
        boolean z18;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar5;
        in.swiggy.android.pageconfigs.d dVar2;
        in.swiggy.dls.componentkit.vegmode.a aVar2;
        in.swiggy.android.pageconfigs.b bVar6;
        Integer num2;
        boolean z19;
        boolean z20;
        in.swiggy.android.pageconfigs.d dVar3;
        in.swiggy.dls.componentkit.vegmode.a aVar3;
        in.swiggy.android.pageconfigs.b bVar7;
        boolean z21;
        int i11;
        boolean z22;
        int iF;
        int i12;
        int i13;
        int i14;
        long j15;
        String string2;
        String str7;
        long j16;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField2;
        String str8;
        boolean zIsEmpty;
        SwiggyEditTextView swiggyEditTextView;
        Resources resources;
        int i15;
        long j17;
        ObservableInt observableInt;
        ObservableField observableField3;
        Integer num3;
        ObservableField observableField4;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean4;
        int i16;
        in.swiggy.android.pageconfigs.d dVar4;
        Integer num4;
        boolean z27;
        in.swiggy.android.pageconfigs.d dVar5;
        ObservableField observableField5;
        ObservableBoolean observableBoolean5;
        in.swiggy.android.pageconfigs.b bVar8;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableField observableField6;
        ObservableBoolean observableBoolean8;
        boolean z28;
        int i17;
        long j18;
        ObservableBoolean observableBoolean9;
        boolean z29;
        int i18;
        long j19;
        in.swiggy.dls.componentkit.searchbar.hint.b bVar9;
        in.swiggy.android.searchpagecommons.j jVar9;
        int iIntValue;
        in.swiggy.android.searchpagecommons.j jVar10;
        d4 d4Var7;
        float f9;
        float f10;
        float f11;
        in.swiggy.android.searchpagecommons.j jVar11;
        d4 d4Var8;
        in.swiggy.android.searchpagecommons.j jVar12;
        d4 d4Var9;
        boolean z30;
        float f12;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.searchpagecommons.o oVar = this.H;
        int i19 = 1;
        if ((2097151 & j2) != 0) {
            long j20 = j2 & 1572864;
            if (j20 != 0) {
                if (oVar != null) {
                    j3 = 1638400;
                    d4 d4Var10 = this.I;
                    if (d4Var10 == null) {
                        d4Var10 = new d4(2);
                        this.I = d4Var10;
                    }
                    d4Var10.b = oVar;
                    in.swiggy.android.searchpagecommons.j jVar13 = oVar.N0;
                    j4 = 134217728;
                    float fFloatValue = ((Number) oVar.Z.getF87262a()).floatValue();
                    d4Var9 = this.J;
                    if (d4Var9 == null) {
                        d4Var9 = new d4(0);
                        this.J = d4Var9;
                    }
                    d4Var9.b = oVar;
                    j5 = 268435456;
                    z30 = oVar.O;
                    float fFloatValue2 = ((Number) oVar.u0.getF87262a()).floatValue();
                    jVar10 = oVar.H0;
                    iIntValue = ((Number) oVar.Q.getF87262a()).intValue();
                    in.swiggy.android.searchpagecommons.j jVar14 = oVar.M0;
                    d4 d4Var11 = this.K;
                    if (d4Var11 == null) {
                        d4Var11 = new d4(1);
                        this.K = d4Var11;
                    }
                    d4Var11.b = oVar;
                    boolean z31 = oVar.O;
                    float fFloatValue3 = ((Number) oVar.t0.getF87262a()).floatValue();
                    float fFloatValue4 = ((Number) oVar.v0.getF87262a()).floatValue();
                    in.swiggy.dls.componentkit.searchbar.hint.b bVar10 = oVar.s0;
                    jVar9 = oVar.G0;
                    bVar9 = bVar10;
                    z15 = z31;
                    d4Var7 = d4Var11;
                    f9 = fFloatValue;
                    jVar12 = jVar13;
                    d4Var8 = d4Var10;
                    jVar11 = jVar14;
                    f11 = fFloatValue4;
                    f12 = fFloatValue2;
                    f10 = fFloatValue3;
                } else {
                    j3 = 1638400;
                    j4 = 134217728;
                    j5 = 268435456;
                    bVar9 = null;
                    jVar9 = null;
                    iIntValue = 0;
                    jVar10 = null;
                    d4Var7 = null;
                    f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f10 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f11 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    jVar11 = null;
                    d4Var8 = null;
                    jVar12 = null;
                    d4Var9 = null;
                    z30 = false;
                    f12 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z15 = false;
                }
                z16 = !z30;
                if (j20 != 0) {
                    j2 = !z30 ? j2 | 67108864 : j2 | 33554432;
                }
                i8 = iIntValue;
                d4Var6 = d4Var9;
                bVar4 = bVar9;
                jVar8 = jVar12;
                d4Var5 = d4Var8;
                jVar7 = jVar11;
                f2 = f11;
                f7 = f10;
                f6 = f12;
                f8 = f9;
                d4Var4 = d4Var7;
                jVar6 = jVar10;
                jVar5 = jVar9;
                j2 = j2;
            } else {
                i19 = 1;
                j3 = 1638400;
                j4 = 134217728;
                j5 = 268435456;
                bVar4 = null;
                jVar5 = null;
                i8 = 0;
                jVar6 = null;
                d4Var4 = null;
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                jVar7 = null;
                d4Var5 = null;
                jVar8 = null;
                d4Var6 = null;
                f8 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                z15 = false;
                z16 = false;
            }
            if ((j2 & 1572865) != 0) {
                j9 = j2;
                ObservableField observableField7 = oVar != null ? oVar.l0 : null;
                R(0, observableField7);
                String str9 = observableField7 != null ? (String) observableField7.e() : null;
                j10 = j9 & 1572868;
                str6 = str9;
                if (j10 != 0) {
                    if (oVar != null) {
                        observableBoolean9 = oVar.A0;
                    } else {
                        observableBoolean9 = null;
                    }
                    R(2, observableBoolean9);
                    if (observableBoolean9 != null) {
                        z29 = observableBoolean9.b;
                    } else {
                        z29 = false;
                    }
                    if (j10 != 0) {
                        if (z29) {
                            j19 = 16777216;
                        } else {
                            j19 = 8388608;
                        }
                        j9 |= j19;
                    }
                    if (z29) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    i9 = i18;
                    long j21 = j9;
                    z17 = z29;
                    j11 = j21;
                } else {
                    j11 = j9;
                    i9 = 0;
                    z17 = false;
                }
                j12 = j11 & 1572872;
                j13 = j11;
                if (j12 != 0) {
                    if (oVar != null) {
                        observableBoolean8 = oVar.B0;
                    } else {
                        observableBoolean8 = null;
                    }
                    R(3, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z28 = observableBoolean8.b;
                    } else {
                        z28 = false;
                    }
                    if (j12 != 0) {
                        if (z28) {
                            j18 = FileUtils.ONE_GB;
                        } else {
                            j18 = 536870912;
                        }
                        j13 |= j18;
                    }
                    if (z28) {
                        i17 = 0;
                    } else {
                        i17 = 8;
                    }
                    i10 = i17;
                    j11 = j13;
                } else {
                    i10 = 0;
                }
                if ((j11 & 1572880) != 0) {
                    j14 = j11;
                    if (oVar != null) {
                        observableField6 = oVar.J0;
                    } else {
                        observableField6 = null;
                    }
                    R(4, observableField6);
                    bool2 = observableField6 != null ? (Boolean) observableField6.e() : null;
                    if ((j14 & 1572896) != 0) {
                        if (oVar != null) {
                            observableBoolean7 = oVar.W;
                        } else {
                            observableBoolean7 = null;
                        }
                        bool3 = bool2;
                        R(5, observableBoolean7);
                        z18 = observableBoolean7 != null ? observableBoolean7.b : false;
                        if ((j14 & 1585280) != 0) {
                            if (oVar != null) {
                                dVar4 = oVar.f63865k;
                            } else {
                                dVar4 = null;
                            }
                            if ((j14 & 1572864) != 0 || dVar4 == null) {
                                num4 = null;
                            } else {
                                num4 = dVar4.f61598m;
                            }
                            if ((j14 & 1572992) != 0) {
                                num2 = num4;
                                if (dVar4 != null) {
                                    observableBoolean6 = dVar4.p;
                                } else {
                                    observableBoolean6 = null;
                                }
                                bVar5 = bVar4;
                                R(7, observableBoolean6);
                                z19 = observableBoolean6 != null ? observableBoolean6.b : false;
                                if ((j14 & 1581056) != 0) {
                                    if (dVar4 != null) {
                                        in.swiggy.android.pageconfigs.b bVar11 = dVar4.u;
                                        observableBoolean5 = dVar4.o;
                                        bVar8 = bVar11;
                                    } else {
                                        observableBoolean5 = null;
                                        bVar8 = null;
                                    }
                                    R(13, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                        z27 = observableBoolean5.b;
                                        bVar6 = bVar8;
                                    } else {
                                        bVar6 = bVar8;
                                        z27 = false;
                                    }
                                } else {
                                    z19 = z19;
                                    z27 = false;
                                    bVar6 = null;
                                }
                                if ((j14 & 1576960) != 0) {
                                    z20 = z27;
                                    if (dVar4 != null) {
                                        observableField5 = dVar4.v;
                                    } else {
                                        observableField5 = null;
                                    }
                                    dVar5 = dVar4;
                                    R(12, observableField5);
                                    if (observableField5 != null) {
                                        aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                        dVar2 = dVar5;
                                    }
                                } else {
                                    dVar5 = dVar4;
                                    z20 = z27;
                                }
                                dVar2 = dVar5;
                                aVar2 = null;
                            } else {
                                num2 = num4;
                                bVar5 = bVar4;
                            }
                            if ((j14 & 1581056) != 0) {
                                if (dVar4 != null) {
                                    in.swiggy.android.pageconfigs.b bVar12 = dVar4.u;
                                    observableBoolean5 = dVar4.o;
                                    bVar8 = bVar12;
                                } else {
                                    observableBoolean5 = null;
                                    bVar8 = null;
                                }
                                R(13, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    z27 = observableBoolean5.b;
                                    bVar6 = bVar8;
                                } else {
                                    bVar6 = bVar8;
                                    z27 = false;
                                }
                            } else {
                                z19 = z19;
                                z27 = false;
                                bVar6 = null;
                            }
                            if ((j14 & 1576960) != 0) {
                                z20 = z27;
                                if (dVar4 != null) {
                                    observableField5 = dVar4.v;
                                } else {
                                    observableField5 = null;
                                }
                                dVar5 = dVar4;
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    dVar2 = dVar5;
                                }
                            } else {
                                dVar5 = dVar4;
                                z20 = z27;
                            }
                            dVar2 = dVar5;
                            aVar2 = null;
                        } else {
                            z18 = z18;
                            bVar5 = bVar4;
                            dVar2 = null;
                            aVar2 = null;
                            bVar6 = null;
                            num2 = null;
                            z19 = false;
                            z20 = false;
                        }
                        if ((j14 & 1573952) != 0) {
                            dVar3 = dVar2;
                            if (oVar != null) {
                                ObservableInt observableInt3 = oVar.Y;
                                in.swiggy.dls.componentkit.vegmode.a aVar4 = aVar2;
                                observableBoolean4 = oVar.X;
                                observableInt2 = observableInt3;
                                aVar3 = aVar4;
                            } else {
                                aVar3 = aVar2;
                                observableInt2 = null;
                                observableBoolean4 = null;
                            }
                            bVar7 = bVar6;
                            R(6, observableInt2);
                            R(10, observableBoolean4);
                            if (observableInt2 != null) {
                                i16 = observableInt2.b;
                            } else {
                                i16 = 0;
                            }
                            if (observableBoolean4 != null) {
                                boolean z32 = observableBoolean4.b;
                                i11 = i16;
                                z21 = z32;
                            } else {
                                i11 = i16;
                                z21 = false;
                            }
                        } else {
                            dVar3 = dVar2;
                            aVar3 = aVar2;
                            bVar7 = bVar6;
                            z21 = false;
                            i11 = 0;
                        }
                        if ((j14 & 1573120) != 0) {
                            if (oVar != null) {
                                observableField4 = oVar.F0;
                            } else {
                                observableField4 = null;
                            }
                            z22 = z21;
                            R(8, observableField4);
                            themeType = observableField4 != null ? (ThemeType) observableField4.e() : null;
                            if ((j14 & 1574912) != 0) {
                                if (oVar != null) {
                                    observableField3 = oVar.k0;
                                } else {
                                    observableField3 = null;
                                }
                                R(11, observableField3);
                                if (observableField3 != null) {
                                    num3 = (Integer) observableField3.e();
                                } else {
                                    num3 = null;
                                }
                                iF = androidx.databinding.z.F(num3);
                            } else {
                                iF = 0;
                            }
                            if ((j14 & 1589248) != 0) {
                                if (oVar != null) {
                                    observableInt = oVar.R;
                                } else {
                                    observableInt = null;
                                }
                                i12 = iF;
                                R(14, observableInt);
                                i13 = observableInt != null ? observableInt.b : 0;
                                if ((j14 & 1606146) != 0) {
                                    if (oVar != null) {
                                        observableField2 = oVar.V;
                                    } else {
                                        observableField2 = null;
                                    }
                                    i14 = i13;
                                    R(15, observableField2);
                                    if (observableField2 != null) {
                                        str8 = (String) observableField2.e();
                                    } else {
                                        str8 = null;
                                    }
                                    if (str8 != null) {
                                        zIsEmpty = str8.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    if ((j14 & 1605632) != 0) {
                                        if (zIsEmpty) {
                                            j17 = 4194304;
                                        } else {
                                            j17 = 2097152;
                                        }
                                        j14 |= j17;
                                    }
                                    if ((j14 & 1606146) != 0) {
                                        if (zIsEmpty) {
                                            j14 |= j5;
                                        } else {
                                            j14 |= j4;
                                        }
                                    }
                                    if ((j14 & 1605632) != 0) {
                                        str7 = str8;
                                        swiggyEditTextView = this.y;
                                        if (zIsEmpty) {
                                            resources = swiggyEditTextView.getResources();
                                            i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                        } else {
                                            resources = swiggyEditTextView.getResources();
                                            i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                        }
                                        boolean z33 = zIsEmpty;
                                        string2 = resources.getString(i15);
                                        j15 = j14;
                                        z6 = z33;
                                    } else {
                                        str7 = str8;
                                        i11 = i11;
                                        j15 = j14;
                                        z6 = zIsEmpty;
                                        string2 = null;
                                    }
                                } else {
                                    i14 = i13;
                                    i11 = i11;
                                    j15 = j14;
                                    string2 = null;
                                    z6 = false;
                                    str7 = null;
                                }
                                j16 = j15;
                                if ((j15 & j3) == 0) {
                                    z23 = false;
                                } else {
                                    if (oVar != null) {
                                        observableBoolean3 = oVar.T;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(16, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z23 = observableBoolean3.b;
                                    } else {
                                        z23 = false;
                                    }
                                }
                                if ((j16 & 1703936) != 0) {
                                    if (oVar != null) {
                                        observableBoolean2 = oVar.I0;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    z24 = z23;
                                    R(17, observableBoolean2);
                                    z25 = observableBoolean2 != null ? observableBoolean2.b : false;
                                    if ((j16 & 1835008) != 0) {
                                        if (oVar != null) {
                                            observableBoolean = oVar.n0;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z26 = z25;
                                        R(18, observableBoolean);
                                        if (observableBoolean != null) {
                                            boolean z34 = observableBoolean.b;
                                            in.swiggy.android.pageconfigs.b bVar13 = bVar7;
                                            i7 = i9;
                                            str = str6;
                                            bVar2 = bVar13;
                                            d4Var = d4Var6;
                                            num = num2;
                                            z11 = z19;
                                            aVar = aVar3;
                                            str3 = str7;
                                            str2 = string2;
                                            jVar3 = jVar6;
                                            jVar4 = jVar7;
                                            z8 = z17;
                                            i2 = i10;
                                            z10 = z18;
                                            z3 = z20;
                                            dVar = dVar3;
                                            i5 = i12;
                                            i3 = i14;
                                            z9 = z34;
                                            f3 = f6;
                                            d4Var3 = d4Var5;
                                            z7 = z16;
                                            bool = bool3;
                                            bVar = bVar5;
                                            i4 = i11;
                                            i6 = i8;
                                            f4 = f7;
                                            z = z15;
                                            z4 = z22;
                                            z5 = z24;
                                            j6 = j16;
                                            jVar = jVar5;
                                            d4Var2 = d4Var4;
                                            jVar2 = jVar8;
                                            f5 = f8;
                                            z2 = z26;
                                        }
                                    } else {
                                        z26 = z25;
                                    }
                                    in.swiggy.android.pageconfigs.b bVar14 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar14;
                                    d4Var = d4Var6;
                                    num = num2;
                                    bVar = bVar5;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    i6 = i8;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = false;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z7 = z16;
                                    bool = bool3;
                                    i4 = i11;
                                    z2 = z26;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                } else {
                                    z24 = z23;
                                }
                                if ((j16 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z26 = z25;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z35 = observableBoolean.b;
                                        in.swiggy.android.pageconfigs.b bVar15 = bVar7;
                                        i7 = i9;
                                        str = str6;
                                        bVar2 = bVar15;
                                        d4Var = d4Var6;
                                        num = num2;
                                        z11 = z19;
                                        aVar = aVar3;
                                        str3 = str7;
                                        str2 = string2;
                                        jVar3 = jVar6;
                                        jVar4 = jVar7;
                                        z8 = z17;
                                        i2 = i10;
                                        z10 = z18;
                                        z3 = z20;
                                        dVar = dVar3;
                                        i5 = i12;
                                        i3 = i14;
                                        z9 = z35;
                                        f3 = f6;
                                        d4Var3 = d4Var5;
                                        z7 = z16;
                                        bool = bool3;
                                        bVar = bVar5;
                                        i4 = i11;
                                        i6 = i8;
                                        f4 = f7;
                                        z = z15;
                                        z4 = z22;
                                        z5 = z24;
                                        j6 = j16;
                                        jVar = jVar5;
                                        d4Var2 = d4Var4;
                                        jVar2 = jVar8;
                                        f5 = f8;
                                        z2 = z26;
                                    }
                                } else {
                                    z26 = z25;
                                }
                                in.swiggy.android.pageconfigs.b bVar16 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar16;
                                d4Var = d4Var6;
                                num = num2;
                                bVar = bVar5;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                i6 = i8;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = false;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                jVar2 = jVar8;
                                f5 = f8;
                                z7 = z16;
                                bool = bool3;
                                i4 = i11;
                                z2 = z26;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                            } else {
                                i12 = iF;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i14 = i13;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str8 = (String) observableField2.e();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    zIsEmpty = str8.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j14 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j17 = 4194304;
                                    } else {
                                        j17 = 2097152;
                                    }
                                    j14 |= j17;
                                }
                                if ((j14 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j14 |= j5;
                                    } else {
                                        j14 |= j4;
                                    }
                                }
                                if ((j14 & 1605632) != 0) {
                                    str7 = str8;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z36 = zIsEmpty;
                                    string2 = resources.getString(i15);
                                    j15 = j14;
                                    z6 = z36;
                                } else {
                                    str7 = str8;
                                    i11 = i11;
                                    j15 = j14;
                                    z6 = zIsEmpty;
                                    string2 = null;
                                }
                            } else {
                                i14 = i13;
                                i11 = i11;
                                j15 = j14;
                                string2 = null;
                                z6 = false;
                                str7 = null;
                            }
                            j16 = j15;
                            if ((j15 & j3) == 0) {
                                z23 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z23 = observableBoolean3.b;
                                } else {
                                    z23 = false;
                                }
                            }
                            if ((j16 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z24 = z23;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j16 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z26 = z25;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z37 = observableBoolean.b;
                                        in.swiggy.android.pageconfigs.b bVar17 = bVar7;
                                        i7 = i9;
                                        str = str6;
                                        bVar2 = bVar17;
                                        d4Var = d4Var6;
                                        num = num2;
                                        z11 = z19;
                                        aVar = aVar3;
                                        str3 = str7;
                                        str2 = string2;
                                        jVar3 = jVar6;
                                        jVar4 = jVar7;
                                        z8 = z17;
                                        i2 = i10;
                                        z10 = z18;
                                        z3 = z20;
                                        dVar = dVar3;
                                        i5 = i12;
                                        i3 = i14;
                                        z9 = z37;
                                        f3 = f6;
                                        d4Var3 = d4Var5;
                                        z7 = z16;
                                        bool = bool3;
                                        bVar = bVar5;
                                        i4 = i11;
                                        i6 = i8;
                                        f4 = f7;
                                        z = z15;
                                        z4 = z22;
                                        z5 = z24;
                                        j6 = j16;
                                        jVar = jVar5;
                                        d4Var2 = d4Var4;
                                        jVar2 = jVar8;
                                        f5 = f8;
                                        z2 = z26;
                                    }
                                } else {
                                    z26 = z25;
                                }
                                in.swiggy.android.pageconfigs.b bVar18 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar18;
                                d4Var = d4Var6;
                                num = num2;
                                bVar = bVar5;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                i6 = i8;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = false;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                jVar2 = jVar8;
                                f5 = f8;
                                z7 = z16;
                                bool = bool3;
                                i4 = i11;
                                z2 = z26;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                            } else {
                                z24 = z23;
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z38 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar19 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar19;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z38;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar110 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar110;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z22 = z21;
                        }
                        if ((j14 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num3 = (Integer) observableField3.e();
                            } else {
                                num3 = null;
                            }
                            iF = androidx.databinding.z.F(num3);
                        } else {
                            iF = 0;
                        }
                        if ((j14 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i12 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j14 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i14 = i13;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str8 = (String) observableField2.e();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    zIsEmpty = str8.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j14 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j17 = 4194304;
                                    } else {
                                        j17 = 2097152;
                                    }
                                    j14 |= j17;
                                }
                                if ((j14 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j14 |= j5;
                                    } else {
                                        j14 |= j4;
                                    }
                                }
                                if ((j14 & 1605632) != 0) {
                                    str7 = str8;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z39 = zIsEmpty;
                                    string2 = resources.getString(i15);
                                    j15 = j14;
                                    z6 = z39;
                                } else {
                                    str7 = str8;
                                    i11 = i11;
                                    j15 = j14;
                                    z6 = zIsEmpty;
                                    string2 = null;
                                }
                            } else {
                                i14 = i13;
                                i11 = i11;
                                j15 = j14;
                                string2 = null;
                                z6 = false;
                                str7 = null;
                            }
                            j16 = j15;
                            if ((j15 & j3) == 0) {
                                z23 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z23 = observableBoolean3.b;
                                } else {
                                    z23 = false;
                                }
                            }
                            if ((j16 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z24 = z23;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j16 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z26 = z25;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z310 = observableBoolean.b;
                                        in.swiggy.android.pageconfigs.b bVar111 = bVar7;
                                        i7 = i9;
                                        str = str6;
                                        bVar2 = bVar111;
                                        d4Var = d4Var6;
                                        num = num2;
                                        z11 = z19;
                                        aVar = aVar3;
                                        str3 = str7;
                                        str2 = string2;
                                        jVar3 = jVar6;
                                        jVar4 = jVar7;
                                        z8 = z17;
                                        i2 = i10;
                                        z10 = z18;
                                        z3 = z20;
                                        dVar = dVar3;
                                        i5 = i12;
                                        i3 = i14;
                                        z9 = z310;
                                        f3 = f6;
                                        d4Var3 = d4Var5;
                                        z7 = z16;
                                        bool = bool3;
                                        bVar = bVar5;
                                        i4 = i11;
                                        i6 = i8;
                                        f4 = f7;
                                        z = z15;
                                        z4 = z22;
                                        z5 = z24;
                                        j6 = j16;
                                        jVar = jVar5;
                                        d4Var2 = d4Var4;
                                        jVar2 = jVar8;
                                        f5 = f8;
                                        z2 = z26;
                                    }
                                } else {
                                    z26 = z25;
                                }
                                in.swiggy.android.pageconfigs.b bVar112 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar112;
                                d4Var = d4Var6;
                                num = num2;
                                bVar = bVar5;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                i6 = i8;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = false;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                jVar2 = jVar8;
                                f5 = f8;
                                z7 = z16;
                                bool = bool3;
                                i4 = i11;
                                z2 = z26;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                            } else {
                                z24 = z23;
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z311 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar113 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar113;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z311;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar114 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar114;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            i12 = iF;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z312 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z312;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z313 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar115 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar115;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z313;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar116 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar116;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z314 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar117 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar117;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z314;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar118 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar118;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        bool3 = bool2;
                    }
                    if ((j14 & 1585280) != 0) {
                        if (oVar != null) {
                            dVar4 = oVar.f63865k;
                        } else {
                            dVar4 = null;
                        }
                        if ((j14 & 1572864) != 0) {
                            num4 = null;
                        } else {
                            num4 = null;
                        }
                        if ((j14 & 1572992) != 0) {
                            num2 = num4;
                            if (dVar4 != null) {
                                observableBoolean6 = dVar4.p;
                            } else {
                                observableBoolean6 = null;
                            }
                            bVar5 = bVar4;
                            R(7, observableBoolean6);
                            if (observableBoolean6 != null) {
                            }
                            if ((j14 & 1581056) != 0) {
                                if (dVar4 != null) {
                                    in.swiggy.android.pageconfigs.b bVar119 = dVar4.u;
                                    observableBoolean5 = dVar4.o;
                                    bVar8 = bVar119;
                                } else {
                                    observableBoolean5 = null;
                                    bVar8 = null;
                                }
                                R(13, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    z27 = observableBoolean5.b;
                                    bVar6 = bVar8;
                                } else {
                                    bVar6 = bVar8;
                                    z27 = false;
                                }
                            } else {
                                z19 = z19;
                                z27 = false;
                                bVar6 = null;
                            }
                            if ((j14 & 1576960) != 0) {
                                z20 = z27;
                                if (dVar4 != null) {
                                    observableField5 = dVar4.v;
                                } else {
                                    observableField5 = null;
                                }
                                dVar5 = dVar4;
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    dVar2 = dVar5;
                                }
                            } else {
                                dVar5 = dVar4;
                                z20 = z27;
                            }
                            dVar2 = dVar5;
                            aVar2 = null;
                        } else {
                            num2 = num4;
                            bVar5 = bVar4;
                        }
                        if ((j14 & 1581056) != 0) {
                            if (dVar4 != null) {
                                in.swiggy.android.pageconfigs.b bVar1110 = dVar4.u;
                                observableBoolean5 = dVar4.o;
                                bVar8 = bVar1110;
                            } else {
                                observableBoolean5 = null;
                                bVar8 = null;
                            }
                            R(13, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z27 = observableBoolean5.b;
                                bVar6 = bVar8;
                            } else {
                                bVar6 = bVar8;
                                z27 = false;
                            }
                        } else {
                            z19 = z19;
                            z27 = false;
                            bVar6 = null;
                        }
                        if ((j14 & 1576960) != 0) {
                            z20 = z27;
                            if (dVar4 != null) {
                                observableField5 = dVar4.v;
                            } else {
                                observableField5 = null;
                            }
                            dVar5 = dVar4;
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                dVar2 = dVar5;
                            }
                        } else {
                            dVar5 = dVar4;
                            z20 = z27;
                        }
                        dVar2 = dVar5;
                        aVar2 = null;
                    } else {
                        z18 = z18;
                        bVar5 = bVar4;
                        dVar2 = null;
                        aVar2 = null;
                        bVar6 = null;
                        num2 = null;
                        z19 = false;
                        z20 = false;
                    }
                    if ((j14 & 1573952) != 0) {
                        dVar3 = dVar2;
                        if (oVar != null) {
                            ObservableInt observableInt4 = oVar.Y;
                            in.swiggy.dls.componentkit.vegmode.a aVar5 = aVar2;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt4;
                            aVar3 = aVar5;
                        } else {
                            aVar3 = aVar2;
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        bVar7 = bVar6;
                        R(6, observableInt2);
                        R(10, observableBoolean4);
                        if (observableInt2 != null) {
                            i16 = observableInt2.b;
                        } else {
                            i16 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z315 = observableBoolean4.b;
                            i11 = i16;
                            z21 = z315;
                        } else {
                            i11 = i16;
                            z21 = false;
                        }
                    } else {
                        dVar3 = dVar2;
                        aVar3 = aVar2;
                        bVar7 = bVar6;
                        z21 = false;
                        i11 = 0;
                    }
                    if ((j14 & 1573120) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.F0;
                        } else {
                            observableField4 = null;
                        }
                        z22 = z21;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j14 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num3 = (Integer) observableField3.e();
                            } else {
                                num3 = null;
                            }
                            iF = androidx.databinding.z.F(num3);
                        } else {
                            iF = 0;
                        }
                        if ((j14 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i12 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j14 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i14 = i13;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str8 = (String) observableField2.e();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    zIsEmpty = str8.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j14 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j17 = 4194304;
                                    } else {
                                        j17 = 2097152;
                                    }
                                    j14 |= j17;
                                }
                                if ((j14 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j14 |= j5;
                                    } else {
                                        j14 |= j4;
                                    }
                                }
                                if ((j14 & 1605632) != 0) {
                                    str7 = str8;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z316 = zIsEmpty;
                                    string2 = resources.getString(i15);
                                    j15 = j14;
                                    z6 = z316;
                                } else {
                                    str7 = str8;
                                    i11 = i11;
                                    j15 = j14;
                                    z6 = zIsEmpty;
                                    string2 = null;
                                }
                            } else {
                                i14 = i13;
                                i11 = i11;
                                j15 = j14;
                                string2 = null;
                                z6 = false;
                                str7 = null;
                            }
                            j16 = j15;
                            if ((j15 & j3) == 0) {
                                z23 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z23 = observableBoolean3.b;
                                } else {
                                    z23 = false;
                                }
                            }
                            if ((j16 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z24 = z23;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j16 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z26 = z25;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z317 = observableBoolean.b;
                                        in.swiggy.android.pageconfigs.b bVar1111 = bVar7;
                                        i7 = i9;
                                        str = str6;
                                        bVar2 = bVar1111;
                                        d4Var = d4Var6;
                                        num = num2;
                                        z11 = z19;
                                        aVar = aVar3;
                                        str3 = str7;
                                        str2 = string2;
                                        jVar3 = jVar6;
                                        jVar4 = jVar7;
                                        z8 = z17;
                                        i2 = i10;
                                        z10 = z18;
                                        z3 = z20;
                                        dVar = dVar3;
                                        i5 = i12;
                                        i3 = i14;
                                        z9 = z317;
                                        f3 = f6;
                                        d4Var3 = d4Var5;
                                        z7 = z16;
                                        bool = bool3;
                                        bVar = bVar5;
                                        i4 = i11;
                                        i6 = i8;
                                        f4 = f7;
                                        z = z15;
                                        z4 = z22;
                                        z5 = z24;
                                        j6 = j16;
                                        jVar = jVar5;
                                        d4Var2 = d4Var4;
                                        jVar2 = jVar8;
                                        f5 = f8;
                                        z2 = z26;
                                    }
                                } else {
                                    z26 = z25;
                                }
                                in.swiggy.android.pageconfigs.b bVar1112 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1112;
                                d4Var = d4Var6;
                                num = num2;
                                bVar = bVar5;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                i6 = i8;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = false;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                jVar2 = jVar8;
                                f5 = f8;
                                z7 = z16;
                                bool = bool3;
                                i4 = i11;
                                z2 = z26;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                            } else {
                                z24 = z23;
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z318 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar1113 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar1113;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z318;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar1114 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1114;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            i12 = iF;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z319 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z319;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z3110 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar1115 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar1115;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z3110;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar1116 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1116;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z3111 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1117 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1117;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z3111;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1118 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1118;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z22 = z21;
                    }
                    if ((j14 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num3 = (Integer) observableField3.e();
                        } else {
                            num3 = null;
                        }
                        iF = androidx.databinding.z.F(num3);
                    } else {
                        iF = 0;
                    }
                    if ((j14 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i12 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z3112 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z3112;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z3113 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar1119 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar1119;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z3113;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar11110 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11110;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z3114 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar11111 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar11111;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z3114;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11112 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11112;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        i12 = iF;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3115 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z3115;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z3116 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar11113 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar11113;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z3116;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11114 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11114;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z3117 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11115 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11115;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z3117;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11116 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11116;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    j14 = j11;
                }
                if ((j14 & 1572896) != 0) {
                    if (oVar != null) {
                        observableBoolean7 = oVar.W;
                    } else {
                        observableBoolean7 = null;
                    }
                    bool3 = bool2;
                    R(5, observableBoolean7);
                    if (observableBoolean7 != null) {
                    }
                    if ((j14 & 1585280) != 0) {
                        if (oVar != null) {
                            dVar4 = oVar.f63865k;
                        } else {
                            dVar4 = null;
                        }
                        if ((j14 & 1572864) != 0) {
                            num4 = null;
                        } else {
                            num4 = null;
                        }
                        if ((j14 & 1572992) != 0) {
                            num2 = num4;
                            if (dVar4 != null) {
                                observableBoolean6 = dVar4.p;
                            } else {
                                observableBoolean6 = null;
                            }
                            bVar5 = bVar4;
                            R(7, observableBoolean6);
                            if (observableBoolean6 != null) {
                            }
                            if ((j14 & 1581056) != 0) {
                                if (dVar4 != null) {
                                    in.swiggy.android.pageconfigs.b bVar11117 = dVar4.u;
                                    observableBoolean5 = dVar4.o;
                                    bVar8 = bVar11117;
                                } else {
                                    observableBoolean5 = null;
                                    bVar8 = null;
                                }
                                R(13, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    z27 = observableBoolean5.b;
                                    bVar6 = bVar8;
                                } else {
                                    bVar6 = bVar8;
                                    z27 = false;
                                }
                            } else {
                                z19 = z19;
                                z27 = false;
                                bVar6 = null;
                            }
                            if ((j14 & 1576960) != 0) {
                                z20 = z27;
                                if (dVar4 != null) {
                                    observableField5 = dVar4.v;
                                } else {
                                    observableField5 = null;
                                }
                                dVar5 = dVar4;
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    dVar2 = dVar5;
                                }
                            } else {
                                dVar5 = dVar4;
                                z20 = z27;
                            }
                            dVar2 = dVar5;
                            aVar2 = null;
                        } else {
                            num2 = num4;
                            bVar5 = bVar4;
                        }
                        if ((j14 & 1581056) != 0) {
                            if (dVar4 != null) {
                                in.swiggy.android.pageconfigs.b bVar11118 = dVar4.u;
                                observableBoolean5 = dVar4.o;
                                bVar8 = bVar11118;
                            } else {
                                observableBoolean5 = null;
                                bVar8 = null;
                            }
                            R(13, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z27 = observableBoolean5.b;
                                bVar6 = bVar8;
                            } else {
                                bVar6 = bVar8;
                                z27 = false;
                            }
                        } else {
                            z19 = z19;
                            z27 = false;
                            bVar6 = null;
                        }
                        if ((j14 & 1576960) != 0) {
                            z20 = z27;
                            if (dVar4 != null) {
                                observableField5 = dVar4.v;
                            } else {
                                observableField5 = null;
                            }
                            dVar5 = dVar4;
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                dVar2 = dVar5;
                            }
                        } else {
                            dVar5 = dVar4;
                            z20 = z27;
                        }
                        dVar2 = dVar5;
                        aVar2 = null;
                    } else {
                        z18 = z18;
                        bVar5 = bVar4;
                        dVar2 = null;
                        aVar2 = null;
                        bVar6 = null;
                        num2 = null;
                        z19 = false;
                        z20 = false;
                    }
                    if ((j14 & 1573952) != 0) {
                        dVar3 = dVar2;
                        if (oVar != null) {
                            ObservableInt observableInt5 = oVar.Y;
                            in.swiggy.dls.componentkit.vegmode.a aVar6 = aVar2;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt5;
                            aVar3 = aVar6;
                        } else {
                            aVar3 = aVar2;
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        bVar7 = bVar6;
                        R(6, observableInt2);
                        R(10, observableBoolean4);
                        if (observableInt2 != null) {
                            i16 = observableInt2.b;
                        } else {
                            i16 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z3118 = observableBoolean4.b;
                            i11 = i16;
                            z21 = z3118;
                        } else {
                            i11 = i16;
                            z21 = false;
                        }
                    } else {
                        dVar3 = dVar2;
                        aVar3 = aVar2;
                        bVar7 = bVar6;
                        z21 = false;
                        i11 = 0;
                    }
                    if ((j14 & 1573120) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.F0;
                        } else {
                            observableField4 = null;
                        }
                        z22 = z21;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j14 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num3 = (Integer) observableField3.e();
                            } else {
                                num3 = null;
                            }
                            iF = androidx.databinding.z.F(num3);
                        } else {
                            iF = 0;
                        }
                        if ((j14 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i12 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j14 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i14 = i13;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str8 = (String) observableField2.e();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    zIsEmpty = str8.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j14 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j17 = 4194304;
                                    } else {
                                        j17 = 2097152;
                                    }
                                    j14 |= j17;
                                }
                                if ((j14 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j14 |= j5;
                                    } else {
                                        j14 |= j4;
                                    }
                                }
                                if ((j14 & 1605632) != 0) {
                                    str7 = str8;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z3119 = zIsEmpty;
                                    string2 = resources.getString(i15);
                                    j15 = j14;
                                    z6 = z3119;
                                } else {
                                    str7 = str8;
                                    i11 = i11;
                                    j15 = j14;
                                    z6 = zIsEmpty;
                                    string2 = null;
                                }
                            } else {
                                i14 = i13;
                                i11 = i11;
                                j15 = j14;
                                string2 = null;
                                z6 = false;
                                str7 = null;
                            }
                            j16 = j15;
                            if ((j15 & j3) == 0) {
                                z23 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z23 = observableBoolean3.b;
                                } else {
                                    z23 = false;
                                }
                            }
                            if ((j16 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z24 = z23;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j16 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z26 = z25;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z31110 = observableBoolean.b;
                                        in.swiggy.android.pageconfigs.b bVar11119 = bVar7;
                                        i7 = i9;
                                        str = str6;
                                        bVar2 = bVar11119;
                                        d4Var = d4Var6;
                                        num = num2;
                                        z11 = z19;
                                        aVar = aVar3;
                                        str3 = str7;
                                        str2 = string2;
                                        jVar3 = jVar6;
                                        jVar4 = jVar7;
                                        z8 = z17;
                                        i2 = i10;
                                        z10 = z18;
                                        z3 = z20;
                                        dVar = dVar3;
                                        i5 = i12;
                                        i3 = i14;
                                        z9 = z31110;
                                        f3 = f6;
                                        d4Var3 = d4Var5;
                                        z7 = z16;
                                        bool = bool3;
                                        bVar = bVar5;
                                        i4 = i11;
                                        i6 = i8;
                                        f4 = f7;
                                        z = z15;
                                        z4 = z22;
                                        z5 = z24;
                                        j6 = j16;
                                        jVar = jVar5;
                                        d4Var2 = d4Var4;
                                        jVar2 = jVar8;
                                        f5 = f8;
                                        z2 = z26;
                                    }
                                } else {
                                    z26 = z25;
                                }
                                in.swiggy.android.pageconfigs.b bVar111110 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111110;
                                d4Var = d4Var6;
                                num = num2;
                                bVar = bVar5;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                i6 = i8;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = false;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                jVar2 = jVar8;
                                f5 = f8;
                                z7 = z16;
                                bool = bool3;
                                i4 = i11;
                                z2 = z26;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                            } else {
                                z24 = z23;
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z31111 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111111 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111111;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z31111;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar111112 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111112;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            i12 = iF;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z31112 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z31112;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z31113 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111113 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111113;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z31113;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar111114 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111114;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31114 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar111115 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111115;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31114;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar111116 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar111116;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z22 = z21;
                    }
                    if ((j14 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num3 = (Integer) observableField3.e();
                        } else {
                            num3 = null;
                        }
                        iF = androidx.databinding.z.F(num3);
                    } else {
                        iF = 0;
                    }
                    if ((j14 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i12 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z31115 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z31115;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z31116 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111117 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111117;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z31116;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar111118 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111118;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31117 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar111119 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111119;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31117;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1111110 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111110;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        i12 = iF;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z31118 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z31118;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31119 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111111 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111111;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31119;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1111112 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111112;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z311110 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar1111113 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111113;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z311110;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar1111114 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar1111114;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    bool3 = bool2;
                }
                if ((j14 & 1585280) != 0) {
                    if (oVar != null) {
                        dVar4 = oVar.f63865k;
                    } else {
                        dVar4 = null;
                    }
                    if ((j14 & 1572864) != 0) {
                        num4 = null;
                    } else {
                        num4 = null;
                    }
                    if ((j14 & 1572992) != 0) {
                        num2 = num4;
                        if (dVar4 != null) {
                            observableBoolean6 = dVar4.p;
                        } else {
                            observableBoolean6 = null;
                        }
                        bVar5 = bVar4;
                        R(7, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j14 & 1581056) != 0) {
                            if (dVar4 != null) {
                                in.swiggy.android.pageconfigs.b bVar111120 = dVar4.u;
                                observableBoolean5 = dVar4.o;
                                bVar8 = bVar111120;
                            } else {
                                observableBoolean5 = null;
                                bVar8 = null;
                            }
                            R(13, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z27 = observableBoolean5.b;
                                bVar6 = bVar8;
                            } else {
                                bVar6 = bVar8;
                                z27 = false;
                            }
                        } else {
                            z19 = z19;
                            z27 = false;
                            bVar6 = null;
                        }
                        if ((j14 & 1576960) != 0) {
                            z20 = z27;
                            if (dVar4 != null) {
                                observableField5 = dVar4.v;
                            } else {
                                observableField5 = null;
                            }
                            dVar5 = dVar4;
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                dVar2 = dVar5;
                            }
                        } else {
                            dVar5 = dVar4;
                            z20 = z27;
                        }
                        dVar2 = dVar5;
                        aVar2 = null;
                    } else {
                        num2 = num4;
                        bVar5 = bVar4;
                    }
                    if ((j14 & 1581056) != 0) {
                        if (dVar4 != null) {
                            in.swiggy.android.pageconfigs.b bVar111121 = dVar4.u;
                            observableBoolean5 = dVar4.o;
                            bVar8 = bVar111121;
                        } else {
                            observableBoolean5 = null;
                            bVar8 = null;
                        }
                        R(13, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z27 = observableBoolean5.b;
                            bVar6 = bVar8;
                        } else {
                            bVar6 = bVar8;
                            z27 = false;
                        }
                    } else {
                        z19 = z19;
                        z27 = false;
                        bVar6 = null;
                    }
                    if ((j14 & 1576960) != 0) {
                        z20 = z27;
                        if (dVar4 != null) {
                            observableField5 = dVar4.v;
                        } else {
                            observableField5 = null;
                        }
                        dVar5 = dVar4;
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            dVar2 = dVar5;
                        }
                    } else {
                        dVar5 = dVar4;
                        z20 = z27;
                    }
                    dVar2 = dVar5;
                    aVar2 = null;
                } else {
                    z18 = z18;
                    bVar5 = bVar4;
                    dVar2 = null;
                    aVar2 = null;
                    bVar6 = null;
                    num2 = null;
                    z19 = false;
                    z20 = false;
                }
                if ((j14 & 1573952) != 0) {
                    dVar3 = dVar2;
                    if (oVar != null) {
                        ObservableInt observableInt6 = oVar.Y;
                        in.swiggy.dls.componentkit.vegmode.a aVar7 = aVar2;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt6;
                        aVar3 = aVar7;
                    } else {
                        aVar3 = aVar2;
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    bVar7 = bVar6;
                    R(6, observableInt2);
                    R(10, observableBoolean4);
                    if (observableInt2 != null) {
                        i16 = observableInt2.b;
                    } else {
                        i16 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z31120 = observableBoolean4.b;
                        i11 = i16;
                        z21 = z31120;
                    } else {
                        i11 = i16;
                        z21 = false;
                    }
                } else {
                    dVar3 = dVar2;
                    aVar3 = aVar2;
                    bVar7 = bVar6;
                    z21 = false;
                    i11 = 0;
                }
                if ((j14 & 1573120) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.F0;
                    } else {
                        observableField4 = null;
                    }
                    z22 = z21;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j14 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num3 = (Integer) observableField3.e();
                        } else {
                            num3 = null;
                        }
                        iF = androidx.databinding.z.F(num3);
                    } else {
                        iF = 0;
                    }
                    if ((j14 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i12 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z311111 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z311111;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z311112 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar1111115 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar1111115;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z311112;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar1111116 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111116;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z311113 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111117 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111117;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z311113;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1111118 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111118;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        i12 = iF;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z311114 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z311114;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z311115 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111119 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111119;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z311115;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11111110 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111110;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z311116 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z311116;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111112 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111112;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z22 = z21;
                }
                if ((j14 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num3 = (Integer) observableField3.e();
                    } else {
                        num3 = null;
                    }
                    iF = androidx.databinding.z.F(num3);
                } else {
                    iF = 0;
                }
                if ((j14 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i12 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z311117 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z311117;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z311118 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar11111113 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar11111113;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z311118;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11111114 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111114;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z311119 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111115 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111115;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z311119;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111116 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111116;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    i12 = iF;
                }
                if ((j14 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i13;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                        zIsEmpty = str8.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j14 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j17 = 4194304;
                        } else {
                            j17 = 2097152;
                        }
                        j14 |= j17;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j14 |= j5;
                        } else {
                            j14 |= j4;
                        }
                    }
                    if ((j14 & 1605632) != 0) {
                        str7 = str8;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z3111110 = zIsEmpty;
                        string2 = resources.getString(i15);
                        j15 = j14;
                        z6 = z3111110;
                    } else {
                        str7 = str8;
                        i11 = i11;
                        j15 = j14;
                        z6 = zIsEmpty;
                        string2 = null;
                    }
                } else {
                    i14 = i13;
                    i11 = i11;
                    j15 = j14;
                    string2 = null;
                    z6 = false;
                    str7 = null;
                }
                j16 = j15;
                if ((j15 & j3) == 0) {
                    z23 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z23 = observableBoolean3.b;
                    } else {
                        z23 = false;
                    }
                }
                if ((j16 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z24 = z23;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z3111111 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111117 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111117;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z3111111;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111118 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111118;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z24 = z23;
                }
                if ((j16 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z26 = z25;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z3111112 = observableBoolean.b;
                        in.swiggy.android.pageconfigs.b bVar11111119 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111119;
                        d4Var = d4Var6;
                        num = num2;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = z3111112;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        z7 = z16;
                        bool = bool3;
                        bVar = bVar5;
                        i4 = i11;
                        i6 = i8;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        jVar2 = jVar8;
                        f5 = f8;
                        z2 = z26;
                    }
                } else {
                    z26 = z25;
                }
                in.swiggy.android.pageconfigs.b bVar111111110 = bVar7;
                i7 = i9;
                str = str6;
                bVar2 = bVar111111110;
                d4Var = d4Var6;
                num = num2;
                bVar = bVar5;
                z11 = z19;
                aVar = aVar3;
                str3 = str7;
                str2 = string2;
                i6 = i8;
                jVar3 = jVar6;
                jVar4 = jVar7;
                z8 = z17;
                i2 = i10;
                z10 = z18;
                z3 = z20;
                dVar = dVar3;
                i5 = i12;
                i3 = i14;
                z9 = false;
                jVar = jVar5;
                d4Var2 = d4Var4;
                f3 = f6;
                d4Var3 = d4Var5;
                jVar2 = jVar8;
                f5 = f8;
                z7 = z16;
                bool = bool3;
                i4 = i11;
                z2 = z26;
                f4 = f7;
                z = z15;
                z4 = z22;
                z5 = z24;
                j6 = j16;
            } else {
                j9 = j2;
            }
            j10 = j9 & 1572868;
            str6 = str9;
            if (j10 != 0) {
                if (oVar != null) {
                    observableBoolean9 = oVar.A0;
                } else {
                    observableBoolean9 = null;
                }
                R(2, observableBoolean9);
                if (observableBoolean9 != null) {
                    z29 = observableBoolean9.b;
                } else {
                    z29 = false;
                }
                if (j10 != 0) {
                    if (z29) {
                        j19 = 16777216;
                    } else {
                        j19 = 8388608;
                    }
                    j9 |= j19;
                }
                if (z29) {
                    i18 = 0;
                } else {
                    i18 = 8;
                }
                i9 = i18;
                long j22 = j9;
                z17 = z29;
                j11 = j22;
            } else {
                j11 = j9;
                i9 = 0;
                z17 = false;
            }
            j12 = j11 & 1572872;
            j13 = j11;
            if (j12 != 0) {
                if (oVar != null) {
                    observableBoolean8 = oVar.B0;
                } else {
                    observableBoolean8 = null;
                }
                R(3, observableBoolean8);
                if (observableBoolean8 != null) {
                    z28 = observableBoolean8.b;
                } else {
                    z28 = false;
                }
                if (j12 != 0) {
                    if (z28) {
                        j18 = FileUtils.ONE_GB;
                    } else {
                        j18 = 536870912;
                    }
                    j13 |= j18;
                }
                if (z28) {
                    i17 = 0;
                } else {
                    i17 = 8;
                }
                i10 = i17;
                j11 = j13;
            } else {
                i10 = 0;
            }
            if ((j11 & 1572880) != 0) {
                j14 = j11;
                if (oVar != null) {
                    observableField6 = oVar.J0;
                } else {
                    observableField6 = null;
                }
                R(4, observableField6);
                if (observableField6 != null) {
                }
                if ((j14 & 1572896) != 0) {
                    if (oVar != null) {
                        observableBoolean7 = oVar.W;
                    } else {
                        observableBoolean7 = null;
                    }
                    bool3 = bool2;
                    R(5, observableBoolean7);
                    if (observableBoolean7 != null) {
                    }
                    if ((j14 & 1585280) != 0) {
                        if (oVar != null) {
                            dVar4 = oVar.f63865k;
                        } else {
                            dVar4 = null;
                        }
                        if ((j14 & 1572864) != 0) {
                            num4 = null;
                        } else {
                            num4 = null;
                        }
                        if ((j14 & 1572992) != 0) {
                            num2 = num4;
                            if (dVar4 != null) {
                                observableBoolean6 = dVar4.p;
                            } else {
                                observableBoolean6 = null;
                            }
                            bVar5 = bVar4;
                            R(7, observableBoolean6);
                            if (observableBoolean6 != null) {
                            }
                            if ((j14 & 1581056) != 0) {
                                if (dVar4 != null) {
                                    in.swiggy.android.pageconfigs.b bVar111122 = dVar4.u;
                                    observableBoolean5 = dVar4.o;
                                    bVar8 = bVar111122;
                                } else {
                                    observableBoolean5 = null;
                                    bVar8 = null;
                                }
                                R(13, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    z27 = observableBoolean5.b;
                                    bVar6 = bVar8;
                                } else {
                                    bVar6 = bVar8;
                                    z27 = false;
                                }
                            } else {
                                z19 = z19;
                                z27 = false;
                                bVar6 = null;
                            }
                            if ((j14 & 1576960) != 0) {
                                z20 = z27;
                                if (dVar4 != null) {
                                    observableField5 = dVar4.v;
                                } else {
                                    observableField5 = null;
                                }
                                dVar5 = dVar4;
                                R(12, observableField5);
                                if (observableField5 != null) {
                                    aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                    dVar2 = dVar5;
                                }
                            } else {
                                dVar5 = dVar4;
                                z20 = z27;
                            }
                            dVar2 = dVar5;
                            aVar2 = null;
                        } else {
                            num2 = num4;
                            bVar5 = bVar4;
                        }
                        if ((j14 & 1581056) != 0) {
                            if (dVar4 != null) {
                                in.swiggy.android.pageconfigs.b bVar111123 = dVar4.u;
                                observableBoolean5 = dVar4.o;
                                bVar8 = bVar111123;
                            } else {
                                observableBoolean5 = null;
                                bVar8 = null;
                            }
                            R(13, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z27 = observableBoolean5.b;
                                bVar6 = bVar8;
                            } else {
                                bVar6 = bVar8;
                                z27 = false;
                            }
                        } else {
                            z19 = z19;
                            z27 = false;
                            bVar6 = null;
                        }
                        if ((j14 & 1576960) != 0) {
                            z20 = z27;
                            if (dVar4 != null) {
                                observableField5 = dVar4.v;
                            } else {
                                observableField5 = null;
                            }
                            dVar5 = dVar4;
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                dVar2 = dVar5;
                            }
                        } else {
                            dVar5 = dVar4;
                            z20 = z27;
                        }
                        dVar2 = dVar5;
                        aVar2 = null;
                    } else {
                        z18 = z18;
                        bVar5 = bVar4;
                        dVar2 = null;
                        aVar2 = null;
                        bVar6 = null;
                        num2 = null;
                        z19 = false;
                        z20 = false;
                    }
                    if ((j14 & 1573952) != 0) {
                        dVar3 = dVar2;
                        if (oVar != null) {
                            ObservableInt observableInt7 = oVar.Y;
                            in.swiggy.dls.componentkit.vegmode.a aVar8 = aVar2;
                            observableBoolean4 = oVar.X;
                            observableInt2 = observableInt7;
                            aVar3 = aVar8;
                        } else {
                            aVar3 = aVar2;
                            observableInt2 = null;
                            observableBoolean4 = null;
                        }
                        bVar7 = bVar6;
                        R(6, observableInt2);
                        R(10, observableBoolean4);
                        if (observableInt2 != null) {
                            i16 = observableInt2.b;
                        } else {
                            i16 = 0;
                        }
                        if (observableBoolean4 != null) {
                            boolean z31121 = observableBoolean4.b;
                            i11 = i16;
                            z21 = z31121;
                        } else {
                            i11 = i16;
                            z21 = false;
                        }
                    } else {
                        dVar3 = dVar2;
                        aVar3 = aVar2;
                        bVar7 = bVar6;
                        z21 = false;
                        i11 = 0;
                    }
                    if ((j14 & 1573120) != 0) {
                        if (oVar != null) {
                            observableField4 = oVar.F0;
                        } else {
                            observableField4 = null;
                        }
                        z22 = z21;
                        R(8, observableField4);
                        if (observableField4 != null) {
                        }
                        if ((j14 & 1574912) != 0) {
                            if (oVar != null) {
                                observableField3 = oVar.k0;
                            } else {
                                observableField3 = null;
                            }
                            R(11, observableField3);
                            if (observableField3 != null) {
                                num3 = (Integer) observableField3.e();
                            } else {
                                num3 = null;
                            }
                            iF = androidx.databinding.z.F(num3);
                        } else {
                            iF = 0;
                        }
                        if ((j14 & 1589248) != 0) {
                            if (oVar != null) {
                                observableInt = oVar.R;
                            } else {
                                observableInt = null;
                            }
                            i12 = iF;
                            R(14, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j14 & 1606146) != 0) {
                                if (oVar != null) {
                                    observableField2 = oVar.V;
                                } else {
                                    observableField2 = null;
                                }
                                i14 = i13;
                                R(15, observableField2);
                                if (observableField2 != null) {
                                    str8 = (String) observableField2.e();
                                } else {
                                    str8 = null;
                                }
                                if (str8 != null) {
                                    zIsEmpty = str8.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j14 & 1605632) != 0) {
                                    if (zIsEmpty) {
                                        j17 = 4194304;
                                    } else {
                                        j17 = 2097152;
                                    }
                                    j14 |= j17;
                                }
                                if ((j14 & 1606146) != 0) {
                                    if (zIsEmpty) {
                                        j14 |= j5;
                                    } else {
                                        j14 |= j4;
                                    }
                                }
                                if ((j14 & 1605632) != 0) {
                                    str7 = str8;
                                    swiggyEditTextView = this.y;
                                    if (zIsEmpty) {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                    } else {
                                        resources = swiggyEditTextView.getResources();
                                        i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                    }
                                    boolean z3111113 = zIsEmpty;
                                    string2 = resources.getString(i15);
                                    j15 = j14;
                                    z6 = z3111113;
                                } else {
                                    str7 = str8;
                                    i11 = i11;
                                    j15 = j14;
                                    z6 = zIsEmpty;
                                    string2 = null;
                                }
                            } else {
                                i14 = i13;
                                i11 = i11;
                                j15 = j14;
                                string2 = null;
                                z6 = false;
                                str7 = null;
                            }
                            j16 = j15;
                            if ((j15 & j3) == 0) {
                                z23 = false;
                            } else {
                                if (oVar != null) {
                                    observableBoolean3 = oVar.T;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(16, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z23 = observableBoolean3.b;
                                } else {
                                    z23 = false;
                                }
                            }
                            if ((j16 & 1703936) != 0) {
                                if (oVar != null) {
                                    observableBoolean2 = oVar.I0;
                                } else {
                                    observableBoolean2 = null;
                                }
                                z24 = z23;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j16 & 1835008) != 0) {
                                    if (oVar != null) {
                                        observableBoolean = oVar.n0;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z26 = z25;
                                    R(18, observableBoolean);
                                    if (observableBoolean != null) {
                                        boolean z3111114 = observableBoolean.b;
                                        in.swiggy.android.pageconfigs.b bVar111111111 = bVar7;
                                        i7 = i9;
                                        str = str6;
                                        bVar2 = bVar111111111;
                                        d4Var = d4Var6;
                                        num = num2;
                                        z11 = z19;
                                        aVar = aVar3;
                                        str3 = str7;
                                        str2 = string2;
                                        jVar3 = jVar6;
                                        jVar4 = jVar7;
                                        z8 = z17;
                                        i2 = i10;
                                        z10 = z18;
                                        z3 = z20;
                                        dVar = dVar3;
                                        i5 = i12;
                                        i3 = i14;
                                        z9 = z3111114;
                                        f3 = f6;
                                        d4Var3 = d4Var5;
                                        z7 = z16;
                                        bool = bool3;
                                        bVar = bVar5;
                                        i4 = i11;
                                        i6 = i8;
                                        f4 = f7;
                                        z = z15;
                                        z4 = z22;
                                        z5 = z24;
                                        j6 = j16;
                                        jVar = jVar5;
                                        d4Var2 = d4Var4;
                                        jVar2 = jVar8;
                                        f5 = f8;
                                        z2 = z26;
                                    }
                                } else {
                                    z26 = z25;
                                }
                                in.swiggy.android.pageconfigs.b bVar111111112 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111111112;
                                d4Var = d4Var6;
                                num = num2;
                                bVar = bVar5;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                i6 = i8;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = false;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                jVar2 = jVar8;
                                f5 = f8;
                                z7 = z16;
                                bool = bool3;
                                i4 = i11;
                                z2 = z26;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                            } else {
                                z24 = z23;
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z3111115 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111111113 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111111113;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z3111115;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar111111114 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111111114;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            i12 = iF;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z3111116 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z3111116;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z3111117 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111111115 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111111115;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z3111117;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar111111116 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111111116;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z3111118 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar111111117 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111111117;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z3111118;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar111111118 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar111111118;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z22 = z21;
                    }
                    if ((j14 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num3 = (Integer) observableField3.e();
                        } else {
                            num3 = null;
                        }
                        iF = androidx.databinding.z.F(num3);
                    } else {
                        iF = 0;
                    }
                    if ((j14 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i12 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z3111119 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z3111119;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z31111110 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111111119 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111111119;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z31111110;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar1111111110 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111111110;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31111111 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111111111 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111111111;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31111111;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1111111112 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111111112;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        i12 = iF;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z31111112 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z31111112;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31111113 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111111113 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111111113;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31111113;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1111111114 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111111114;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z31111114 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar1111111115 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111111115;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z31111114;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar1111111116 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar1111111116;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    bool3 = bool2;
                }
                if ((j14 & 1585280) != 0) {
                    if (oVar != null) {
                        dVar4 = oVar.f63865k;
                    } else {
                        dVar4 = null;
                    }
                    if ((j14 & 1572864) != 0) {
                        num4 = null;
                    } else {
                        num4 = null;
                    }
                    if ((j14 & 1572992) != 0) {
                        num2 = num4;
                        if (dVar4 != null) {
                            observableBoolean6 = dVar4.p;
                        } else {
                            observableBoolean6 = null;
                        }
                        bVar5 = bVar4;
                        R(7, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j14 & 1581056) != 0) {
                            if (dVar4 != null) {
                                in.swiggy.android.pageconfigs.b bVar111124 = dVar4.u;
                                observableBoolean5 = dVar4.o;
                                bVar8 = bVar111124;
                            } else {
                                observableBoolean5 = null;
                                bVar8 = null;
                            }
                            R(13, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z27 = observableBoolean5.b;
                                bVar6 = bVar8;
                            } else {
                                bVar6 = bVar8;
                                z27 = false;
                            }
                        } else {
                            z19 = z19;
                            z27 = false;
                            bVar6 = null;
                        }
                        if ((j14 & 1576960) != 0) {
                            z20 = z27;
                            if (dVar4 != null) {
                                observableField5 = dVar4.v;
                            } else {
                                observableField5 = null;
                            }
                            dVar5 = dVar4;
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                dVar2 = dVar5;
                            }
                        } else {
                            dVar5 = dVar4;
                            z20 = z27;
                        }
                        dVar2 = dVar5;
                        aVar2 = null;
                    } else {
                        num2 = num4;
                        bVar5 = bVar4;
                    }
                    if ((j14 & 1581056) != 0) {
                        if (dVar4 != null) {
                            in.swiggy.android.pageconfigs.b bVar111125 = dVar4.u;
                            observableBoolean5 = dVar4.o;
                            bVar8 = bVar111125;
                        } else {
                            observableBoolean5 = null;
                            bVar8 = null;
                        }
                        R(13, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z27 = observableBoolean5.b;
                            bVar6 = bVar8;
                        } else {
                            bVar6 = bVar8;
                            z27 = false;
                        }
                    } else {
                        z19 = z19;
                        z27 = false;
                        bVar6 = null;
                    }
                    if ((j14 & 1576960) != 0) {
                        z20 = z27;
                        if (dVar4 != null) {
                            observableField5 = dVar4.v;
                        } else {
                            observableField5 = null;
                        }
                        dVar5 = dVar4;
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            dVar2 = dVar5;
                        }
                    } else {
                        dVar5 = dVar4;
                        z20 = z27;
                    }
                    dVar2 = dVar5;
                    aVar2 = null;
                } else {
                    z18 = z18;
                    bVar5 = bVar4;
                    dVar2 = null;
                    aVar2 = null;
                    bVar6 = null;
                    num2 = null;
                    z19 = false;
                    z20 = false;
                }
                if ((j14 & 1573952) != 0) {
                    dVar3 = dVar2;
                    if (oVar != null) {
                        ObservableInt observableInt8 = oVar.Y;
                        in.swiggy.dls.componentkit.vegmode.a aVar9 = aVar2;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt8;
                        aVar3 = aVar9;
                    } else {
                        aVar3 = aVar2;
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    bVar7 = bVar6;
                    R(6, observableInt2);
                    R(10, observableBoolean4);
                    if (observableInt2 != null) {
                        i16 = observableInt2.b;
                    } else {
                        i16 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z31122 = observableBoolean4.b;
                        i11 = i16;
                        z21 = z31122;
                    } else {
                        i11 = i16;
                        z21 = false;
                    }
                } else {
                    dVar3 = dVar2;
                    aVar3 = aVar2;
                    bVar7 = bVar6;
                    z21 = false;
                    i11 = 0;
                }
                if ((j14 & 1573120) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.F0;
                    } else {
                        observableField4 = null;
                    }
                    z22 = z21;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j14 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num3 = (Integer) observableField3.e();
                        } else {
                            num3 = null;
                        }
                        iF = androidx.databinding.z.F(num3);
                    } else {
                        iF = 0;
                    }
                    if ((j14 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i12 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z31111115 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z31111115;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z31111116 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar1111111117 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar1111111117;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z31111116;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar1111111118 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111111118;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31111117 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111111119 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111111119;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31111117;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11111111110 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111111110;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        i12 = iF;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z31111118 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z31111118;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31111119 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar11111111111 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar11111111111;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31111119;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11111111112 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111111112;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z311111110 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111113 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111113;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z311111110;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111111114 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111111114;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z22 = z21;
                }
                if ((j14 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num3 = (Integer) observableField3.e();
                    } else {
                        num3 = null;
                    }
                    iF = androidx.databinding.z.F(num3);
                } else {
                    iF = 0;
                }
                if ((j14 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i12 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z311111111 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z311111111;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z311111112 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar11111111115 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar11111111115;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z311111112;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11111111116 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111111116;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z311111113 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111117 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111117;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z311111113;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111111118 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111111118;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    i12 = iF;
                }
                if ((j14 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i13;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                        zIsEmpty = str8.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j14 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j17 = 4194304;
                        } else {
                            j17 = 2097152;
                        }
                        j14 |= j17;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j14 |= j5;
                        } else {
                            j14 |= j4;
                        }
                    }
                    if ((j14 & 1605632) != 0) {
                        str7 = str8;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z311111114 = zIsEmpty;
                        string2 = resources.getString(i15);
                        j15 = j14;
                        z6 = z311111114;
                    } else {
                        str7 = str8;
                        i11 = i11;
                        j15 = j14;
                        z6 = zIsEmpty;
                        string2 = null;
                    }
                } else {
                    i14 = i13;
                    i11 = i11;
                    j15 = j14;
                    string2 = null;
                    z6 = false;
                    str7 = null;
                }
                j16 = j15;
                if ((j15 & j3) == 0) {
                    z23 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z23 = observableBoolean3.b;
                    } else {
                        z23 = false;
                    }
                }
                if ((j16 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z24 = z23;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z311111115 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111119 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111119;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z311111115;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar111111111110 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar111111111110;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z24 = z23;
                }
                if ((j16 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z26 = z25;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z311111116 = observableBoolean.b;
                        in.swiggy.android.pageconfigs.b bVar111111111111 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar111111111111;
                        d4Var = d4Var6;
                        num = num2;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = z311111116;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        z7 = z16;
                        bool = bool3;
                        bVar = bVar5;
                        i4 = i11;
                        i6 = i8;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        jVar2 = jVar8;
                        f5 = f8;
                        z2 = z26;
                    }
                } else {
                    z26 = z25;
                }
                in.swiggy.android.pageconfigs.b bVar111111111112 = bVar7;
                i7 = i9;
                str = str6;
                bVar2 = bVar111111111112;
                d4Var = d4Var6;
                num = num2;
                bVar = bVar5;
                z11 = z19;
                aVar = aVar3;
                str3 = str7;
                str2 = string2;
                i6 = i8;
                jVar3 = jVar6;
                jVar4 = jVar7;
                z8 = z17;
                i2 = i10;
                z10 = z18;
                z3 = z20;
                dVar = dVar3;
                i5 = i12;
                i3 = i14;
                z9 = false;
                jVar = jVar5;
                d4Var2 = d4Var4;
                f3 = f6;
                d4Var3 = d4Var5;
                jVar2 = jVar8;
                f5 = f8;
                z7 = z16;
                bool = bool3;
                i4 = i11;
                z2 = z26;
                f4 = f7;
                z = z15;
                z4 = z22;
                z5 = z24;
                j6 = j16;
            } else {
                j14 = j11;
            }
            if ((j14 & 1572896) != 0) {
                if (oVar != null) {
                    observableBoolean7 = oVar.W;
                } else {
                    observableBoolean7 = null;
                }
                bool3 = bool2;
                R(5, observableBoolean7);
                if (observableBoolean7 != null) {
                }
                if ((j14 & 1585280) != 0) {
                    if (oVar != null) {
                        dVar4 = oVar.f63865k;
                    } else {
                        dVar4 = null;
                    }
                    if ((j14 & 1572864) != 0) {
                        num4 = null;
                    } else {
                        num4 = null;
                    }
                    if ((j14 & 1572992) != 0) {
                        num2 = num4;
                        if (dVar4 != null) {
                            observableBoolean6 = dVar4.p;
                        } else {
                            observableBoolean6 = null;
                        }
                        bVar5 = bVar4;
                        R(7, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j14 & 1581056) != 0) {
                            if (dVar4 != null) {
                                in.swiggy.android.pageconfigs.b bVar111126 = dVar4.u;
                                observableBoolean5 = dVar4.o;
                                bVar8 = bVar111126;
                            } else {
                                observableBoolean5 = null;
                                bVar8 = null;
                            }
                            R(13, observableBoolean5);
                            if (observableBoolean5 != null) {
                                z27 = observableBoolean5.b;
                                bVar6 = bVar8;
                            } else {
                                bVar6 = bVar8;
                                z27 = false;
                            }
                        } else {
                            z19 = z19;
                            z27 = false;
                            bVar6 = null;
                        }
                        if ((j14 & 1576960) != 0) {
                            z20 = z27;
                            if (dVar4 != null) {
                                observableField5 = dVar4.v;
                            } else {
                                observableField5 = null;
                            }
                            dVar5 = dVar4;
                            R(12, observableField5);
                            if (observableField5 != null) {
                                aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                                dVar2 = dVar5;
                            }
                        } else {
                            dVar5 = dVar4;
                            z20 = z27;
                        }
                        dVar2 = dVar5;
                        aVar2 = null;
                    } else {
                        num2 = num4;
                        bVar5 = bVar4;
                    }
                    if ((j14 & 1581056) != 0) {
                        if (dVar4 != null) {
                            in.swiggy.android.pageconfigs.b bVar111127 = dVar4.u;
                            observableBoolean5 = dVar4.o;
                            bVar8 = bVar111127;
                        } else {
                            observableBoolean5 = null;
                            bVar8 = null;
                        }
                        R(13, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z27 = observableBoolean5.b;
                            bVar6 = bVar8;
                        } else {
                            bVar6 = bVar8;
                            z27 = false;
                        }
                    } else {
                        z19 = z19;
                        z27 = false;
                        bVar6 = null;
                    }
                    if ((j14 & 1576960) != 0) {
                        z20 = z27;
                        if (dVar4 != null) {
                            observableField5 = dVar4.v;
                        } else {
                            observableField5 = null;
                        }
                        dVar5 = dVar4;
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            dVar2 = dVar5;
                        }
                    } else {
                        dVar5 = dVar4;
                        z20 = z27;
                    }
                    dVar2 = dVar5;
                    aVar2 = null;
                } else {
                    z18 = z18;
                    bVar5 = bVar4;
                    dVar2 = null;
                    aVar2 = null;
                    bVar6 = null;
                    num2 = null;
                    z19 = false;
                    z20 = false;
                }
                if ((j14 & 1573952) != 0) {
                    dVar3 = dVar2;
                    if (oVar != null) {
                        ObservableInt observableInt9 = oVar.Y;
                        in.swiggy.dls.componentkit.vegmode.a aVar10 = aVar2;
                        observableBoolean4 = oVar.X;
                        observableInt2 = observableInt9;
                        aVar3 = aVar10;
                    } else {
                        aVar3 = aVar2;
                        observableInt2 = null;
                        observableBoolean4 = null;
                    }
                    bVar7 = bVar6;
                    R(6, observableInt2);
                    R(10, observableBoolean4);
                    if (observableInt2 != null) {
                        i16 = observableInt2.b;
                    } else {
                        i16 = 0;
                    }
                    if (observableBoolean4 != null) {
                        boolean z31123 = observableBoolean4.b;
                        i11 = i16;
                        z21 = z31123;
                    } else {
                        i11 = i16;
                        z21 = false;
                    }
                } else {
                    dVar3 = dVar2;
                    aVar3 = aVar2;
                    bVar7 = bVar6;
                    z21 = false;
                    i11 = 0;
                }
                if ((j14 & 1573120) != 0) {
                    if (oVar != null) {
                        observableField4 = oVar.F0;
                    } else {
                        observableField4 = null;
                    }
                    z22 = z21;
                    R(8, observableField4);
                    if (observableField4 != null) {
                    }
                    if ((j14 & 1574912) != 0) {
                        if (oVar != null) {
                            observableField3 = oVar.k0;
                        } else {
                            observableField3 = null;
                        }
                        R(11, observableField3);
                        if (observableField3 != null) {
                            num3 = (Integer) observableField3.e();
                        } else {
                            num3 = null;
                        }
                        iF = androidx.databinding.z.F(num3);
                    } else {
                        iF = 0;
                    }
                    if ((j14 & 1589248) != 0) {
                        if (oVar != null) {
                            observableInt = oVar.R;
                        } else {
                            observableInt = null;
                        }
                        i12 = iF;
                        R(14, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j14 & 1606146) != 0) {
                            if (oVar != null) {
                                observableField2 = oVar.V;
                            } else {
                                observableField2 = null;
                            }
                            i14 = i13;
                            R(15, observableField2);
                            if (observableField2 != null) {
                                str8 = (String) observableField2.e();
                            } else {
                                str8 = null;
                            }
                            if (str8 != null) {
                                zIsEmpty = str8.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j14 & 1605632) != 0) {
                                if (zIsEmpty) {
                                    j17 = 4194304;
                                } else {
                                    j17 = 2097152;
                                }
                                j14 |= j17;
                            }
                            if ((j14 & 1606146) != 0) {
                                if (zIsEmpty) {
                                    j14 |= j5;
                                } else {
                                    j14 |= j4;
                                }
                            }
                            if ((j14 & 1605632) != 0) {
                                str7 = str8;
                                swiggyEditTextView = this.y;
                                if (zIsEmpty) {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchsuggestion.l.action_search;
                                } else {
                                    resources = swiggyEditTextView.getResources();
                                    i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                                }
                                boolean z311111117 = zIsEmpty;
                                string2 = resources.getString(i15);
                                j15 = j14;
                                z6 = z311111117;
                            } else {
                                str7 = str8;
                                i11 = i11;
                                j15 = j14;
                                z6 = zIsEmpty;
                                string2 = null;
                            }
                        } else {
                            i14 = i13;
                            i11 = i11;
                            j15 = j14;
                            string2 = null;
                            z6 = false;
                            str7 = null;
                        }
                        j16 = j15;
                        if ((j15 & j3) == 0) {
                            z23 = false;
                        } else {
                            if (oVar != null) {
                                observableBoolean3 = oVar.T;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(16, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z23 = observableBoolean3.b;
                            } else {
                                z23 = false;
                            }
                        }
                        if ((j16 & 1703936) != 0) {
                            if (oVar != null) {
                                observableBoolean2 = oVar.I0;
                            } else {
                                observableBoolean2 = null;
                            }
                            z24 = z23;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j16 & 1835008) != 0) {
                                if (oVar != null) {
                                    observableBoolean = oVar.n0;
                                } else {
                                    observableBoolean = null;
                                }
                                z26 = z25;
                                R(18, observableBoolean);
                                if (observableBoolean != null) {
                                    boolean z311111118 = observableBoolean.b;
                                    in.swiggy.android.pageconfigs.b bVar111111111113 = bVar7;
                                    i7 = i9;
                                    str = str6;
                                    bVar2 = bVar111111111113;
                                    d4Var = d4Var6;
                                    num = num2;
                                    z11 = z19;
                                    aVar = aVar3;
                                    str3 = str7;
                                    str2 = string2;
                                    jVar3 = jVar6;
                                    jVar4 = jVar7;
                                    z8 = z17;
                                    i2 = i10;
                                    z10 = z18;
                                    z3 = z20;
                                    dVar = dVar3;
                                    i5 = i12;
                                    i3 = i14;
                                    z9 = z311111118;
                                    f3 = f6;
                                    d4Var3 = d4Var5;
                                    z7 = z16;
                                    bool = bool3;
                                    bVar = bVar5;
                                    i4 = i11;
                                    i6 = i8;
                                    f4 = f7;
                                    z = z15;
                                    z4 = z22;
                                    z5 = z24;
                                    j6 = j16;
                                    jVar = jVar5;
                                    d4Var2 = d4Var4;
                                    jVar2 = jVar8;
                                    f5 = f8;
                                    z2 = z26;
                                }
                            } else {
                                z26 = z25;
                            }
                            in.swiggy.android.pageconfigs.b bVar111111111114 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111111111114;
                            d4Var = d4Var6;
                            num = num2;
                            bVar = bVar5;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            i6 = i8;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = false;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            jVar2 = jVar8;
                            f5 = f8;
                            z7 = z16;
                            bool = bool3;
                            i4 = i11;
                            z2 = z26;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                        } else {
                            z24 = z23;
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z311111119 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar111111111115 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111111111115;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z311111119;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar111111111116 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar111111111116;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        i12 = iF;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3111111110 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z3111111110;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z3111111111 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar111111111117 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar111111111117;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z3111111111;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar111111111118 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar111111111118;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z3111111112 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar111111111119 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar111111111119;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z3111111112;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar1111111111110 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar1111111111110;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z22 = z21;
                }
                if ((j14 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num3 = (Integer) observableField3.e();
                    } else {
                        num3 = null;
                    }
                    iF = androidx.databinding.z.F(num3);
                } else {
                    iF = 0;
                }
                if ((j14 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i12 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3111111113 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z3111111113;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z3111111114 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111111111111 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111111111111;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z3111111114;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar1111111111112 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111111111112;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z3111111115 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar1111111111113 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111111111113;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z3111111115;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar1111111111114 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar1111111111114;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    i12 = iF;
                }
                if ((j14 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i13;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                        zIsEmpty = str8.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j14 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j17 = 4194304;
                        } else {
                            j17 = 2097152;
                        }
                        j14 |= j17;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j14 |= j5;
                        } else {
                            j14 |= j4;
                        }
                    }
                    if ((j14 & 1605632) != 0) {
                        str7 = str8;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z3111111116 = zIsEmpty;
                        string2 = resources.getString(i15);
                        j15 = j14;
                        z6 = z3111111116;
                    } else {
                        str7 = str8;
                        i11 = i11;
                        j15 = j14;
                        z6 = zIsEmpty;
                        string2 = null;
                    }
                } else {
                    i14 = i13;
                    i11 = i11;
                    j15 = j14;
                    string2 = null;
                    z6 = false;
                    str7 = null;
                }
                j16 = j15;
                if ((j15 & j3) == 0) {
                    z23 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z23 = observableBoolean3.b;
                    } else {
                        z23 = false;
                    }
                }
                if ((j16 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z24 = z23;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z3111111117 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar1111111111115 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar1111111111115;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z3111111117;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar1111111111116 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar1111111111116;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z24 = z23;
                }
                if ((j16 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z26 = z25;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z3111111118 = observableBoolean.b;
                        in.swiggy.android.pageconfigs.b bVar1111111111117 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar1111111111117;
                        d4Var = d4Var6;
                        num = num2;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = z3111111118;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        z7 = z16;
                        bool = bool3;
                        bVar = bVar5;
                        i4 = i11;
                        i6 = i8;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        jVar2 = jVar8;
                        f5 = f8;
                        z2 = z26;
                    }
                } else {
                    z26 = z25;
                }
                in.swiggy.android.pageconfigs.b bVar1111111111118 = bVar7;
                i7 = i9;
                str = str6;
                bVar2 = bVar1111111111118;
                d4Var = d4Var6;
                num = num2;
                bVar = bVar5;
                z11 = z19;
                aVar = aVar3;
                str3 = str7;
                str2 = string2;
                i6 = i8;
                jVar3 = jVar6;
                jVar4 = jVar7;
                z8 = z17;
                i2 = i10;
                z10 = z18;
                z3 = z20;
                dVar = dVar3;
                i5 = i12;
                i3 = i14;
                z9 = false;
                jVar = jVar5;
                d4Var2 = d4Var4;
                f3 = f6;
                d4Var3 = d4Var5;
                jVar2 = jVar8;
                f5 = f8;
                z7 = z16;
                bool = bool3;
                i4 = i11;
                z2 = z26;
                f4 = f7;
                z = z15;
                z4 = z22;
                z5 = z24;
                j6 = j16;
            } else {
                bool3 = bool2;
            }
            if ((j14 & 1585280) != 0) {
                if (oVar != null) {
                    dVar4 = oVar.f63865k;
                } else {
                    dVar4 = null;
                }
                if ((j14 & 1572864) != 0) {
                    num4 = null;
                } else {
                    num4 = null;
                }
                if ((j14 & 1572992) != 0) {
                    num2 = num4;
                    if (dVar4 != null) {
                        observableBoolean6 = dVar4.p;
                    } else {
                        observableBoolean6 = null;
                    }
                    bVar5 = bVar4;
                    R(7, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j14 & 1581056) != 0) {
                        if (dVar4 != null) {
                            in.swiggy.android.pageconfigs.b bVar111128 = dVar4.u;
                            observableBoolean5 = dVar4.o;
                            bVar8 = bVar111128;
                        } else {
                            observableBoolean5 = null;
                            bVar8 = null;
                        }
                        R(13, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z27 = observableBoolean5.b;
                            bVar6 = bVar8;
                        } else {
                            bVar6 = bVar8;
                            z27 = false;
                        }
                    } else {
                        z19 = z19;
                        z27 = false;
                        bVar6 = null;
                    }
                    if ((j14 & 1576960) != 0) {
                        z20 = z27;
                        if (dVar4 != null) {
                            observableField5 = dVar4.v;
                        } else {
                            observableField5 = null;
                        }
                        dVar5 = dVar4;
                        R(12, observableField5);
                        if (observableField5 != null) {
                            aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                            dVar2 = dVar5;
                        }
                    } else {
                        dVar5 = dVar4;
                        z20 = z27;
                    }
                    dVar2 = dVar5;
                    aVar2 = null;
                } else {
                    num2 = num4;
                    bVar5 = bVar4;
                }
                if ((j14 & 1581056) != 0) {
                    if (dVar4 != null) {
                        in.swiggy.android.pageconfigs.b bVar111129 = dVar4.u;
                        observableBoolean5 = dVar4.o;
                        bVar8 = bVar111129;
                    } else {
                        observableBoolean5 = null;
                        bVar8 = null;
                    }
                    R(13, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z27 = observableBoolean5.b;
                        bVar6 = bVar8;
                    } else {
                        bVar6 = bVar8;
                        z27 = false;
                    }
                } else {
                    z19 = z19;
                    z27 = false;
                    bVar6 = null;
                }
                if ((j14 & 1576960) != 0) {
                    z20 = z27;
                    if (dVar4 != null) {
                        observableField5 = dVar4.v;
                    } else {
                        observableField5 = null;
                    }
                    dVar5 = dVar4;
                    R(12, observableField5);
                    if (observableField5 != null) {
                        aVar2 = (in.swiggy.dls.componentkit.vegmode.a) observableField5.e();
                        dVar2 = dVar5;
                    }
                } else {
                    dVar5 = dVar4;
                    z20 = z27;
                }
                dVar2 = dVar5;
                aVar2 = null;
            } else {
                z18 = z18;
                bVar5 = bVar4;
                dVar2 = null;
                aVar2 = null;
                bVar6 = null;
                num2 = null;
                z19 = false;
                z20 = false;
            }
            if ((j14 & 1573952) != 0) {
                dVar3 = dVar2;
                if (oVar != null) {
                    ObservableInt observableInt10 = oVar.Y;
                    in.swiggy.dls.componentkit.vegmode.a aVar11 = aVar2;
                    observableBoolean4 = oVar.X;
                    observableInt2 = observableInt10;
                    aVar3 = aVar11;
                } else {
                    aVar3 = aVar2;
                    observableInt2 = null;
                    observableBoolean4 = null;
                }
                bVar7 = bVar6;
                R(6, observableInt2);
                R(10, observableBoolean4);
                if (observableInt2 != null) {
                    i16 = observableInt2.b;
                } else {
                    i16 = 0;
                }
                if (observableBoolean4 != null) {
                    boolean z31124 = observableBoolean4.b;
                    i11 = i16;
                    z21 = z31124;
                } else {
                    i11 = i16;
                    z21 = false;
                }
            } else {
                dVar3 = dVar2;
                aVar3 = aVar2;
                bVar7 = bVar6;
                z21 = false;
                i11 = 0;
            }
            if ((j14 & 1573120) != 0) {
                if (oVar != null) {
                    observableField4 = oVar.F0;
                } else {
                    observableField4 = null;
                }
                z22 = z21;
                R(8, observableField4);
                if (observableField4 != null) {
                }
                if ((j14 & 1574912) != 0) {
                    if (oVar != null) {
                        observableField3 = oVar.k0;
                    } else {
                        observableField3 = null;
                    }
                    R(11, observableField3);
                    if (observableField3 != null) {
                        num3 = (Integer) observableField3.e();
                    } else {
                        num3 = null;
                    }
                    iF = androidx.databinding.z.F(num3);
                } else {
                    iF = 0;
                }
                if ((j14 & 1589248) != 0) {
                    if (oVar != null) {
                        observableInt = oVar.R;
                    } else {
                        observableInt = null;
                    }
                    i12 = iF;
                    R(14, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j14 & 1606146) != 0) {
                        if (oVar != null) {
                            observableField2 = oVar.V;
                        } else {
                            observableField2 = null;
                        }
                        i14 = i13;
                        R(15, observableField2);
                        if (observableField2 != null) {
                            str8 = (String) observableField2.e();
                        } else {
                            str8 = null;
                        }
                        if (str8 != null) {
                            zIsEmpty = str8.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j14 & 1605632) != 0) {
                            if (zIsEmpty) {
                                j17 = 4194304;
                            } else {
                                j17 = 2097152;
                            }
                            j14 |= j17;
                        }
                        if ((j14 & 1606146) != 0) {
                            if (zIsEmpty) {
                                j14 |= j5;
                            } else {
                                j14 |= j4;
                            }
                        }
                        if ((j14 & 1605632) != 0) {
                            str7 = str8;
                            swiggyEditTextView = this.y;
                            if (zIsEmpty) {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchsuggestion.l.action_search;
                            } else {
                                resources = swiggyEditTextView.getResources();
                                i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                            }
                            boolean z3111111119 = zIsEmpty;
                            string2 = resources.getString(i15);
                            j15 = j14;
                            z6 = z3111111119;
                        } else {
                            str7 = str8;
                            i11 = i11;
                            j15 = j14;
                            z6 = zIsEmpty;
                            string2 = null;
                        }
                    } else {
                        i14 = i13;
                        i11 = i11;
                        j15 = j14;
                        string2 = null;
                        z6 = false;
                        str7 = null;
                    }
                    j16 = j15;
                    if ((j15 & j3) == 0) {
                        z23 = false;
                    } else {
                        if (oVar != null) {
                            observableBoolean3 = oVar.T;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(16, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z23 = observableBoolean3.b;
                        } else {
                            z23 = false;
                        }
                    }
                    if ((j16 & 1703936) != 0) {
                        if (oVar != null) {
                            observableBoolean2 = oVar.I0;
                        } else {
                            observableBoolean2 = null;
                        }
                        z24 = z23;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j16 & 1835008) != 0) {
                            if (oVar != null) {
                                observableBoolean = oVar.n0;
                            } else {
                                observableBoolean = null;
                            }
                            z26 = z25;
                            R(18, observableBoolean);
                            if (observableBoolean != null) {
                                boolean z31111111110 = observableBoolean.b;
                                in.swiggy.android.pageconfigs.b bVar1111111111119 = bVar7;
                                i7 = i9;
                                str = str6;
                                bVar2 = bVar1111111111119;
                                d4Var = d4Var6;
                                num = num2;
                                z11 = z19;
                                aVar = aVar3;
                                str3 = str7;
                                str2 = string2;
                                jVar3 = jVar6;
                                jVar4 = jVar7;
                                z8 = z17;
                                i2 = i10;
                                z10 = z18;
                                z3 = z20;
                                dVar = dVar3;
                                i5 = i12;
                                i3 = i14;
                                z9 = z31111111110;
                                f3 = f6;
                                d4Var3 = d4Var5;
                                z7 = z16;
                                bool = bool3;
                                bVar = bVar5;
                                i4 = i11;
                                i6 = i8;
                                f4 = f7;
                                z = z15;
                                z4 = z22;
                                z5 = z24;
                                j6 = j16;
                                jVar = jVar5;
                                d4Var2 = d4Var4;
                                jVar2 = jVar8;
                                f5 = f8;
                                z2 = z26;
                            }
                        } else {
                            z26 = z25;
                        }
                        in.swiggy.android.pageconfigs.b bVar11111111111110 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111111111110;
                        d4Var = d4Var6;
                        num = num2;
                        bVar = bVar5;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        i6 = i8;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = false;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        jVar2 = jVar8;
                        f5 = f8;
                        z7 = z16;
                        bool = bool3;
                        i4 = i11;
                        z2 = z26;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                    } else {
                        z24 = z23;
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z31111111111 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111111111 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111111111;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z31111111111;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111111111112 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111111111112;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    i12 = iF;
                }
                if ((j14 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i13;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                        zIsEmpty = str8.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j14 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j17 = 4194304;
                        } else {
                            j17 = 2097152;
                        }
                        j14 |= j17;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j14 |= j5;
                        } else {
                            j14 |= j4;
                        }
                    }
                    if ((j14 & 1605632) != 0) {
                        str7 = str8;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z31111111112 = zIsEmpty;
                        string2 = resources.getString(i15);
                        j15 = j14;
                        z6 = z31111111112;
                    } else {
                        str7 = str8;
                        i11 = i11;
                        j15 = j14;
                        z6 = zIsEmpty;
                        string2 = null;
                    }
                } else {
                    i14 = i13;
                    i11 = i11;
                    j15 = j14;
                    string2 = null;
                    z6 = false;
                    str7 = null;
                }
                j16 = j15;
                if ((j15 & j3) == 0) {
                    z23 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z23 = observableBoolean3.b;
                    } else {
                        z23 = false;
                    }
                }
                if ((j16 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z24 = z23;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z31111111113 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111111113 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111111113;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z31111111113;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111111111114 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111111111114;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z24 = z23;
                }
                if ((j16 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z26 = z25;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z31111111114 = observableBoolean.b;
                        in.swiggy.android.pageconfigs.b bVar11111111111115 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111111111115;
                        d4Var = d4Var6;
                        num = num2;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = z31111111114;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        z7 = z16;
                        bool = bool3;
                        bVar = bVar5;
                        i4 = i11;
                        i6 = i8;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        jVar2 = jVar8;
                        f5 = f8;
                        z2 = z26;
                    }
                } else {
                    z26 = z25;
                }
                in.swiggy.android.pageconfigs.b bVar11111111111116 = bVar7;
                i7 = i9;
                str = str6;
                bVar2 = bVar11111111111116;
                d4Var = d4Var6;
                num = num2;
                bVar = bVar5;
                z11 = z19;
                aVar = aVar3;
                str3 = str7;
                str2 = string2;
                i6 = i8;
                jVar3 = jVar6;
                jVar4 = jVar7;
                z8 = z17;
                i2 = i10;
                z10 = z18;
                z3 = z20;
                dVar = dVar3;
                i5 = i12;
                i3 = i14;
                z9 = false;
                jVar = jVar5;
                d4Var2 = d4Var4;
                f3 = f6;
                d4Var3 = d4Var5;
                jVar2 = jVar8;
                f5 = f8;
                z7 = z16;
                bool = bool3;
                i4 = i11;
                z2 = z26;
                f4 = f7;
                z = z15;
                z4 = z22;
                z5 = z24;
                j6 = j16;
            } else {
                z22 = z21;
            }
            if ((j14 & 1574912) != 0) {
                if (oVar != null) {
                    observableField3 = oVar.k0;
                } else {
                    observableField3 = null;
                }
                R(11, observableField3);
                if (observableField3 != null) {
                    num3 = (Integer) observableField3.e();
                } else {
                    num3 = null;
                }
                iF = androidx.databinding.z.F(num3);
            } else {
                iF = 0;
            }
            if ((j14 & 1589248) != 0) {
                if (oVar != null) {
                    observableInt = oVar.R;
                } else {
                    observableInt = null;
                }
                i12 = iF;
                R(14, observableInt);
                if (observableInt != null) {
                }
                if ((j14 & 1606146) != 0) {
                    if (oVar != null) {
                        observableField2 = oVar.V;
                    } else {
                        observableField2 = null;
                    }
                    i14 = i13;
                    R(15, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    } else {
                        str8 = null;
                    }
                    if (str8 != null) {
                        zIsEmpty = str8.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j14 & 1605632) != 0) {
                        if (zIsEmpty) {
                            j17 = 4194304;
                        } else {
                            j17 = 2097152;
                        }
                        j14 |= j17;
                    }
                    if ((j14 & 1606146) != 0) {
                        if (zIsEmpty) {
                            j14 |= j5;
                        } else {
                            j14 |= j4;
                        }
                    }
                    if ((j14 & 1605632) != 0) {
                        str7 = str8;
                        swiggyEditTextView = this.y;
                        if (zIsEmpty) {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchsuggestion.l.action_search;
                        } else {
                            resources = swiggyEditTextView.getResources();
                            i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                        }
                        boolean z31111111115 = zIsEmpty;
                        string2 = resources.getString(i15);
                        j15 = j14;
                        z6 = z31111111115;
                    } else {
                        str7 = str8;
                        i11 = i11;
                        j15 = j14;
                        z6 = zIsEmpty;
                        string2 = null;
                    }
                } else {
                    i14 = i13;
                    i11 = i11;
                    j15 = j14;
                    string2 = null;
                    z6 = false;
                    str7 = null;
                }
                j16 = j15;
                if ((j15 & j3) == 0) {
                    z23 = false;
                } else {
                    if (oVar != null) {
                        observableBoolean3 = oVar.T;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(16, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z23 = observableBoolean3.b;
                    } else {
                        z23 = false;
                    }
                }
                if ((j16 & 1703936) != 0) {
                    if (oVar != null) {
                        observableBoolean2 = oVar.I0;
                    } else {
                        observableBoolean2 = null;
                    }
                    z24 = z23;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j16 & 1835008) != 0) {
                        if (oVar != null) {
                            observableBoolean = oVar.n0;
                        } else {
                            observableBoolean = null;
                        }
                        z26 = z25;
                        R(18, observableBoolean);
                        if (observableBoolean != null) {
                            boolean z31111111116 = observableBoolean.b;
                            in.swiggy.android.pageconfigs.b bVar11111111111117 = bVar7;
                            i7 = i9;
                            str = str6;
                            bVar2 = bVar11111111111117;
                            d4Var = d4Var6;
                            num = num2;
                            z11 = z19;
                            aVar = aVar3;
                            str3 = str7;
                            str2 = string2;
                            jVar3 = jVar6;
                            jVar4 = jVar7;
                            z8 = z17;
                            i2 = i10;
                            z10 = z18;
                            z3 = z20;
                            dVar = dVar3;
                            i5 = i12;
                            i3 = i14;
                            z9 = z31111111116;
                            f3 = f6;
                            d4Var3 = d4Var5;
                            z7 = z16;
                            bool = bool3;
                            bVar = bVar5;
                            i4 = i11;
                            i6 = i8;
                            f4 = f7;
                            z = z15;
                            z4 = z22;
                            z5 = z24;
                            j6 = j16;
                            jVar = jVar5;
                            d4Var2 = d4Var4;
                            jVar2 = jVar8;
                            f5 = f8;
                            z2 = z26;
                        }
                    } else {
                        z26 = z25;
                    }
                    in.swiggy.android.pageconfigs.b bVar11111111111118 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar11111111111118;
                    d4Var = d4Var6;
                    num = num2;
                    bVar = bVar5;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    i6 = i8;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = false;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    jVar2 = jVar8;
                    f5 = f8;
                    z7 = z16;
                    bool = bool3;
                    i4 = i11;
                    z2 = z26;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                } else {
                    z24 = z23;
                }
                if ((j16 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z26 = z25;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z31111111117 = observableBoolean.b;
                        in.swiggy.android.pageconfigs.b bVar11111111111119 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar11111111111119;
                        d4Var = d4Var6;
                        num = num2;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = z31111111117;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        z7 = z16;
                        bool = bool3;
                        bVar = bVar5;
                        i4 = i11;
                        i6 = i8;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        jVar2 = jVar8;
                        f5 = f8;
                        z2 = z26;
                    }
                } else {
                    z26 = z25;
                }
                in.swiggy.android.pageconfigs.b bVar111111111111110 = bVar7;
                i7 = i9;
                str = str6;
                bVar2 = bVar111111111111110;
                d4Var = d4Var6;
                num = num2;
                bVar = bVar5;
                z11 = z19;
                aVar = aVar3;
                str3 = str7;
                str2 = string2;
                i6 = i8;
                jVar3 = jVar6;
                jVar4 = jVar7;
                z8 = z17;
                i2 = i10;
                z10 = z18;
                z3 = z20;
                dVar = dVar3;
                i5 = i12;
                i3 = i14;
                z9 = false;
                jVar = jVar5;
                d4Var2 = d4Var4;
                f3 = f6;
                d4Var3 = d4Var5;
                jVar2 = jVar8;
                f5 = f8;
                z7 = z16;
                bool = bool3;
                i4 = i11;
                z2 = z26;
                f4 = f7;
                z = z15;
                z4 = z22;
                z5 = z24;
                j6 = j16;
            } else {
                i12 = iF;
            }
            if ((j14 & 1606146) != 0) {
                if (oVar != null) {
                    observableField2 = oVar.V;
                } else {
                    observableField2 = null;
                }
                i14 = i13;
                R(15, observableField2);
                if (observableField2 != null) {
                    str8 = (String) observableField2.e();
                } else {
                    str8 = null;
                }
                if (str8 != null) {
                    zIsEmpty = str8.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if ((j14 & 1605632) != 0) {
                    if (zIsEmpty) {
                        j17 = 4194304;
                    } else {
                        j17 = 2097152;
                    }
                    j14 |= j17;
                }
                if ((j14 & 1606146) != 0) {
                    if (zIsEmpty) {
                        j14 |= j5;
                    } else {
                        j14 |= j4;
                    }
                }
                if ((j14 & 1605632) != 0) {
                    str7 = str8;
                    swiggyEditTextView = this.y;
                    if (zIsEmpty) {
                        resources = swiggyEditTextView.getResources();
                        i15 = in.swiggy.android.searchsuggestion.l.action_search;
                    } else {
                        resources = swiggyEditTextView.getResources();
                        i15 = in.swiggy.android.searchpagecommons.f.action_edit;
                    }
                    boolean z31111111118 = zIsEmpty;
                    string2 = resources.getString(i15);
                    j15 = j14;
                    z6 = z31111111118;
                } else {
                    str7 = str8;
                    i11 = i11;
                    j15 = j14;
                    z6 = zIsEmpty;
                    string2 = null;
                }
            } else {
                i14 = i13;
                i11 = i11;
                j15 = j14;
                string2 = null;
                z6 = false;
                str7 = null;
            }
            j16 = j15;
            if ((j15 & j3) == 0) {
                z23 = false;
            } else {
                if (oVar != null) {
                    observableBoolean3 = oVar.T;
                } else {
                    observableBoolean3 = null;
                }
                R(16, observableBoolean3);
                if (observableBoolean3 != null) {
                    z23 = observableBoolean3.b;
                } else {
                    z23 = false;
                }
            }
            if ((j16 & 1703936) != 0) {
                if (oVar != null) {
                    observableBoolean2 = oVar.I0;
                } else {
                    observableBoolean2 = null;
                }
                z24 = z23;
                R(17, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j16 & 1835008) != 0) {
                    if (oVar != null) {
                        observableBoolean = oVar.n0;
                    } else {
                        observableBoolean = null;
                    }
                    z26 = z25;
                    R(18, observableBoolean);
                    if (observableBoolean != null) {
                        boolean z31111111119 = observableBoolean.b;
                        in.swiggy.android.pageconfigs.b bVar111111111111111 = bVar7;
                        i7 = i9;
                        str = str6;
                        bVar2 = bVar111111111111111;
                        d4Var = d4Var6;
                        num = num2;
                        z11 = z19;
                        aVar = aVar3;
                        str3 = str7;
                        str2 = string2;
                        jVar3 = jVar6;
                        jVar4 = jVar7;
                        z8 = z17;
                        i2 = i10;
                        z10 = z18;
                        z3 = z20;
                        dVar = dVar3;
                        i5 = i12;
                        i3 = i14;
                        z9 = z31111111119;
                        f3 = f6;
                        d4Var3 = d4Var5;
                        z7 = z16;
                        bool = bool3;
                        bVar = bVar5;
                        i4 = i11;
                        i6 = i8;
                        f4 = f7;
                        z = z15;
                        z4 = z22;
                        z5 = z24;
                        j6 = j16;
                        jVar = jVar5;
                        d4Var2 = d4Var4;
                        jVar2 = jVar8;
                        f5 = f8;
                        z2 = z26;
                    }
                } else {
                    z26 = z25;
                }
                in.swiggy.android.pageconfigs.b bVar111111111111112 = bVar7;
                i7 = i9;
                str = str6;
                bVar2 = bVar111111111111112;
                d4Var = d4Var6;
                num = num2;
                bVar = bVar5;
                z11 = z19;
                aVar = aVar3;
                str3 = str7;
                str2 = string2;
                i6 = i8;
                jVar3 = jVar6;
                jVar4 = jVar7;
                z8 = z17;
                i2 = i10;
                z10 = z18;
                z3 = z20;
                dVar = dVar3;
                i5 = i12;
                i3 = i14;
                z9 = false;
                jVar = jVar5;
                d4Var2 = d4Var4;
                f3 = f6;
                d4Var3 = d4Var5;
                jVar2 = jVar8;
                f5 = f8;
                z7 = z16;
                bool = bool3;
                i4 = i11;
                z2 = z26;
                f4 = f7;
                z = z15;
                z4 = z22;
                z5 = z24;
                j6 = j16;
            } else {
                z24 = z23;
            }
            if ((j16 & 1835008) != 0) {
                if (oVar != null) {
                    observableBoolean = oVar.n0;
                } else {
                    observableBoolean = null;
                }
                z26 = z25;
                R(18, observableBoolean);
                if (observableBoolean != null) {
                    boolean z311111111110 = observableBoolean.b;
                    in.swiggy.android.pageconfigs.b bVar111111111111113 = bVar7;
                    i7 = i9;
                    str = str6;
                    bVar2 = bVar111111111111113;
                    d4Var = d4Var6;
                    num = num2;
                    z11 = z19;
                    aVar = aVar3;
                    str3 = str7;
                    str2 = string2;
                    jVar3 = jVar6;
                    jVar4 = jVar7;
                    z8 = z17;
                    i2 = i10;
                    z10 = z18;
                    z3 = z20;
                    dVar = dVar3;
                    i5 = i12;
                    i3 = i14;
                    z9 = z311111111110;
                    f3 = f6;
                    d4Var3 = d4Var5;
                    z7 = z16;
                    bool = bool3;
                    bVar = bVar5;
                    i4 = i11;
                    i6 = i8;
                    f4 = f7;
                    z = z15;
                    z4 = z22;
                    z5 = z24;
                    j6 = j16;
                    jVar = jVar5;
                    d4Var2 = d4Var4;
                    jVar2 = jVar8;
                    f5 = f8;
                    z2 = z26;
                }
            } else {
                z26 = z25;
            }
            in.swiggy.android.pageconfigs.b bVar111111111111114 = bVar7;
            i7 = i9;
            str = str6;
            bVar2 = bVar111111111111114;
            d4Var = d4Var6;
            num = num2;
            bVar = bVar5;
            z11 = z19;
            aVar = aVar3;
            str3 = str7;
            str2 = string2;
            i6 = i8;
            jVar3 = jVar6;
            jVar4 = jVar7;
            z8 = z17;
            i2 = i10;
            z10 = z18;
            z3 = z20;
            dVar = dVar3;
            i5 = i12;
            i3 = i14;
            z9 = false;
            jVar = jVar5;
            d4Var2 = d4Var4;
            f3 = f6;
            d4Var3 = d4Var5;
            jVar2 = jVar8;
            f5 = f8;
            z7 = z16;
            bool = bool3;
            i4 = i11;
            z2 = z26;
            f4 = f7;
            z = z15;
            z4 = z22;
            z5 = z24;
            j6 = j16;
        } else {
            i19 = 1;
            j3 = 1638400;
            j4 = 134217728;
            j5 = 268435456;
            j6 = j2;
            d4Var = null;
            bVar = null;
            dVar = null;
            d4Var2 = null;
            jVar = null;
            i2 = 0;
            jVar2 = null;
            d4Var3 = null;
            z = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            jVar3 = null;
            z2 = false;
            str = null;
            i3 = 0;
            z3 = false;
            z4 = false;
            i4 = 0;
            bVar2 = null;
            z5 = false;
            z6 = false;
            i5 = 0;
            str2 = null;
            i6 = 0;
            jVar4 = null;
            z7 = false;
            z8 = false;
            i7 = 0;
            themeType = null;
            bool = null;
            z9 = false;
            z10 = false;
            aVar = null;
            z11 = false;
            num = null;
            str3 = null;
        }
        long j23 = j6 & FileUtils.ONE_MB;
        int i20 = j23 != 0 ? in.swiggy.android.dls.f.textAppearanceBody2Regular : 0;
        if ((j6 & 67108864) != 0) {
            z12 = !(dVar != null ? dVar.n : false);
        } else {
            z12 = false;
        }
        if ((j6 & j4) != 0) {
            z13 = z12;
            ObservableField observableField8 = oVar != null ? oVar.U : null;
            bVar3 = bVar;
            R(i19, observableField8);
            str4 = observableField8 != null ? (String) observableField8.e() : null;
            if ((j6 & j5) != 0) {
                if (oVar != null) {
                    observableField = oVar.q0;
                } else {
                    observableField = null;
                }
                R(9, observableField);
                if (observableField != null) {
                    str5 = (String) observableField.e();
                } else {
                    str5 = null;
                }
                string = this.y.getResources().getString(in.swiggy.android.searchpagecommons.f.search_bar_content_desc, str5);
            } else {
                string = null;
            }
            j7 = j6 & 1572864;
            if (j7 != 0) {
                if (!z7) {
                    z13 = false;
                }
                z14 = z13;
            } else {
                z14 = false;
            }
            j8 = j6 & 1606146;
            if (j8 != 0) {
                string = null;
            } else if (!z6) {
                string = str4;
            }
            if ((j6 & 1572872) != 0) {
                kotlin.jvm.internal.m.d(this.w, i2);
            }
            if (j7 != 0) {
                com.facebook.appevents.c.o0(this.x, jVar2);
                com.facebook.appevents.c.z0(this.x, z);
                kotlin.jvm.internal.m.i0(this.y, f4);
                com.facebook.appevents.c.o0(this.y, jVar3);
                in.swiggy.android.network.interceptors.v.E(this.y, f2);
                this.y.setTextSize(0, f5);
                androidx.compose.foundation.text.contextmenu.internal.z.V(this.y, jVar);
                in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.y, d4Var, d4Var3);
                com.facebook.appevents.c.z0(this.A, z14);
                androidx.transition.h.S(this.C, Haptic.Weak, d4Var2);
                in.swiggy.android.network.interceptors.v.E(this.E, f3);
                this.E.setDataModel(bVar3);
                com.facebook.appevents.c.o0(this.F, jVar4);
                in.swiggy.android.network.interceptors.v.B(this.F, i6);
                in.swiggy.android.widget.grid.rxcards.view.di.b.x0(this.G, num);
            }
            if (j8 != 0 && androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(string);
            }
            if ((j6 & 1574912) != 0 && androidx.databinding.z.p >= 3) {
                this.y.setImeOptions(i5);
            }
            if ((j6 & 1605632) != 0) {
                com.bumptech.glide.d.y0(this.y, str3);
                com.facebook.appevents.c.W(this.y, str2, null, null, null, null);
            }
            if (j23 != 0) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i20);
                in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.y);
                com.bumptech.glide.d.z0(this.y, null, this.L);
                ConstraintLayout constraintLayout = this.A;
                in.swiggy.android.network.interceptors.v.B(constraintLayout, constraintLayout.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp));
                DlsIcon dlsIcon = this.C;
                com.facebook.appevents.c.W(dlsIcon, dlsIcon.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.C.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
                AppCompatImageView appCompatImageView = this.F;
                com.facebook.appevents.c.W(appCompatImageView, appCompatImageView.getResources().getString(in.swiggy.android.commonapp.m.action_clear_edit_box), this.F.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            }
            if ((j6 & 1572896) != 0) {
                in.swiggy.android.discovery.b.I(this.y, z10);
            }
            if ((j6 & j3) != 0) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.y, z5);
            }
            if ((j6 & 1573952) != 0) {
                in.swiggy.android.instamart_widgets_kit.bindingadapters.n.c(this.y, z4, i4);
            }
            if ((j6 & 1589248) != 0) {
                com.facebook.appevents.c.Z(this.z, i3);
            }
            if ((j6 & 1581056) != 0) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.x(this.A, z3, in.swiggy.android.commonapp.h.layout_search_query, in.swiggy.android.commonapp.h.veg_mode_view, bVar2, false);
            }
            if ((j6 & 1835008) != 0) {
                boolean z40 = z9;
                com.facebook.appevents.c.z0(this.B, z40);
                com.facebook.appevents.c.z0(this.C, z40);
            }
            if ((j6 & 1572880) != 0) {
                Boolean bool4 = bool;
                com.facebook.appevents.ml.g.p(this.B, bool4);
                com.facebook.appevents.ml.g.p(this.F, bool4);
            }
            if ((j6 & 1573120) != 0) {
                DlsIcon dlsIcon2 = this.C;
                dlsIcon2.getClass();
                if (themeType == null) {
                    themeType = ThemeType.DEFAULT;
                }
                dlsIcon2.d(themeType);
            }
            if ((j6 & 1572868) != 0) {
                kotlin.jvm.internal.m.d(this.D, i7);
                com.facebook.appevents.c.s0(this.D, z8);
            }
            if ((j6 & 1572865) != 0 && androidx.databinding.z.p >= 4) {
                this.E.setContentDescription(str);
            }
            if ((j6 & 1703936) != 0) {
                com.facebook.appevents.c.z0(this.F, z2);
            }
            if ((j6 & 1576960) != 0) {
                this.G.setDataModel(aVar);
            }
            if ((j6 & 1572992) != 0) {
                this.G.m(z11);
            }
        }
        bVar3 = bVar;
        z13 = z12;
        if ((j6 & j5) != 0) {
            if (oVar != null) {
                observableField = oVar.q0;
            } else {
                observableField = null;
            }
            R(9, observableField);
            if (observableField != null) {
                str5 = (String) observableField.e();
            } else {
                str5 = null;
            }
            string = this.y.getResources().getString(in.swiggy.android.searchpagecommons.f.search_bar_content_desc, str5);
        } else {
            string = null;
        }
        j7 = j6 & 1572864;
        if (j7 != 0) {
            if (!z7) {
                z13 = false;
            }
            z14 = z13;
        } else {
            z14 = false;
        }
        j8 = j6 & 1606146;
        if (j8 != 0) {
            string = null;
        } else if (!z6) {
            string = str4;
        }
        if ((j6 & 1572872) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if (j7 != 0) {
            com.facebook.appevents.c.o0(this.x, jVar2);
            com.facebook.appevents.c.z0(this.x, z);
            kotlin.jvm.internal.m.i0(this.y, f4);
            com.facebook.appevents.c.o0(this.y, jVar3);
            in.swiggy.android.network.interceptors.v.E(this.y, f2);
            this.y.setTextSize(0, f5);
            androidx.compose.foundation.text.contextmenu.internal.z.V(this.y, jVar);
            in.swiggy.android.widget.grid.rxcards.view.di.b.e0(this.y, d4Var, d4Var3);
            com.facebook.appevents.c.z0(this.A, z14);
            androidx.transition.h.S(this.C, Haptic.Weak, d4Var2);
            in.swiggy.android.network.interceptors.v.E(this.E, f3);
            this.E.setDataModel(bVar3);
            com.facebook.appevents.c.o0(this.F, jVar4);
            in.swiggy.android.network.interceptors.v.B(this.F, i6);
            in.swiggy.android.widget.grid.rxcards.view.di.b.x0(this.G, num);
        }
        if (j8 != 0) {
            this.y.setContentDescription(string);
        }
        if ((j6 & 1574912) != 0) {
            this.y.setImeOptions(i5);
        }
        if ((j6 & 1605632) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
            com.facebook.appevents.c.W(this.y, str2, null, null, null, null);
        }
        if (j23 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.y, i20);
            in.swiggy.android.widget.grid.rxcards.view.di.b.b0(this.y);
            com.bumptech.glide.d.z0(this.y, null, this.L);
            ConstraintLayout constraintLayout2 = this.A;
            in.swiggy.android.network.interceptors.v.B(constraintLayout2, constraintLayout2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp));
            DlsIcon dlsIcon3 = this.C;
            com.facebook.appevents.c.W(dlsIcon3, dlsIcon3.getResources().getString(in.swiggy.android.foodcommons.i.action_go_to_voice_search_content_description), this.C.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView2 = this.F;
            com.facebook.appevents.c.W(appCompatImageView2, appCompatImageView2.getResources().getString(in.swiggy.android.commonapp.m.action_clear_edit_box), this.F.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
        }
        if ((j6 & 1572896) != 0) {
            in.swiggy.android.discovery.b.I(this.y, z10);
        }
        if ((j6 & j3) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.P(this.y, z5);
        }
        if ((j6 & 1573952) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.n.c(this.y, z4, i4);
        }
        if ((j6 & 1589248) != 0) {
            com.facebook.appevents.c.Z(this.z, i3);
        }
        if ((j6 & 1581056) != 0) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.x(this.A, z3, in.swiggy.android.commonapp.h.layout_search_query, in.swiggy.android.commonapp.h.veg_mode_view, bVar2, false);
        }
        if ((j6 & 1835008) != 0) {
            boolean z41 = z9;
            com.facebook.appevents.c.z0(this.B, z41);
            com.facebook.appevents.c.z0(this.C, z41);
        }
        if ((j6 & 1572880) != 0) {
            Boolean bool5 = bool;
            com.facebook.appevents.ml.g.p(this.B, bool5);
            com.facebook.appevents.ml.g.p(this.F, bool5);
        }
        if ((j6 & 1573120) != 0) {
            DlsIcon dlsIcon4 = this.C;
            dlsIcon4.getClass();
            if (themeType == null) {
                themeType = ThemeType.DEFAULT;
            }
            dlsIcon4.d(themeType);
        }
        if ((j6 & 1572868) != 0) {
            kotlin.jvm.internal.m.d(this.D, i7);
            com.facebook.appevents.c.s0(this.D, z8);
        }
        if ((j6 & 1572865) != 0) {
            this.E.setContentDescription(str);
        }
        if ((j6 & 1703936) != 0) {
            com.facebook.appevents.c.z0(this.F, z2);
        }
        if ((j6 & 1576960) != 0) {
            this.G.setDataModel(aVar);
        }
        if ((j6 & 1572992) != 0) {
            this.G.m(z11);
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
