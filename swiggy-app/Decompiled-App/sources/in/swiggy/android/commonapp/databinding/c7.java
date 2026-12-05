package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class c7 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z T;
    public static final SparseIntArray U;
    public final DLSLottieAnimationView A;
    public final androidx.compose.runtime.internal.b B;
    public final RecyclerView C;
    public final AppCompatImageView D;
    public final AppCompatImageView E;
    public final AppCompatImageView F;
    public final LinearLayout G;
    public final FrameLayout H;
    public final RecyclerView I;
    public final DlsTextView J;
    public final DlsTextView K;
    public final DlsTextView L;
    public in.swiggy.android.discovery.splitpage.s M;
    public final x6 N;
    public final y6 O;
    public b7 P;
    public b7 Q;
    public long R;
    public long S;
    public final ConstraintLayout w;
    public final ConstraintLayout x;
    public final View y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(19);
        T = zVar;
        zVar.Q(0, new String[]{"split_card_item_collection_shimmer_layout_ep_rb", "split_card_item_collection_shimmer_layout_ep_ymal"}, new int[]{17, 18}, new int[]{in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout_ep_rb, in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout_ep_ymal});
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_instamart_error_layout, 16);
    }

    public c7(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 19, T, U);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[4];
        View view2 = (View) objArrX[15];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[16]);
        RecyclerView recyclerView = (RecyclerView) objArrX[14];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[5];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[10];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[7];
        LinearLayout linearLayout = (LinearLayout) objArrX[8];
        FrameLayout frameLayout = (FrameLayout) objArrX[13];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[12];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[9];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[11];
        super(34, view, gVar);
        this.w = constraintLayout;
        this.x = constraintLayout2;
        this.y = view2;
        this.z = appCompatImageView;
        this.A = dLSLottieAnimationView;
        this.B = bVar;
        this.C = recyclerView;
        this.D = appCompatImageView2;
        this.E = appCompatImageView3;
        this.F = appCompatImageView4;
        this.G = linearLayout;
        this.H = frameLayout;
        this.I = recyclerView2;
        this.J = dlsTextView;
        this.K = dlsTextView2;
        this.L = dlsTextView3;
        this.R = -1L;
        this.S = -1L;
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        view2.setTag(null);
        appCompatImageView.setTag(null);
        dLSLottieAnimationView.setTag(null);
        bVar.f6555e = this;
        recyclerView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        appCompatImageView4.setTag(null);
        linearLayout.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        x6 x6Var = (x6) objArrX[17];
        this.N = x6Var;
        if (x6Var != null) {
            x6Var.f10148k = this;
        }
        y6 y6Var = (y6) objArrX[18];
        this.O = y6Var;
        if (y6Var != null) {
            y6Var.f10148k = this;
        }
        frameLayout.setTag(null);
        recyclerView2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                    this.R |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.R |= 8589934592L;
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
        this.N.J(lifecycleOwner);
        this.O.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.M = (in.swiggy.android.discovery.splitpage.s) obj;
        synchronized (this) {
            this.R |= 17179869184L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x0236  */
    /* JADX WARN: Code duplicated, block: B:141:0x023b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0244  */
    /* JADX WARN: Code duplicated, block: B:149:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0257  */
    /* JADX WARN: Code duplicated, block: B:152:0x025c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0265  */
    /* JADX WARN: Code duplicated, block: B:156:0x026c  */
    /* JADX WARN: Code duplicated, block: B:160:0x027a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x027c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0281  */
    /* JADX WARN: Code duplicated, block: B:166:0x028a  */
    /* JADX WARN: Code duplicated, block: B:167:0x028d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:170:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0298  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:180:0x02be  */
    /* JADX WARN: Code duplicated, block: B:183:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:186:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:187:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:190:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:197:0x0300  */
    /* JADX WARN: Code duplicated, block: B:200:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x0314  */
    /* JADX WARN: Code duplicated, block: B:203:0x0319  */
    /* JADX WARN: Code duplicated, block: B:205:0x0321  */
    /* JADX WARN: Code duplicated, block: B:208:0x032f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0331  */
    /* JADX WARN: Code duplicated, block: B:211:0x0336  */
    /* JADX WARN: Code duplicated, block: B:214:0x033f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0344  */
    /* JADX WARN: Code duplicated, block: B:219:0x0355 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:220:0x0357  */
    /* JADX WARN: Code duplicated, block: B:222:0x035c  */
    /* JADX WARN: Code duplicated, block: B:225:0x0365  */
    /* JADX WARN: Code duplicated, block: B:226:0x0368  */
    /* JADX WARN: Code duplicated, block: B:228:0x036b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x036d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0372  */
    /* JADX WARN: Code duplicated, block: B:234:0x0378  */
    /* JADX WARN: Code duplicated, block: B:235:0x037b  */
    /* JADX WARN: Code duplicated, block: B:239:0x038c  */
    /* JADX WARN: Code duplicated, block: B:241:0x0390  */
    /* JADX WARN: Code duplicated, block: B:243:0x0395  */
    /* JADX WARN: Code duplicated, block: B:246:0x039e  */
    /* JADX WARN: Code duplicated, block: B:247:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:254:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:257:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:258:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:262:0x03da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:265:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:268:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:269:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:273:0x03ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x0401  */
    /* JADX WARN: Code duplicated, block: B:276:0x0406  */
    /* JADX WARN: Code duplicated, block: B:278:0x040e  */
    /* JADX WARN: Code duplicated, block: B:281:0x041c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x041e  */
    /* JADX WARN: Code duplicated, block: B:284:0x0423  */
    /* JADX WARN: Code duplicated, block: B:287:0x042c  */
    /* JADX WARN: Code duplicated, block: B:289:0x0431  */
    /* JADX WARN: Code duplicated, block: B:292:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x0444  */
    /* JADX WARN: Code duplicated, block: B:295:0x0449  */
    /* JADX WARN: Code duplicated, block: B:298:0x0452  */
    /* JADX WARN: Code duplicated, block: B:299:0x0455  */
    /* JADX WARN: Code duplicated, block: B:301:0x0458 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:302:0x045a  */
    /* JADX WARN: Code duplicated, block: B:304:0x045f  */
    /* JADX WARN: Code duplicated, block: B:305:0x0462  */
    /* JADX WARN: Code duplicated, block: B:308:0x0472 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:309:0x0474  */
    /* JADX WARN: Code duplicated, block: B:311:0x0479  */
    /* JADX WARN: Code duplicated, block: B:314:0x0482  */
    /* JADX WARN: Code duplicated, block: B:315:0x0485  */
    /* JADX WARN: Code duplicated, block: B:317:0x0488 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x048a  */
    /* JADX WARN: Code duplicated, block: B:320:0x048f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0492  */
    /* JADX WARN: Code duplicated, block: B:324:0x049e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:325:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:327:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:330:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:331:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:335:0x04c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:336:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:338:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:341:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:342:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:344:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:345:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:348:0x04f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:350:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:352:0x04ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:353:0x0501  */
    /* JADX WARN: Code duplicated, block: B:355:0x0506  */
    /* JADX WARN: Code duplicated, block: B:357:0x050c  */
    /* JADX WARN: Code duplicated, block: B:360:0x051e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:361:0x0520  */
    /* JADX WARN: Code duplicated, block: B:363:0x0525  */
    /* JADX WARN: Code duplicated, block: B:366:0x052e  */
    /* JADX WARN: Code duplicated, block: B:367:0x0531  */
    /* JADX WARN: Code duplicated, block: B:371:0x0541 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:372:0x0543  */
    /* JADX WARN: Code duplicated, block: B:374:0x0548  */
    /* JADX WARN: Code duplicated, block: B:377:0x0551  */
    /* JADX WARN: Code duplicated, block: B:378:0x0554  */
    /* JADX WARN: Code duplicated, block: B:380:0x0557 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x0559  */
    /* JADX WARN: Code duplicated, block: B:383:0x0561  */
    /* JADX WARN: Code duplicated, block: B:384:0x0567  */
    /* JADX WARN: Code duplicated, block: B:387:0x0575 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:388:0x0577  */
    /* JADX WARN: Code duplicated, block: B:389:0x057a  */
    /* JADX WARN: Code duplicated, block: B:392:0x0582  */
    /* JADX WARN: Code duplicated, block: B:393:0x0589  */
    /* JADX WARN: Code duplicated, block: B:396:0x0595 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x0597  */
    /* JADX WARN: Code duplicated, block: B:399:0x059c  */
    /* JADX WARN: Code duplicated, block: B:402:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:403:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:406:0x05b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:407:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:409:0x05be  */
    /* JADX WARN: Code duplicated, block: B:412:0x05cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:415:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:418:0x05e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:422:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:425:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:427:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:429:0x0604  */
    /* JADX WARN: Code duplicated, block: B:432:0x060d  */
    /* JADX WARN: Code duplicated, block: B:434:0x0660  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:360:0x051e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 3324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.commonapp.databinding.c7.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            if (this.R == 0 && this.S == 0) {
                return this.N.p() || this.O.p();
            }
            return true;
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.R = 34359738368L;
            this.S = 0L;
        }
        this.N.t();
        this.O.t();
        C();
    }
}
