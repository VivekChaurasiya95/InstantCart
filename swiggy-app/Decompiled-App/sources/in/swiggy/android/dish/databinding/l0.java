package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends androidx.databinding.z {
    public static final SparseIntArray V;
    public final DlsTextView A;
    public final Guideline B;
    public final DLSLottieAnimationView C;
    public final LinearLayout D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final DlsTextView G;
    public final LinearLayout H;
    public final RecyclerView I;
    public final ShapeableImageView J;
    public final AppCompatImageView K;
    public final MaterialCardView L;
    public final ConstraintLayout M;
    public final ConstraintLayout N;
    public final View O;
    public in.swiggy.android.dish.crosssell.d P;
    public final ImageView Q;
    public final LinearLayout R;
    public k0 S;
    public k0 T;
    public long U;
    public final View w;
    public final AppCompatImageView x;
    public final DlsIcon y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.header_barrier, 21);
        sparseIntArray.put(in.swiggy.android.dish.g.corner_arrow_barrier, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(androidx.databinding.g gVar, View view) {
        super(28, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 23, null, V);
        View view2 = (View) objArrX[20];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[12];
        DlsIcon dlsIcon = (DlsIcon) objArrX[13];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[8];
        Guideline guideline = (Guideline) objArrX[18];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[17];
        LinearLayout linearLayout = (LinearLayout) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[7];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[10];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[19];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[14];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[16];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[15];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        View view3 = (View) objArrX[1];
        this.w = view2;
        this.x = appCompatImageView;
        this.y = dlsIcon;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = guideline;
        this.C = dLSLottieAnimationView;
        this.D = linearLayout;
        this.E = dlsTextView3;
        this.F = dlsTextView4;
        this.G = dlsTextView5;
        this.H = linearLayout2;
        this.I = recyclerView;
        this.J = shapeableImageView;
        this.K = appCompatImageView2;
        this.L = materialCardView;
        this.M = constraintLayout;
        this.N = constraintLayout2;
        this.O = view3;
        this.U = -1L;
        view2.setTag(null);
        appCompatImageView.setTag(null);
        dlsIcon.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        guideline.setTag(null);
        dLSLottieAnimationView.setTag(null);
        linearLayout.setTag(null);
        dlsTextView3.setTag(null);
        dlsTextView4.setTag(null);
        dlsTextView5.setTag(null);
        linearLayout2.setTag(null);
        recyclerView.setTag(null);
        shapeableImageView.setTag(null);
        appCompatImageView2.setTag(null);
        materialCardView.setTag(null);
        ImageView imageView = (ImageView) objArrX[5];
        this.Q = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[6];
        this.R = linearLayout3;
        linearLayout3.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        view3.setTag(null);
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
                    this.U |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 134217728;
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
        this.P = (in.swiggy.android.dish.crosssell.d) obj;
        synchronized (this) {
            this.U |= 268435456;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:192:0x0302  */
    /* JADX WARN: Code duplicated, block: B:193:0x0305  */
    /* JADX WARN: Code duplicated, block: B:194:0x0308  */
    /* JADX WARN: Code duplicated, block: B:211:0x0356  */
    /* JADX WARN: Code duplicated, block: B:214:0x0367 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x0369  */
    /* JADX WARN: Code duplicated, block: B:217:0x0370  */
    /* JADX WARN: Code duplicated, block: B:220:0x0378  */
    /* JADX WARN: Code duplicated, block: B:221:0x037b  */
    /* JADX WARN: Code duplicated, block: B:223:0x037e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0380  */
    /* JADX WARN: Code duplicated, block: B:226:0x0388  */
    /* JADX WARN: Code duplicated, block: B:229:0x0392  */
    /* JADX WARN: Code duplicated, block: B:231:0x039d  */
    /* JADX WARN: Code duplicated, block: B:233:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:238:0x03be  */
    /* JADX WARN: Code duplicated, block: B:241:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:242:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:245:0x03d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:248:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:251:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:252:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:256:0x03ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:258:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:261:0x0406  */
    /* JADX WARN: Code duplicated, block: B:263:0x040b  */
    /* JADX WARN: Code duplicated, block: B:266:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x0418  */
    /* JADX WARN: Code duplicated, block: B:269:0x041d  */
    /* JADX WARN: Code duplicated, block: B:272:0x0427  */
    /* JADX WARN: Code duplicated, block: B:273:0x042e  */
    /* JADX WARN: Code duplicated, block: B:277:0x0438 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x043a  */
    /* JADX WARN: Code duplicated, block: B:280:0x043f  */
    /* JADX WARN: Code duplicated, block: B:282:0x0448  */
    /* JADX WARN: Code duplicated, block: B:285:0x0452 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x0454  */
    /* JADX WARN: Code duplicated, block: B:288:0x0459  */
    /* JADX WARN: Code duplicated, block: B:291:0x0463  */
    /* JADX WARN: Code duplicated, block: B:292:0x0466  */
    /* JADX WARN: Code duplicated, block: B:296:0x046f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:297:0x0471  */
    /* JADX WARN: Code duplicated, block: B:299:0x0476  */
    /* JADX WARN: Code duplicated, block: B:302:0x0480  */
    /* JADX WARN: Code duplicated, block: B:303:0x0487  */
    /* JADX WARN: Code duplicated, block: B:307:0x0491 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x0493  */
    /* JADX WARN: Code duplicated, block: B:310:0x0498  */
    /* JADX WARN: Code duplicated, block: B:313:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:314:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:318:0x04ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:321:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:324:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:325:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:329:0x04cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:332:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:335:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:336:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:340:0x04ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:341:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:343:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:346:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:347:0x0501  */
    /* JADX WARN: Code duplicated, block: B:351:0x050a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:352:0x050c  */
    /* JADX WARN: Code duplicated, block: B:354:0x0511  */
    /* JADX WARN: Code duplicated, block: B:357:0x051b  */
    /* JADX WARN: Code duplicated, block: B:358:0x051e  */
    /* JADX WARN: Code duplicated, block: B:362:0x0527 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:363:0x0529  */
    /* JADX WARN: Code duplicated, block: B:365:0x052e  */
    /* JADX WARN: Code duplicated, block: B:368:0x0538  */
    /* JADX WARN: Code duplicated, block: B:369:0x053b  */
    /* JADX WARN: Code duplicated, block: B:373:0x0544 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x0546  */
    /* JADX WARN: Code duplicated, block: B:376:0x054b  */
    /* JADX WARN: Code duplicated, block: B:379:0x0555  */
    /* JADX WARN: Code duplicated, block: B:380:0x055c  */
    /* JADX WARN: Code duplicated, block: B:382:0x0560  */
    /* JADX WARN: Code duplicated, block: B:383:0x0563  */
    /* JADX WARN: Code duplicated, block: B:384:0x0566  */
    /* JADX WARN: Code duplicated, block: B:387:0x0571  */
    /* JADX WARN: Code duplicated, block: B:389:0x0575  */
    /* JADX WARN: Code duplicated, block: B:391:0x057a  */
    /* JADX WARN: Code duplicated, block: B:394:0x0584  */
    /* JADX WARN: Code duplicated, block: B:395:0x0587  */
    /* JADX WARN: Code duplicated, block: B:399:0x0592 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:400:0x0594  */
    /* JADX WARN: Code duplicated, block: B:402:0x0599  */
    /* JADX WARN: Code duplicated, block: B:405:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:407:0x05fa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r135v0, types: [androidx.databinding.z, in.swiggy.android.dish.databinding.l0] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r91v0, types: [java.util.HashMap] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:382:0x0560
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 2667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dish.databinding.l0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.U != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.U = 536870912L;
        }
        C();
    }
}
