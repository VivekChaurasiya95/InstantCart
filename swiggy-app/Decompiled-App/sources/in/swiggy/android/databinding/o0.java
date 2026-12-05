package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.view.IconTextView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z M;
    public static final SparseIntArray N;
    public final DLSLottieAnimationView A;
    public final CardView B;
    public final DlsTextView C;
    public final LinearLayout D;
    public final FrameLayout E;
    public final IconTextView F;
    public final DlsTextView G;
    public final DlsTextView H;
    public final in.swiggy.android.splash_old.databinding.c I;
    public in.swiggy.android.mvvm.viewmodels.location.d J;
    public final ImageView K;
    public long L;
    public final DlsTextView w;
    public final DlsTextView x;
    public final LinearLayout y;
    public final DLSLottieAnimationView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(17);
        M = zVar;
        zVar.Q(0, new String[]{"swiggy_splash_view_item"}, new int[]{13}, new int[]{in.swiggy.android.splash_old.d.swiggy_splash_view_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.title_textview, 14);
        sparseIntArray.put(in.swiggy.android.s.generic_cta_container, 15);
        sparseIntArray.put(in.swiggy.android.s.delivering_to_textview, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(androidx.databinding.g gVar, View view) {
        super(31, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, M, N);
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[12];
        LinearLayout linearLayout = (LinearLayout) objArrX[10];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[1];
        CardView cardView = (CardView) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        IconTextView iconTextView = (IconTextView) objArrX[9];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[6];
        in.swiggy.android.splash_old.databinding.c cVar = (in.swiggy.android.splash_old.databinding.c) objArrX[13];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = linearLayout;
        this.z = dLSLottieAnimationView;
        this.A = dLSLottieAnimationView2;
        this.B = cardView;
        this.C = dlsTextView3;
        this.D = linearLayout2;
        this.E = frameLayout;
        this.F = iconTextView;
        this.G = dlsTextView4;
        this.H = dlsTextView5;
        this.I = cVar;
        this.L = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        linearLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        dLSLottieAnimationView2.setTag(null);
        cardView.setTag(null);
        dlsTextView3.setTag(null);
        linearLayout2.setTag(null);
        frameLayout.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.K = imageView;
        imageView.setTag(null);
        iconTextView.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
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
                    this.L |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= FileUtils.ONE_GB;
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
        this.I.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.J = (in.swiggy.android.mvvm.viewmodels.location.d) obj;
        synchronized (this) {
            this.L |= 2147483648L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x0263 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0265  */
    /* JADX WARN: Code duplicated, block: B:155:0x0280  */
    /* JADX WARN: Code duplicated, block: B:158:0x028e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0298  */
    /* JADX WARN: Code duplicated, block: B:160:0x029c  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:171:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:178:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:182:0x02df  */
    /* JADX WARN: Code duplicated, block: B:186:0x02e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:193:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:197:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0306  */
    /* JADX WARN: Code duplicated, block: B:200:0x030b  */
    /* JADX WARN: Code duplicated, block: B:203:0x0314  */
    /* JADX WARN: Code duplicated, block: B:204:0x031b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0324 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0326  */
    /* JADX WARN: Code duplicated, block: B:211:0x032b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0334  */
    /* JADX WARN: Code duplicated, block: B:215:0x0337  */
    /* JADX WARN: Code duplicated, block: B:219:0x0340 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0342  */
    /* JADX WARN: Code duplicated, block: B:222:0x0352  */
    /* JADX WARN: Code duplicated, block: B:225:0x0363  */
    /* JADX WARN: Code duplicated, block: B:226:0x036a  */
    /* JADX WARN: Code duplicated, block: B:228:0x036d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0376  */
    /* JADX WARN: Code duplicated, block: B:233:0x0382 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:234:0x0384  */
    /* JADX WARN: Code duplicated, block: B:236:0x0389  */
    /* JADX WARN: Code duplicated, block: B:239:0x0392  */
    /* JADX WARN: Code duplicated, block: B:240:0x0395  */
    /* JADX WARN: Code duplicated, block: B:244:0x039e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:247:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:250:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:255:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:258:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:261:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:262:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:266:0x03de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:269:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:272:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:273:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:277:0x0403 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x040f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x0411  */
    /* JADX WARN: Code duplicated, block: B:284:0x0416  */
    /* JADX WARN: Code duplicated, block: B:287:0x041f  */
    /* JADX WARN: Code duplicated, block: B:288:0x0422  */
    /* JADX WARN: Code duplicated, block: B:292:0x042b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x042d  */
    /* JADX WARN: Code duplicated, block: B:295:0x0432  */
    /* JADX WARN: Code duplicated, block: B:298:0x043b  */
    /* JADX WARN: Code duplicated, block: B:299:0x043e  */
    /* JADX WARN: Code duplicated, block: B:303:0x0447 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:304:0x0449  */
    /* JADX WARN: Code duplicated, block: B:305:0x044c  */
    /* JADX WARN: Code duplicated, block: B:308:0x0454  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a3  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:310:0x04a0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.databinding.o0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.L != 0) {
                    return true;
                }
                return this.I.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 4294967296L;
        }
        this.I.t();
        C();
    }
}
