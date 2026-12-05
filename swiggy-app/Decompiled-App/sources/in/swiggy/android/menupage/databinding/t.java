package in.swiggy.android.menupage.databinding;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.card.MaterialCardView;
import com.robinhood.ticker.TickerView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends s {
    public static final SparseIntArray N;
    public final MaterialCardView H;
    public final LinearLayout I;
    public final View J;
    public final ConstraintLayout K;
    public in.swiggy.android.imshoppinglist.shoppingListV2.popup.g L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.cart_fab, 14);
        sparseIntArray.put(in.swiggy.android.menupage.i.tv_dot, 15);
        sparseIntArray.put(in.swiggy.android.menupage.i.tv_saved, 16);
        sparseIntArray.put(in.swiggy.android.menupage.i.iv_checkout, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, null, N);
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) objArrX[10];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[13];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[3];
        super(gVar, view, dlsTextView, linearLayout, dlsStrikethroughTextView, appCompatImageView, dlsTextView2, dlsTextView3, dlsTextView4, (TickerView) objArrX[12], (DlsTextView) objArrX[9], (View) objArrX[8]);
        this.M = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.H = materialCardView;
        materialCardView.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[11];
        this.I = linearLayout2;
        linearLayout2.setTag(null);
        View view2 = (View) objArrX[4];
        this.J = view2;
        view2.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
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
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 524288;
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
        Z((in.swiggy.android.mvvm.viewmodels.l) obj);
        return true;
    }

    @Override // in.swiggy.android.menupage.databinding.s
    public final void Z(in.swiggy.android.mvvm.viewmodels.l lVar) {
        R(4, lVar);
        this.G = lVar;
        synchronized (this) {
            this.M |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0170  */
    /* JADX WARN: Code duplicated, block: B:101:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0184  */
    /* JADX WARN: Code duplicated, block: B:106:0x0187  */
    /* JADX WARN: Code duplicated, block: B:109:0x018f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0196  */
    /* JADX WARN: Code duplicated, block: B:112:0x019a  */
    /* JADX WARN: Code duplicated, block: B:113:0x019f  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:126:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:129:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:132:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:142:0x0202  */
    /* JADX WARN: Code duplicated, block: B:145:0x020b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0212  */
    /* JADX WARN: Code duplicated, block: B:149:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x021c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:155:0x022b  */
    /* JADX WARN: Code duplicated, block: B:156:0x022e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0239  */
    /* JADX WARN: Code duplicated, block: B:163:0x023e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0248  */
    /* JADX WARN: Code duplicated, block: B:167:0x024b  */
    /* JADX WARN: Code duplicated, block: B:16:0x006f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0257 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0259  */
    /* JADX WARN: Code duplicated, block: B:174:0x0260  */
    /* JADX WARN: Code duplicated, block: B:177:0x0268  */
    /* JADX WARN: Code duplicated, block: B:178:0x026f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0277 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0279  */
    /* JADX WARN: Code duplicated, block: B:183:0x027e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0284 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x0286  */
    /* JADX WARN: Code duplicated, block: B:189:0x028e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0294  */
    /* JADX WARN: Code duplicated, block: B:193:0x029c  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:211:0x02f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:214:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:215:0x0304  */
    /* JADX WARN: Code duplicated, block: B:218:0x030e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0312  */
    /* JADX WARN: Code duplicated, block: B:222:0x0317  */
    /* JADX WARN: Code duplicated, block: B:225:0x031f  */
    /* JADX WARN: Code duplicated, block: B:226:0x0322  */
    /* JADX WARN: Code duplicated, block: B:230:0x032b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x032d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0332  */
    /* JADX WARN: Code duplicated, block: B:236:0x033c  */
    /* JADX WARN: Code duplicated, block: B:237:0x033f  */
    /* JADX WARN: Code duplicated, block: B:241:0x0348 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x034a  */
    /* JADX WARN: Code duplicated, block: B:244:0x034f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0359  */
    /* JADX WARN: Code duplicated, block: B:248:0x038e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:292:0x0476 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x0478  */
    /* JADX WARN: Code duplicated, block: B:294:0x047b  */
    /* JADX WARN: Code duplicated, block: B:296:0x047f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x0481  */
    /* JADX WARN: Code duplicated, block: B:299:0x0487  */
    /* JADX WARN: Code duplicated, block: B:300:0x048b  */
    /* JADX WARN: Code duplicated, block: B:303:0x0493 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x0496  */
    /* JADX WARN: Code duplicated, block: B:307:0x049b  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:314:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:317:0x04b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:321:0x04bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:322:0x04be  */
    /* JADX WARN: Code duplicated, block: B:324:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:325:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:328:0x04d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:331:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:334:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:336:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:339:0x04fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:341:0x0501  */
    /* JADX WARN: Code duplicated, block: B:343:0x050a  */
    /* JADX WARN: Code duplicated, block: B:346:0x0513 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:348:0x0516  */
    /* JADX WARN: Code duplicated, block: B:350:0x051f  */
    /* JADX WARN: Code duplicated, block: B:353:0x0528  */
    /* JADX WARN: Code duplicated, block: B:355:0x0549  */
    /* JADX WARN: Code duplicated, block: B:356:0x0554  */
    /* JADX WARN: Code duplicated, block: B:359:0x055c  */
    /* JADX WARN: Code duplicated, block: B:362:0x0568  */
    /* JADX WARN: Code duplicated, block: B:365:0x0578  */
    /* JADX WARN: Code duplicated, block: B:368:0x0583  */
    /* JADX WARN: Code duplicated, block: B:371:0x0591  */
    /* JADX WARN: Code duplicated, block: B:373:0x0598  */
    /* JADX WARN: Code duplicated, block: B:381:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:384:0x05be  */
    /* JADX WARN: Code duplicated, block: B:386:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:387:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:390:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:393:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:396:0x0622  */
    /* JADX WARN: Code duplicated, block: B:399:0x062d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:402:0x063a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0648  */
    /* JADX WARN: Code duplicated, block: B:408:0x0655  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:411:0x0664  */
    /* JADX WARN: Code duplicated, block: B:414:0x0674  */
    /* JADX WARN: Code duplicated, block: B:417:0x0681  */
    /* JADX WARN: Code duplicated, block: B:420:0x0691  */
    /* JADX WARN: Code duplicated, block: B:422:0x069a  */
    /* JADX WARN: Code duplicated, block: B:425:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:427:0x06af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:434:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:65:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x011a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:76:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x013f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:84:0x0149  */
    /* JADX WARN: Code duplicated, block: B:85:0x014c  */
    /* JADX WARN: Code duplicated, block: B:87:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0151  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:91:0x0158  */
    /* JADX WARN: Code duplicated, block: B:92:0x015b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0161  */
    /* JADX WARN: Code duplicated, block: B:97:0x0168  */
    /* JADX WARN: Code duplicated, block: B:99:0x016d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar;
        TextColor textColor;
        TextColor textColor2;
        String str;
        String str2;
        String str3;
        Boolean bool;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ObservableBoolean observableBoolean;
        String str9;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i7;
        Boolean bool2;
        ObservableField observableField;
        Boolean bool3;
        boolean zG;
        ObservableField observableField2;
        boolean z10;
        long j7;
        boolean z11;
        boolean z12;
        boolean z13;
        long j8;
        boolean z14;
        long j9;
        boolean z15;
        long j10;
        boolean z16;
        boolean z17;
        TickerView tickerView;
        String str10;
        MaterialCardView materialCardView;
        Boolean boolValueOf;
        boolean z18;
        ObservableField observableField3;
        long j11;
        long j12;
        boolean z19;
        String str11;
        String str12;
        Boolean bool4;
        in.swiggy.android.imshoppinglist.shoppingListV2.popup.g gVar2;
        String str13;
        String str14;
        boolean z20;
        long j13;
        TextColor textColor3;
        TextColor textColor4;
        int iN;
        long j14;
        long j15;
        String str15;
        boolean z21;
        long j16;
        long j17;
        boolean z22;
        long j18;
        String str16;
        String str17;
        boolean z23;
        int i8;
        String str18;
        String string;
        long j19;
        boolean z24;
        long j20;
        long j21;
        String str19;
        boolean z25;
        long j22;
        int i9;
        int i10;
        boolean z26;
        boolean z27;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt2;
        ObservableField observableField4;
        String str20;
        boolean zIsEmpty;
        ObservableField observableField5;
        long j23;
        boolean zIsEmpty2;
        long j24;
        ObservableInt observableInt3;
        ObservableBoolean observableBoolean3;
        ObservableField observableField6;
        ObservableBoolean observableBoolean4;
        boolean z28;
        long j25;
        ObservableField observableField7;
        String str21;
        boolean zIsEmpty3;
        long j26;
        int i11;
        ObservableField observableField8;
        ObservableField observableField9;
        boolean zIsEmpty4;
        ObservableField observableField10;
        synchronized (this) {
            j2 = this.M;
            this.M = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.l lVar = this.G;
        if ((2097151 & j2) != 0) {
            if ((j2 & 1048593) == 0) {
                z19 = false;
            } else {
                ObservableBoolean observableBoolean5 = lVar != null ? lVar.b2 : null;
                R(0, observableBoolean5);
                if (observableBoolean5 != null) {
                    z19 = observableBoolean5.b;
                } else {
                    z19 = false;
                }
            }
            if ((j2 & 1048594) == 0) {
                str11 = null;
            } else {
                ObservableField observableField11 = lVar != null ? lVar.B : null;
                R(1, observableField11);
                if (observableField11 != null) {
                    str11 = (String) observableField11.e();
                } else {
                    str11 = null;
                }
            }
            if ((j2 & 1048596) != 0) {
                j3 = 1179664;
                ObservableField observableField12 = lVar != null ? lVar.v2 : null;
                R(2, observableField12);
                if (observableField12 != null) {
                    str12 = (String) observableField12.e();
                }
                if ((j2 & 1048600) != 0) {
                    if (lVar != null) {
                        observableField10 = lVar.M;
                    } else {
                        observableField10 = null;
                    }
                    j4 = 1114128;
                    R(3, observableField10);
                    if (observableField10 != null) {
                        bool4 = (Boolean) observableField10.e();
                    }
                    if ((j2 & 1048592) != 0 || lVar == null) {
                        gVar2 = null;
                    } else {
                        gVar2 = this.L;
                        if (gVar2 == null) {
                            gVar2 = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(13);
                            this.L = gVar2;
                        }
                        gVar2.b = lVar;
                    }
                    if ((j2 & 1089584) != 0) {
                        j5 = 268435456;
                        if (lVar != null) {
                            observableField8 = lVar.x;
                            observableField9 = lVar.y;
                        } else {
                            observableField8 = null;
                            observableField9 = null;
                        }
                        R(5, observableField8);
                        R(15, observableField9);
                        if (observableField8 != null) {
                            str13 = (String) observableField8.e();
                        } else {
                            str13 = null;
                        }
                        if (observableField9 != null) {
                            str14 = (String) observableField9.e();
                        } else {
                            str14 = null;
                        }
                        if ((j2 & 1048624) != 0) {
                            if (str13 != null) {
                                zIsEmpty4 = str13.isEmpty();
                            } else {
                                zIsEmpty4 = false;
                            }
                            z20 = !zIsEmpty4;
                        }
                        j13 = j2 & 1048656;
                        i2 = 1;
                        if (j13 != 0) {
                            if (lVar != null) {
                                observableBoolean = lVar.c2;
                            } else {
                                observableBoolean = null;
                            }
                            R(6, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j13 != 0) {
                                if (z6) {
                                    j2 |= 85916123136L;
                                } else {
                                    j2 |= 42958061568L;
                                }
                            }
                            if (z6) {
                                textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                            } else {
                                textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                            }
                            View view = this.F;
                            if (z6) {
                                i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                            } else {
                                i11 = in.swiggy.android.commonsui.ui.f.white100;
                            }
                            iN = androidx.databinding.z.n(view, i11);
                            if (z6) {
                                textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                            } else {
                                textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                            }
                        } else {
                            observableBoolean = null;
                            textColor3 = null;
                            textColor4 = null;
                            z6 = false;
                            iN = 0;
                        }
                        j14 = j2 & 1311376;
                        j15 = j2;
                        if (j14 != 0) {
                            if (lVar != null) {
                                observableField7 = lVar.A;
                            } else {
                                observableField7 = null;
                            }
                            R(7, observableField7);
                            if (observableField7 != null) {
                                str21 = (String) observableField7.e();
                            } else {
                                str21 = null;
                            }
                            if (str21 != null) {
                                zIsEmpty3 = str21.isEmpty();
                            } else {
                                zIsEmpty3 = false;
                            }
                            z21 = !zIsEmpty3;
                            if (j14 != 0) {
                                if (zIsEmpty3) {
                                    j26 = 33554432;
                                } else {
                                    j26 = 67108864;
                                }
                                str15 = str21;
                                j2 = j15 | j26;
                            } else {
                                str15 = str21;
                                j2 = j15;
                            }
                        } else {
                            str15 = null;
                            z21 = false;
                        }
                        j16 = j2 & 1048912;
                        j17 = j2;
                        if (j16 != 0) {
                            if (lVar != null) {
                                observableBoolean4 = lVar.J;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z28 = observableBoolean4.b;
                            } else {
                                z28 = false;
                            }
                            if (j16 != 0) {
                                if (z28) {
                                    j25 = j17 | 4294967296L;
                                } else {
                                    j25 = j17 | 2147483648L;
                                }
                                long j27 = j25;
                                z22 = z28;
                                j2 = j27;
                            } else {
                                z22 = z28;
                                j2 = j17;
                            }
                        } else {
                            z22 = false;
                        }
                        j18 = j2;
                        if ((j2 & 1049616) == 0) {
                            str16 = null;
                        } else {
                            if (lVar != null) {
                                observableField6 = lVar.I;
                            } else {
                                observableField6 = null;
                            }
                            R(10, observableField6);
                            if (observableField6 != null) {
                                str16 = (String) observableField6.e();
                            } else {
                                str16 = null;
                            }
                        }
                        if ((j18 & 1050640) != 0) {
                            if (lVar != null) {
                                observableBoolean3 = lVar.e2;
                            } else {
                                observableBoolean3 = null;
                            }
                            str17 = str16;
                            R(11, observableBoolean3);
                            z23 = observableBoolean3 != null ? observableBoolean3.b : false;
                            if ((j18 & 1052688) != 0) {
                                if (lVar != null) {
                                    observableInt3 = lVar.O;
                                } else {
                                    observableInt3 = null;
                                }
                                z5 = z23;
                                R(12, observableInt3);
                                i8 = observableInt3 != null ? observableInt3.b : 0;
                                if ((j18 & 1352240) != 0) {
                                    if (lVar != null) {
                                        observableField5 = lVar.z;
                                    } else {
                                        observableField5 = null;
                                    }
                                    R(13, observableField5);
                                    if (observableField5 != null) {
                                        str18 = (String) observableField5.e();
                                    } else {
                                        str18 = null;
                                    }
                                    j23 = j18 & 1319440;
                                    if (j23 != 0) {
                                        if (str18 != null) {
                                            zIsEmpty2 = str18.isEmpty();
                                        } else {
                                            zIsEmpty2 = false;
                                        }
                                        z24 = !zIsEmpty2;
                                        if (j23 != 0) {
                                            if (zIsEmpty2) {
                                                j24 = 137438953472L;
                                            } else {
                                                j24 = 274877906944L;
                                            }
                                            j18 |= j24;
                                        }
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j18 & 1089584) != 0) {
                                        string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                                    } else {
                                        string = null;
                                    }
                                    j19 = j18;
                                } else {
                                    z6 = z6;
                                    observableBoolean = observableBoolean;
                                    str18 = null;
                                    string = null;
                                    j19 = j18;
                                    z24 = false;
                                }
                                j20 = j19 & 1065488;
                                j21 = j19;
                                if (j20 != 0) {
                                    if (lVar != null) {
                                        observableField4 = lVar.C;
                                    } else {
                                        observableField4 = null;
                                    }
                                    R(14, observableField4);
                                    if (observableField4 != null) {
                                        str20 = (String) observableField4.e();
                                    } else {
                                        str20 = null;
                                    }
                                    if (str20 != null) {
                                        zIsEmpty = str20.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    z25 = !zIsEmpty;
                                    if (j20 != 0) {
                                        if (zIsEmpty) {
                                            j21 |= 134217728;
                                        } else {
                                            j21 |= j5;
                                        }
                                    }
                                    str19 = str20;
                                    j19 = j21;
                                } else {
                                    str19 = null;
                                    z25 = false;
                                }
                                if ((j19 & j4) != 0) {
                                    j22 = j19;
                                    if (lVar != null) {
                                        observableInt2 = lVar.L;
                                    } else {
                                        observableInt2 = null;
                                    }
                                    R(16, observableInt2);
                                    i9 = observableInt2 != null ? observableInt2.b : 0;
                                    if ((j22 & j3) != 0) {
                                        if (lVar != null) {
                                            observableBoolean2 = lVar.Q;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        i10 = i9;
                                        R(17, observableBoolean2);
                                        z26 = observableBoolean2 != null ? observableBoolean2.b : false;
                                        if ((j22 & 1572880) != 0) {
                                            if (lVar != null) {
                                                observableInt = lVar.N;
                                            } else {
                                                observableInt = null;
                                            }
                                            z27 = z26;
                                            R(19, observableInt);
                                            if (observableInt != null) {
                                                int i12 = observableInt.b;
                                                gVar = gVar2;
                                                str9 = str19;
                                                str2 = str13;
                                                str8 = str12;
                                                textColor2 = textColor3;
                                                z3 = z20;
                                                i6 = i8;
                                                bool = bool4;
                                                str = string;
                                                z = z27;
                                                String str22 = str18;
                                                i4 = i12;
                                                i3 = iN;
                                                z2 = z19;
                                                i5 = i10;
                                                TextColor textColor5 = textColor4;
                                                str4 = str22;
                                                boolean z29 = z22;
                                                str5 = str11;
                                                textColor = textColor5;
                                                String str23 = str17;
                                                str6 = str14;
                                                str3 = str15;
                                                j6 = j22;
                                                z8 = z25;
                                                z9 = z24;
                                                z4 = z29;
                                                z7 = z21;
                                                str7 = str23;
                                            }
                                        } else {
                                            z27 = z26;
                                        }
                                        i3 = iN;
                                        gVar = gVar2;
                                        str9 = str19;
                                        z2 = z19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        i5 = i10;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        TextColor textColor6 = textColor4;
                                        str4 = str18;
                                        i4 = 0;
                                        boolean z30 = z22;
                                        str5 = str11;
                                        textColor = textColor6;
                                        String str24 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z30;
                                        z7 = z21;
                                        str7 = str24;
                                    } else {
                                        i10 = i9;
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i13 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str25 = str18;
                                            i4 = i13;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor7 = textColor4;
                                            str4 = str25;
                                            boolean z210 = z22;
                                            str5 = str11;
                                            textColor = textColor7;
                                            String str26 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z210;
                                            z7 = z21;
                                            str7 = str26;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor8 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z31 = z22;
                                    str5 = str11;
                                    textColor = textColor8;
                                    String str27 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z31;
                                    z7 = z21;
                                    str7 = str27;
                                } else {
                                    j22 = j19;
                                }
                                if ((j22 & j3) != 0) {
                                    if (lVar != null) {
                                        observableBoolean2 = lVar.Q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i10 = i9;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i14 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str28 = str18;
                                            i4 = i14;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor9 = textColor4;
                                            str4 = str28;
                                            boolean z211 = z22;
                                            str5 = str11;
                                            textColor = textColor9;
                                            String str29 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z211;
                                            z7 = z21;
                                            str7 = str29;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor10 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z32 = z22;
                                    str5 = str11;
                                    textColor = textColor10;
                                    String str210 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z32;
                                    z7 = z21;
                                    str7 = str210;
                                } else {
                                    i10 = i9;
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i15 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str211 = str18;
                                        i4 = i15;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11 = textColor4;
                                        str4 = str211;
                                        boolean z212 = z22;
                                        str5 = str11;
                                        textColor = textColor11;
                                        String str212 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z212;
                                        z7 = z21;
                                        str7 = str212;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor12 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z33 = z22;
                                str5 = str11;
                                textColor = textColor12;
                                String str213 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z33;
                                z7 = z21;
                                str7 = str213;
                            } else {
                                z5 = z23;
                            }
                            if ((j18 & 1352240) != 0) {
                                if (lVar != null) {
                                    observableField5 = lVar.z;
                                } else {
                                    observableField5 = null;
                                }
                                R(13, observableField5);
                                if (observableField5 != null) {
                                    str18 = (String) observableField5.e();
                                } else {
                                    str18 = null;
                                }
                                j23 = j18 & 1319440;
                                if (j23 != 0) {
                                    if (str18 != null) {
                                        zIsEmpty2 = str18.isEmpty();
                                    } else {
                                        zIsEmpty2 = false;
                                    }
                                    z24 = !zIsEmpty2;
                                    if (j23 != 0) {
                                        if (zIsEmpty2) {
                                            j24 = 274877906944L;
                                        } else {
                                            j24 = 137438953472L;
                                        }
                                        j18 |= j24;
                                    }
                                } else {
                                    z24 = false;
                                }
                                if ((j18 & 1089584) != 0) {
                                    string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                                } else {
                                    string = null;
                                }
                                j19 = j18;
                            } else {
                                z6 = z6;
                                observableBoolean = observableBoolean;
                                str18 = null;
                                string = null;
                                j19 = j18;
                                z24 = false;
                            }
                            j20 = j19 & 1065488;
                            j21 = j19;
                            if (j20 != 0) {
                                if (lVar != null) {
                                    observableField4 = lVar.C;
                                } else {
                                    observableField4 = null;
                                }
                                R(14, observableField4);
                                if (observableField4 != null) {
                                    str20 = (String) observableField4.e();
                                } else {
                                    str20 = null;
                                }
                                if (str20 != null) {
                                    zIsEmpty = str20.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z25 = !zIsEmpty;
                                if (j20 != 0) {
                                    if (zIsEmpty) {
                                        j21 |= j5;
                                    } else {
                                        j21 |= 134217728;
                                    }
                                }
                                str19 = str20;
                                j19 = j21;
                            } else {
                                str19 = null;
                                z25 = false;
                            }
                            if ((j19 & j4) != 0) {
                                j22 = j19;
                                if (lVar != null) {
                                    observableInt2 = lVar.L;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j22 & j3) != 0) {
                                    if (lVar != null) {
                                        observableBoolean2 = lVar.Q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i10 = i9;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i16 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str214 = str18;
                                            i4 = i16;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor13 = textColor4;
                                            str4 = str214;
                                            boolean z213 = z22;
                                            str5 = str11;
                                            textColor = textColor13;
                                            String str215 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z213;
                                            z7 = z21;
                                            str7 = str215;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor14 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z34 = z22;
                                    str5 = str11;
                                    textColor = textColor14;
                                    String str216 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z34;
                                    z7 = z21;
                                    str7 = str216;
                                } else {
                                    i10 = i9;
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i17 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str217 = str18;
                                        i4 = i17;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor15 = textColor4;
                                        str4 = str217;
                                        boolean z214 = z22;
                                        str5 = str11;
                                        textColor = textColor15;
                                        String str218 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z214;
                                        z7 = z21;
                                        str7 = str218;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor16 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z35 = z22;
                                str5 = str11;
                                textColor = textColor16;
                                String str219 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z35;
                                z7 = z21;
                                str7 = str219;
                            } else {
                                j22 = j19;
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i18 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2110 = str18;
                                        i4 = i18;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor17 = textColor4;
                                        str4 = str2110;
                                        boolean z215 = z22;
                                        str5 = str11;
                                        textColor = textColor17;
                                        String str2111 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z215;
                                        z7 = z21;
                                        str7 = str2111;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor18 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z36 = z22;
                                str5 = str11;
                                textColor = textColor18;
                                String str2112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z36;
                                z7 = z21;
                                str7 = str2112;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i19 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2113 = str18;
                                    i4 = i19;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor19 = textColor4;
                                    str4 = str2113;
                                    boolean z216 = z22;
                                    str5 = str11;
                                    textColor = textColor19;
                                    String str2114 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z216;
                                    z7 = z21;
                                    str7 = str2114;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z37 = z22;
                            str5 = str11;
                            textColor = textColor110;
                            String str2115 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z37;
                            z7 = z21;
                            str7 = str2115;
                        } else {
                            str17 = str16;
                        }
                        if ((j18 & 1052688) != 0) {
                            if (lVar != null) {
                                observableInt3 = lVar.O;
                            } else {
                                observableInt3 = null;
                            }
                            z5 = z23;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j18 & 1352240) != 0) {
                                if (lVar != null) {
                                    observableField5 = lVar.z;
                                } else {
                                    observableField5 = null;
                                }
                                R(13, observableField5);
                                if (observableField5 != null) {
                                    str18 = (String) observableField5.e();
                                } else {
                                    str18 = null;
                                }
                                j23 = j18 & 1319440;
                                if (j23 != 0) {
                                    if (str18 != null) {
                                        zIsEmpty2 = str18.isEmpty();
                                    } else {
                                        zIsEmpty2 = false;
                                    }
                                    z24 = !zIsEmpty2;
                                    if (j23 != 0) {
                                        if (zIsEmpty2) {
                                            j24 = 274877906944L;
                                        } else {
                                            j24 = 137438953472L;
                                        }
                                        j18 |= j24;
                                    }
                                } else {
                                    z24 = false;
                                }
                                if ((j18 & 1089584) != 0) {
                                    string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                                } else {
                                    string = null;
                                }
                                j19 = j18;
                            } else {
                                z6 = z6;
                                observableBoolean = observableBoolean;
                                str18 = null;
                                string = null;
                                j19 = j18;
                                z24 = false;
                            }
                            j20 = j19 & 1065488;
                            j21 = j19;
                            if (j20 != 0) {
                                if (lVar != null) {
                                    observableField4 = lVar.C;
                                } else {
                                    observableField4 = null;
                                }
                                R(14, observableField4);
                                if (observableField4 != null) {
                                    str20 = (String) observableField4.e();
                                } else {
                                    str20 = null;
                                }
                                if (str20 != null) {
                                    zIsEmpty = str20.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z25 = !zIsEmpty;
                                if (j20 != 0) {
                                    if (zIsEmpty) {
                                        j21 |= j5;
                                    } else {
                                        j21 |= 134217728;
                                    }
                                }
                                str19 = str20;
                                j19 = j21;
                            } else {
                                str19 = null;
                                z25 = false;
                            }
                            if ((j19 & j4) != 0) {
                                j22 = j19;
                                if (lVar != null) {
                                    observableInt2 = lVar.L;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j22 & j3) != 0) {
                                    if (lVar != null) {
                                        observableBoolean2 = lVar.Q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i10 = i9;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i110 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str2116 = str18;
                                            i4 = i110;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor111 = textColor4;
                                            str4 = str2116;
                                            boolean z217 = z22;
                                            str5 = str11;
                                            textColor = textColor111;
                                            String str2117 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z217;
                                            z7 = z21;
                                            str7 = str2117;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor112 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z38 = z22;
                                    str5 = str11;
                                    textColor = textColor112;
                                    String str2118 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z38;
                                    z7 = z21;
                                    str7 = str2118;
                                } else {
                                    i10 = i9;
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i111 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2119 = str18;
                                        i4 = i111;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor113 = textColor4;
                                        str4 = str2119;
                                        boolean z218 = z22;
                                        str5 = str11;
                                        textColor = textColor113;
                                        String str21110 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z218;
                                        z7 = z21;
                                        str7 = str21110;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor114 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z39 = z22;
                                str5 = str11;
                                textColor = textColor114;
                                String str21111 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z39;
                                z7 = z21;
                                str7 = str21111;
                            } else {
                                j22 = j19;
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i112 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str21112 = str18;
                                        i4 = i112;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor115 = textColor4;
                                        str4 = str21112;
                                        boolean z219 = z22;
                                        str5 = str11;
                                        textColor = textColor115;
                                        String str21113 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z219;
                                        z7 = z21;
                                        str7 = str21113;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor116 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z310 = z22;
                                str5 = str11;
                                textColor = textColor116;
                                String str21114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z310;
                                z7 = z21;
                                str7 = str21114;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i113 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21115 = str18;
                                    i4 = i113;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor117 = textColor4;
                                    str4 = str21115;
                                    boolean z2110 = z22;
                                    str5 = str11;
                                    textColor = textColor117;
                                    String str21116 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2110;
                                    z7 = z21;
                                    str7 = str21116;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311 = z22;
                            str5 = str11;
                            textColor = textColor118;
                            String str21117 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311;
                            z7 = z21;
                            str7 = str21117;
                        } else {
                            z5 = z23;
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i114 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str21118 = str18;
                                        i4 = i114;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor119 = textColor4;
                                        str4 = str21118;
                                        boolean z2111 = z22;
                                        str5 = str11;
                                        textColor = textColor119;
                                        String str21119 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2111;
                                        z7 = z21;
                                        str7 = str21119;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor1110 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z312 = z22;
                                str5 = str11;
                                textColor = textColor1110;
                                String str211110 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z312;
                                z7 = z21;
                                str7 = str211110;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i115 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111 = str18;
                                    i4 = i115;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111 = textColor4;
                                    str4 = str211111;
                                    boolean z2112 = z22;
                                    str5 = str11;
                                    textColor = textColor1111;
                                    String str211112 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2112;
                                    z7 = z21;
                                    str7 = str211112;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1112 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z313 = z22;
                            str5 = str11;
                            textColor = textColor1112;
                            String str211113 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z313;
                            z7 = z21;
                            str7 = str211113;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i116 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211114 = str18;
                                    i4 = i116;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1113 = textColor4;
                                    str4 = str211114;
                                    boolean z2113 = z22;
                                    str5 = str11;
                                    textColor = textColor1113;
                                    String str211115 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2113;
                                    z7 = z21;
                                    str7 = str211115;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z314 = z22;
                            str5 = str11;
                            textColor = textColor1114;
                            String str211116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z314;
                            z7 = z21;
                            str7 = str211116;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i117 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211117 = str18;
                                i4 = i117;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1115 = textColor4;
                                str4 = str211117;
                                boolean z2114 = z22;
                                str5 = str11;
                                textColor = textColor1115;
                                String str211118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2114;
                                z7 = z21;
                                str7 = str211118;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z315 = z22;
                        str5 = str11;
                        textColor = textColor1116;
                        String str211119 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z315;
                        z7 = z21;
                        str7 = str211119;
                    } else {
                        j5 = 268435456;
                        str13 = null;
                        str14 = null;
                    }
                    z20 = false;
                    j13 = j2 & 1048656;
                    i2 = 1;
                    if (j13 != 0) {
                        if (lVar != null) {
                            observableBoolean = lVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j13 != 0) {
                            if (z6) {
                                j2 |= 85916123136L;
                            } else {
                                j2 |= 42958061568L;
                            }
                        }
                        if (z6) {
                            textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        } else {
                            textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                        }
                        View view2 = this.F;
                        if (z6) {
                            i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                        } else {
                            i11 = in.swiggy.android.commonsui.ui.f.white100;
                        }
                        iN = androidx.databinding.z.n(view2, i11);
                        if (z6) {
                            textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        } else {
                            textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        }
                    } else {
                        observableBoolean = null;
                        textColor3 = null;
                        textColor4 = null;
                        z6 = false;
                        iN = 0;
                    }
                    j14 = j2 & 1311376;
                    j15 = j2;
                    if (j14 != 0) {
                        if (lVar != null) {
                            observableField7 = lVar.A;
                        } else {
                            observableField7 = null;
                        }
                        R(7, observableField7);
                        if (observableField7 != null) {
                            str21 = (String) observableField7.e();
                        } else {
                            str21 = null;
                        }
                        if (str21 != null) {
                            zIsEmpty3 = str21.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z21 = !zIsEmpty3;
                        if (j14 != 0) {
                            if (zIsEmpty3) {
                                j26 = 67108864;
                            } else {
                                j26 = 33554432;
                            }
                            str15 = str21;
                            j2 = j15 | j26;
                        } else {
                            str15 = str21;
                            j2 = j15;
                        }
                    } else {
                        str15 = null;
                        z21 = false;
                    }
                    j16 = j2 & 1048912;
                    j17 = j2;
                    if (j16 != 0) {
                        if (lVar != null) {
                            observableBoolean4 = lVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z28 = observableBoolean4.b;
                        } else {
                            z28 = false;
                        }
                        if (j16 != 0) {
                            if (z28) {
                                j25 = j17 | 4294967296L;
                            } else {
                                j25 = j17 | 2147483648L;
                            }
                            long j28 = j25;
                            z22 = z28;
                            j2 = j28;
                        } else {
                            z22 = z28;
                            j2 = j17;
                        }
                    } else {
                        z22 = false;
                    }
                    j18 = j2;
                    if ((j2 & 1049616) == 0) {
                        str16 = null;
                    } else {
                        if (lVar != null) {
                            observableField6 = lVar.I;
                        } else {
                            observableField6 = null;
                        }
                        R(10, observableField6);
                        if (observableField6 != null) {
                            str16 = (String) observableField6.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j18 & 1050640) != 0) {
                        if (lVar != null) {
                            observableBoolean3 = lVar.e2;
                        } else {
                            observableBoolean3 = null;
                        }
                        str17 = str16;
                        R(11, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j18 & 1052688) != 0) {
                            if (lVar != null) {
                                observableInt3 = lVar.O;
                            } else {
                                observableInt3 = null;
                            }
                            z5 = z23;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j18 & 1352240) != 0) {
                                if (lVar != null) {
                                    observableField5 = lVar.z;
                                } else {
                                    observableField5 = null;
                                }
                                R(13, observableField5);
                                if (observableField5 != null) {
                                    str18 = (String) observableField5.e();
                                } else {
                                    str18 = null;
                                }
                                j23 = j18 & 1319440;
                                if (j23 != 0) {
                                    if (str18 != null) {
                                        zIsEmpty2 = str18.isEmpty();
                                    } else {
                                        zIsEmpty2 = false;
                                    }
                                    z24 = !zIsEmpty2;
                                    if (j23 != 0) {
                                        if (zIsEmpty2) {
                                            j24 = 274877906944L;
                                        } else {
                                            j24 = 137438953472L;
                                        }
                                        j18 |= j24;
                                    }
                                } else {
                                    z24 = false;
                                }
                                if ((j18 & 1089584) != 0) {
                                    string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                                } else {
                                    string = null;
                                }
                                j19 = j18;
                            } else {
                                z6 = z6;
                                observableBoolean = observableBoolean;
                                str18 = null;
                                string = null;
                                j19 = j18;
                                z24 = false;
                            }
                            j20 = j19 & 1065488;
                            j21 = j19;
                            if (j20 != 0) {
                                if (lVar != null) {
                                    observableField4 = lVar.C;
                                } else {
                                    observableField4 = null;
                                }
                                R(14, observableField4);
                                if (observableField4 != null) {
                                    str20 = (String) observableField4.e();
                                } else {
                                    str20 = null;
                                }
                                if (str20 != null) {
                                    zIsEmpty = str20.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z25 = !zIsEmpty;
                                if (j20 != 0) {
                                    if (zIsEmpty) {
                                        j21 |= j5;
                                    } else {
                                        j21 |= 134217728;
                                    }
                                }
                                str19 = str20;
                                j19 = j21;
                            } else {
                                str19 = null;
                                z25 = false;
                            }
                            if ((j19 & j4) != 0) {
                                j22 = j19;
                                if (lVar != null) {
                                    observableInt2 = lVar.L;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j22 & j3) != 0) {
                                    if (lVar != null) {
                                        observableBoolean2 = lVar.Q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i10 = i9;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i118 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str2111110 = str18;
                                            i4 = i118;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor1117 = textColor4;
                                            str4 = str2111110;
                                            boolean z2115 = z22;
                                            str5 = str11;
                                            textColor = textColor1117;
                                            String str2111111 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z2115;
                                            z7 = z21;
                                            str7 = str2111111;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor1118 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z316 = z22;
                                    str5 = str11;
                                    textColor = textColor1118;
                                    String str2111112 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z316;
                                    z7 = z21;
                                    str7 = str2111112;
                                } else {
                                    i10 = i9;
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i119 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111113 = str18;
                                        i4 = i119;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor1119 = textColor4;
                                        str4 = str2111113;
                                        boolean z2116 = z22;
                                        str5 = str11;
                                        textColor = textColor1119;
                                        String str2111114 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2116;
                                        z7 = z21;
                                        str7 = str2111114;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11110 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z317 = z22;
                                str5 = str11;
                                textColor = textColor11110;
                                String str2111115 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z317;
                                z7 = z21;
                                str7 = str2111115;
                            } else {
                                j22 = j19;
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i1110 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111116 = str18;
                                        i4 = i1110;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111 = textColor4;
                                        str4 = str2111116;
                                        boolean z2117 = z22;
                                        str5 = str11;
                                        textColor = textColor11111;
                                        String str2111117 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2117;
                                        z7 = z21;
                                        str7 = str2111117;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11112 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z318 = z22;
                                str5 = str11;
                                textColor = textColor11112;
                                String str2111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z318;
                                z7 = z21;
                                str7 = str2111118;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111119 = str18;
                                    i4 = i1111;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11113 = textColor4;
                                    str4 = str2111119;
                                    boolean z2118 = z22;
                                    str5 = str11;
                                    textColor = textColor11113;
                                    String str21111110 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2118;
                                    z7 = z21;
                                    str7 = str21111110;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor11114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z319 = z22;
                            str5 = str11;
                            textColor = textColor11114;
                            String str21111111 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z319;
                            z7 = z21;
                            str7 = str21111111;
                        } else {
                            z5 = z23;
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i1112 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str21111112 = str18;
                                        i4 = i1112;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11115 = textColor4;
                                        str4 = str21111112;
                                        boolean z2119 = z22;
                                        str5 = str11;
                                        textColor = textColor11115;
                                        String str21111113 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2119;
                                        z7 = z21;
                                        str7 = str21111113;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11116 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z3110 = z22;
                                str5 = str11;
                                textColor = textColor11116;
                                String str21111114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z3110;
                                z7 = z21;
                                str7 = str21111114;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1113 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111115 = str18;
                                    i4 = i1113;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11117 = textColor4;
                                    str4 = str21111115;
                                    boolean z21110 = z22;
                                    str5 = str11;
                                    textColor = textColor11117;
                                    String str21111116 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21110;
                                    z7 = z21;
                                    str7 = str21111116;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor11118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111 = z22;
                            str5 = str11;
                            textColor = textColor11118;
                            String str21111117 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111;
                            z7 = z21;
                            str7 = str21111117;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1114 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111118 = str18;
                                    i4 = i1114;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11119 = textColor4;
                                    str4 = str21111118;
                                    boolean z21111 = z22;
                                    str5 = str11;
                                    textColor = textColor11119;
                                    String str21111119 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111;
                                    z7 = z21;
                                    str7 = str21111119;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3112 = z22;
                            str5 = str11;
                            textColor = textColor111110;
                            String str211111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3112;
                            z7 = z21;
                            str7 = str211111110;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1115 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111 = str18;
                                i4 = i1115;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111 = textColor4;
                                str4 = str211111111;
                                boolean z21112 = z22;
                                str5 = str11;
                                textColor = textColor111111;
                                String str211111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21112;
                                z7 = z21;
                                str7 = str211111112;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3113 = z22;
                        str5 = str11;
                        textColor = textColor111112;
                        String str211111113 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3113;
                        z7 = z21;
                        str7 = str211111113;
                    } else {
                        str17 = str16;
                    }
                    if ((j18 & 1052688) != 0) {
                        if (lVar != null) {
                            observableInt3 = lVar.O;
                        } else {
                            observableInt3 = null;
                        }
                        z5 = z23;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i1116 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str211111114 = str18;
                                        i4 = i1116;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor111113 = textColor4;
                                        str4 = str211111114;
                                        boolean z21113 = z22;
                                        str5 = str11;
                                        textColor = textColor111113;
                                        String str211111115 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z21113;
                                        z7 = z21;
                                        str7 = str211111115;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor111114 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z3114 = z22;
                                str5 = str11;
                                textColor = textColor111114;
                                String str211111116 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z3114;
                                z7 = z21;
                                str7 = str211111116;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1117 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111117 = str18;
                                    i4 = i1117;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111115 = textColor4;
                                    str4 = str211111117;
                                    boolean z21114 = z22;
                                    str5 = str11;
                                    textColor = textColor111115;
                                    String str211111118 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21114;
                                    z7 = z21;
                                    str7 = str211111118;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111116 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3115 = z22;
                            str5 = str11;
                            textColor = textColor111116;
                            String str211111119 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3115;
                            z7 = z21;
                            str7 = str211111119;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1118 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111110 = str18;
                                    i4 = i1118;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111117 = textColor4;
                                    str4 = str2111111110;
                                    boolean z21115 = z22;
                                    str5 = str11;
                                    textColor = textColor111117;
                                    String str2111111111 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21115;
                                    z7 = z21;
                                    str7 = str2111111111;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3116 = z22;
                            str5 = str11;
                            textColor = textColor111118;
                            String str2111111112 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3116;
                            z7 = z21;
                            str7 = str2111111112;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1119 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111113 = str18;
                                i4 = i1119;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111119 = textColor4;
                                str4 = str2111111113;
                                boolean z21116 = z22;
                                str5 = str11;
                                textColor = textColor111119;
                                String str2111111114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21116;
                                z7 = z21;
                                str7 = str2111111114;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111110 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3117 = z22;
                        str5 = str11;
                        textColor = textColor1111110;
                        String str2111111115 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3117;
                        z7 = z21;
                        str7 = str2111111115;
                    } else {
                        z5 = z23;
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i11110 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111116 = str18;
                                    i4 = i11110;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111 = textColor4;
                                    str4 = str2111111116;
                                    boolean z21117 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111;
                                    String str2111111117 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21117;
                                    z7 = z21;
                                    str7 = str2111111117;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111112 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3118 = z22;
                            str5 = str11;
                            textColor = textColor1111112;
                            String str2111111118 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3118;
                            z7 = z21;
                            str7 = str2111111118;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111119 = str18;
                                i4 = i11111;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111113 = textColor4;
                                str4 = str2111111119;
                                boolean z21118 = z22;
                                str5 = str11;
                                textColor = textColor1111113;
                                String str21111111110 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21118;
                                z7 = z21;
                                str7 = str21111111110;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111114 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3119 = z22;
                        str5 = str11;
                        textColor = textColor1111114;
                        String str21111111111 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3119;
                        z7 = z21;
                        str7 = str21111111111;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11112 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111112 = str18;
                                i4 = i11112;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111115 = textColor4;
                                str4 = str21111111112;
                                boolean z21119 = z22;
                                str5 = str11;
                                textColor = textColor1111115;
                                String str21111111113 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21119;
                                z7 = z21;
                                str7 = str21111111113;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31110 = z22;
                        str5 = str11;
                        textColor = textColor1111116;
                        String str21111111114 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31110;
                        z7 = z21;
                        str7 = str21111111114;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11113 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111115 = str18;
                            i4 = i11113;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111117 = textColor4;
                            str4 = str21111111115;
                            boolean z211110 = z22;
                            str5 = str11;
                            textColor = textColor1111117;
                            String str21111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211110;
                            z7 = z21;
                            str7 = str21111111116;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111118 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111 = z22;
                    str5 = str11;
                    textColor = textColor1111118;
                    String str21111111117 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111;
                    z7 = z21;
                    str7 = str21111111117;
                } else {
                    j4 = 1114128;
                }
                bool4 = null;
                if ((j2 & 1048592) != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = null;
                }
                if ((j2 & 1089584) != 0) {
                    j5 = 268435456;
                    if (lVar != null) {
                        observableField8 = lVar.x;
                        observableField9 = lVar.y;
                    } else {
                        observableField8 = null;
                        observableField9 = null;
                    }
                    R(5, observableField8);
                    R(15, observableField9);
                    if (observableField8 != null) {
                        str13 = (String) observableField8.e();
                    } else {
                        str13 = null;
                    }
                    if (observableField9 != null) {
                        str14 = (String) observableField9.e();
                    } else {
                        str14 = null;
                    }
                    if ((j2 & 1048624) != 0) {
                        if (str13 != null) {
                            zIsEmpty4 = str13.isEmpty();
                        } else {
                            zIsEmpty4 = false;
                        }
                        z20 = !zIsEmpty4;
                    }
                    j13 = j2 & 1048656;
                    i2 = 1;
                    if (j13 != 0) {
                        if (lVar != null) {
                            observableBoolean = lVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j13 != 0) {
                            if (z6) {
                                j2 |= 85916123136L;
                            } else {
                                j2 |= 42958061568L;
                            }
                        }
                        if (z6) {
                            textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        } else {
                            textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                        }
                        View view3 = this.F;
                        if (z6) {
                            i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                        } else {
                            i11 = in.swiggy.android.commonsui.ui.f.white100;
                        }
                        iN = androidx.databinding.z.n(view3, i11);
                        if (z6) {
                            textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        } else {
                            textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        }
                    } else {
                        observableBoolean = null;
                        textColor3 = null;
                        textColor4 = null;
                        z6 = false;
                        iN = 0;
                    }
                    j14 = j2 & 1311376;
                    j15 = j2;
                    if (j14 != 0) {
                        if (lVar != null) {
                            observableField7 = lVar.A;
                        } else {
                            observableField7 = null;
                        }
                        R(7, observableField7);
                        if (observableField7 != null) {
                            str21 = (String) observableField7.e();
                        } else {
                            str21 = null;
                        }
                        if (str21 != null) {
                            zIsEmpty3 = str21.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z21 = !zIsEmpty3;
                        if (j14 != 0) {
                            if (zIsEmpty3) {
                                j26 = 67108864;
                            } else {
                                j26 = 33554432;
                            }
                            str15 = str21;
                            j2 = j15 | j26;
                        } else {
                            str15 = str21;
                            j2 = j15;
                        }
                    } else {
                        str15 = null;
                        z21 = false;
                    }
                    j16 = j2 & 1048912;
                    j17 = j2;
                    if (j16 != 0) {
                        if (lVar != null) {
                            observableBoolean4 = lVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z28 = observableBoolean4.b;
                        } else {
                            z28 = false;
                        }
                        if (j16 != 0) {
                            if (z28) {
                                j25 = j17 | 4294967296L;
                            } else {
                                j25 = j17 | 2147483648L;
                            }
                            long j29 = j25;
                            z22 = z28;
                            j2 = j29;
                        } else {
                            z22 = z28;
                            j2 = j17;
                        }
                    } else {
                        z22 = false;
                    }
                    j18 = j2;
                    if ((j2 & 1049616) == 0) {
                        str16 = null;
                    } else {
                        if (lVar != null) {
                            observableField6 = lVar.I;
                        } else {
                            observableField6 = null;
                        }
                        R(10, observableField6);
                        if (observableField6 != null) {
                            str16 = (String) observableField6.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j18 & 1050640) != 0) {
                        if (lVar != null) {
                            observableBoolean3 = lVar.e2;
                        } else {
                            observableBoolean3 = null;
                        }
                        str17 = str16;
                        R(11, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j18 & 1052688) != 0) {
                            if (lVar != null) {
                                observableInt3 = lVar.O;
                            } else {
                                observableInt3 = null;
                            }
                            z5 = z23;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j18 & 1352240) != 0) {
                                if (lVar != null) {
                                    observableField5 = lVar.z;
                                } else {
                                    observableField5 = null;
                                }
                                R(13, observableField5);
                                if (observableField5 != null) {
                                    str18 = (String) observableField5.e();
                                } else {
                                    str18 = null;
                                }
                                j23 = j18 & 1319440;
                                if (j23 != 0) {
                                    if (str18 != null) {
                                        zIsEmpty2 = str18.isEmpty();
                                    } else {
                                        zIsEmpty2 = false;
                                    }
                                    z24 = !zIsEmpty2;
                                    if (j23 != 0) {
                                        if (zIsEmpty2) {
                                            j24 = 274877906944L;
                                        } else {
                                            j24 = 137438953472L;
                                        }
                                        j18 |= j24;
                                    }
                                } else {
                                    z24 = false;
                                }
                                if ((j18 & 1089584) != 0) {
                                    string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                                } else {
                                    string = null;
                                }
                                j19 = j18;
                            } else {
                                z6 = z6;
                                observableBoolean = observableBoolean;
                                str18 = null;
                                string = null;
                                j19 = j18;
                                z24 = false;
                            }
                            j20 = j19 & 1065488;
                            j21 = j19;
                            if (j20 != 0) {
                                if (lVar != null) {
                                    observableField4 = lVar.C;
                                } else {
                                    observableField4 = null;
                                }
                                R(14, observableField4);
                                if (observableField4 != null) {
                                    str20 = (String) observableField4.e();
                                } else {
                                    str20 = null;
                                }
                                if (str20 != null) {
                                    zIsEmpty = str20.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z25 = !zIsEmpty;
                                if (j20 != 0) {
                                    if (zIsEmpty) {
                                        j21 |= j5;
                                    } else {
                                        j21 |= 134217728;
                                    }
                                }
                                str19 = str20;
                                j19 = j21;
                            } else {
                                str19 = null;
                                z25 = false;
                            }
                            if ((j19 & j4) != 0) {
                                j22 = j19;
                                if (lVar != null) {
                                    observableInt2 = lVar.L;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j22 & j3) != 0) {
                                    if (lVar != null) {
                                        observableBoolean2 = lVar.Q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i10 = i9;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i11114 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str21111111118 = str18;
                                            i4 = i11114;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor1111119 = textColor4;
                                            str4 = str21111111118;
                                            boolean z211111 = z22;
                                            str5 = str11;
                                            textColor = textColor1111119;
                                            String str21111111119 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z211111;
                                            z7 = z21;
                                            str7 = str21111111119;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor11111110 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z31112 = z22;
                                    str5 = str11;
                                    textColor = textColor11111110;
                                    String str211111111110 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z31112;
                                    z7 = z21;
                                    str7 = str211111111110;
                                } else {
                                    i10 = i9;
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i11115 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str211111111111 = str18;
                                        i4 = i11115;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111111 = textColor4;
                                        str4 = str211111111111;
                                        boolean z211112 = z22;
                                        str5 = str11;
                                        textColor = textColor11111111;
                                        String str211111111112 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211112;
                                        z7 = z21;
                                        str7 = str211111111112;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111112 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31113 = z22;
                                str5 = str11;
                                textColor = textColor11111112;
                                String str211111111113 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31113;
                                z7 = z21;
                                str7 = str211111111113;
                            } else {
                                j22 = j19;
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i11116 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str211111111114 = str18;
                                        i4 = i11116;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111113 = textColor4;
                                        str4 = str211111111114;
                                        boolean z211113 = z22;
                                        str5 = str11;
                                        textColor = textColor11111113;
                                        String str211111111115 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211113;
                                        z7 = z21;
                                        str7 = str211111111115;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111114 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31114 = z22;
                                str5 = str11;
                                textColor = textColor11111114;
                                String str211111111116 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31114;
                                z7 = z21;
                                str7 = str211111111116;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i11117 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111111117 = str18;
                                    i4 = i11117;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111115 = textColor4;
                                    str4 = str211111111117;
                                    boolean z211114 = z22;
                                    str5 = str11;
                                    textColor = textColor11111115;
                                    String str211111111118 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211114;
                                    z7 = z21;
                                    str7 = str211111111118;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor11111116 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31115 = z22;
                            str5 = str11;
                            textColor = textColor11111116;
                            String str211111111119 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31115;
                            z7 = z21;
                            str7 = str211111111119;
                        } else {
                            z5 = z23;
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i11118 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111111111110 = str18;
                                        i4 = i11118;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111117 = textColor4;
                                        str4 = str2111111111110;
                                        boolean z211115 = z22;
                                        str5 = str11;
                                        textColor = textColor11111117;
                                        String str2111111111111 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211115;
                                        z7 = z21;
                                        str7 = str2111111111111;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111118 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31116 = z22;
                                str5 = str11;
                                textColor = textColor11111118;
                                String str2111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31116;
                                z7 = z21;
                                str7 = str2111111111112;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i11119 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111113 = str18;
                                    i4 = i11119;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111119 = textColor4;
                                    str4 = str2111111111113;
                                    boolean z211116 = z22;
                                    str5 = str11;
                                    textColor = textColor11111119;
                                    String str2111111111114 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211116;
                                    z7 = z21;
                                    str7 = str2111111111114;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31117 = z22;
                            str5 = str11;
                            textColor = textColor111111110;
                            String str2111111111115 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31117;
                            z7 = z21;
                            str7 = str2111111111115;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111110 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111116 = str18;
                                    i4 = i111110;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111 = textColor4;
                                    str4 = str2111111111116;
                                    boolean z211117 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111;
                                    String str2111111111117 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211117;
                                    z7 = z21;
                                    str7 = str2111111111117;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111112 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31118 = z22;
                            str5 = str11;
                            textColor = textColor111111112;
                            String str2111111111118 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31118;
                            z7 = z21;
                            str7 = str2111111111118;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111119 = str18;
                                i4 = i111111;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111113 = textColor4;
                                str4 = str2111111111119;
                                boolean z211118 = z22;
                                str5 = str11;
                                textColor = textColor111111113;
                                String str21111111111110 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z211118;
                                z7 = z21;
                                str7 = str21111111111110;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111114 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31119 = z22;
                        str5 = str11;
                        textColor = textColor111111114;
                        String str21111111111111 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31119;
                        z7 = z21;
                        str7 = str21111111111111;
                    } else {
                        str17 = str16;
                    }
                    if ((j18 & 1052688) != 0) {
                        if (lVar != null) {
                            observableInt3 = lVar.O;
                        } else {
                            observableInt3 = null;
                        }
                        z5 = z23;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i111112 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str21111111111112 = str18;
                                        i4 = i111112;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor111111115 = textColor4;
                                        str4 = str21111111111112;
                                        boolean z211119 = z22;
                                        str5 = str11;
                                        textColor = textColor111111115;
                                        String str21111111111113 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211119;
                                        z7 = z21;
                                        str7 = str21111111111113;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor111111116 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z311110 = z22;
                                str5 = str11;
                                textColor = textColor111111116;
                                String str21111111111114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z311110;
                                z7 = z21;
                                str7 = str21111111111114;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111113 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111115 = str18;
                                    i4 = i111113;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111117 = textColor4;
                                    str4 = str21111111111115;
                                    boolean z2111110 = z22;
                                    str5 = str11;
                                    textColor = textColor111111117;
                                    String str21111111111116 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111110;
                                    z7 = z21;
                                    str7 = str21111111111116;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111 = z22;
                            str5 = str11;
                            textColor = textColor111111118;
                            String str21111111111117 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111;
                            z7 = z21;
                            str7 = str21111111111117;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111114 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111118 = str18;
                                    i4 = i111114;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111119 = textColor4;
                                    str4 = str21111111111118;
                                    boolean z2111111 = z22;
                                    str5 = str11;
                                    textColor = textColor111111119;
                                    String str21111111111119 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111111;
                                    z7 = z21;
                                    str7 = str21111111111119;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311112 = z22;
                            str5 = str11;
                            textColor = textColor1111111110;
                            String str211111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311112;
                            z7 = z21;
                            str7 = str211111111111110;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111115 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111 = str18;
                                i4 = i111115;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111 = textColor4;
                                str4 = str211111111111111;
                                boolean z2111112 = z22;
                                str5 = str11;
                                textColor = textColor1111111111;
                                String str211111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111112;
                                z7 = z21;
                                str7 = str211111111111112;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311113 = z22;
                        str5 = str11;
                        textColor = textColor1111111112;
                        String str211111111111113 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311113;
                        z7 = z21;
                        str7 = str211111111111113;
                    } else {
                        z5 = z23;
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111116 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111111111114 = str18;
                                    i4 = i111116;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111113 = textColor4;
                                    str4 = str211111111111114;
                                    boolean z2111113 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111113;
                                    String str211111111111115 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111113;
                                    z7 = z21;
                                    str7 = str211111111111115;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311114 = z22;
                            str5 = str11;
                            textColor = textColor1111111114;
                            String str211111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311114;
                            z7 = z21;
                            str7 = str211111111111116;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111117 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111117 = str18;
                                i4 = i111117;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111115 = textColor4;
                                str4 = str211111111111117;
                                boolean z2111114 = z22;
                                str5 = str11;
                                textColor = textColor1111111115;
                                String str211111111111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111114;
                                z7 = z21;
                                str7 = str211111111111118;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311115 = z22;
                        str5 = str11;
                        textColor = textColor1111111116;
                        String str211111111111119 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311115;
                        z7 = z21;
                        str7 = str211111111111119;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111118 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111110 = str18;
                                i4 = i111118;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111117 = textColor4;
                                str4 = str2111111111111110;
                                boolean z2111115 = z22;
                                str5 = str11;
                                textColor = textColor1111111117;
                                String str2111111111111111 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111115;
                                z7 = z21;
                                str7 = str2111111111111111;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311116 = z22;
                        str5 = str11;
                        textColor = textColor1111111118;
                        String str2111111111111112 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311116;
                        z7 = z21;
                        str7 = str2111111111111112;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i111119 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111113 = str18;
                            i4 = i111119;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111119 = textColor4;
                            str4 = str2111111111111113;
                            boolean z2111116 = z22;
                            str5 = str11;
                            textColor = textColor1111111119;
                            String str2111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z2111116;
                            z7 = z21;
                            str7 = str2111111111111114;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111110 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z311117 = z22;
                    str5 = str11;
                    textColor = textColor11111111110;
                    String str2111111111111115 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z311117;
                    z7 = z21;
                    str7 = str2111111111111115;
                } else {
                    j5 = 268435456;
                    str13 = null;
                    str14 = null;
                }
                z20 = false;
                j13 = j2 & 1048656;
                i2 = 1;
                if (j13 != 0) {
                    if (lVar != null) {
                        observableBoolean = lVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j13 != 0) {
                        if (z6) {
                            j2 |= 85916123136L;
                        } else {
                            j2 |= 42958061568L;
                        }
                    }
                    if (z6) {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    }
                    View view4 = this.F;
                    if (z6) {
                        i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                    } else {
                        i11 = in.swiggy.android.commonsui.ui.f.white100;
                    }
                    iN = androidx.databinding.z.n(view4, i11);
                    if (z6) {
                        textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                } else {
                    observableBoolean = null;
                    textColor3 = null;
                    textColor4 = null;
                    z6 = false;
                    iN = 0;
                }
                j14 = j2 & 1311376;
                j15 = j2;
                if (j14 != 0) {
                    if (lVar != null) {
                        observableField7 = lVar.A;
                    } else {
                        observableField7 = null;
                    }
                    R(7, observableField7);
                    if (observableField7 != null) {
                        str21 = (String) observableField7.e();
                    } else {
                        str21 = null;
                    }
                    if (str21 != null) {
                        zIsEmpty3 = str21.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z21 = !zIsEmpty3;
                    if (j14 != 0) {
                        if (zIsEmpty3) {
                            j26 = 67108864;
                        } else {
                            j26 = 33554432;
                        }
                        str15 = str21;
                        j2 = j15 | j26;
                    } else {
                        str15 = str21;
                        j2 = j15;
                    }
                } else {
                    str15 = null;
                    z21 = false;
                }
                j16 = j2 & 1048912;
                j17 = j2;
                if (j16 != 0) {
                    if (lVar != null) {
                        observableBoolean4 = lVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z28 = observableBoolean4.b;
                    } else {
                        z28 = false;
                    }
                    if (j16 != 0) {
                        if (z28) {
                            j25 = j17 | 4294967296L;
                        } else {
                            j25 = j17 | 2147483648L;
                        }
                        long j210 = j25;
                        z22 = z28;
                        j2 = j210;
                    } else {
                        z22 = z28;
                        j2 = j17;
                    }
                } else {
                    z22 = false;
                }
                j18 = j2;
                if ((j2 & 1049616) == 0) {
                    str16 = null;
                } else {
                    if (lVar != null) {
                        observableField6 = lVar.I;
                    } else {
                        observableField6 = null;
                    }
                    R(10, observableField6);
                    if (observableField6 != null) {
                        str16 = (String) observableField6.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j18 & 1050640) != 0) {
                    if (lVar != null) {
                        observableBoolean3 = lVar.e2;
                    } else {
                        observableBoolean3 = null;
                    }
                    str17 = str16;
                    R(11, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j18 & 1052688) != 0) {
                        if (lVar != null) {
                            observableInt3 = lVar.O;
                        } else {
                            observableInt3 = null;
                        }
                        z5 = z23;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i1111110 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111111111111116 = str18;
                                        i4 = i1111110;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111111111 = textColor4;
                                        str4 = str2111111111111116;
                                        boolean z2111117 = z22;
                                        str5 = str11;
                                        textColor = textColor11111111111;
                                        String str2111111111111117 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2111117;
                                        z7 = z21;
                                        str7 = str2111111111111117;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111111112 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z311118 = z22;
                                str5 = str11;
                                textColor = textColor11111111112;
                                String str2111111111111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z311118;
                                z7 = z21;
                                str7 = str2111111111111118;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111111 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111119 = str18;
                                    i4 = i1111111;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111113 = textColor4;
                                    str4 = str2111111111111119;
                                    boolean z2111118 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111113;
                                    String str21111111111111110 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111118;
                                    z7 = z21;
                                    str7 = str21111111111111110;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor11111111114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311119 = z22;
                            str5 = str11;
                            textColor = textColor11111111114;
                            String str21111111111111111 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311119;
                            z7 = z21;
                            str7 = str21111111111111111;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111112 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111112 = str18;
                                    i4 = i1111112;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111115 = textColor4;
                                    str4 = str21111111111111112;
                                    boolean z2111119 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111115;
                                    String str21111111111111113 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111119;
                                    z7 = z21;
                                    str7 = str21111111111111113;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor11111111116 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111110 = z22;
                            str5 = str11;
                            textColor = textColor11111111116;
                            String str21111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111110;
                            z7 = z21;
                            str7 = str21111111111111114;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111113 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111115 = str18;
                                i4 = i1111113;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor11111111117 = textColor4;
                                str4 = str21111111111111115;
                                boolean z21111110 = z22;
                                str5 = str11;
                                textColor = textColor11111111117;
                                String str21111111111111116 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111110;
                                z7 = z21;
                                str7 = str21111111111111116;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor11111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111 = z22;
                        str5 = str11;
                        textColor = textColor11111111118;
                        String str21111111111111117 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111;
                        z7 = z21;
                        str7 = str21111111111111117;
                    } else {
                        z5 = z23;
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111114 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111118 = str18;
                                    i4 = i1111114;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111119 = textColor4;
                                    str4 = str21111111111111118;
                                    boolean z21111111 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111119;
                                    String str21111111111111119 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111111;
                                    z7 = z21;
                                    str7 = str21111111111111119;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111112 = z22;
                            str5 = str11;
                            textColor = textColor111111111110;
                            String str211111111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111112;
                            z7 = z21;
                            str7 = str211111111111111110;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111115 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111 = str18;
                                i4 = i1111115;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111 = textColor4;
                                str4 = str211111111111111111;
                                boolean z21111112 = z22;
                                str5 = str11;
                                textColor = textColor111111111111;
                                String str211111111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111112;
                                z7 = z21;
                                str7 = str211111111111111112;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111113 = z22;
                        str5 = str11;
                        textColor = textColor111111111112;
                        String str211111111111111113 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111113;
                        z7 = z21;
                        str7 = str211111111111111113;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111116 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111114 = str18;
                                i4 = i1111116;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111113 = textColor4;
                                str4 = str211111111111111114;
                                boolean z21111113 = z22;
                                str5 = str11;
                                textColor = textColor111111111113;
                                String str211111111111111115 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111113;
                                z7 = z21;
                                str7 = str211111111111111115;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111114 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111114 = z22;
                        str5 = str11;
                        textColor = textColor111111111114;
                        String str211111111111111116 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111114;
                        z7 = z21;
                        str7 = str211111111111111116;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111117 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str211111111111111117 = str18;
                            i4 = i1111117;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor111111111115 = textColor4;
                            str4 = str211111111111111117;
                            boolean z21111114 = z22;
                            str5 = str11;
                            textColor = textColor111111111115;
                            String str211111111111111118 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z21111114;
                            z7 = z21;
                            str7 = str211111111111111118;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor111111111116 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111115 = z22;
                    str5 = str11;
                    textColor = textColor111111111116;
                    String str211111111111111119 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111115;
                    z7 = z21;
                    str7 = str211111111111111119;
                } else {
                    str17 = str16;
                }
                if ((j18 & 1052688) != 0) {
                    if (lVar != null) {
                        observableInt3 = lVar.O;
                    } else {
                        observableInt3 = null;
                    }
                    z5 = z23;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111118 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111110 = str18;
                                    i4 = i1111118;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111117 = textColor4;
                                    str4 = str2111111111111111110;
                                    boolean z21111115 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111117;
                                    String str2111111111111111111 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111115;
                                    z7 = z21;
                                    str7 = str2111111111111111111;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111116 = z22;
                            str5 = str11;
                            textColor = textColor111111111118;
                            String str2111111111111111112 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111116;
                            z7 = z21;
                            str7 = str2111111111111111112;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111119 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111113 = str18;
                                i4 = i1111119;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111119 = textColor4;
                                str4 = str2111111111111111113;
                                boolean z21111116 = z22;
                                str5 = str11;
                                textColor = textColor111111111119;
                                String str2111111111111111114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111116;
                                z7 = z21;
                                str7 = str2111111111111111114;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111110 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111117 = z22;
                        str5 = str11;
                        textColor = textColor1111111111110;
                        String str2111111111111111115 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111117;
                        z7 = z21;
                        str7 = str2111111111111111115;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111110 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111116 = str18;
                                i4 = i11111110;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111 = textColor4;
                                str4 = str2111111111111111116;
                                boolean z21111117 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111;
                                String str2111111111111111117 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111117;
                                z7 = z21;
                                str7 = str2111111111111111117;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111118 = z22;
                        str5 = str11;
                        textColor = textColor1111111111112;
                        String str2111111111111111118 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111118;
                        z7 = z21;
                        str7 = str2111111111111111118;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111119 = str18;
                            i4 = i11111111;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111113 = textColor4;
                            str4 = str2111111111111111119;
                            boolean z21111118 = z22;
                            str5 = str11;
                            textColor = textColor1111111111113;
                            String str21111111111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z21111118;
                            z7 = z21;
                            str7 = str21111111111111111110;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111114 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111119 = z22;
                    str5 = str11;
                    textColor = textColor1111111111114;
                    String str21111111111111111111 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111119;
                    z7 = z21;
                    str7 = str21111111111111111111;
                } else {
                    z5 = z23;
                }
                if ((j18 & 1352240) != 0) {
                    if (lVar != null) {
                        observableField5 = lVar.z;
                    } else {
                        observableField5 = null;
                    }
                    R(13, observableField5);
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    j23 = j18 & 1319440;
                    if (j23 != 0) {
                        if (str18 != null) {
                            zIsEmpty2 = str18.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z24 = !zIsEmpty2;
                        if (j23 != 0) {
                            if (zIsEmpty2) {
                                j24 = 274877906944L;
                            } else {
                                j24 = 137438953472L;
                            }
                            j18 |= j24;
                        }
                    } else {
                        z24 = false;
                    }
                    if ((j18 & 1089584) != 0) {
                        string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                    } else {
                        string = null;
                    }
                    j19 = j18;
                } else {
                    z6 = z6;
                    observableBoolean = observableBoolean;
                    str18 = null;
                    string = null;
                    j19 = j18;
                    z24 = false;
                }
                j20 = j19 & 1065488;
                j21 = j19;
                if (j20 != 0) {
                    if (lVar != null) {
                        observableField4 = lVar.C;
                    } else {
                        observableField4 = null;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str20 = (String) observableField4.e();
                    } else {
                        str20 = null;
                    }
                    if (str20 != null) {
                        zIsEmpty = str20.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z25 = !zIsEmpty;
                    if (j20 != 0) {
                        if (zIsEmpty) {
                            j21 |= j5;
                        } else {
                            j21 |= 134217728;
                        }
                    }
                    str19 = str20;
                    j19 = j21;
                } else {
                    str19 = null;
                    z25 = false;
                }
                if ((j19 & j4) != 0) {
                    j22 = j19;
                    if (lVar != null) {
                        observableInt2 = lVar.L;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111112 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111112 = str18;
                                i4 = i11111112;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111115 = textColor4;
                                str4 = str21111111111111111112;
                                boolean z21111119 = z22;
                                str5 = str11;
                                textColor = textColor1111111111115;
                                String str21111111111111111113 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111119;
                                z7 = z21;
                                str7 = str21111111111111111113;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31111110 = z22;
                        str5 = str11;
                        textColor = textColor1111111111116;
                        String str21111111111111111114 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31111110;
                        z7 = z21;
                        str7 = str21111111111111111114;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111113 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111111111111115 = str18;
                            i4 = i11111113;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111117 = textColor4;
                            str4 = str21111111111111111115;
                            boolean z211111110 = z22;
                            str5 = str11;
                            textColor = textColor1111111111117;
                            String str21111111111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111110;
                            z7 = z21;
                            str7 = str21111111111111111116;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111118 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111 = z22;
                    str5 = str11;
                    textColor = textColor1111111111118;
                    String str21111111111111111117 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111;
                    z7 = z21;
                    str7 = str21111111111111111117;
                } else {
                    j22 = j19;
                }
                if ((j22 & j3) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.Q;
                    } else {
                        observableBoolean2 = null;
                    }
                    i10 = i9;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111114 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111111111111118 = str18;
                            i4 = i11111114;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111119 = textColor4;
                            str4 = str21111111111111111118;
                            boolean z211111111 = z22;
                            str5 = str11;
                            textColor = textColor1111111111119;
                            String str21111111111111111119 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111;
                            z7 = z21;
                            str7 = str21111111111111111119;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111110 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111112 = z22;
                    str5 = str11;
                    textColor = textColor11111111111110;
                    String str211111111111111111110 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111112;
                    z7 = z21;
                    str7 = str211111111111111111110;
                } else {
                    i10 = i9;
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i11111115 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str211111111111111111111 = str18;
                        i4 = i11111115;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor11111111111111 = textColor4;
                        str4 = str211111111111111111111;
                        boolean z211111112 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111;
                        String str211111111111111111112 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z211111112;
                        z7 = z21;
                        str7 = str211111111111111111112;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor11111111111112 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z31111113 = z22;
                str5 = str11;
                textColor = textColor11111111111112;
                String str211111111111111111113 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z31111113;
                z7 = z21;
                str7 = str211111111111111111113;
            } else {
                j3 = 1179664;
            }
            str12 = null;
            if ((j2 & 1048600) != 0) {
                if (lVar != null) {
                    observableField10 = lVar.M;
                } else {
                    observableField10 = null;
                }
                j4 = 1114128;
                R(3, observableField10);
                if (observableField10 != null) {
                    bool4 = (Boolean) observableField10.e();
                }
                if ((j2 & 1048592) != 0) {
                    gVar2 = null;
                } else {
                    gVar2 = null;
                }
                if ((j2 & 1089584) != 0) {
                    j5 = 268435456;
                    if (lVar != null) {
                        observableField8 = lVar.x;
                        observableField9 = lVar.y;
                    } else {
                        observableField8 = null;
                        observableField9 = null;
                    }
                    R(5, observableField8);
                    R(15, observableField9);
                    if (observableField8 != null) {
                        str13 = (String) observableField8.e();
                    } else {
                        str13 = null;
                    }
                    if (observableField9 != null) {
                        str14 = (String) observableField9.e();
                    } else {
                        str14 = null;
                    }
                    if ((j2 & 1048624) != 0) {
                        if (str13 != null) {
                            zIsEmpty4 = str13.isEmpty();
                        } else {
                            zIsEmpty4 = false;
                        }
                        z20 = !zIsEmpty4;
                    }
                    j13 = j2 & 1048656;
                    i2 = 1;
                    if (j13 != 0) {
                        if (lVar != null) {
                            observableBoolean = lVar.c2;
                        } else {
                            observableBoolean = null;
                        }
                        R(6, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j13 != 0) {
                            if (z6) {
                                j2 |= 85916123136L;
                            } else {
                                j2 |= 42958061568L;
                            }
                        }
                        if (z6) {
                            textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        } else {
                            textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                        }
                        View view5 = this.F;
                        if (z6) {
                            i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                        } else {
                            i11 = in.swiggy.android.commonsui.ui.f.white100;
                        }
                        iN = androidx.databinding.z.n(view5, i11);
                        if (z6) {
                            textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                        } else {
                            textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                        }
                    } else {
                        observableBoolean = null;
                        textColor3 = null;
                        textColor4 = null;
                        z6 = false;
                        iN = 0;
                    }
                    j14 = j2 & 1311376;
                    j15 = j2;
                    if (j14 != 0) {
                        if (lVar != null) {
                            observableField7 = lVar.A;
                        } else {
                            observableField7 = null;
                        }
                        R(7, observableField7);
                        if (observableField7 != null) {
                            str21 = (String) observableField7.e();
                        } else {
                            str21 = null;
                        }
                        if (str21 != null) {
                            zIsEmpty3 = str21.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z21 = !zIsEmpty3;
                        if (j14 != 0) {
                            if (zIsEmpty3) {
                                j26 = 67108864;
                            } else {
                                j26 = 33554432;
                            }
                            str15 = str21;
                            j2 = j15 | j26;
                        } else {
                            str15 = str21;
                            j2 = j15;
                        }
                    } else {
                        str15 = null;
                        z21 = false;
                    }
                    j16 = j2 & 1048912;
                    j17 = j2;
                    if (j16 != 0) {
                        if (lVar != null) {
                            observableBoolean4 = lVar.J;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z28 = observableBoolean4.b;
                        } else {
                            z28 = false;
                        }
                        if (j16 != 0) {
                            if (z28) {
                                j25 = j17 | 4294967296L;
                            } else {
                                j25 = j17 | 2147483648L;
                            }
                            long j211 = j25;
                            z22 = z28;
                            j2 = j211;
                        } else {
                            z22 = z28;
                            j2 = j17;
                        }
                    } else {
                        z22 = false;
                    }
                    j18 = j2;
                    if ((j2 & 1049616) == 0) {
                        str16 = null;
                    } else {
                        if (lVar != null) {
                            observableField6 = lVar.I;
                        } else {
                            observableField6 = null;
                        }
                        R(10, observableField6);
                        if (observableField6 != null) {
                            str16 = (String) observableField6.e();
                        } else {
                            str16 = null;
                        }
                    }
                    if ((j18 & 1050640) != 0) {
                        if (lVar != null) {
                            observableBoolean3 = lVar.e2;
                        } else {
                            observableBoolean3 = null;
                        }
                        str17 = str16;
                        R(11, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j18 & 1052688) != 0) {
                            if (lVar != null) {
                                observableInt3 = lVar.O;
                            } else {
                                observableInt3 = null;
                            }
                            z5 = z23;
                            R(12, observableInt3);
                            if (observableInt3 != null) {
                            }
                            if ((j18 & 1352240) != 0) {
                                if (lVar != null) {
                                    observableField5 = lVar.z;
                                } else {
                                    observableField5 = null;
                                }
                                R(13, observableField5);
                                if (observableField5 != null) {
                                    str18 = (String) observableField5.e();
                                } else {
                                    str18 = null;
                                }
                                j23 = j18 & 1319440;
                                if (j23 != 0) {
                                    if (str18 != null) {
                                        zIsEmpty2 = str18.isEmpty();
                                    } else {
                                        zIsEmpty2 = false;
                                    }
                                    z24 = !zIsEmpty2;
                                    if (j23 != 0) {
                                        if (zIsEmpty2) {
                                            j24 = 274877906944L;
                                        } else {
                                            j24 = 137438953472L;
                                        }
                                        j18 |= j24;
                                    }
                                } else {
                                    z24 = false;
                                }
                                if ((j18 & 1089584) != 0) {
                                    string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                                } else {
                                    string = null;
                                }
                                j19 = j18;
                            } else {
                                z6 = z6;
                                observableBoolean = observableBoolean;
                                str18 = null;
                                string = null;
                                j19 = j18;
                                z24 = false;
                            }
                            j20 = j19 & 1065488;
                            j21 = j19;
                            if (j20 != 0) {
                                if (lVar != null) {
                                    observableField4 = lVar.C;
                                } else {
                                    observableField4 = null;
                                }
                                R(14, observableField4);
                                if (observableField4 != null) {
                                    str20 = (String) observableField4.e();
                                } else {
                                    str20 = null;
                                }
                                if (str20 != null) {
                                    zIsEmpty = str20.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                z25 = !zIsEmpty;
                                if (j20 != 0) {
                                    if (zIsEmpty) {
                                        j21 |= j5;
                                    } else {
                                        j21 |= 134217728;
                                    }
                                }
                                str19 = str20;
                                j19 = j21;
                            } else {
                                str19 = null;
                                z25 = false;
                            }
                            if ((j19 & j4) != 0) {
                                j22 = j19;
                                if (lVar != null) {
                                    observableInt2 = lVar.L;
                                } else {
                                    observableInt2 = null;
                                }
                                R(16, observableInt2);
                                if (observableInt2 != null) {
                                }
                                if ((j22 & j3) != 0) {
                                    if (lVar != null) {
                                        observableBoolean2 = lVar.Q;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i10 = i9;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                    }
                                    if ((j22 & 1572880) != 0) {
                                        if (lVar != null) {
                                            observableInt = lVar.N;
                                        } else {
                                            observableInt = null;
                                        }
                                        z27 = z26;
                                        R(19, observableInt);
                                        if (observableInt != null) {
                                            int i11111116 = observableInt.b;
                                            gVar = gVar2;
                                            str9 = str19;
                                            str2 = str13;
                                            str8 = str12;
                                            textColor2 = textColor3;
                                            z3 = z20;
                                            i6 = i8;
                                            bool = bool4;
                                            str = string;
                                            z = z27;
                                            String str211111111111111111114 = str18;
                                            i4 = i11111116;
                                            i3 = iN;
                                            z2 = z19;
                                            i5 = i10;
                                            TextColor textColor11111111111113 = textColor4;
                                            str4 = str211111111111111111114;
                                            boolean z211111113 = z22;
                                            str5 = str11;
                                            textColor = textColor11111111111113;
                                            String str211111111111111111115 = str17;
                                            str6 = str14;
                                            str3 = str15;
                                            j6 = j22;
                                            z8 = z25;
                                            z9 = z24;
                                            z4 = z211111113;
                                            z7 = z21;
                                            str7 = str211111111111111111115;
                                        }
                                    } else {
                                        z27 = z26;
                                    }
                                    i3 = iN;
                                    gVar = gVar2;
                                    str9 = str19;
                                    z2 = z19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    i5 = i10;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    TextColor textColor11111111111114 = textColor4;
                                    str4 = str18;
                                    i4 = 0;
                                    boolean z31111114 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111111114;
                                    String str211111111111111111116 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z31111114;
                                    z7 = z21;
                                    str7 = str211111111111111111116;
                                } else {
                                    i10 = i9;
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i11111117 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str211111111111111111117 = str18;
                                        i4 = i11111117;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111111111115 = textColor4;
                                        str4 = str211111111111111111117;
                                        boolean z211111114 = z22;
                                        str5 = str11;
                                        textColor = textColor11111111111115;
                                        String str211111111111111111118 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211111114;
                                        z7 = z21;
                                        str7 = str211111111111111111118;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111111111116 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31111115 = z22;
                                str5 = str11;
                                textColor = textColor11111111111116;
                                String str211111111111111111119 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31111115;
                                z7 = z21;
                                str7 = str211111111111111111119;
                            } else {
                                j22 = j19;
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i11111118 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111111111111111111110 = str18;
                                        i4 = i11111118;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111111111117 = textColor4;
                                        str4 = str2111111111111111111110;
                                        boolean z211111115 = z22;
                                        str5 = str11;
                                        textColor = textColor11111111111117;
                                        String str2111111111111111111111 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211111115;
                                        z7 = z21;
                                        str7 = str2111111111111111111111;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111111111118 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31111116 = z22;
                                str5 = str11;
                                textColor = textColor11111111111118;
                                String str2111111111111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31111116;
                                z7 = z21;
                                str7 = str2111111111111111111112;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i11111119 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111111113 = str18;
                                    i4 = i11111119;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111111119 = textColor4;
                                    str4 = str2111111111111111111113;
                                    boolean z211111116 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111111119;
                                    String str2111111111111111111114 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211111116;
                                    z7 = z21;
                                    str7 = str2111111111111111111114;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31111117 = z22;
                            str5 = str11;
                            textColor = textColor111111111111110;
                            String str2111111111111111111115 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31111117;
                            z7 = z21;
                            str7 = str2111111111111111111115;
                        } else {
                            z5 = z23;
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i111111110 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111111111111111111116 = str18;
                                        i4 = i111111110;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor111111111111111 = textColor4;
                                        str4 = str2111111111111111111116;
                                        boolean z211111117 = z22;
                                        str5 = str11;
                                        textColor = textColor111111111111111;
                                        String str2111111111111111111117 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211111117;
                                        z7 = z21;
                                        str7 = str2111111111111111111117;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor111111111111112 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31111118 = z22;
                                str5 = str11;
                                textColor = textColor111111111111112;
                                String str2111111111111111111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31111118;
                                z7 = z21;
                                str7 = str2111111111111111111118;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111111 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111111119 = str18;
                                    i4 = i111111111;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111111113 = textColor4;
                                    str4 = str2111111111111111111119;
                                    boolean z211111118 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111111113;
                                    String str21111111111111111111110 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211111118;
                                    z7 = z21;
                                    str7 = str21111111111111111111110;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31111119 = z22;
                            str5 = str11;
                            textColor = textColor111111111111114;
                            String str21111111111111111111111 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31111119;
                            z7 = z21;
                            str7 = str21111111111111111111111;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111112 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111111111112 = str18;
                                    i4 = i111111112;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111111115 = textColor4;
                                    str4 = str21111111111111111111112;
                                    boolean z211111119 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111111115;
                                    String str21111111111111111111113 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211111119;
                                    z7 = z21;
                                    str7 = str21111111111111111111113;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111116 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111110 = z22;
                            str5 = str11;
                            textColor = textColor111111111111116;
                            String str21111111111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111110;
                            z7 = z21;
                            str7 = str21111111111111111111114;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111113 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111111115 = str18;
                                i4 = i111111113;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111117 = textColor4;
                                str4 = str21111111111111111111115;
                                boolean z2111111110 = z22;
                                str5 = str11;
                                textColor = textColor111111111111117;
                                String str21111111111111111111116 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111110;
                                z7 = z21;
                                str7 = str21111111111111111111116;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111111 = z22;
                        str5 = str11;
                        textColor = textColor111111111111118;
                        String str21111111111111111111117 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111111;
                        z7 = z21;
                        str7 = str21111111111111111111117;
                    } else {
                        str17 = str16;
                    }
                    if ((j18 & 1052688) != 0) {
                        if (lVar != null) {
                            observableInt3 = lVar.O;
                        } else {
                            observableInt3 = null;
                        }
                        z5 = z23;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i111111114 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str21111111111111111111118 = str18;
                                        i4 = i111111114;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor111111111111119 = textColor4;
                                        str4 = str21111111111111111111118;
                                        boolean z2111111111 = z22;
                                        str5 = str11;
                                        textColor = textColor111111111111119;
                                        String str21111111111111111111119 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2111111111;
                                        z7 = z21;
                                        str7 = str21111111111111111111119;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor1111111111111110 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z311111112 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111110;
                                String str211111111111111111111110 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z311111112;
                                z7 = z21;
                                str7 = str211111111111111111111110;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111115 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111111111111111111111 = str18;
                                    i4 = i111111115;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111111111111 = textColor4;
                                    str4 = str211111111111111111111111;
                                    boolean z2111111112 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111111111111;
                                    String str211111111111111111111112 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111111112;
                                    z7 = z21;
                                    str7 = str211111111111111111111112;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111111111112 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111113 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111112;
                            String str211111111111111111111113 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111113;
                            z7 = z21;
                            str7 = str211111111111111111111113;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111116 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111111111111111111114 = str18;
                                    i4 = i111111116;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111111111113 = textColor4;
                                    str4 = str211111111111111111111114;
                                    boolean z2111111113 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111111111113;
                                    String str211111111111111111111115 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111111113;
                                    z7 = z21;
                                    str7 = str211111111111111111111115;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111111111114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111114 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111114;
                            String str211111111111111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111114;
                            z7 = z21;
                            str7 = str211111111111111111111116;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111117 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111111117 = str18;
                                i4 = i111111117;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111115 = textColor4;
                                str4 = str211111111111111111111117;
                                boolean z2111111114 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111115;
                                String str211111111111111111111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111114;
                                z7 = z21;
                                str7 = str211111111111111111111118;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111115 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111116;
                        String str211111111111111111111119 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111115;
                        z7 = z21;
                        str7 = str211111111111111111111119;
                    } else {
                        z5 = z23;
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111118 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111111111110 = str18;
                                    i4 = i111111118;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111111111117 = textColor4;
                                    str4 = str2111111111111111111111110;
                                    boolean z2111111115 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111111111117;
                                    String str2111111111111111111111111 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111111115;
                                    z7 = z21;
                                    str7 = str2111111111111111111111111;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111111111118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111116 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111118;
                            String str2111111111111111111111112 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111116;
                            z7 = z21;
                            str7 = str2111111111111111111111112;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111119 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111113 = str18;
                                i4 = i111111119;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111119 = textColor4;
                                str4 = str2111111111111111111111113;
                                boolean z2111111116 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111119;
                                String str2111111111111111111111114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111116;
                                z7 = z21;
                                str7 = str2111111111111111111111114;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor11111111111111110 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111117 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111110;
                        String str2111111111111111111111115 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111117;
                        z7 = z21;
                        str7 = str2111111111111111111111115;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111110 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111116 = str18;
                                i4 = i1111111110;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor11111111111111111 = textColor4;
                                str4 = str2111111111111111111111116;
                                boolean z2111111117 = z22;
                                str5 = str11;
                                textColor = textColor11111111111111111;
                                String str2111111111111111111111117 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111117;
                                z7 = z21;
                                str7 = str2111111111111111111111117;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor11111111111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111118 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111112;
                        String str2111111111111111111111118 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111118;
                        z7 = z21;
                        str7 = str2111111111111111111111118;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111111111 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111111111119 = str18;
                            i4 = i1111111111;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor11111111111111113 = textColor4;
                            str4 = str2111111111111111111111119;
                            boolean z2111111118 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111113;
                            String str21111111111111111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z2111111118;
                            z7 = z21;
                            str7 = str21111111111111111111111110;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111114 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z311111119 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111114;
                    String str21111111111111111111111111 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z311111119;
                    z7 = z21;
                    str7 = str21111111111111111111111111;
                } else {
                    j5 = 268435456;
                    str13 = null;
                    str14 = null;
                }
                z20 = false;
                j13 = j2 & 1048656;
                i2 = 1;
                if (j13 != 0) {
                    if (lVar != null) {
                        observableBoolean = lVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j13 != 0) {
                        if (z6) {
                            j2 |= 85916123136L;
                        } else {
                            j2 |= 42958061568L;
                        }
                    }
                    if (z6) {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    }
                    View view6 = this.F;
                    if (z6) {
                        i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                    } else {
                        i11 = in.swiggy.android.commonsui.ui.f.white100;
                    }
                    iN = androidx.databinding.z.n(view6, i11);
                    if (z6) {
                        textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                } else {
                    observableBoolean = null;
                    textColor3 = null;
                    textColor4 = null;
                    z6 = false;
                    iN = 0;
                }
                j14 = j2 & 1311376;
                j15 = j2;
                if (j14 != 0) {
                    if (lVar != null) {
                        observableField7 = lVar.A;
                    } else {
                        observableField7 = null;
                    }
                    R(7, observableField7);
                    if (observableField7 != null) {
                        str21 = (String) observableField7.e();
                    } else {
                        str21 = null;
                    }
                    if (str21 != null) {
                        zIsEmpty3 = str21.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z21 = !zIsEmpty3;
                    if (j14 != 0) {
                        if (zIsEmpty3) {
                            j26 = 67108864;
                        } else {
                            j26 = 33554432;
                        }
                        str15 = str21;
                        j2 = j15 | j26;
                    } else {
                        str15 = str21;
                        j2 = j15;
                    }
                } else {
                    str15 = null;
                    z21 = false;
                }
                j16 = j2 & 1048912;
                j17 = j2;
                if (j16 != 0) {
                    if (lVar != null) {
                        observableBoolean4 = lVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z28 = observableBoolean4.b;
                    } else {
                        z28 = false;
                    }
                    if (j16 != 0) {
                        if (z28) {
                            j25 = j17 | 4294967296L;
                        } else {
                            j25 = j17 | 2147483648L;
                        }
                        long j212 = j25;
                        z22 = z28;
                        j2 = j212;
                    } else {
                        z22 = z28;
                        j2 = j17;
                    }
                } else {
                    z22 = false;
                }
                j18 = j2;
                if ((j2 & 1049616) == 0) {
                    str16 = null;
                } else {
                    if (lVar != null) {
                        observableField6 = lVar.I;
                    } else {
                        observableField6 = null;
                    }
                    R(10, observableField6);
                    if (observableField6 != null) {
                        str16 = (String) observableField6.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j18 & 1050640) != 0) {
                    if (lVar != null) {
                        observableBoolean3 = lVar.e2;
                    } else {
                        observableBoolean3 = null;
                    }
                    str17 = str16;
                    R(11, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j18 & 1052688) != 0) {
                        if (lVar != null) {
                            observableInt3 = lVar.O;
                        } else {
                            observableInt3 = null;
                        }
                        z5 = z23;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i1111111112 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str21111111111111111111111112 = str18;
                                        i4 = i1111111112;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111111111111115 = textColor4;
                                        str4 = str21111111111111111111111112;
                                        boolean z2111111119 = z22;
                                        str5 = str11;
                                        textColor = textColor11111111111111115;
                                        String str21111111111111111111111113 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z2111111119;
                                        z7 = z21;
                                        str7 = str21111111111111111111111113;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111111111111116 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z3111111110 = z22;
                                str5 = str11;
                                textColor = textColor11111111111111116;
                                String str21111111111111111111111114 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z3111111110;
                                z7 = z21;
                                str7 = str21111111111111111111111114;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111111113 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111111111111115 = str18;
                                    i4 = i1111111113;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111111111117 = textColor4;
                                    str4 = str21111111111111111111111115;
                                    boolean z21111111110 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111111111117;
                                    String str21111111111111111111111116 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111111110;
                                    z7 = z21;
                                    str7 = str21111111111111111111111116;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor11111111111111118 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111111111 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111118;
                            String str21111111111111111111111117 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111111111;
                            z7 = z21;
                            str7 = str21111111111111111111111117;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111111114 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111111111111118 = str18;
                                    i4 = i1111111114;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111111111119 = textColor4;
                                    str4 = str21111111111111111111111118;
                                    boolean z21111111111 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111111111119;
                                    String str21111111111111111111111119 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111111111;
                                    z7 = z21;
                                    str7 = str21111111111111111111111119;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111111112 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111110;
                            String str211111111111111111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111111112;
                            z7 = z21;
                            str7 = str211111111111111111111111110;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111115 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111111111111 = str18;
                                i4 = i1111111115;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111 = textColor4;
                                str4 = str211111111111111111111111111;
                                boolean z21111111112 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111;
                                String str211111111111111111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111112;
                                z7 = z21;
                                str7 = str211111111111111111111111112;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111113 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111112;
                        String str211111111111111111111111113 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111113;
                        z7 = z21;
                        str7 = str211111111111111111111111113;
                    } else {
                        z5 = z23;
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111111116 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111111111111111111111114 = str18;
                                    i4 = i1111111116;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111111111113 = textColor4;
                                    str4 = str211111111111111111111111114;
                                    boolean z21111111113 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111111111113;
                                    String str211111111111111111111111115 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111111113;
                                    z7 = z21;
                                    str7 = str211111111111111111111111115;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111111114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111111114 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111114;
                            String str211111111111111111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111111114;
                            z7 = z21;
                            str7 = str211111111111111111111111116;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111117 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111111111117 = str18;
                                i4 = i1111111117;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111115 = textColor4;
                                str4 = str211111111111111111111111117;
                                boolean z21111111114 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111115;
                                String str211111111111111111111111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111114;
                                z7 = z21;
                                str7 = str211111111111111111111111118;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111115 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111116;
                        String str211111111111111111111111119 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111115;
                        z7 = z21;
                        str7 = str211111111111111111111111119;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111118 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111111110 = str18;
                                i4 = i1111111118;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111117 = textColor4;
                                str4 = str2111111111111111111111111110;
                                boolean z21111111115 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111117;
                                String str2111111111111111111111111111 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111115;
                                z7 = z21;
                                str7 = str2111111111111111111111111111;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111116 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111118;
                        String str2111111111111111111111111112 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111116;
                        z7 = z21;
                        str7 = str2111111111111111111111111112;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111111119 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111111111111113 = str18;
                            i4 = i1111111119;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor111111111111111119 = textColor4;
                            str4 = str2111111111111111111111111113;
                            boolean z21111111116 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111119;
                            String str2111111111111111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z21111111116;
                            z7 = z21;
                            str7 = str2111111111111111111111111114;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111111111110 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111111117 = z22;
                    str5 = str11;
                    textColor = textColor1111111111111111110;
                    String str2111111111111111111111111115 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111111117;
                    z7 = z21;
                    str7 = str2111111111111111111111111115;
                } else {
                    str17 = str16;
                }
                if ((j18 & 1052688) != 0) {
                    if (lVar != null) {
                        observableInt3 = lVar.O;
                    } else {
                        observableInt3 = null;
                    }
                    z5 = z23;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i11111111110 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111111111111116 = str18;
                                    i4 = i11111111110;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111111111111111 = textColor4;
                                    str4 = str2111111111111111111111111116;
                                    boolean z21111111117 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111111111111111;
                                    String str2111111111111111111111111117 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111111117;
                                    z7 = z21;
                                    str7 = str2111111111111111111111111117;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111111111111112 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111111118 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111112;
                            String str2111111111111111111111111118 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111111118;
                            z7 = z21;
                            str7 = str2111111111111111111111111118;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111111111 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111111119 = str18;
                                i4 = i11111111111;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111111113 = textColor4;
                                str4 = str2111111111111111111111111119;
                                boolean z21111111118 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111111113;
                                String str21111111111111111111111111110 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111118;
                                z7 = z21;
                                str7 = str21111111111111111111111111110;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111111114 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111119 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111114;
                        String str21111111111111111111111111111 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111119;
                        z7 = z21;
                        str7 = str21111111111111111111111111111;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111111112 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111111111111112 = str18;
                                i4 = i11111111112;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111111115 = textColor4;
                                str4 = str21111111111111111111111111112;
                                boolean z21111111119 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111111115;
                                String str21111111111111111111111111113 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111119;
                                z7 = z21;
                                str7 = str21111111111111111111111111113;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31111111110 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111116;
                        String str21111111111111111111111111114 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31111111110;
                        z7 = z21;
                        str7 = str21111111111111111111111111114;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111113 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111111111111111111111115 = str18;
                            i4 = i11111111113;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111111111117 = textColor4;
                            str4 = str21111111111111111111111111115;
                            boolean z211111111110 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111117;
                            String str21111111111111111111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111110;
                            z7 = z21;
                            str7 = str21111111111111111111111111116;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111111111118 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111111 = z22;
                    str5 = str11;
                    textColor = textColor1111111111111111118;
                    String str21111111111111111111111111117 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111111;
                    z7 = z21;
                    str7 = str21111111111111111111111111117;
                } else {
                    z5 = z23;
                }
                if ((j18 & 1352240) != 0) {
                    if (lVar != null) {
                        observableField5 = lVar.z;
                    } else {
                        observableField5 = null;
                    }
                    R(13, observableField5);
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    j23 = j18 & 1319440;
                    if (j23 != 0) {
                        if (str18 != null) {
                            zIsEmpty2 = str18.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z24 = !zIsEmpty2;
                        if (j23 != 0) {
                            if (zIsEmpty2) {
                                j24 = 274877906944L;
                            } else {
                                j24 = 137438953472L;
                            }
                            j18 |= j24;
                        }
                    } else {
                        z24 = false;
                    }
                    if ((j18 & 1089584) != 0) {
                        string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                    } else {
                        string = null;
                    }
                    j19 = j18;
                } else {
                    z6 = z6;
                    observableBoolean = observableBoolean;
                    str18 = null;
                    string = null;
                    j19 = j18;
                    z24 = false;
                }
                j20 = j19 & 1065488;
                j21 = j19;
                if (j20 != 0) {
                    if (lVar != null) {
                        observableField4 = lVar.C;
                    } else {
                        observableField4 = null;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str20 = (String) observableField4.e();
                    } else {
                        str20 = null;
                    }
                    if (str20 != null) {
                        zIsEmpty = str20.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z25 = !zIsEmpty;
                    if (j20 != 0) {
                        if (zIsEmpty) {
                            j21 |= j5;
                        } else {
                            j21 |= 134217728;
                        }
                    }
                    str19 = str20;
                    j19 = j21;
                } else {
                    str19 = null;
                    z25 = false;
                }
                if ((j19 & j4) != 0) {
                    j22 = j19;
                    if (lVar != null) {
                        observableInt2 = lVar.L;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111111114 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111111111111118 = str18;
                                i4 = i11111111114;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111111119 = textColor4;
                                str4 = str21111111111111111111111111118;
                                boolean z211111111111 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111111119;
                                String str21111111111111111111111111119 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z211111111111;
                                z7 = z21;
                                str7 = str21111111111111111111111111119;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor11111111111111111110 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31111111112 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111110;
                        String str211111111111111111111111111110 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31111111112;
                        z7 = z21;
                        str7 = str211111111111111111111111111110;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111115 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str211111111111111111111111111111 = str18;
                            i4 = i11111111115;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor11111111111111111111 = textColor4;
                            str4 = str211111111111111111111111111111;
                            boolean z211111111112 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111111111;
                            String str211111111111111111111111111112 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111112;
                            z7 = z21;
                            str7 = str211111111111111111111111111112;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111112 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111113 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111112;
                    String str211111111111111111111111111113 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111113;
                    z7 = z21;
                    str7 = str211111111111111111111111111113;
                } else {
                    j22 = j19;
                }
                if ((j22 & j3) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.Q;
                    } else {
                        observableBoolean2 = null;
                    }
                    i10 = i9;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111116 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str211111111111111111111111111114 = str18;
                            i4 = i11111111116;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor11111111111111111113 = textColor4;
                            str4 = str211111111111111111111111111114;
                            boolean z211111111113 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111111113;
                            String str211111111111111111111111111115 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111113;
                            z7 = z21;
                            str7 = str211111111111111111111111111115;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111114 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111114 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111114;
                    String str211111111111111111111111111116 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111114;
                    z7 = z21;
                    str7 = str211111111111111111111111111116;
                } else {
                    i10 = i9;
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i11111111117 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str211111111111111111111111111117 = str18;
                        i4 = i11111111117;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor11111111111111111115 = textColor4;
                        str4 = str211111111111111111111111111117;
                        boolean z211111111114 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111115;
                        String str211111111111111111111111111118 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z211111111114;
                        z7 = z21;
                        str7 = str211111111111111111111111111118;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor11111111111111111116 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z31111111115 = z22;
                str5 = str11;
                textColor = textColor11111111111111111116;
                String str211111111111111111111111111119 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z31111111115;
                z7 = z21;
                str7 = str211111111111111111111111111119;
            } else {
                j4 = 1114128;
            }
            bool4 = null;
            if ((j2 & 1048592) != 0) {
                gVar2 = null;
            } else {
                gVar2 = null;
            }
            if ((j2 & 1089584) != 0) {
                j5 = 268435456;
                if (lVar != null) {
                    observableField8 = lVar.x;
                    observableField9 = lVar.y;
                } else {
                    observableField8 = null;
                    observableField9 = null;
                }
                R(5, observableField8);
                R(15, observableField9);
                if (observableField8 != null) {
                    str13 = (String) observableField8.e();
                } else {
                    str13 = null;
                }
                if (observableField9 != null) {
                    str14 = (String) observableField9.e();
                } else {
                    str14 = null;
                }
                if ((j2 & 1048624) != 0) {
                    if (str13 != null) {
                        zIsEmpty4 = str13.isEmpty();
                    } else {
                        zIsEmpty4 = false;
                    }
                    z20 = !zIsEmpty4;
                }
                j13 = j2 & 1048656;
                i2 = 1;
                if (j13 != 0) {
                    if (lVar != null) {
                        observableBoolean = lVar.c2;
                    } else {
                        observableBoolean = null;
                    }
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j13 != 0) {
                        if (z6) {
                            j2 |= 85916123136L;
                        } else {
                            j2 |= 42958061568L;
                        }
                    }
                    if (z6) {
                        textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    }
                    View view7 = this.F;
                    if (z6) {
                        i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                    } else {
                        i11 = in.swiggy.android.commonsui.ui.f.white100;
                    }
                    iN = androidx.databinding.z.n(view7, i11);
                    if (z6) {
                        textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    } else {
                        textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                } else {
                    observableBoolean = null;
                    textColor3 = null;
                    textColor4 = null;
                    z6 = false;
                    iN = 0;
                }
                j14 = j2 & 1311376;
                j15 = j2;
                if (j14 != 0) {
                    if (lVar != null) {
                        observableField7 = lVar.A;
                    } else {
                        observableField7 = null;
                    }
                    R(7, observableField7);
                    if (observableField7 != null) {
                        str21 = (String) observableField7.e();
                    } else {
                        str21 = null;
                    }
                    if (str21 != null) {
                        zIsEmpty3 = str21.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z21 = !zIsEmpty3;
                    if (j14 != 0) {
                        if (zIsEmpty3) {
                            j26 = 67108864;
                        } else {
                            j26 = 33554432;
                        }
                        str15 = str21;
                        j2 = j15 | j26;
                    } else {
                        str15 = str21;
                        j2 = j15;
                    }
                } else {
                    str15 = null;
                    z21 = false;
                }
                j16 = j2 & 1048912;
                j17 = j2;
                if (j16 != 0) {
                    if (lVar != null) {
                        observableBoolean4 = lVar.J;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z28 = observableBoolean4.b;
                    } else {
                        z28 = false;
                    }
                    if (j16 != 0) {
                        if (z28) {
                            j25 = j17 | 4294967296L;
                        } else {
                            j25 = j17 | 2147483648L;
                        }
                        long j213 = j25;
                        z22 = z28;
                        j2 = j213;
                    } else {
                        z22 = z28;
                        j2 = j17;
                    }
                } else {
                    z22 = false;
                }
                j18 = j2;
                if ((j2 & 1049616) == 0) {
                    str16 = null;
                } else {
                    if (lVar != null) {
                        observableField6 = lVar.I;
                    } else {
                        observableField6 = null;
                    }
                    R(10, observableField6);
                    if (observableField6 != null) {
                        str16 = (String) observableField6.e();
                    } else {
                        str16 = null;
                    }
                }
                if ((j18 & 1050640) != 0) {
                    if (lVar != null) {
                        observableBoolean3 = lVar.e2;
                    } else {
                        observableBoolean3 = null;
                    }
                    str17 = str16;
                    R(11, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j18 & 1052688) != 0) {
                        if (lVar != null) {
                            observableInt3 = lVar.O;
                        } else {
                            observableInt3 = null;
                        }
                        z5 = z23;
                        R(12, observableInt3);
                        if (observableInt3 != null) {
                        }
                        if ((j18 & 1352240) != 0) {
                            if (lVar != null) {
                                observableField5 = lVar.z;
                            } else {
                                observableField5 = null;
                            }
                            R(13, observableField5);
                            if (observableField5 != null) {
                                str18 = (String) observableField5.e();
                            } else {
                                str18 = null;
                            }
                            j23 = j18 & 1319440;
                            if (j23 != 0) {
                                if (str18 != null) {
                                    zIsEmpty2 = str18.isEmpty();
                                } else {
                                    zIsEmpty2 = false;
                                }
                                z24 = !zIsEmpty2;
                                if (j23 != 0) {
                                    if (zIsEmpty2) {
                                        j24 = 274877906944L;
                                    } else {
                                        j24 = 137438953472L;
                                    }
                                    j18 |= j24;
                                }
                            } else {
                                z24 = false;
                            }
                            if ((j18 & 1089584) != 0) {
                                string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                            } else {
                                string = null;
                            }
                            j19 = j18;
                        } else {
                            z6 = z6;
                            observableBoolean = observableBoolean;
                            str18 = null;
                            string = null;
                            j19 = j18;
                            z24 = false;
                        }
                        j20 = j19 & 1065488;
                        j21 = j19;
                        if (j20 != 0) {
                            if (lVar != null) {
                                observableField4 = lVar.C;
                            } else {
                                observableField4 = null;
                            }
                            R(14, observableField4);
                            if (observableField4 != null) {
                                str20 = (String) observableField4.e();
                            } else {
                                str20 = null;
                            }
                            if (str20 != null) {
                                zIsEmpty = str20.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            z25 = !zIsEmpty;
                            if (j20 != 0) {
                                if (zIsEmpty) {
                                    j21 |= j5;
                                } else {
                                    j21 |= 134217728;
                                }
                            }
                            str19 = str20;
                            j19 = j21;
                        } else {
                            str19 = null;
                            z25 = false;
                        }
                        if ((j19 & j4) != 0) {
                            j22 = j19;
                            if (lVar != null) {
                                observableInt2 = lVar.L;
                            } else {
                                observableInt2 = null;
                            }
                            R(16, observableInt2);
                            if (observableInt2 != null) {
                            }
                            if ((j22 & j3) != 0) {
                                if (lVar != null) {
                                    observableBoolean2 = lVar.Q;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i10 = i9;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                }
                                if ((j22 & 1572880) != 0) {
                                    if (lVar != null) {
                                        observableInt = lVar.N;
                                    } else {
                                        observableInt = null;
                                    }
                                    z27 = z26;
                                    R(19, observableInt);
                                    if (observableInt != null) {
                                        int i11111111118 = observableInt.b;
                                        gVar = gVar2;
                                        str9 = str19;
                                        str2 = str13;
                                        str8 = str12;
                                        textColor2 = textColor3;
                                        z3 = z20;
                                        i6 = i8;
                                        bool = bool4;
                                        str = string;
                                        z = z27;
                                        String str2111111111111111111111111111110 = str18;
                                        i4 = i11111111118;
                                        i3 = iN;
                                        z2 = z19;
                                        i5 = i10;
                                        TextColor textColor11111111111111111117 = textColor4;
                                        str4 = str2111111111111111111111111111110;
                                        boolean z211111111115 = z22;
                                        str5 = str11;
                                        textColor = textColor11111111111111111117;
                                        String str2111111111111111111111111111111 = str17;
                                        str6 = str14;
                                        str3 = str15;
                                        j6 = j22;
                                        z8 = z25;
                                        z9 = z24;
                                        z4 = z211111111115;
                                        z7 = z21;
                                        str7 = str2111111111111111111111111111111;
                                    }
                                } else {
                                    z27 = z26;
                                }
                                i3 = iN;
                                gVar = gVar2;
                                str9 = str19;
                                z2 = z19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                i5 = i10;
                                bool = bool4;
                                str = string;
                                z = z27;
                                TextColor textColor11111111111111111118 = textColor4;
                                str4 = str18;
                                i4 = 0;
                                boolean z31111111116 = z22;
                                str5 = str11;
                                textColor = textColor11111111111111111118;
                                String str2111111111111111111111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z31111111116;
                                z7 = z21;
                                str7 = str2111111111111111111111111111112;
                            } else {
                                i10 = i9;
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i11111111119 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111111111111111113 = str18;
                                    i4 = i11111111119;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111111111111119 = textColor4;
                                    str4 = str2111111111111111111111111111113;
                                    boolean z211111111116 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111111111111119;
                                    String str2111111111111111111111111111114 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211111111116;
                                    z7 = z21;
                                    str7 = str2111111111111111111111111111114;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31111111117 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111111110;
                            String str2111111111111111111111111111115 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31111111117;
                            z7 = z21;
                            str7 = str2111111111111111111111111111115;
                        } else {
                            j22 = j19;
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111111110 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str2111111111111111111111111111116 = str18;
                                    i4 = i111111111110;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111111111111111 = textColor4;
                                    str4 = str2111111111111111111111111111116;
                                    boolean z211111111117 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111111111111111;
                                    String str2111111111111111111111111111117 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211111111117;
                                    z7 = z21;
                                    str7 = str2111111111111111111111111111117;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111111111112 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z31111111118 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111111112;
                            String str2111111111111111111111111111118 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z31111111118;
                            z7 = z21;
                            str7 = str2111111111111111111111111111118;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111111111 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111111111119 = str18;
                                i4 = i111111111111;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111113 = textColor4;
                                str4 = str2111111111111111111111111111119;
                                boolean z211111111118 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111113;
                                String str21111111111111111111111111111110 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z211111111118;
                                z7 = z21;
                                str7 = str21111111111111111111111111111110;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111111114 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31111111119 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111111114;
                        String str21111111111111111111111111111111 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31111111119;
                        z7 = z21;
                        str7 = str21111111111111111111111111111111;
                    } else {
                        z5 = z23;
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111111112 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111111111111111111112 = str18;
                                    i4 = i111111111112;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor111111111111111111115 = textColor4;
                                    str4 = str21111111111111111111111111111112;
                                    boolean z211111111119 = z22;
                                    str5 = str11;
                                    textColor = textColor111111111111111111115;
                                    String str21111111111111111111111111111113 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z211111111119;
                                    z7 = z21;
                                    str7 = str21111111111111111111111111111113;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111111111116 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111111110 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111111116;
                            String str21111111111111111111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111111110;
                            z7 = z21;
                            str7 = str21111111111111111111111111111114;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111111113 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111111111111111115 = str18;
                                i4 = i111111111113;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111117 = textColor4;
                                str4 = str21111111111111111111111111111115;
                                boolean z2111111111110 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111117;
                                String str21111111111111111111111111111116 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111111110;
                                z7 = z21;
                                str7 = str21111111111111111111111111111116;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111111111 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111111118;
                        String str21111111111111111111111111111117 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111111111;
                        z7 = z21;
                        str7 = str21111111111111111111111111111117;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111111114 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111111111111111118 = str18;
                                i4 = i111111111114;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111119 = textColor4;
                                str4 = str21111111111111111111111111111118;
                                boolean z2111111111111 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111119;
                                String str21111111111111111111111111111119 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111111111;
                                z7 = z21;
                                str7 = str21111111111111111111111111111119;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111111111110 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111111112 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111111110;
                        String str211111111111111111111111111111110 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111111112;
                        z7 = z21;
                        str7 = str211111111111111111111111111111110;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i111111111115 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str211111111111111111111111111111111 = str18;
                            i4 = i111111111115;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111111111111111 = textColor4;
                            str4 = str211111111111111111111111111111111;
                            boolean z2111111111112 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111111111;
                            String str211111111111111111111111111111112 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z2111111111112;
                            z7 = z21;
                            str7 = str211111111111111111111111111111112;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111111111111112 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z311111111113 = z22;
                    str5 = str11;
                    textColor = textColor1111111111111111111112;
                    String str211111111111111111111111111111113 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z311111111113;
                    z7 = z21;
                    str7 = str211111111111111111111111111111113;
                } else {
                    str17 = str16;
                }
                if ((j18 & 1052688) != 0) {
                    if (lVar != null) {
                        observableInt3 = lVar.O;
                    } else {
                        observableInt3 = null;
                    }
                    z5 = z23;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i111111111116 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str211111111111111111111111111111114 = str18;
                                    i4 = i111111111116;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor1111111111111111111113 = textColor4;
                                    str4 = str211111111111111111111111111111114;
                                    boolean z2111111111113 = z22;
                                    str5 = str11;
                                    textColor = textColor1111111111111111111113;
                                    String str211111111111111111111111111111115 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z2111111111113;
                                    z7 = z21;
                                    str7 = str211111111111111111111111111111115;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor1111111111111111111114 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z311111111114 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111111114;
                            String str211111111111111111111111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z311111111114;
                            z7 = z21;
                            str7 = str211111111111111111111111111111116;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111111117 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111111111111111117 = str18;
                                i4 = i111111111117;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111111111115 = textColor4;
                                str4 = str211111111111111111111111111111117;
                                boolean z2111111111114 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111111111115;
                                String str211111111111111111111111111111118 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111111114;
                                z7 = z21;
                                str7 = str211111111111111111111111111111118;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111111115 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111111116;
                        String str211111111111111111111111111111119 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111111115;
                        z7 = z21;
                        str7 = str211111111111111111111111111111119;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i111111111118 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111111111111110 = str18;
                                i4 = i111111111118;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111111111117 = textColor4;
                                str4 = str2111111111111111111111111111111110;
                                boolean z2111111111115 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111111111117;
                                String str2111111111111111111111111111111111 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111111115;
                                z7 = z21;
                                str7 = str2111111111111111111111111111111111;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111111116 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111111118;
                        String str2111111111111111111111111111111112 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111111116;
                        z7 = z21;
                        str7 = str2111111111111111111111111111111112;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i111111111119 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111111111111111111113 = str18;
                            i4 = i111111111119;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111111111111119 = textColor4;
                            str4 = str2111111111111111111111111111111113;
                            boolean z2111111111116 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111111119;
                            String str2111111111111111111111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z2111111111116;
                            z7 = z21;
                            str7 = str2111111111111111111111111111111114;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111111110 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z311111111117 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111111110;
                    String str2111111111111111111111111111111115 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z311111111117;
                    z7 = z21;
                    str7 = str2111111111111111111111111111111115;
                } else {
                    z5 = z23;
                }
                if ((j18 & 1352240) != 0) {
                    if (lVar != null) {
                        observableField5 = lVar.z;
                    } else {
                        observableField5 = null;
                    }
                    R(13, observableField5);
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    j23 = j18 & 1319440;
                    if (j23 != 0) {
                        if (str18 != null) {
                            zIsEmpty2 = str18.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z24 = !zIsEmpty2;
                        if (j23 != 0) {
                            if (zIsEmpty2) {
                                j24 = 274877906944L;
                            } else {
                                j24 = 137438953472L;
                            }
                            j18 |= j24;
                        }
                    } else {
                        z24 = false;
                    }
                    if ((j18 & 1089584) != 0) {
                        string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                    } else {
                        string = null;
                    }
                    j19 = j18;
                } else {
                    z6 = z6;
                    observableBoolean = observableBoolean;
                    str18 = null;
                    string = null;
                    j19 = j18;
                    z24 = false;
                }
                j20 = j19 & 1065488;
                j21 = j19;
                if (j20 != 0) {
                    if (lVar != null) {
                        observableField4 = lVar.C;
                    } else {
                        observableField4 = null;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str20 = (String) observableField4.e();
                    } else {
                        str20 = null;
                    }
                    if (str20 != null) {
                        zIsEmpty = str20.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z25 = !zIsEmpty;
                    if (j20 != 0) {
                        if (zIsEmpty) {
                            j21 |= j5;
                        } else {
                            j21 |= 134217728;
                        }
                    }
                    str19 = str20;
                    j19 = j21;
                } else {
                    str19 = null;
                    z25 = false;
                }
                if ((j19 & j4) != 0) {
                    j22 = j19;
                    if (lVar != null) {
                        observableInt2 = lVar.L;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111111110 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111111111111116 = str18;
                                i4 = i1111111111110;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor11111111111111111111111 = textColor4;
                                str4 = str2111111111111111111111111111111116;
                                boolean z2111111111117 = z22;
                                str5 = str11;
                                textColor = textColor11111111111111111111111;
                                String str2111111111111111111111111111111117 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z2111111111117;
                                z7 = z21;
                                str7 = str2111111111111111111111111111111117;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor11111111111111111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z311111111118 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111111112;
                        String str2111111111111111111111111111111118 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z311111111118;
                        z7 = z21;
                        str7 = str2111111111111111111111111111111118;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111111111111 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111111111111111111119 = str18;
                            i4 = i1111111111111;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor11111111111111111111113 = textColor4;
                            str4 = str2111111111111111111111111111111119;
                            boolean z2111111111118 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111111111113;
                            String str21111111111111111111111111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z2111111111118;
                            z7 = z21;
                            str7 = str21111111111111111111111111111111110;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111111114 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z311111111119 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111111114;
                    String str21111111111111111111111111111111111 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z311111111119;
                    z7 = z21;
                    str7 = str21111111111111111111111111111111111;
                } else {
                    j22 = j19;
                }
                if ((j22 & j3) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.Q;
                    } else {
                        observableBoolean2 = null;
                    }
                    i10 = i9;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111111111112 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111111111111111111111111111112 = str18;
                            i4 = i1111111111112;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor11111111111111111111115 = textColor4;
                            str4 = str21111111111111111111111111111111112;
                            boolean z2111111111119 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111111111115;
                            String str21111111111111111111111111111111113 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z2111111111119;
                            z7 = z21;
                            str7 = str21111111111111111111111111111111113;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111111116 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111111111110 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111111116;
                    String str21111111111111111111111111111111114 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111111111110;
                    z7 = z21;
                    str7 = str21111111111111111111111111111111114;
                } else {
                    i10 = i9;
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i1111111111113 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str21111111111111111111111111111111115 = str18;
                        i4 = i1111111111113;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor11111111111111111111117 = textColor4;
                        str4 = str21111111111111111111111111111111115;
                        boolean z21111111111110 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111111117;
                        String str21111111111111111111111111111111116 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z21111111111110;
                        z7 = z21;
                        str7 = str21111111111111111111111111111111116;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor11111111111111111111118 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z3111111111111 = z22;
                str5 = str11;
                textColor = textColor11111111111111111111118;
                String str21111111111111111111111111111111117 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z3111111111111;
                z7 = z21;
                str7 = str21111111111111111111111111111111117;
            } else {
                j5 = 268435456;
                str13 = null;
                str14 = null;
            }
            z20 = false;
            j13 = j2 & 1048656;
            i2 = 1;
            if (j13 != 0) {
                if (lVar != null) {
                    observableBoolean = lVar.c2;
                } else {
                    observableBoolean = null;
                }
                R(6, observableBoolean);
                if (observableBoolean != null) {
                    z6 = observableBoolean.b;
                } else {
                    z6 = false;
                }
                if (j13 != 0) {
                    if (z6) {
                        j2 |= 85916123136L;
                    } else {
                        j2 |= 42958061568L;
                    }
                }
                if (z6) {
                    textColor4 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                } else {
                    textColor4 = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                }
                View view8 = this.F;
                if (z6) {
                    i11 = in.swiggy.android.commonsui.ui.f.color_7302060C;
                } else {
                    i11 = in.swiggy.android.commonsui.ui.f.white100;
                }
                iN = androidx.databinding.z.n(view8, i11);
                if (z6) {
                    textColor3 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                } else {
                    textColor3 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                }
            } else {
                observableBoolean = null;
                textColor3 = null;
                textColor4 = null;
                z6 = false;
                iN = 0;
            }
            j14 = j2 & 1311376;
            j15 = j2;
            if (j14 != 0) {
                if (lVar != null) {
                    observableField7 = lVar.A;
                } else {
                    observableField7 = null;
                }
                R(7, observableField7);
                if (observableField7 != null) {
                    str21 = (String) observableField7.e();
                } else {
                    str21 = null;
                }
                if (str21 != null) {
                    zIsEmpty3 = str21.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                z21 = !zIsEmpty3;
                if (j14 != 0) {
                    if (zIsEmpty3) {
                        j26 = 67108864;
                    } else {
                        j26 = 33554432;
                    }
                    str15 = str21;
                    j2 = j15 | j26;
                } else {
                    str15 = str21;
                    j2 = j15;
                }
            } else {
                str15 = null;
                z21 = false;
            }
            j16 = j2 & 1048912;
            j17 = j2;
            if (j16 != 0) {
                if (lVar != null) {
                    observableBoolean4 = lVar.J;
                } else {
                    observableBoolean4 = null;
                }
                R(8, observableBoolean4);
                if (observableBoolean4 != null) {
                    z28 = observableBoolean4.b;
                } else {
                    z28 = false;
                }
                if (j16 != 0) {
                    if (z28) {
                        j25 = j17 | 4294967296L;
                    } else {
                        j25 = j17 | 2147483648L;
                    }
                    long j214 = j25;
                    z22 = z28;
                    j2 = j214;
                } else {
                    z22 = z28;
                    j2 = j17;
                }
            } else {
                z22 = false;
            }
            j18 = j2;
            if ((j2 & 1049616) == 0) {
                str16 = null;
            } else {
                if (lVar != null) {
                    observableField6 = lVar.I;
                } else {
                    observableField6 = null;
                }
                R(10, observableField6);
                if (observableField6 != null) {
                    str16 = (String) observableField6.e();
                } else {
                    str16 = null;
                }
            }
            if ((j18 & 1050640) != 0) {
                if (lVar != null) {
                    observableBoolean3 = lVar.e2;
                } else {
                    observableBoolean3 = null;
                }
                str17 = str16;
                R(11, observableBoolean3);
                if (observableBoolean3 != null) {
                }
                if ((j18 & 1052688) != 0) {
                    if (lVar != null) {
                        observableInt3 = lVar.O;
                    } else {
                        observableInt3 = null;
                    }
                    z5 = z23;
                    R(12, observableInt3);
                    if (observableInt3 != null) {
                    }
                    if ((j18 & 1352240) != 0) {
                        if (lVar != null) {
                            observableField5 = lVar.z;
                        } else {
                            observableField5 = null;
                        }
                        R(13, observableField5);
                        if (observableField5 != null) {
                            str18 = (String) observableField5.e();
                        } else {
                            str18 = null;
                        }
                        j23 = j18 & 1319440;
                        if (j23 != 0) {
                            if (str18 != null) {
                                zIsEmpty2 = str18.isEmpty();
                            } else {
                                zIsEmpty2 = false;
                            }
                            z24 = !zIsEmpty2;
                            if (j23 != 0) {
                                if (zIsEmpty2) {
                                    j24 = 274877906944L;
                                } else {
                                    j24 = 137438953472L;
                                }
                                j18 |= j24;
                            }
                        } else {
                            z24 = false;
                        }
                        if ((j18 & 1089584) != 0) {
                            string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                        } else {
                            string = null;
                        }
                        j19 = j18;
                    } else {
                        z6 = z6;
                        observableBoolean = observableBoolean;
                        str18 = null;
                        string = null;
                        j19 = j18;
                        z24 = false;
                    }
                    j20 = j19 & 1065488;
                    j21 = j19;
                    if (j20 != 0) {
                        if (lVar != null) {
                            observableField4 = lVar.C;
                        } else {
                            observableField4 = null;
                        }
                        R(14, observableField4);
                        if (observableField4 != null) {
                            str20 = (String) observableField4.e();
                        } else {
                            str20 = null;
                        }
                        if (str20 != null) {
                            zIsEmpty = str20.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        z25 = !zIsEmpty;
                        if (j20 != 0) {
                            if (zIsEmpty) {
                                j21 |= j5;
                            } else {
                                j21 |= 134217728;
                            }
                        }
                        str19 = str20;
                        j19 = j21;
                    } else {
                        str19 = null;
                        z25 = false;
                    }
                    if ((j19 & j4) != 0) {
                        j22 = j19;
                        if (lVar != null) {
                            observableInt2 = lVar.L;
                        } else {
                            observableInt2 = null;
                        }
                        R(16, observableInt2);
                        if (observableInt2 != null) {
                        }
                        if ((j22 & j3) != 0) {
                            if (lVar != null) {
                                observableBoolean2 = lVar.Q;
                            } else {
                                observableBoolean2 = null;
                            }
                            i10 = i9;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                            }
                            if ((j22 & 1572880) != 0) {
                                if (lVar != null) {
                                    observableInt = lVar.N;
                                } else {
                                    observableInt = null;
                                }
                                z27 = z26;
                                R(19, observableInt);
                                if (observableInt != null) {
                                    int i1111111111114 = observableInt.b;
                                    gVar = gVar2;
                                    str9 = str19;
                                    str2 = str13;
                                    str8 = str12;
                                    textColor2 = textColor3;
                                    z3 = z20;
                                    i6 = i8;
                                    bool = bool4;
                                    str = string;
                                    z = z27;
                                    String str21111111111111111111111111111111118 = str18;
                                    i4 = i1111111111114;
                                    i3 = iN;
                                    z2 = z19;
                                    i5 = i10;
                                    TextColor textColor11111111111111111111119 = textColor4;
                                    str4 = str21111111111111111111111111111111118;
                                    boolean z21111111111111 = z22;
                                    str5 = str11;
                                    textColor = textColor11111111111111111111119;
                                    String str21111111111111111111111111111111119 = str17;
                                    str6 = str14;
                                    str3 = str15;
                                    j6 = j22;
                                    z8 = z25;
                                    z9 = z24;
                                    z4 = z21111111111111;
                                    z7 = z21;
                                    str7 = str21111111111111111111111111111111119;
                                }
                            } else {
                                z27 = z26;
                            }
                            i3 = iN;
                            gVar = gVar2;
                            str9 = str19;
                            z2 = z19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            i5 = i10;
                            bool = bool4;
                            str = string;
                            z = z27;
                            TextColor textColor111111111111111111111110 = textColor4;
                            str4 = str18;
                            i4 = 0;
                            boolean z3111111111112 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111111111110;
                            String str211111111111111111111111111111111110 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z3111111111112;
                            z7 = z21;
                            str7 = str211111111111111111111111111111111110;
                        } else {
                            i10 = i9;
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111111115 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111111111111111111111 = str18;
                                i4 = i1111111111115;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111111111 = textColor4;
                                str4 = str211111111111111111111111111111111111;
                                boolean z21111111111112 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111111111;
                                String str211111111111111111111111111111111112 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111111112;
                                z7 = z21;
                                str7 = str211111111111111111111111111111111112;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111111111112 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111111113 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111111111112;
                        String str211111111111111111111111111111111113 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111111113;
                        z7 = z21;
                        str7 = str211111111111111111111111111111111113;
                    } else {
                        j22 = j19;
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111111116 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str211111111111111111111111111111111114 = str18;
                                i4 = i1111111111116;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111111113 = textColor4;
                                str4 = str211111111111111111111111111111111114;
                                boolean z21111111111113 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111111113;
                                String str211111111111111111111111111111111115 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111111113;
                                z7 = z21;
                                str7 = str211111111111111111111111111111111115;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111111111114 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111111114 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111111111114;
                        String str211111111111111111111111111111111116 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111111114;
                        z7 = z21;
                        str7 = str211111111111111111111111111111111116;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111111111117 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str211111111111111111111111111111111117 = str18;
                            i4 = i1111111111117;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor111111111111111111111115 = textColor4;
                            str4 = str211111111111111111111111111111111117;
                            boolean z21111111111114 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111111111115;
                            String str211111111111111111111111111111111118 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z21111111111114;
                            z7 = z21;
                            str7 = str211111111111111111111111111111111118;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor111111111111111111111116 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111111111115 = z22;
                    str5 = str11;
                    textColor = textColor111111111111111111111116;
                    String str211111111111111111111111111111111119 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111111111115;
                    z7 = z21;
                    str7 = str211111111111111111111111111111111119;
                } else {
                    z5 = z23;
                }
                if ((j18 & 1352240) != 0) {
                    if (lVar != null) {
                        observableField5 = lVar.z;
                    } else {
                        observableField5 = null;
                    }
                    R(13, observableField5);
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    j23 = j18 & 1319440;
                    if (j23 != 0) {
                        if (str18 != null) {
                            zIsEmpty2 = str18.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z24 = !zIsEmpty2;
                        if (j23 != 0) {
                            if (zIsEmpty2) {
                                j24 = 274877906944L;
                            } else {
                                j24 = 137438953472L;
                            }
                            j18 |= j24;
                        }
                    } else {
                        z24 = false;
                    }
                    if ((j18 & 1089584) != 0) {
                        string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                    } else {
                        string = null;
                    }
                    j19 = j18;
                } else {
                    z6 = z6;
                    observableBoolean = observableBoolean;
                    str18 = null;
                    string = null;
                    j19 = j18;
                    z24 = false;
                }
                j20 = j19 & 1065488;
                j21 = j19;
                if (j20 != 0) {
                    if (lVar != null) {
                        observableField4 = lVar.C;
                    } else {
                        observableField4 = null;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str20 = (String) observableField4.e();
                    } else {
                        str20 = null;
                    }
                    if (str20 != null) {
                        zIsEmpty = str20.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z25 = !zIsEmpty;
                    if (j20 != 0) {
                        if (zIsEmpty) {
                            j21 |= j5;
                        } else {
                            j21 |= 134217728;
                        }
                    }
                    str19 = str20;
                    j19 = j21;
                } else {
                    str19 = null;
                    z25 = false;
                }
                if ((j19 & j4) != 0) {
                    j22 = j19;
                    if (lVar != null) {
                        observableInt2 = lVar.L;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i1111111111118 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str2111111111111111111111111111111111110 = str18;
                                i4 = i1111111111118;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor111111111111111111111117 = textColor4;
                                str4 = str2111111111111111111111111111111111110;
                                boolean z21111111111115 = z22;
                                str5 = str11;
                                textColor = textColor111111111111111111111117;
                                String str2111111111111111111111111111111111111 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111111115;
                                z7 = z21;
                                str7 = str2111111111111111111111111111111111111;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor111111111111111111111118 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z3111111111116 = z22;
                        str5 = str11;
                        textColor = textColor111111111111111111111118;
                        String str2111111111111111111111111111111111112 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z3111111111116;
                        z7 = z21;
                        str7 = str2111111111111111111111111111111111112;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i1111111111119 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111111111111111111111113 = str18;
                            i4 = i1111111111119;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor111111111111111111111119 = textColor4;
                            str4 = str2111111111111111111111111111111111113;
                            boolean z21111111111116 = z22;
                            str5 = str11;
                            textColor = textColor111111111111111111111119;
                            String str2111111111111111111111111111111111114 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z21111111111116;
                            z7 = z21;
                            str7 = str2111111111111111111111111111111111114;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111111111111111110 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111111111117 = z22;
                    str5 = str11;
                    textColor = textColor1111111111111111111111110;
                    String str2111111111111111111111111111111111115 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111111111117;
                    z7 = z21;
                    str7 = str2111111111111111111111111111111111115;
                } else {
                    j22 = j19;
                }
                if ((j22 & j3) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.Q;
                    } else {
                        observableBoolean2 = null;
                    }
                    i10 = i9;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111111110 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str2111111111111111111111111111111111116 = str18;
                            i4 = i11111111111110;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111111111111111111 = textColor4;
                            str4 = str2111111111111111111111111111111111116;
                            boolean z21111111111117 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111111111111;
                            String str2111111111111111111111111111111111117 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z21111111111117;
                            z7 = z21;
                            str7 = str2111111111111111111111111111111111117;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111111111111111112 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z3111111111118 = z22;
                    str5 = str11;
                    textColor = textColor1111111111111111111111112;
                    String str2111111111111111111111111111111111118 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z3111111111118;
                    z7 = z21;
                    str7 = str2111111111111111111111111111111111118;
                } else {
                    i10 = i9;
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i11111111111111 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str2111111111111111111111111111111111119 = str18;
                        i4 = i11111111111111;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor1111111111111111111111113 = textColor4;
                        str4 = str2111111111111111111111111111111111119;
                        boolean z21111111111118 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111111111113;
                        String str21111111111111111111111111111111111110 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z21111111111118;
                        z7 = z21;
                        str7 = str21111111111111111111111111111111111110;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor1111111111111111111111114 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z3111111111119 = z22;
                str5 = str11;
                textColor = textColor1111111111111111111111114;
                String str21111111111111111111111111111111111111 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z3111111111119;
                z7 = z21;
                str7 = str21111111111111111111111111111111111111;
            } else {
                str17 = str16;
            }
            if ((j18 & 1052688) != 0) {
                if (lVar != null) {
                    observableInt3 = lVar.O;
                } else {
                    observableInt3 = null;
                }
                z5 = z23;
                R(12, observableInt3);
                if (observableInt3 != null) {
                }
                if ((j18 & 1352240) != 0) {
                    if (lVar != null) {
                        observableField5 = lVar.z;
                    } else {
                        observableField5 = null;
                    }
                    R(13, observableField5);
                    if (observableField5 != null) {
                        str18 = (String) observableField5.e();
                    } else {
                        str18 = null;
                    }
                    j23 = j18 & 1319440;
                    if (j23 != 0) {
                        if (str18 != null) {
                            zIsEmpty2 = str18.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z24 = !zIsEmpty2;
                        if (j23 != 0) {
                            if (zIsEmpty2) {
                                j24 = 274877906944L;
                            } else {
                                j24 = 137438953472L;
                            }
                            j18 |= j24;
                        }
                    } else {
                        z24 = false;
                    }
                    if ((j18 & 1089584) != 0) {
                        string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                    } else {
                        string = null;
                    }
                    j19 = j18;
                } else {
                    z6 = z6;
                    observableBoolean = observableBoolean;
                    str18 = null;
                    string = null;
                    j19 = j18;
                    z24 = false;
                }
                j20 = j19 & 1065488;
                j21 = j19;
                if (j20 != 0) {
                    if (lVar != null) {
                        observableField4 = lVar.C;
                    } else {
                        observableField4 = null;
                    }
                    R(14, observableField4);
                    if (observableField4 != null) {
                        str20 = (String) observableField4.e();
                    } else {
                        str20 = null;
                    }
                    if (str20 != null) {
                        zIsEmpty = str20.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    z25 = !zIsEmpty;
                    if (j20 != 0) {
                        if (zIsEmpty) {
                            j21 |= j5;
                        } else {
                            j21 |= 134217728;
                        }
                    }
                    str19 = str20;
                    j19 = j21;
                } else {
                    str19 = null;
                    z25 = false;
                }
                if ((j19 & j4) != 0) {
                    j22 = j19;
                    if (lVar != null) {
                        observableInt2 = lVar.L;
                    } else {
                        observableInt2 = null;
                    }
                    R(16, observableInt2);
                    if (observableInt2 != null) {
                    }
                    if ((j22 & j3) != 0) {
                        if (lVar != null) {
                            observableBoolean2 = lVar.Q;
                        } else {
                            observableBoolean2 = null;
                        }
                        i10 = i9;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                        }
                        if ((j22 & 1572880) != 0) {
                            if (lVar != null) {
                                observableInt = lVar.N;
                            } else {
                                observableInt = null;
                            }
                            z27 = z26;
                            R(19, observableInt);
                            if (observableInt != null) {
                                int i11111111111112 = observableInt.b;
                                gVar = gVar2;
                                str9 = str19;
                                str2 = str13;
                                str8 = str12;
                                textColor2 = textColor3;
                                z3 = z20;
                                i6 = i8;
                                bool = bool4;
                                str = string;
                                z = z27;
                                String str21111111111111111111111111111111111112 = str18;
                                i4 = i11111111111112;
                                i3 = iN;
                                z2 = z19;
                                i5 = i10;
                                TextColor textColor1111111111111111111111115 = textColor4;
                                str4 = str21111111111111111111111111111111111112;
                                boolean z21111111111119 = z22;
                                str5 = str11;
                                textColor = textColor1111111111111111111111115;
                                String str21111111111111111111111111111111111113 = str17;
                                str6 = str14;
                                str3 = str15;
                                j6 = j22;
                                z8 = z25;
                                z9 = z24;
                                z4 = z21111111111119;
                                z7 = z21;
                                str7 = str21111111111111111111111111111111111113;
                            }
                        } else {
                            z27 = z26;
                        }
                        i3 = iN;
                        gVar = gVar2;
                        str9 = str19;
                        z2 = z19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        i5 = i10;
                        bool = bool4;
                        str = string;
                        z = z27;
                        TextColor textColor1111111111111111111111116 = textColor4;
                        str4 = str18;
                        i4 = 0;
                        boolean z31111111111110 = z22;
                        str5 = str11;
                        textColor = textColor1111111111111111111111116;
                        String str21111111111111111111111111111111111114 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z31111111111110;
                        z7 = z21;
                        str7 = str21111111111111111111111111111111111114;
                    } else {
                        i10 = i9;
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111111113 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111111111111111111111111111111115 = str18;
                            i4 = i11111111111113;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111111111111111117 = textColor4;
                            str4 = str21111111111111111111111111111111111115;
                            boolean z211111111111110 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111111111117;
                            String str21111111111111111111111111111111111116 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111111110;
                            z7 = z21;
                            str7 = str21111111111111111111111111111111111116;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor1111111111111111111111118 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111111111 = z22;
                    str5 = str11;
                    textColor = textColor1111111111111111111111118;
                    String str21111111111111111111111111111111111117 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111111111;
                    z7 = z21;
                    str7 = str21111111111111111111111111111111111117;
                } else {
                    j22 = j19;
                }
                if ((j22 & j3) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.Q;
                    } else {
                        observableBoolean2 = null;
                    }
                    i10 = i9;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111111114 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str21111111111111111111111111111111111118 = str18;
                            i4 = i11111111111114;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor1111111111111111111111119 = textColor4;
                            str4 = str21111111111111111111111111111111111118;
                            boolean z211111111111111 = z22;
                            str5 = str11;
                            textColor = textColor1111111111111111111111119;
                            String str21111111111111111111111111111111111119 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111111111;
                            z7 = z21;
                            str7 = str21111111111111111111111111111111111119;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111111111110 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111111112 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111111111110;
                    String str211111111111111111111111111111111111110 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111111112;
                    z7 = z21;
                    str7 = str211111111111111111111111111111111111110;
                } else {
                    i10 = i9;
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i11111111111115 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str211111111111111111111111111111111111111 = str18;
                        i4 = i11111111111115;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor11111111111111111111111111 = textColor4;
                        str4 = str211111111111111111111111111111111111111;
                        boolean z211111111111112 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111111111111;
                        String str211111111111111111111111111111111111112 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z211111111111112;
                        z7 = z21;
                        str7 = str211111111111111111111111111111111111112;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor11111111111111111111111112 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z31111111111113 = z22;
                str5 = str11;
                textColor = textColor11111111111111111111111112;
                String str211111111111111111111111111111111111113 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z31111111111113;
                z7 = z21;
                str7 = str211111111111111111111111111111111111113;
            } else {
                z5 = z23;
            }
            if ((j18 & 1352240) != 0) {
                if (lVar != null) {
                    observableField5 = lVar.z;
                } else {
                    observableField5 = null;
                }
                R(13, observableField5);
                if (observableField5 != null) {
                    str18 = (String) observableField5.e();
                } else {
                    str18 = null;
                }
                j23 = j18 & 1319440;
                if (j23 != 0) {
                    if (str18 != null) {
                        zIsEmpty2 = str18.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z24 = !zIsEmpty2;
                    if (j23 != 0) {
                        if (zIsEmpty2) {
                            j24 = 274877906944L;
                        } else {
                            j24 = 137438953472L;
                        }
                        j18 |= j24;
                    }
                } else {
                    z24 = false;
                }
                if ((j18 & 1089584) != 0) {
                    string = this.H.getResources().getString(in.swiggy.android.menupage.k.menu_cart_crouton_content_description, str13, str14, str18);
                } else {
                    string = null;
                }
                j19 = j18;
            } else {
                z6 = z6;
                observableBoolean = observableBoolean;
                str18 = null;
                string = null;
                j19 = j18;
                z24 = false;
            }
            j20 = j19 & 1065488;
            j21 = j19;
            if (j20 != 0) {
                if (lVar != null) {
                    observableField4 = lVar.C;
                } else {
                    observableField4 = null;
                }
                R(14, observableField4);
                if (observableField4 != null) {
                    str20 = (String) observableField4.e();
                } else {
                    str20 = null;
                }
                if (str20 != null) {
                    zIsEmpty = str20.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                z25 = !zIsEmpty;
                if (j20 != 0) {
                    if (zIsEmpty) {
                        j21 |= j5;
                    } else {
                        j21 |= 134217728;
                    }
                }
                str19 = str20;
                j19 = j21;
            } else {
                str19 = null;
                z25 = false;
            }
            if ((j19 & j4) != 0) {
                j22 = j19;
                if (lVar != null) {
                    observableInt2 = lVar.L;
                } else {
                    observableInt2 = null;
                }
                R(16, observableInt2);
                if (observableInt2 != null) {
                }
                if ((j22 & j3) != 0) {
                    if (lVar != null) {
                        observableBoolean2 = lVar.Q;
                    } else {
                        observableBoolean2 = null;
                    }
                    i10 = i9;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j22 & 1572880) != 0) {
                        if (lVar != null) {
                            observableInt = lVar.N;
                        } else {
                            observableInt = null;
                        }
                        z27 = z26;
                        R(19, observableInt);
                        if (observableInt != null) {
                            int i11111111111116 = observableInt.b;
                            gVar = gVar2;
                            str9 = str19;
                            str2 = str13;
                            str8 = str12;
                            textColor2 = textColor3;
                            z3 = z20;
                            i6 = i8;
                            bool = bool4;
                            str = string;
                            z = z27;
                            String str211111111111111111111111111111111111114 = str18;
                            i4 = i11111111111116;
                            i3 = iN;
                            z2 = z19;
                            i5 = i10;
                            TextColor textColor11111111111111111111111113 = textColor4;
                            str4 = str211111111111111111111111111111111111114;
                            boolean z211111111111113 = z22;
                            str5 = str11;
                            textColor = textColor11111111111111111111111113;
                            String str211111111111111111111111111111111111115 = str17;
                            str6 = str14;
                            str3 = str15;
                            j6 = j22;
                            z8 = z25;
                            z9 = z24;
                            z4 = z211111111111113;
                            z7 = z21;
                            str7 = str211111111111111111111111111111111111115;
                        }
                    } else {
                        z27 = z26;
                    }
                    i3 = iN;
                    gVar = gVar2;
                    str9 = str19;
                    z2 = z19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    i5 = i10;
                    bool = bool4;
                    str = string;
                    z = z27;
                    TextColor textColor11111111111111111111111114 = textColor4;
                    str4 = str18;
                    i4 = 0;
                    boolean z31111111111114 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111111111114;
                    String str211111111111111111111111111111111111116 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z31111111111114;
                    z7 = z21;
                    str7 = str211111111111111111111111111111111111116;
                } else {
                    i10 = i9;
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i11111111111117 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str211111111111111111111111111111111111117 = str18;
                        i4 = i11111111111117;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor11111111111111111111111115 = textColor4;
                        str4 = str211111111111111111111111111111111111117;
                        boolean z211111111111114 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111111111115;
                        String str211111111111111111111111111111111111118 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z211111111111114;
                        z7 = z21;
                        str7 = str211111111111111111111111111111111111118;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor11111111111111111111111116 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z31111111111115 = z22;
                str5 = str11;
                textColor = textColor11111111111111111111111116;
                String str211111111111111111111111111111111111119 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z31111111111115;
                z7 = z21;
                str7 = str211111111111111111111111111111111111119;
            } else {
                j22 = j19;
            }
            if ((j22 & j3) != 0) {
                if (lVar != null) {
                    observableBoolean2 = lVar.Q;
                } else {
                    observableBoolean2 = null;
                }
                i10 = i9;
                R(17, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j22 & 1572880) != 0) {
                    if (lVar != null) {
                        observableInt = lVar.N;
                    } else {
                        observableInt = null;
                    }
                    z27 = z26;
                    R(19, observableInt);
                    if (observableInt != null) {
                        int i11111111111118 = observableInt.b;
                        gVar = gVar2;
                        str9 = str19;
                        str2 = str13;
                        str8 = str12;
                        textColor2 = textColor3;
                        z3 = z20;
                        i6 = i8;
                        bool = bool4;
                        str = string;
                        z = z27;
                        String str2111111111111111111111111111111111111110 = str18;
                        i4 = i11111111111118;
                        i3 = iN;
                        z2 = z19;
                        i5 = i10;
                        TextColor textColor11111111111111111111111117 = textColor4;
                        str4 = str2111111111111111111111111111111111111110;
                        boolean z211111111111115 = z22;
                        str5 = str11;
                        textColor = textColor11111111111111111111111117;
                        String str2111111111111111111111111111111111111111 = str17;
                        str6 = str14;
                        str3 = str15;
                        j6 = j22;
                        z8 = z25;
                        z9 = z24;
                        z4 = z211111111111115;
                        z7 = z21;
                        str7 = str2111111111111111111111111111111111111111;
                    }
                } else {
                    z27 = z26;
                }
                i3 = iN;
                gVar = gVar2;
                str9 = str19;
                z2 = z19;
                str2 = str13;
                str8 = str12;
                textColor2 = textColor3;
                z3 = z20;
                i6 = i8;
                i5 = i10;
                bool = bool4;
                str = string;
                z = z27;
                TextColor textColor11111111111111111111111118 = textColor4;
                str4 = str18;
                i4 = 0;
                boolean z31111111111116 = z22;
                str5 = str11;
                textColor = textColor11111111111111111111111118;
                String str2111111111111111111111111111111111111112 = str17;
                str6 = str14;
                str3 = str15;
                j6 = j22;
                z8 = z25;
                z9 = z24;
                z4 = z31111111111116;
                z7 = z21;
                str7 = str2111111111111111111111111111111111111112;
            } else {
                i10 = i9;
            }
            if ((j22 & 1572880) != 0) {
                if (lVar != null) {
                    observableInt = lVar.N;
                } else {
                    observableInt = null;
                }
                z27 = z26;
                R(19, observableInt);
                if (observableInt != null) {
                    int i11111111111119 = observableInt.b;
                    gVar = gVar2;
                    str9 = str19;
                    str2 = str13;
                    str8 = str12;
                    textColor2 = textColor3;
                    z3 = z20;
                    i6 = i8;
                    bool = bool4;
                    str = string;
                    z = z27;
                    String str2111111111111111111111111111111111111113 = str18;
                    i4 = i11111111111119;
                    i3 = iN;
                    z2 = z19;
                    i5 = i10;
                    TextColor textColor11111111111111111111111119 = textColor4;
                    str4 = str2111111111111111111111111111111111111113;
                    boolean z211111111111116 = z22;
                    str5 = str11;
                    textColor = textColor11111111111111111111111119;
                    String str2111111111111111111111111111111111111114 = str17;
                    str6 = str14;
                    str3 = str15;
                    j6 = j22;
                    z8 = z25;
                    z9 = z24;
                    z4 = z211111111111116;
                    z7 = z21;
                    str7 = str2111111111111111111111111111111111111114;
                }
            } else {
                z27 = z26;
            }
            i3 = iN;
            gVar = gVar2;
            str9 = str19;
            z2 = z19;
            str2 = str13;
            str8 = str12;
            textColor2 = textColor3;
            z3 = z20;
            i6 = i8;
            i5 = i10;
            bool = bool4;
            str = string;
            z = z27;
            TextColor textColor111111111111111111111111110 = textColor4;
            str4 = str18;
            i4 = 0;
            boolean z31111111111117 = z22;
            str5 = str11;
            textColor = textColor111111111111111111111111110;
            String str2111111111111111111111111111111111111115 = str17;
            str6 = str14;
            str3 = str15;
            j6 = j22;
            z8 = z25;
            z9 = z24;
            z4 = z31111111111117;
            z7 = z21;
            str7 = str2111111111111111111111111111111111111115;
        } else {
            i2 = 1;
            j3 = 1179664;
            j4 = 1114128;
            j5 = 268435456;
            j6 = j2;
            gVar = null;
            textColor = null;
            textColor2 = null;
            str = null;
            str2 = null;
            str3 = null;
            bool = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
            observableBoolean = null;
            str9 = null;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            i6 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            z9 = false;
        }
        if ((j6 & 4294967296L) != 0) {
            bool2 = bool;
            ObservableBoolean observableBoolean6 = lVar != null ? lVar.c2 : observableBoolean;
            i7 = i6;
            R(6, observableBoolean6);
            if (observableBoolean6 != null) {
                z6 = observableBoolean6.b;
            }
            if ((j6 & 1048656) != 0) {
                j6 = z6 ? j6 | 85916123136L : j6 | 42958061568L;
            }
        } else {
            i7 = i6;
            bool2 = bool;
        }
        if ((j6 & j5) != 0) {
            observableField = lVar != null ? lVar.w2 : null;
            R(9, observableField);
            bool3 = observableField != null ? (Boolean) observableField.e() : null;
            zG = androidx.databinding.z.G(bool3);
        } else {
            observableField = null;
            bool3 = null;
            zG = false;
        }
        if ((j6 & 274945015808L) != 0) {
            ObservableBoolean observableBoolean7 = lVar != null ? lVar.A0 : null;
            observableField2 = observableField;
            R(18, observableBoolean7);
            z10 = observableBoolean7 != null ? observableBoolean7.b : false;
            j7 = j6 & 1311376;
            if (j7 != 0) {
                if (z7) {
                    z11 = z10;
                } else {
                    z11 = false;
                }
                if (j7 != 0) {
                    if (z11) {
                        j12 = FileUtils.ONE_GB;
                    } else {
                        j12 = 536870912;
                    }
                    j6 |= j12;
                }
            } else {
                z11 = false;
            }
            if ((j6 & 1065488) != 0) {
                if (!z8) {
                    zG = false;
                }
                z12 = zG;
            } else {
                z12 = false;
            }
            if ((j6 & 1048912) != 0) {
                if (!z4) {
                    z6 = false;
                }
                z13 = z6;
            } else {
                z13 = false;
            }
            j8 = j6 & 1319440;
            if (j8 != 0) {
                if (!z9) {
                    z10 = false;
                }
                if (j8 != 0) {
                    if (z10) {
                        j11 = 4194304;
                    } else {
                        j11 = 2097152;
                    }
                    j6 |= j11;
                }
            } else {
                z10 = false;
            }
            if ((j6 & 1077936128) != 0) {
                if (lVar != null) {
                    observableField3 = lVar.w2;
                } else {
                    observableField3 = observableField2;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    bool3 = (Boolean) observableField3.e();
                }
                z14 = !androidx.databinding.z.G(bool3);
            } else {
                z14 = false;
            }
            j9 = j6 & 1319440;
            if (j9 != 0) {
                if (z10) {
                    z18 = z14;
                } else {
                    z18 = false;
                }
                z15 = z18;
            } else {
                z15 = false;
            }
            j10 = j6 & 1311376;
            if (j10 != 0) {
                if (!z11) {
                    z14 = false;
                }
                z16 = z14;
            } else {
                z16 = false;
            }
            if ((j6 & 1048656) != 0) {
                z17 = z15;
                this.w.setTextColor(textColor2);
                this.y.setTextColor(textColor);
                this.A.setTextColor(textColor2);
                this.B.setTextColor(textColor2);
                this.E.setTextColor(textColor2);
                if (androidx.databinding.z.p >= 16) {
                    this.F.setBackground(new ColorDrawable(i3));
                }
            } else {
                z17 = z15;
            }
            if ((j6 & 1572880) != 0) {
                kotlin.jvm.internal.m.j0(this.w, i4);
            }
            if ((j6 & 1048624) != 0) {
                com.bumptech.glide.d.y0(this.w, str2);
                com.facebook.appevents.c.z0(this.w, z3);
            }
            if ((j6 & j3) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
            }
            if ((j6 & j4) != 0) {
                kotlin.jvm.internal.m.X(this.x, i5);
            }
            if ((j6 & 1048720) != 0) {
                com.bumptech.glide.d.y0(this.y, str3);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.y, z16);
            }
            if ((j6 & 1089584) != 0 && androidx.databinding.z.p >= 4) {
                this.H.setContentDescription(str);
            }
            if ((j6 & 1048593) != 0) {
                in.swiggy.android.menupage.bindingadapters.e.p0(this.H, z2);
            }
            if ((j6 & 1050640) != 0) {
                materialCardView = this.H;
                boolValueOf = Boolean.valueOf(z5);
                int i20 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
                materialCardView.getClass();
                if (boolValueOf.equals(Boolean.TRUE)) {
                    materialCardView.post(new in.swiggy.android.mxn.bindingadapters.y(materialCardView, i2));
                } else {
                    materialCardView.post(new in.swiggy.android.mxn.bindingadapters.y(materialCardView, 0));
                }
            }
            if ((j6 & 1048592) != 0) {
                androidx.transition.h.S(this.H, Haptic.Weak, gVar);
            }
            if ((j6 & FileUtils.ONE_MB) != 0) {
                MaterialCardView materialCardView2 = this.H;
                com.facebook.appevents.c.W(materialCardView2, materialCardView2.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
                TickerView tickerView2 = this.D;
                tickerView2.getClass();
                tickerView2.setCharacterLists("0123456789");
            }
            if ((j6 & 1065488) != 0) {
                com.facebook.appevents.c.z0(this.I, z12);
            }
            if ((j6 & 1048912) != 0) {
                com.facebook.appevents.c.z0(this.J, z13);
            }
            if ((j6 & 1052688) != 0) {
                in.swiggy.android.network.interceptors.v.A(this.K, i7);
            }
            if ((j6 & 1048600) != 0) {
                kotlin.jvm.internal.m.e(this.z, bool2);
            }
            if ((j6 & 1048596) != 0) {
                com.google.android.play.core.splitinstall.l.K(this.z, str8, BucketKey$BucketKeyValue.PASSIVE);
            }
            if ((j6 & 1049616) != 0) {
                com.bumptech.glide.d.y0(this.A, str7);
            }
            if ((j6 & 1081360) != 0) {
                com.bumptech.glide.d.y0(this.B, str6);
            }
            if ((j6 & 1048594) != 0) {
                com.bumptech.glide.d.y0(this.C, str5);
            }
            if ((j6 & 1064976) != 0) {
                tickerView = this.D;
                tickerView.getClass();
                str10 = str9;
                if (str10 != null) {
                    tickerView.setText(str10);
                }
            }
            if ((j6 & 1056784) != 0) {
                com.bumptech.glide.d.y0(this.E, str4);
            }
            if (j9 != 0) {
                boolean z40 = z17;
                com.facebook.appevents.c.z0(this.E, z40);
                com.facebook.appevents.c.z0(this.F, z40);
            }
        }
        observableField2 = observableField;
        j7 = j6 & 1311376;
        if (j7 != 0) {
            if (z7) {
                z11 = z10;
            } else {
                z11 = false;
            }
            if (j7 != 0) {
                if (z11) {
                    j12 = FileUtils.ONE_GB;
                } else {
                    j12 = 536870912;
                }
                j6 |= j12;
            }
        } else {
            z11 = false;
        }
        if ((j6 & 1065488) != 0) {
            if (!z8) {
                zG = false;
            }
            z12 = zG;
        } else {
            z12 = false;
        }
        if ((j6 & 1048912) != 0) {
            if (!z4) {
                z6 = false;
            }
            z13 = z6;
        } else {
            z13 = false;
        }
        j8 = j6 & 1319440;
        if (j8 != 0) {
            if (!z9) {
                z10 = false;
            }
            if (j8 != 0) {
                if (z10) {
                    j11 = 4194304;
                } else {
                    j11 = 2097152;
                }
                j6 |= j11;
            }
        } else {
            z10 = false;
        }
        if ((j6 & 1077936128) != 0) {
            if (lVar != null) {
                observableField3 = lVar.w2;
            } else {
                observableField3 = observableField2;
            }
            R(9, observableField3);
            if (observableField3 != null) {
                bool3 = (Boolean) observableField3.e();
            }
            z14 = !androidx.databinding.z.G(bool3);
        } else {
            z14 = false;
        }
        j9 = j6 & 1319440;
        if (j9 != 0) {
            if (z10) {
                z18 = z14;
            } else {
                z18 = false;
            }
            z15 = z18;
        } else {
            z15 = false;
        }
        j10 = j6 & 1311376;
        if (j10 != 0) {
            if (!z11) {
                z14 = false;
            }
            z16 = z14;
        } else {
            z16 = false;
        }
        if ((j6 & 1048656) != 0) {
            z17 = z15;
            this.w.setTextColor(textColor2);
            this.y.setTextColor(textColor);
            this.A.setTextColor(textColor2);
            this.B.setTextColor(textColor2);
            this.E.setTextColor(textColor2);
            if (androidx.databinding.z.p >= 16) {
                this.F.setBackground(new ColorDrawable(i3));
            }
        } else {
            z17 = z15;
        }
        if ((j6 & 1572880) != 0) {
            kotlin.jvm.internal.m.j0(this.w, i4);
        }
        if ((j6 & 1048624) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
            com.facebook.appevents.c.z0(this.w, z3);
        }
        if ((j6 & j3) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j6 & j4) != 0) {
            kotlin.jvm.internal.m.X(this.x, i5);
        }
        if ((j6 & 1048720) != 0) {
            com.bumptech.glide.d.y0(this.y, str3);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.y, z16);
        }
        if ((j6 & 1089584) != 0) {
            this.H.setContentDescription(str);
        }
        if ((j6 & 1048593) != 0) {
            in.swiggy.android.menupage.bindingadapters.e.p0(this.H, z2);
        }
        if ((j6 & 1050640) != 0) {
            materialCardView = this.H;
            boolValueOf = Boolean.valueOf(z5);
            int i21 = in.swiggy.android.mxn.bindingadapters.c0.f58299a;
            materialCardView.getClass();
            if (boolValueOf.equals(Boolean.TRUE)) {
                materialCardView.post(new in.swiggy.android.mxn.bindingadapters.y(materialCardView, i2));
            } else {
                materialCardView.post(new in.swiggy.android.mxn.bindingadapters.y(materialCardView, 0));
            }
        }
        if ((j6 & 1048592) != 0) {
            androidx.transition.h.S(this.H, Haptic.Weak, gVar);
        }
        if ((j6 & FileUtils.ONE_MB) != 0) {
            MaterialCardView materialCardView3 = this.H;
            com.facebook.appevents.c.W(materialCardView3, materialCardView3.getResources().getString(in.swiggy.android.menupage.k.action_menu_cart_crouton), null, null, null, null);
            TickerView tickerView3 = this.D;
            tickerView3.getClass();
            tickerView3.setCharacterLists("0123456789");
        }
        if ((j6 & 1065488) != 0) {
            com.facebook.appevents.c.z0(this.I, z12);
        }
        if ((j6 & 1048912) != 0) {
            com.facebook.appevents.c.z0(this.J, z13);
        }
        if ((j6 & 1052688) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.K, i7);
        }
        if ((j6 & 1048600) != 0) {
            kotlin.jvm.internal.m.e(this.z, bool2);
        }
        if ((j6 & 1048596) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.z, str8, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j6 & 1049616) != 0) {
            com.bumptech.glide.d.y0(this.A, str7);
        }
        if ((j6 & 1081360) != 0) {
            com.bumptech.glide.d.y0(this.B, str6);
        }
        if ((j6 & 1048594) != 0) {
            com.bumptech.glide.d.y0(this.C, str5);
        }
        if ((j6 & 1064976) != 0) {
            tickerView = this.D;
            tickerView.getClass();
            str10 = str9;
            if (str10 != null) {
                tickerView.setText(str10);
            }
        }
        if ((j6 & 1056784) != 0) {
            com.bumptech.glide.d.y0(this.E, str4);
        }
        if (j9 != 0) {
            boolean z41 = z17;
            com.facebook.appevents.c.z0(this.E, z41);
            com.facebook.appevents.c.z0(this.F, z41);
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
