package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.commonsui.viewpager.indicatordots.WormDotsIndicator;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends androidx.databinding.z {
    public static final SparseIntArray R;
    public final LinearLayout A;
    public final ImageView B;
    public final DlsTextView C;
    public final LinearLayout D;
    public final ConstraintLayout E;
    public final DlsTextView F;
    public final LinearLayout G;
    public final DlsTextView H;
    public final ViewPager I;
    public final ConstraintLayout J;
    public final DlsTextView K;
    public final View L;
    public final WormDotsIndicator M;
    public in.swiggy.android.dash.alternativeselection.f N;
    public final DlsTextView O;
    public final IconTextView P;
    public long Q;
    public final ImageView w;
    public final ImageView x;
    public final IconTextView y;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.tickGreen, 19);
        sparseIntArray.put(in.swiggy.android.dash.h.tickRed, 20);
        sparseIntArray.put(in.swiggy.android.dash.h.title_dislike, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(20, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 22, null, R);
        ImageView imageView = (ImageView) objArrX[7];
        ImageView imageView2 = (ImageView) objArrX[8];
        IconTextView iconTextView = (IconTextView) objArrX[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[13];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        ImageView imageView3 = (ImageView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[9];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[16];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[14];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[15];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[18];
        ViewPager viewPager = (ViewPager) objArrX[2];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[17];
        View view2 = (View) objArrX[12];
        WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) objArrX[3];
        this.w = imageView;
        this.x = imageView2;
        this.y = iconTextView;
        this.z = constraintLayout;
        this.A = linearLayout;
        this.B = imageView3;
        this.C = dlsTextView;
        this.D = linearLayout2;
        this.E = constraintLayout2;
        this.F = dlsTextView2;
        this.G = linearLayout3;
        this.H = dlsTextView3;
        this.I = viewPager;
        this.J = constraintLayout3;
        this.K = dlsTextView4;
        this.L = view2;
        this.M = wormDotsIndicator;
        this.Q = -1L;
        imageView.setTag(null);
        imageView2.setTag(null);
        iconTextView.setTag(null);
        constraintLayout.setTag(null);
        linearLayout.setTag(null);
        imageView3.setTag(null);
        dlsTextView.setTag(null);
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[10];
        this.O = dlsTextView5;
        dlsTextView5.setTag(null);
        IconTextView iconTextView2 = (IconTextView) objArrX[5];
        this.P = iconTextView2;
        iconTextView2.setTag(null);
        linearLayout2.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout3.setTag(null);
        dlsTextView3.setTag(null);
        viewPager.setTag(null);
        constraintLayout3.setTag(null);
        dlsTextView4.setTag(null);
        view2.setTag(null);
        wormDotsIndicator.setTag(null);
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
                    this.Q |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 524288;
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
        this.N = (in.swiggy.android.dash.alternativeselection.f) obj;
        synchronized (this) {
            this.Q |= FileUtils.ONE_MB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0155  */
    /* JADX WARN: Code duplicated, block: B:102:0x015c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0167  */
    /* JADX WARN: Code duplicated, block: B:109:0x016c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:114:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x017f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0184  */
    /* JADX WARN: Code duplicated, block: B:120:0x018d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0190  */
    /* JADX WARN: Code duplicated, block: B:125:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x019b  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:164:0x0201  */
    /* JADX WARN: Code duplicated, block: B:165:0x0208  */
    /* JADX WARN: Code duplicated, block: B:169:0x0211 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0213  */
    /* JADX WARN: Code duplicated, block: B:172:0x0218  */
    /* JADX WARN: Code duplicated, block: B:175:0x0221  */
    /* JADX WARN: Code duplicated, block: B:176:0x0228  */
    /* JADX WARN: Code duplicated, block: B:180:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x0233  */
    /* JADX WARN: Code duplicated, block: B:183:0x0238  */
    /* JADX WARN: Code duplicated, block: B:186:0x0241  */
    /* JADX WARN: Code duplicated, block: B:187:0x0248  */
    /* JADX WARN: Code duplicated, block: B:191:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0253  */
    /* JADX WARN: Code duplicated, block: B:194:0x0258  */
    /* JADX WARN: Code duplicated, block: B:197:0x0261  */
    /* JADX WARN: Code duplicated, block: B:198:0x0264  */
    /* JADX WARN: Code duplicated, block: B:202:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x026f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0274  */
    /* JADX WARN: Code duplicated, block: B:208:0x027d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0280  */
    /* JADX WARN: Code duplicated, block: B:213:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x028b  */
    /* JADX WARN: Code duplicated, block: B:215:0x028e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0296  */
    /* JADX WARN: Code duplicated, block: B:220:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:75:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0112  */
    /* JADX WARN: Code duplicated, block: B:77:0x0115  */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    /* JADX WARN: Code duplicated, block: B:84:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x012c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0131  */
    /* JADX WARN: Code duplicated, block: B:90:0x0139  */
    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0147  */
    /* JADX WARN: Code duplicated, block: B:98:0x014c  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:180:0x0231
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dash.databinding.f.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.Q != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Q = 2097152L;
        }
        C();
    }
}
