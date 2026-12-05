package in.swiggy.android.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 extends androidx.databinding.z {
    public static final SparseIntArray A0;
    public static final androidx.work.impl.model.z p0;
    public final ImageView A;
    public final ConstraintLayout B;
    public final ConstraintLayout C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final ImageView G;
    public final DlsTextView H;
    public final ImageView I;
    public final RecyclerView J;
    public final ImageView K;
    public final DlsTextView L;
    public final View M;
    public final DlsTextView N;
    public final RecyclerView O;
    public final DlsTextView P;
    public in.swiggy.android.irctc.header.b Q;
    public final FrameLayout R;
    public final ShimmerFrameLayout S;
    public final CardView T;
    public final ShimmerFrameLayout U;
    public final ShimmerFrameLayout V;
    public final LinearLayout W;
    public final View X;
    public final View Y;
    public in.swiggy.android.dash.databinding.h1 Z;
    public long c0;
    public final ImageView w;
    public final RecyclerView x;
    public final View y;
    public final t0 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(33);
        p0 = zVar;
        zVar.Q(26, new String[]{"irctc_layout_search_bar_item"}, new int[]{28}, new int[]{in.swiggy.android.t.irctc_layout_search_bar_item});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A0 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.cta_barrier, 29);
        sparseIntArray.put(in.swiggy.android.s.irctc_details_card, 30);
        sparseIntArray.put(in.swiggy.android.s.irctc_details_layout, 31);
        sparseIntArray.put(in.swiggy.android.s.dotted_line, 32);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(androidx.databinding.g gVar, View view) {
        super(18, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 33, p0, A0);
        ImageView imageView = (ImageView) objArrX[18];
        RecyclerView recyclerView = (RecyclerView) objArrX[24];
        View view2 = (View) objArrX[32];
        t0 t0Var = (t0) objArrX[28];
        ImageView imageView2 = (ImageView) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[17];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[20];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[19];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[23];
        ImageView imageView3 = (ImageView) objArrX[22];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[21];
        ImageView imageView4 = (ImageView) objArrX[3];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[15];
        ImageView imageView5 = (ImageView) objArrX[16];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[5];
        View view3 = (View) objArrX[14];
        DlsTextView dlsTextView6 = (DlsTextView) objArrX[13];
        RecyclerView recyclerView3 = (RecyclerView) objArrX[12];
        DlsTextView dlsTextView7 = (DlsTextView) objArrX[4];
        this.w = imageView;
        this.x = recyclerView;
        this.y = view2;
        this.z = t0Var;
        this.A = imageView2;
        this.B = constraintLayout;
        this.C = constraintLayout2;
        this.D = dlsTextView;
        this.E = dlsTextView2;
        this.F = dlsTextView3;
        this.G = imageView3;
        this.H = dlsTextView4;
        this.I = imageView4;
        this.J = recyclerView2;
        this.K = imageView5;
        this.L = dlsTextView5;
        this.M = view3;
        this.N = dlsTextView6;
        this.O = recyclerView3;
        this.P = dlsTextView7;
        this.c0 = -1L;
        imageView.setTag(null);
        recyclerView.setTag(null);
        if (t0Var != null) {
            t0Var.f10148k = this;
        }
        imageView2.setTag(null);
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrX[10];
        this.R = frameLayout;
        frameLayout.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[11];
        this.S = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        CardView cardView = (CardView) objArrX[25];
        this.T = cardView;
        cardView.setTag(null);
        ((FrameLayout) objArrX[26]).setTag(null);
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[27];
        this.U = shimmerFrameLayout2;
        shimmerFrameLayout2.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout3 = (ShimmerFrameLayout) objArrX[6];
        this.V = shimmerFrameLayout3;
        shimmerFrameLayout3.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrX[7];
        this.W = linearLayout;
        linearLayout.setTag(null);
        View view4 = (View) objArrX[8];
        this.X = view4;
        view4.setTag(null);
        View view5 = (View) objArrX[9];
        this.Y = view5;
        view5.setTag(null);
        dlsTextView3.setTag(null);
        imageView3.setTag(null);
        dlsTextView4.setTag(null);
        imageView4.setTag(null);
        recyclerView2.setTag(null);
        imageView5.setTag(null);
        dlsTextView5.setTag(null);
        view3.setTag(null);
        dlsTextView6.setTag(null);
        recyclerView3.setTag(null);
        dlsTextView7.setTag(null);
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
                    this.c0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.c0 |= 131072;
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
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.Q = (in.swiggy.android.irctc.header.b) obj;
        synchronized (this) {
            this.c0 |= 262144;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0198  */
    /* JADX WARN: Code duplicated, block: B:103:0x019f  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:122:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:132:0x0207  */
    /* JADX WARN: Code duplicated, block: B:133:0x020e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0219  */
    /* JADX WARN: Code duplicated, block: B:139:0x021e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0227  */
    /* JADX WARN: Code duplicated, block: B:143:0x022a  */
    /* JADX WARN: Code duplicated, block: B:145:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x022f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0238  */
    /* JADX WARN: Code duplicated, block: B:149:0x023e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0248  */
    /* JADX WARN: Code duplicated, block: B:154:0x024c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0255  */
    /* JADX WARN: Code duplicated, block: B:159:0x025e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0261  */
    /* JADX WARN: Code duplicated, block: B:163:0x0268 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x026a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0270  */
    /* JADX WARN: Code duplicated, block: B:169:0x027a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x027c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0284  */
    /* JADX WARN: Code duplicated, block: B:175:0x0290 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0292  */
    /* JADX WARN: Code duplicated, block: B:178:0x029a  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:192:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:201:0x02db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:207:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:211:0x0301  */
    /* JADX WARN: Code duplicated, block: B:212:0x0303  */
    /* JADX WARN: Code duplicated, block: B:215:0x030b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0311  */
    /* JADX WARN: Code duplicated, block: B:219:0x031e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x032b  */
    /* JADX WARN: Code duplicated, block: B:223:0x0338  */
    /* JADX WARN: Code duplicated, block: B:225:0x0346  */
    /* JADX WARN: Code duplicated, block: B:226:0x0349  */
    /* JADX WARN: Code duplicated, block: B:228:0x0357  */
    /* JADX WARN: Code duplicated, block: B:229:0x0366  */
    /* JADX WARN: Code duplicated, block: B:22:0x009a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0380 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x0382  */
    /* JADX WARN: Code duplicated, block: B:234:0x0385  */
    /* JADX WARN: Code duplicated, block: B:237:0x038d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0390  */
    /* JADX WARN: Code duplicated, block: B:23:0x009d  */
    /* JADX WARN: Code duplicated, block: B:240:0x0393 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x0395  */
    /* JADX WARN: Code duplicated, block: B:243:0x039d  */
    /* JADX WARN: Code duplicated, block: B:244:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:246:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:247:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:249:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:250:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:252:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:255:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:257:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:258:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:261:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:262:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:266:0x03e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:269:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:272:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:273:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:277:0x0401 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x0403  */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:280:0x0408  */
    /* JADX WARN: Code duplicated, block: B:283:0x0411  */
    /* JADX WARN: Code duplicated, block: B:285:0x0459  */
    /* JADX WARN: Code duplicated, block: B:306:0x052c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x052e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0534  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:312:0x053e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:313:0x0540  */
    /* JADX WARN: Code duplicated, block: B:314:0x0543  */
    /* JADX WARN: Code duplicated, block: B:315:0x0546  */
    /* JADX WARN: Code duplicated, block: B:318:0x054e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x0550  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:320:0x0553  */
    /* JADX WARN: Code duplicated, block: B:321:0x0556  */
    /* JADX WARN: Code duplicated, block: B:323:0x055b  */
    /* JADX WARN: Code duplicated, block: B:326:0x0564 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0567  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:330:0x056a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x056c  */
    /* JADX WARN: Code duplicated, block: B:333:0x0572  */
    /* JADX WARN: Code duplicated, block: B:336:0x0579  */
    /* JADX WARN: Code duplicated, block: B:337:0x057c A[PHI: r16
  0x057c: PHI (r16v3 long) = (r16v2 long), (r16v8 long) binds: [B:325:0x0562, B:334:0x0576] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:340:0x0583 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:342:0x0586  */
    /* JADX WARN: Code duplicated, block: B:344:0x0589 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:345:0x058b  */
    /* JADX WARN: Code duplicated, block: B:347:0x0593  */
    /* JADX WARN: Code duplicated, block: B:349:0x059b  */
    /* JADX WARN: Code duplicated, block: B:350:0x059e  */
    /* JADX WARN: Code duplicated, block: B:352:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:355:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:357:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:358:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:359:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:362:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:364:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:365:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:366:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:369:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:371:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:372:0x060b  */
    /* JADX WARN: Code duplicated, block: B:373:0x0618  */
    /* JADX WARN: Code duplicated, block: B:376:0x0622  */
    /* JADX WARN: Code duplicated, block: B:378:0x0626  */
    /* JADX WARN: Code duplicated, block: B:379:0x0633  */
    /* JADX WARN: Code duplicated, block: B:380:0x0640  */
    /* JADX WARN: Code duplicated, block: B:383:0x064a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:384:0x064c  */
    /* JADX WARN: Code duplicated, block: B:387:0x0651  */
    /* JADX WARN: Code duplicated, block: B:389:0x065a  */
    /* JADX WARN: Code duplicated, block: B:392:0x0665  */
    /* JADX WARN: Code duplicated, block: B:393:0x069f  */
    /* JADX WARN: Code duplicated, block: B:396:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:399:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:401:0x070f  */
    /* JADX WARN: Code duplicated, block: B:403:0x0719  */
    /* JADX WARN: Code duplicated, block: B:404:0x071b  */
    /* JADX WARN: Code duplicated, block: B:406:0x071e  */
    /* JADX WARN: Code duplicated, block: B:407:0x0723  */
    /* JADX WARN: Code duplicated, block: B:408:0x0728  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:411:0x073d  */
    /* JADX WARN: Code duplicated, block: B:414:0x0754  */
    /* JADX WARN: Code duplicated, block: B:418:0x0771  */
    /* JADX WARN: Code duplicated, block: B:421:0x077c  */
    /* JADX WARN: Code duplicated, block: B:424:0x0795  */
    /* JADX WARN: Code duplicated, block: B:427:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:430:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:432:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:435:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:438:0x07f6  */
    /* JADX WARN: Code duplicated, block: B:441:0x0803  */
    /* JADX WARN: Code duplicated, block: B:444:0x0814  */
    /* JADX WARN: Code duplicated, block: B:447:0x0821  */
    /* JADX WARN: Code duplicated, block: B:450:0x083a  */
    /* JADX WARN: Code duplicated, block: B:453:0x0847  */
    /* JADX WARN: Code duplicated, block: B:456:0x0854  */
    /* JADX WARN: Code duplicated, block: B:459:0x0861  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0103  */
    /* JADX WARN: Code duplicated, block: B:62:0x0109  */
    /* JADX WARN: Code duplicated, block: B:65:0x0111  */
    /* JADX WARN: Code duplicated, block: B:66:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x0145  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157  */
    /* JADX WARN: Code duplicated, block: B:80:0x015b  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0165  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0177  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0184  */
    /* JADX WARN: Code duplicated, block: B:96:0x018b  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        float dimension;
        float f2;
        float f3;
        float f4;
        long j7;
        in.swiggy.android.dls.span.e eVar;
        in.swiggy.android.dash.databinding.h1 h1Var;
        in.swiggy.android.pageconfigs.d dVar;
        String str;
        int i2;
        int i3;
        ArrayList arrayList;
        in.swiggy.android.dash.timeline.list.viewModel.l lVar;
        int i4;
        in.swiggy.android.discovery.viewmodels.n nVarA;
        int i5;
        ArrayList arrayList2;
        String str2;
        int i6;
        String str3;
        String str4;
        String str5;
        String str6;
        Drawable drawable;
        String str7;
        boolean z;
        boolean z2;
        String str8;
        List list;
        boolean z3;
        boolean zIsEmpty;
        String str9;
        int i7;
        int i8;
        int i9;
        HashMap map;
        HashMap map2;
        String str10;
        int i10;
        boolean z4;
        long j8;
        boolean z5;
        long j9;
        int i11;
        long j10;
        int i12;
        float dimension2;
        float dimension3;
        float dimension4;
        float dimension5;
        long j11;
        float f5;
        ConstraintLayout constraintLayout;
        int iB;
        ShimmerFrameLayout shimmerFrameLayout;
        ShimmerFrameLayout shimmerFrameLayout2;
        int height;
        Integer numValueOf;
        Integer num;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i13;
        long j12;
        long j13;
        long j14;
        int i14;
        String str11;
        long j15;
        String str12;
        long j16;
        long j17;
        long j18;
        String str13;
        long j19;
        long j20;
        int i15;
        long j21;
        long j22;
        int i16;
        String str14;
        String str15;
        String str16;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean;
        boolean z6;
        long j23;
        int i17;
        int i18;
        long j24;
        long j25;
        ObservableBoolean observableBoolean2;
        List list2;
        boolean z7;
        FrameLayout frameLayout;
        Resources resources;
        int i19;
        float dimension6;
        DlsTextView dlsTextView;
        Resources resources2;
        int i20;
        View view;
        float dimension7;
        int i21;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        ObservableBoolean observableBoolean3;
        boolean z8;
        ObservableField observableField3;
        ObservableBoolean observableBoolean4;
        long j31;
        float dimension8;
        long j32;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        ObservableField observableField7;
        ObservableField observableField8;
        ObservableInt observableInt2;
        ObservableField observableField9;
        ObservableField observableField10;
        synchronized (this) {
            j2 = this.c0;
            this.c0 = 0L;
        }
        in.swiggy.android.irctc.header.b bVar = this.Q;
        if ((1040383 & j2) != 0) {
            if ((j2 & 851968) != 0) {
                if (bVar != null) {
                    drawable = (Drawable) bVar.q.getF87262a();
                    observableField10 = bVar.z;
                } else {
                    drawable = null;
                    observableField10 = null;
                }
                j3 = 819200;
                R(16, observableField10);
                str7 = observableField10 != null ? (String) observableField10.e() : null;
                if ((j2 & 786433) == 0) {
                    str3 = null;
                } else {
                    if (bVar != null) {
                        observableField9 = bVar.J;
                    } else {
                        observableField9 = null;
                    }
                    R(0, observableField9);
                    if (observableField9 != null) {
                        str3 = (String) observableField9.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & 786434) == 0) {
                    i14 = 0;
                } else {
                    if (bVar != null) {
                        observableInt2 = bVar.R;
                    } else {
                        observableInt2 = null;
                    }
                    R(1, observableInt2);
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                }
                if ((j2 & 786440) != 0) {
                    if (bVar != null) {
                        observableField8 = bVar.L;
                    } else {
                        observableField8 = null;
                    }
                    j4 = 802816;
                    R(3, observableField8);
                    str5 = observableField8 != null ? (String) observableField8.e() : null;
                    if ((j2 & 786448) == 0) {
                        str11 = null;
                    } else {
                        if (bVar != null) {
                            observableField7 = bVar.H;
                        } else {
                            observableField7 = null;
                        }
                        R(4, observableField7);
                        if (observableField7 != null) {
                            str11 = (String) observableField7.e();
                        } else {
                            str11 = null;
                        }
                    }
                    if ((j2 & 786464) != 0) {
                        if (bVar != null) {
                            observableField6 = bVar.y;
                        } else {
                            observableField6 = null;
                        }
                        j5 = 790528;
                        R(5, observableField6);
                        str6 = observableField6 != null ? (String) observableField6.e() : null;
                        if ((j2 & 786432) != 0 || bVar == null) {
                            j6 = 72128237660012544L;
                            arrayList = null;
                            lVar = null;
                            eVar = null;
                            arrayList2 = null;
                            h1Var = null;
                            nVarA = null;
                        } else {
                            eVar = bVar.t;
                            j6 = 72128237660012544L;
                            h1Var = this.Z;
                            if (h1Var == null) {
                                h1Var = new in.swiggy.android.dash.databinding.h1(11);
                                this.Z = h1Var;
                            }
                            h1Var.b = bVar;
                            arrayList = bVar.O;
                            nVarA = bVar.a();
                            arrayList2 = bVar.B;
                            lVar = bVar.S;
                        }
                        if ((j2 & 786496) != 0) {
                            j15 = j2;
                            if (bVar != null) {
                                observableField5 = bVar.K;
                            } else {
                                observableField5 = null;
                            }
                            R(6, observableField5);
                            str12 = observableField5 != null ? (String) observableField5.e() : null;
                            if ((j15 & 786560) != 0) {
                                if (bVar != null) {
                                    observableField4 = bVar.f55302m;
                                } else {
                                    observableField4 = null;
                                }
                                str = str12;
                                R(7, observableField4);
                                in.swiggy.android.pageconfigs.d dVar2 = observableField4 != null ? (in.swiggy.android.pageconfigs.d) observableField4.e() : null;
                                j16 = j15 & 786688;
                                dVar = dVar2;
                                if (j16 != 0) {
                                    if (bVar != null) {
                                        observableBoolean4 = bVar.M;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(8, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z = observableBoolean4.b;
                                    } else {
                                        z = false;
                                    }
                                    if (j16 != 0) {
                                        if (z) {
                                            j32 = 2251945850961920L;
                                        } else {
                                            j32 = 1125972925480960L;
                                        }
                                        j31 = j15 | j32;
                                    } else {
                                        j31 = j15;
                                    }
                                    if (z) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (z) {
                                        i5 = 0;
                                    } else {
                                        i5 = 8;
                                    }
                                    if (z) {
                                        dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                                    } else {
                                        dimension8 = 0.0f;
                                    }
                                    long j33 = j31;
                                    f3 = dimension8;
                                    j17 = j33;
                                } else {
                                    f3 = 0.0f;
                                    j17 = j15;
                                    i4 = 0;
                                    i5 = 0;
                                    z = false;
                                }
                                j18 = j17;
                                if ((j17 & 786944) == 0) {
                                    str13 = null;
                                } else {
                                    if (bVar != null) {
                                        observableField3 = bVar.x;
                                    } else {
                                        observableField3 = null;
                                    }
                                    R(9, observableField3);
                                    if (observableField3 != null) {
                                        str13 = (String) observableField3.e();
                                    } else {
                                        str13 = null;
                                    }
                                }
                                j19 = j18 & 787460;
                                str8 = str13;
                                if (j19 != 0) {
                                    if (bVar != null) {
                                        observableBoolean3 = bVar.D;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    R(10, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                        z8 = observableBoolean3.b;
                                    } else {
                                        z8 = false;
                                    }
                                    if (j19 != 0) {
                                        if (z8) {
                                            j18 |= 536870912;
                                        } else {
                                            j18 |= 268435456;
                                        }
                                    }
                                    long j34 = j18;
                                    z2 = z8;
                                    j20 = j34;
                                } else {
                                    j20 = j18;
                                    z2 = false;
                                }
                                if ((j20 & 788480) != 0) {
                                    j25 = j20;
                                    if (bVar != null) {
                                        observableBoolean2 = bVar.I;
                                        list2 = bVar.N;
                                    } else {
                                        observableBoolean2 = null;
                                        list2 = null;
                                    }
                                    R(11, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z7 = observableBoolean2.b;
                                    } else {
                                        z7 = false;
                                    }
                                    if ((j25 & 562949953421312L) != 0) {
                                        if (z7) {
                                            j30 = 33554432;
                                        } else {
                                            j30 = 16777216;
                                        }
                                        j25 |= j30;
                                    }
                                    if ((j25 & 281474976710656L) != 0) {
                                        if (z7) {
                                            j29 = 2199023255552L;
                                        } else {
                                            j29 = FileUtils.ONE_TB;
                                        }
                                        j25 |= j29;
                                    }
                                    if ((j25 & 788480) != 0) {
                                        if (z7) {
                                            j28 = 36037593111986176L;
                                        } else {
                                            j28 = 18018796555993088L;
                                        }
                                        j25 |= j28;
                                    }
                                    if ((j25 & 34359738368L) != 0) {
                                        if (z7) {
                                            j27 = 9007199254740992L;
                                        } else {
                                            j27 = 4503599627370496L;
                                        }
                                        j25 |= j27;
                                    }
                                    if ((j25 & 17179869184L) != 0) {
                                        if (z7) {
                                            j26 = 576460752303423488L;
                                        } else {
                                            j26 = 288230376151711744L;
                                        }
                                        j25 |= j26;
                                    }
                                    if (list2 != null) {
                                        zIsEmpty = list2.isEmpty();
                                    } else {
                                        zIsEmpty = false;
                                    }
                                    if ((j25 & 788480) != 0) {
                                        if (zIsEmpty) {
                                            j25 |= 562984313159680L;
                                        } else {
                                            j25 |= 281492156579840L;
                                        }
                                    }
                                    if ((j25 & 786432) != 0) {
                                        if (zIsEmpty) {
                                            j25 |= 144256475320025088L;
                                        } else {
                                            j25 |= j6;
                                        }
                                    }
                                    z3 = z7;
                                    frameLayout = this.R;
                                    if (z3) {
                                        resources = frameLayout.getResources();
                                        i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                                    } else {
                                        resources = frameLayout.getResources();
                                        i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                                    }
                                    dimension6 = resources.getDimension(i19);
                                    if (z3) {
                                        i9 = 0;
                                    } else {
                                        i9 = 8;
                                    }
                                    if ((j25 & 786432) != 0) {
                                        f4 = dimension6;
                                        dlsTextView = this.N;
                                        if (zIsEmpty != 0) {
                                            resources2 = dlsTextView.getResources();
                                            i20 = in.swiggy.android.q.dimen_0dp;
                                        } else {
                                            resources2 = dlsTextView.getResources();
                                            i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                        }
                                        dimension = resources2.getDimension(i20);
                                        view = this.Y;
                                        if (zIsEmpty != 0) {
                                            dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                        } else {
                                            dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                        }
                                        if (zIsEmpty != 0) {
                                            i21 = 8;
                                        } else {
                                            i21 = 0;
                                        }
                                        List list3 = list2;
                                        f2 = dimension7;
                                        long j35 = j25;
                                        i15 = i21;
                                        list = list3;
                                        j20 = j35;
                                    } else {
                                        f4 = dimension6;
                                        i9 = i9;
                                        dimension = 0.0f;
                                        j20 = j25;
                                        i15 = 0;
                                        list = list2;
                                        f2 = 0.0f;
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f4 = 0.0f;
                                    dimension = 0.0f;
                                    i15 = 0;
                                    list = null;
                                    z3 = false;
                                    zIsEmpty = false;
                                    i9 = 0;
                                }
                                j21 = j20 & j5;
                                j22 = j20;
                                if (j21 != 0) {
                                    if (bVar != null) {
                                        observableBoolean = bVar.F;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    R(12, observableBoolean);
                                    if (observableBoolean != null) {
                                        z6 = observableBoolean.b;
                                    } else {
                                        z6 = false;
                                    }
                                    if (j21 != 0) {
                                        if (z6) {
                                            j24 = 2149580800L;
                                        } else {
                                            j24 = 1074790400;
                                        }
                                        j23 = j22 | j24;
                                    } else {
                                        j23 = j22;
                                    }
                                    if (z6) {
                                        i17 = 8;
                                    } else {
                                        i17 = 0;
                                    }
                                    if (z6) {
                                        i18 = 0;
                                    } else {
                                        i18 = 8;
                                    }
                                    long j36 = j23;
                                    i16 = i18;
                                    i2 = i17;
                                    j20 = j36;
                                } else {
                                    i16 = 0;
                                    i2 = 0;
                                }
                                if ((j20 & j4) != 0) {
                                    j7 = j20;
                                    if (bVar != null) {
                                        observableField2 = bVar.G;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(14, observableField2);
                                    str14 = observableField2 != null ? (String) observableField2.e() : null;
                                    if ((j7 & j3) != 0) {
                                        if (bVar != null) {
                                            observableField = bVar.s;
                                        } else {
                                            observableField = null;
                                        }
                                        str2 = str14;
                                        R(15, observableField);
                                        str15 = observableField != null ? (String) observableField.e() : null;
                                        if ((j7 & 917504) != 0) {
                                            if (bVar != null) {
                                                observableInt = bVar.T;
                                            } else {
                                                observableInt = null;
                                            }
                                            str16 = str15;
                                            R(17, observableInt);
                                            if (observableInt != null) {
                                                i6 = i14;
                                                str4 = str11;
                                                i3 = i15;
                                                i7 = observableInt.b;
                                            }
                                            i8 = i16;
                                            str9 = str16;
                                        } else {
                                            str16 = str15;
                                        }
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = 0;
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str2 = str14;
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    j7 = j20;
                                }
                                if ((j7 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str14;
                                    R(15, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str2 = str14;
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str = str12;
                            }
                            j16 = j15 & 786688;
                            dVar = dVar2;
                            if (j16 != 0) {
                                if (bVar != null) {
                                    observableBoolean4 = bVar.M;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(8, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z = observableBoolean4.b;
                                } else {
                                    z = false;
                                }
                                if (j16 != 0) {
                                    if (z) {
                                        j32 = 2251945850961920L;
                                    } else {
                                        j32 = 1125972925480960L;
                                    }
                                    j31 = j15 | j32;
                                } else {
                                    j31 = j15;
                                }
                                if (z) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                if (z) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                if (z) {
                                    dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                                } else {
                                    dimension8 = 0.0f;
                                }
                                long j37 = j31;
                                f3 = dimension8;
                                j17 = j37;
                            } else {
                                f3 = 0.0f;
                                j17 = j15;
                                i4 = 0;
                                i5 = 0;
                                z = false;
                            }
                            j18 = j17;
                            if ((j17 & 786944) == 0) {
                                str13 = null;
                            } else {
                                if (bVar != null) {
                                    observableField3 = bVar.x;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str13 = (String) observableField3.e();
                                } else {
                                    str13 = null;
                                }
                            }
                            j19 = j18 & 787460;
                            str8 = str13;
                            if (j19 != 0) {
                                if (bVar != null) {
                                    observableBoolean3 = bVar.D;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z8 = observableBoolean3.b;
                                } else {
                                    z8 = false;
                                }
                                if (j19 != 0) {
                                    if (z8) {
                                        j18 |= 536870912;
                                    } else {
                                        j18 |= 268435456;
                                    }
                                }
                                long j38 = j18;
                                z2 = z8;
                                j20 = j38;
                            } else {
                                j20 = j18;
                                z2 = false;
                            }
                            if ((j20 & 788480) != 0) {
                                j25 = j20;
                                if (bVar != null) {
                                    observableBoolean2 = bVar.I;
                                    list2 = bVar.N;
                                } else {
                                    observableBoolean2 = null;
                                    list2 = null;
                                }
                                R(11, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z7 = observableBoolean2.b;
                                } else {
                                    z7 = false;
                                }
                                if ((j25 & 562949953421312L) != 0) {
                                    if (z7) {
                                        j30 = 33554432;
                                    } else {
                                        j30 = 16777216;
                                    }
                                    j25 |= j30;
                                }
                                if ((j25 & 281474976710656L) != 0) {
                                    if (z7) {
                                        j29 = 2199023255552L;
                                    } else {
                                        j29 = FileUtils.ONE_TB;
                                    }
                                    j25 |= j29;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (z7) {
                                        j28 = 36037593111986176L;
                                    } else {
                                        j28 = 18018796555993088L;
                                    }
                                    j25 |= j28;
                                }
                                if ((j25 & 34359738368L) != 0) {
                                    if (z7) {
                                        j27 = 9007199254740992L;
                                    } else {
                                        j27 = 4503599627370496L;
                                    }
                                    j25 |= j27;
                                }
                                if ((j25 & 17179869184L) != 0) {
                                    if (z7) {
                                        j26 = 576460752303423488L;
                                    } else {
                                        j26 = 288230376151711744L;
                                    }
                                    j25 |= j26;
                                }
                                if (list2 != null) {
                                    zIsEmpty = list2.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 562984313159680L;
                                    } else {
                                        j25 |= 281492156579840L;
                                    }
                                }
                                if ((j25 & 786432) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 144256475320025088L;
                                    } else {
                                        j25 |= j6;
                                    }
                                }
                                z3 = z7;
                                frameLayout = this.R;
                                if (z3) {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension6 = resources.getDimension(i19);
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = 8;
                                }
                                if ((j25 & 786432) != 0) {
                                    f4 = dimension6;
                                    dlsTextView = this.N;
                                    if (zIsEmpty != 0) {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.q.dimen_0dp;
                                    } else {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                    }
                                    dimension = resources2.getDimension(i20);
                                    view = this.Y;
                                    if (zIsEmpty != 0) {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                    } else {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                    }
                                    if (zIsEmpty != 0) {
                                        i21 = 8;
                                    } else {
                                        i21 = 0;
                                    }
                                    List list4 = list2;
                                    f2 = dimension7;
                                    long j39 = j25;
                                    i15 = i21;
                                    list = list4;
                                    j20 = j39;
                                } else {
                                    f4 = dimension6;
                                    i9 = i9;
                                    dimension = 0.0f;
                                    j20 = j25;
                                    i15 = 0;
                                    list = list2;
                                    f2 = 0.0f;
                                }
                            } else {
                                f2 = 0.0f;
                                f4 = 0.0f;
                                dimension = 0.0f;
                                i15 = 0;
                                list = null;
                                z3 = false;
                                zIsEmpty = false;
                                i9 = 0;
                            }
                            j21 = j20 & j5;
                            j22 = j20;
                            if (j21 != 0) {
                                if (bVar != null) {
                                    observableBoolean = bVar.F;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j21 != 0) {
                                    if (z6) {
                                        j24 = 2149580800L;
                                    } else {
                                        j24 = 1074790400;
                                    }
                                    j23 = j22 | j24;
                                } else {
                                    j23 = j22;
                                }
                                if (z6) {
                                    i17 = 8;
                                } else {
                                    i17 = 0;
                                }
                                if (z6) {
                                    i18 = 0;
                                } else {
                                    i18 = 8;
                                }
                                long j310 = j23;
                                i16 = i18;
                                i2 = i17;
                                j20 = j310;
                            } else {
                                i16 = 0;
                                i2 = 0;
                            }
                            if ((j20 & j4) != 0) {
                                j7 = j20;
                                if (bVar != null) {
                                    observableField2 = bVar.G;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j7 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str14;
                                    R(15, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str2 = str14;
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                j7 = j20;
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j15 = j2;
                        }
                        if ((j15 & 786560) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.f55302m;
                            } else {
                                observableField4 = null;
                            }
                            str = str12;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            j16 = j15 & 786688;
                            dVar = dVar2;
                            if (j16 != 0) {
                                if (bVar != null) {
                                    observableBoolean4 = bVar.M;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(8, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z = observableBoolean4.b;
                                } else {
                                    z = false;
                                }
                                if (j16 != 0) {
                                    if (z) {
                                        j32 = 2251945850961920L;
                                    } else {
                                        j32 = 1125972925480960L;
                                    }
                                    j31 = j15 | j32;
                                } else {
                                    j31 = j15;
                                }
                                if (z) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                if (z) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                if (z) {
                                    dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                                } else {
                                    dimension8 = 0.0f;
                                }
                                long j311 = j31;
                                f3 = dimension8;
                                j17 = j311;
                            } else {
                                f3 = 0.0f;
                                j17 = j15;
                                i4 = 0;
                                i5 = 0;
                                z = false;
                            }
                            j18 = j17;
                            if ((j17 & 786944) == 0) {
                                str13 = null;
                            } else {
                                if (bVar != null) {
                                    observableField3 = bVar.x;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str13 = (String) observableField3.e();
                                } else {
                                    str13 = null;
                                }
                            }
                            j19 = j18 & 787460;
                            str8 = str13;
                            if (j19 != 0) {
                                if (bVar != null) {
                                    observableBoolean3 = bVar.D;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z8 = observableBoolean3.b;
                                } else {
                                    z8 = false;
                                }
                                if (j19 != 0) {
                                    if (z8) {
                                        j18 |= 536870912;
                                    } else {
                                        j18 |= 268435456;
                                    }
                                }
                                long j312 = j18;
                                z2 = z8;
                                j20 = j312;
                            } else {
                                j20 = j18;
                                z2 = false;
                            }
                            if ((j20 & 788480) != 0) {
                                j25 = j20;
                                if (bVar != null) {
                                    observableBoolean2 = bVar.I;
                                    list2 = bVar.N;
                                } else {
                                    observableBoolean2 = null;
                                    list2 = null;
                                }
                                R(11, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z7 = observableBoolean2.b;
                                } else {
                                    z7 = false;
                                }
                                if ((j25 & 562949953421312L) != 0) {
                                    if (z7) {
                                        j30 = 33554432;
                                    } else {
                                        j30 = 16777216;
                                    }
                                    j25 |= j30;
                                }
                                if ((j25 & 281474976710656L) != 0) {
                                    if (z7) {
                                        j29 = 2199023255552L;
                                    } else {
                                        j29 = FileUtils.ONE_TB;
                                    }
                                    j25 |= j29;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (z7) {
                                        j28 = 36037593111986176L;
                                    } else {
                                        j28 = 18018796555993088L;
                                    }
                                    j25 |= j28;
                                }
                                if ((j25 & 34359738368L) != 0) {
                                    if (z7) {
                                        j27 = 9007199254740992L;
                                    } else {
                                        j27 = 4503599627370496L;
                                    }
                                    j25 |= j27;
                                }
                                if ((j25 & 17179869184L) != 0) {
                                    if (z7) {
                                        j26 = 576460752303423488L;
                                    } else {
                                        j26 = 288230376151711744L;
                                    }
                                    j25 |= j26;
                                }
                                if (list2 != null) {
                                    zIsEmpty = list2.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 562984313159680L;
                                    } else {
                                        j25 |= 281492156579840L;
                                    }
                                }
                                if ((j25 & 786432) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 144256475320025088L;
                                    } else {
                                        j25 |= j6;
                                    }
                                }
                                z3 = z7;
                                frameLayout = this.R;
                                if (z3) {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension6 = resources.getDimension(i19);
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = 8;
                                }
                                if ((j25 & 786432) != 0) {
                                    f4 = dimension6;
                                    dlsTextView = this.N;
                                    if (zIsEmpty != 0) {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.q.dimen_0dp;
                                    } else {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                    }
                                    dimension = resources2.getDimension(i20);
                                    view = this.Y;
                                    if (zIsEmpty != 0) {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                    } else {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                    }
                                    if (zIsEmpty != 0) {
                                        i21 = 8;
                                    } else {
                                        i21 = 0;
                                    }
                                    List list5 = list2;
                                    f2 = dimension7;
                                    long j313 = j25;
                                    i15 = i21;
                                    list = list5;
                                    j20 = j313;
                                } else {
                                    f4 = dimension6;
                                    i9 = i9;
                                    dimension = 0.0f;
                                    j20 = j25;
                                    i15 = 0;
                                    list = list2;
                                    f2 = 0.0f;
                                }
                            } else {
                                f2 = 0.0f;
                                f4 = 0.0f;
                                dimension = 0.0f;
                                i15 = 0;
                                list = null;
                                z3 = false;
                                zIsEmpty = false;
                                i9 = 0;
                            }
                            j21 = j20 & j5;
                            j22 = j20;
                            if (j21 != 0) {
                                if (bVar != null) {
                                    observableBoolean = bVar.F;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j21 != 0) {
                                    if (z6) {
                                        j24 = 2149580800L;
                                    } else {
                                        j24 = 1074790400;
                                    }
                                    j23 = j22 | j24;
                                } else {
                                    j23 = j22;
                                }
                                if (z6) {
                                    i17 = 8;
                                } else {
                                    i17 = 0;
                                }
                                if (z6) {
                                    i18 = 0;
                                } else {
                                    i18 = 8;
                                }
                                long j314 = j23;
                                i16 = i18;
                                i2 = i17;
                                j20 = j314;
                            } else {
                                i16 = 0;
                                i2 = 0;
                            }
                            if ((j20 & j4) != 0) {
                                j7 = j20;
                                if (bVar != null) {
                                    observableField2 = bVar.G;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j7 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str14;
                                    R(15, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str2 = str14;
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                j7 = j20;
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str = str12;
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j315 = j31;
                            f3 = dimension8;
                            j17 = j315;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j316 = j18;
                            z2 = z8;
                            j20 = j316;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list6 = list2;
                                f2 = dimension7;
                                long j317 = j25;
                                i15 = i21;
                                list = list6;
                                j20 = j317;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j318 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j318;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j5 = 790528;
                    }
                    if ((j2 & 786432) != 0) {
                        j6 = 72128237660012544L;
                        arrayList = null;
                        lVar = null;
                        eVar = null;
                        arrayList2 = null;
                        h1Var = null;
                        nVarA = null;
                    } else {
                        j6 = 72128237660012544L;
                        arrayList = null;
                        lVar = null;
                        eVar = null;
                        arrayList2 = null;
                        h1Var = null;
                        nVarA = null;
                    }
                    if ((j2 & 786496) != 0) {
                        j15 = j2;
                        if (bVar != null) {
                            observableField5 = bVar.K;
                        } else {
                            observableField5 = null;
                        }
                        R(6, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j15 & 786560) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.f55302m;
                            } else {
                                observableField4 = null;
                            }
                            str = str12;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            j16 = j15 & 786688;
                            dVar = dVar2;
                            if (j16 != 0) {
                                if (bVar != null) {
                                    observableBoolean4 = bVar.M;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(8, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z = observableBoolean4.b;
                                } else {
                                    z = false;
                                }
                                if (j16 != 0) {
                                    if (z) {
                                        j32 = 2251945850961920L;
                                    } else {
                                        j32 = 1125972925480960L;
                                    }
                                    j31 = j15 | j32;
                                } else {
                                    j31 = j15;
                                }
                                if (z) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                if (z) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                if (z) {
                                    dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                                } else {
                                    dimension8 = 0.0f;
                                }
                                long j319 = j31;
                                f3 = dimension8;
                                j17 = j319;
                            } else {
                                f3 = 0.0f;
                                j17 = j15;
                                i4 = 0;
                                i5 = 0;
                                z = false;
                            }
                            j18 = j17;
                            if ((j17 & 786944) == 0) {
                                str13 = null;
                            } else {
                                if (bVar != null) {
                                    observableField3 = bVar.x;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str13 = (String) observableField3.e();
                                } else {
                                    str13 = null;
                                }
                            }
                            j19 = j18 & 787460;
                            str8 = str13;
                            if (j19 != 0) {
                                if (bVar != null) {
                                    observableBoolean3 = bVar.D;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z8 = observableBoolean3.b;
                                } else {
                                    z8 = false;
                                }
                                if (j19 != 0) {
                                    if (z8) {
                                        j18 |= 536870912;
                                    } else {
                                        j18 |= 268435456;
                                    }
                                }
                                long j3110 = j18;
                                z2 = z8;
                                j20 = j3110;
                            } else {
                                j20 = j18;
                                z2 = false;
                            }
                            if ((j20 & 788480) != 0) {
                                j25 = j20;
                                if (bVar != null) {
                                    observableBoolean2 = bVar.I;
                                    list2 = bVar.N;
                                } else {
                                    observableBoolean2 = null;
                                    list2 = null;
                                }
                                R(11, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z7 = observableBoolean2.b;
                                } else {
                                    z7 = false;
                                }
                                if ((j25 & 562949953421312L) != 0) {
                                    if (z7) {
                                        j30 = 33554432;
                                    } else {
                                        j30 = 16777216;
                                    }
                                    j25 |= j30;
                                }
                                if ((j25 & 281474976710656L) != 0) {
                                    if (z7) {
                                        j29 = 2199023255552L;
                                    } else {
                                        j29 = FileUtils.ONE_TB;
                                    }
                                    j25 |= j29;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (z7) {
                                        j28 = 36037593111986176L;
                                    } else {
                                        j28 = 18018796555993088L;
                                    }
                                    j25 |= j28;
                                }
                                if ((j25 & 34359738368L) != 0) {
                                    if (z7) {
                                        j27 = 9007199254740992L;
                                    } else {
                                        j27 = 4503599627370496L;
                                    }
                                    j25 |= j27;
                                }
                                if ((j25 & 17179869184L) != 0) {
                                    if (z7) {
                                        j26 = 576460752303423488L;
                                    } else {
                                        j26 = 288230376151711744L;
                                    }
                                    j25 |= j26;
                                }
                                if (list2 != null) {
                                    zIsEmpty = list2.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 562984313159680L;
                                    } else {
                                        j25 |= 281492156579840L;
                                    }
                                }
                                if ((j25 & 786432) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 144256475320025088L;
                                    } else {
                                        j25 |= j6;
                                    }
                                }
                                z3 = z7;
                                frameLayout = this.R;
                                if (z3) {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension6 = resources.getDimension(i19);
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = 8;
                                }
                                if ((j25 & 786432) != 0) {
                                    f4 = dimension6;
                                    dlsTextView = this.N;
                                    if (zIsEmpty != 0) {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.q.dimen_0dp;
                                    } else {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                    }
                                    dimension = resources2.getDimension(i20);
                                    view = this.Y;
                                    if (zIsEmpty != 0) {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                    } else {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                    }
                                    if (zIsEmpty != 0) {
                                        i21 = 8;
                                    } else {
                                        i21 = 0;
                                    }
                                    List list7 = list2;
                                    f2 = dimension7;
                                    long j3111 = j25;
                                    i15 = i21;
                                    list = list7;
                                    j20 = j3111;
                                } else {
                                    f4 = dimension6;
                                    i9 = i9;
                                    dimension = 0.0f;
                                    j20 = j25;
                                    i15 = 0;
                                    list = list2;
                                    f2 = 0.0f;
                                }
                            } else {
                                f2 = 0.0f;
                                f4 = 0.0f;
                                dimension = 0.0f;
                                i15 = 0;
                                list = null;
                                z3 = false;
                                zIsEmpty = false;
                                i9 = 0;
                            }
                            j21 = j20 & j5;
                            j22 = j20;
                            if (j21 != 0) {
                                if (bVar != null) {
                                    observableBoolean = bVar.F;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j21 != 0) {
                                    if (z6) {
                                        j24 = 2149580800L;
                                    } else {
                                        j24 = 1074790400;
                                    }
                                    j23 = j22 | j24;
                                } else {
                                    j23 = j22;
                                }
                                if (z6) {
                                    i17 = 8;
                                } else {
                                    i17 = 0;
                                }
                                if (z6) {
                                    i18 = 0;
                                } else {
                                    i18 = 8;
                                }
                                long j3112 = j23;
                                i16 = i18;
                                i2 = i17;
                                j20 = j3112;
                            } else {
                                i16 = 0;
                                i2 = 0;
                            }
                            if ((j20 & j4) != 0) {
                                j7 = j20;
                                if (bVar != null) {
                                    observableField2 = bVar.G;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j7 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str14;
                                    R(15, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str2 = str14;
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                j7 = j20;
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str = str12;
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j3113 = j31;
                            f3 = dimension8;
                            j17 = j3113;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j3114 = j18;
                            z2 = z8;
                            j20 = j3114;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list8 = list2;
                                f2 = dimension7;
                                long j3115 = j25;
                                i15 = i21;
                                list = list8;
                                j20 = j3115;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j3116 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j3116;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j15 = j2;
                    }
                    if ((j15 & 786560) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.f55302m;
                        } else {
                            observableField4 = null;
                        }
                        str = str12;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j3117 = j31;
                            f3 = dimension8;
                            j17 = j3117;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j3118 = j18;
                            z2 = z8;
                            j20 = j3118;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list9 = list2;
                                f2 = dimension7;
                                long j3119 = j25;
                                i15 = i21;
                                list = list9;
                                j20 = j3119;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j31110 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j31110;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str = str12;
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j31111 = j31;
                        f3 = dimension8;
                        j17 = j31111;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j31112 = j18;
                        z2 = z8;
                        j20 = j31112;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list10 = list2;
                            f2 = dimension7;
                            long j31113 = j25;
                            i15 = i21;
                            list = list10;
                            j20 = j31113;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j31114 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j31114;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j4 = 802816;
                }
                if ((j2 & 786448) == 0) {
                    str11 = null;
                } else {
                    if (bVar != null) {
                        observableField7 = bVar.H;
                    } else {
                        observableField7 = null;
                    }
                    R(4, observableField7);
                    if (observableField7 != null) {
                        str11 = (String) observableField7.e();
                    } else {
                        str11 = null;
                    }
                }
                if ((j2 & 786464) != 0) {
                    if (bVar != null) {
                        observableField6 = bVar.y;
                    } else {
                        observableField6 = null;
                    }
                    j5 = 790528;
                    R(5, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & 786432) != 0) {
                        j6 = 72128237660012544L;
                        arrayList = null;
                        lVar = null;
                        eVar = null;
                        arrayList2 = null;
                        h1Var = null;
                        nVarA = null;
                    } else {
                        j6 = 72128237660012544L;
                        arrayList = null;
                        lVar = null;
                        eVar = null;
                        arrayList2 = null;
                        h1Var = null;
                        nVarA = null;
                    }
                    if ((j2 & 786496) != 0) {
                        j15 = j2;
                        if (bVar != null) {
                            observableField5 = bVar.K;
                        } else {
                            observableField5 = null;
                        }
                        R(6, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j15 & 786560) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.f55302m;
                            } else {
                                observableField4 = null;
                            }
                            str = str12;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            j16 = j15 & 786688;
                            dVar = dVar2;
                            if (j16 != 0) {
                                if (bVar != null) {
                                    observableBoolean4 = bVar.M;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(8, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z = observableBoolean4.b;
                                } else {
                                    z = false;
                                }
                                if (j16 != 0) {
                                    if (z) {
                                        j32 = 2251945850961920L;
                                    } else {
                                        j32 = 1125972925480960L;
                                    }
                                    j31 = j15 | j32;
                                } else {
                                    j31 = j15;
                                }
                                if (z) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                if (z) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                if (z) {
                                    dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                                } else {
                                    dimension8 = 0.0f;
                                }
                                long j31115 = j31;
                                f3 = dimension8;
                                j17 = j31115;
                            } else {
                                f3 = 0.0f;
                                j17 = j15;
                                i4 = 0;
                                i5 = 0;
                                z = false;
                            }
                            j18 = j17;
                            if ((j17 & 786944) == 0) {
                                str13 = null;
                            } else {
                                if (bVar != null) {
                                    observableField3 = bVar.x;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str13 = (String) observableField3.e();
                                } else {
                                    str13 = null;
                                }
                            }
                            j19 = j18 & 787460;
                            str8 = str13;
                            if (j19 != 0) {
                                if (bVar != null) {
                                    observableBoolean3 = bVar.D;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z8 = observableBoolean3.b;
                                } else {
                                    z8 = false;
                                }
                                if (j19 != 0) {
                                    if (z8) {
                                        j18 |= 536870912;
                                    } else {
                                        j18 |= 268435456;
                                    }
                                }
                                long j31116 = j18;
                                z2 = z8;
                                j20 = j31116;
                            } else {
                                j20 = j18;
                                z2 = false;
                            }
                            if ((j20 & 788480) != 0) {
                                j25 = j20;
                                if (bVar != null) {
                                    observableBoolean2 = bVar.I;
                                    list2 = bVar.N;
                                } else {
                                    observableBoolean2 = null;
                                    list2 = null;
                                }
                                R(11, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z7 = observableBoolean2.b;
                                } else {
                                    z7 = false;
                                }
                                if ((j25 & 562949953421312L) != 0) {
                                    if (z7) {
                                        j30 = 33554432;
                                    } else {
                                        j30 = 16777216;
                                    }
                                    j25 |= j30;
                                }
                                if ((j25 & 281474976710656L) != 0) {
                                    if (z7) {
                                        j29 = 2199023255552L;
                                    } else {
                                        j29 = FileUtils.ONE_TB;
                                    }
                                    j25 |= j29;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (z7) {
                                        j28 = 36037593111986176L;
                                    } else {
                                        j28 = 18018796555993088L;
                                    }
                                    j25 |= j28;
                                }
                                if ((j25 & 34359738368L) != 0) {
                                    if (z7) {
                                        j27 = 9007199254740992L;
                                    } else {
                                        j27 = 4503599627370496L;
                                    }
                                    j25 |= j27;
                                }
                                if ((j25 & 17179869184L) != 0) {
                                    if (z7) {
                                        j26 = 576460752303423488L;
                                    } else {
                                        j26 = 288230376151711744L;
                                    }
                                    j25 |= j26;
                                }
                                if (list2 != null) {
                                    zIsEmpty = list2.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 562984313159680L;
                                    } else {
                                        j25 |= 281492156579840L;
                                    }
                                }
                                if ((j25 & 786432) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 144256475320025088L;
                                    } else {
                                        j25 |= j6;
                                    }
                                }
                                z3 = z7;
                                frameLayout = this.R;
                                if (z3) {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension6 = resources.getDimension(i19);
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = 8;
                                }
                                if ((j25 & 786432) != 0) {
                                    f4 = dimension6;
                                    dlsTextView = this.N;
                                    if (zIsEmpty != 0) {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.q.dimen_0dp;
                                    } else {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                    }
                                    dimension = resources2.getDimension(i20);
                                    view = this.Y;
                                    if (zIsEmpty != 0) {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                    } else {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                    }
                                    if (zIsEmpty != 0) {
                                        i21 = 8;
                                    } else {
                                        i21 = 0;
                                    }
                                    List list11 = list2;
                                    f2 = dimension7;
                                    long j31117 = j25;
                                    i15 = i21;
                                    list = list11;
                                    j20 = j31117;
                                } else {
                                    f4 = dimension6;
                                    i9 = i9;
                                    dimension = 0.0f;
                                    j20 = j25;
                                    i15 = 0;
                                    list = list2;
                                    f2 = 0.0f;
                                }
                            } else {
                                f2 = 0.0f;
                                f4 = 0.0f;
                                dimension = 0.0f;
                                i15 = 0;
                                list = null;
                                z3 = false;
                                zIsEmpty = false;
                                i9 = 0;
                            }
                            j21 = j20 & j5;
                            j22 = j20;
                            if (j21 != 0) {
                                if (bVar != null) {
                                    observableBoolean = bVar.F;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j21 != 0) {
                                    if (z6) {
                                        j24 = 2149580800L;
                                    } else {
                                        j24 = 1074790400;
                                    }
                                    j23 = j22 | j24;
                                } else {
                                    j23 = j22;
                                }
                                if (z6) {
                                    i17 = 8;
                                } else {
                                    i17 = 0;
                                }
                                if (z6) {
                                    i18 = 0;
                                } else {
                                    i18 = 8;
                                }
                                long j31118 = j23;
                                i16 = i18;
                                i2 = i17;
                                j20 = j31118;
                            } else {
                                i16 = 0;
                                i2 = 0;
                            }
                            if ((j20 & j4) != 0) {
                                j7 = j20;
                                if (bVar != null) {
                                    observableField2 = bVar.G;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j7 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str14;
                                    R(15, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str2 = str14;
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                j7 = j20;
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str = str12;
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j31119 = j31;
                            f3 = dimension8;
                            j17 = j31119;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j311110 = j18;
                            z2 = z8;
                            j20 = j311110;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list12 = list2;
                                f2 = dimension7;
                                long j311111 = j25;
                                i15 = i21;
                                list = list12;
                                j20 = j311111;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j311112 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j311112;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j15 = j2;
                    }
                    if ((j15 & 786560) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.f55302m;
                        } else {
                            observableField4 = null;
                        }
                        str = str12;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j311113 = j31;
                            f3 = dimension8;
                            j17 = j311113;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j311114 = j18;
                            z2 = z8;
                            j20 = j311114;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list13 = list2;
                                f2 = dimension7;
                                long j311115 = j25;
                                i15 = i21;
                                list = list13;
                                j20 = j311115;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j311116 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j311116;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str = str12;
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j311117 = j31;
                        f3 = dimension8;
                        j17 = j311117;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j311118 = j18;
                        z2 = z8;
                        j20 = j311118;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list14 = list2;
                            f2 = dimension7;
                            long j311119 = j25;
                            i15 = i21;
                            list = list14;
                            j20 = j311119;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j3111110 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j3111110;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j5 = 790528;
                }
                if ((j2 & 786432) != 0) {
                    j6 = 72128237660012544L;
                    arrayList = null;
                    lVar = null;
                    eVar = null;
                    arrayList2 = null;
                    h1Var = null;
                    nVarA = null;
                } else {
                    j6 = 72128237660012544L;
                    arrayList = null;
                    lVar = null;
                    eVar = null;
                    arrayList2 = null;
                    h1Var = null;
                    nVarA = null;
                }
                if ((j2 & 786496) != 0) {
                    j15 = j2;
                    if (bVar != null) {
                        observableField5 = bVar.K;
                    } else {
                        observableField5 = null;
                    }
                    R(6, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j15 & 786560) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.f55302m;
                        } else {
                            observableField4 = null;
                        }
                        str = str12;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j3111111 = j31;
                            f3 = dimension8;
                            j17 = j3111111;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j3111112 = j18;
                            z2 = z8;
                            j20 = j3111112;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list15 = list2;
                                f2 = dimension7;
                                long j3111113 = j25;
                                i15 = i21;
                                list = list15;
                                j20 = j3111113;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j3111114 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j3111114;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str = str12;
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j3111115 = j31;
                        f3 = dimension8;
                        j17 = j3111115;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j3111116 = j18;
                        z2 = z8;
                        j20 = j3111116;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list16 = list2;
                            f2 = dimension7;
                            long j3111117 = j25;
                            i15 = i21;
                            list = list16;
                            j20 = j3111117;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j3111118 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j3111118;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j15 = j2;
                }
                if ((j15 & 786560) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.f55302m;
                    } else {
                        observableField4 = null;
                    }
                    str = str12;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j3111119 = j31;
                        f3 = dimension8;
                        j17 = j3111119;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j31111110 = j18;
                        z2 = z8;
                        j20 = j31111110;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list17 = list2;
                            f2 = dimension7;
                            long j31111111 = j25;
                            i15 = i21;
                            list = list17;
                            j20 = j31111111;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j31111112 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j31111112;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str = str12;
                }
                j16 = j15 & 786688;
                dVar = dVar2;
                if (j16 != 0) {
                    if (bVar != null) {
                        observableBoolean4 = bVar.M;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z = observableBoolean4.b;
                    } else {
                        z = false;
                    }
                    if (j16 != 0) {
                        if (z) {
                            j32 = 2251945850961920L;
                        } else {
                            j32 = 1125972925480960L;
                        }
                        j31 = j15 | j32;
                    } else {
                        j31 = j15;
                    }
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    if (z) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    if (z) {
                        dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                    } else {
                        dimension8 = 0.0f;
                    }
                    long j31111113 = j31;
                    f3 = dimension8;
                    j17 = j31111113;
                } else {
                    f3 = 0.0f;
                    j17 = j15;
                    i4 = 0;
                    i5 = 0;
                    z = false;
                }
                j18 = j17;
                if ((j17 & 786944) == 0) {
                    str13 = null;
                } else {
                    if (bVar != null) {
                        observableField3 = bVar.x;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                }
                j19 = j18 & 787460;
                str8 = str13;
                if (j19 != 0) {
                    if (bVar != null) {
                        observableBoolean3 = bVar.D;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z8 = observableBoolean3.b;
                    } else {
                        z8 = false;
                    }
                    if (j19 != 0) {
                        if (z8) {
                            j18 |= 536870912;
                        } else {
                            j18 |= 268435456;
                        }
                    }
                    long j31111114 = j18;
                    z2 = z8;
                    j20 = j31111114;
                } else {
                    j20 = j18;
                    z2 = false;
                }
                if ((j20 & 788480) != 0) {
                    j25 = j20;
                    if (bVar != null) {
                        observableBoolean2 = bVar.I;
                        list2 = bVar.N;
                    } else {
                        observableBoolean2 = null;
                        list2 = null;
                    }
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    } else {
                        z7 = false;
                    }
                    if ((j25 & 562949953421312L) != 0) {
                        if (z7) {
                            j30 = 33554432;
                        } else {
                            j30 = 16777216;
                        }
                        j25 |= j30;
                    }
                    if ((j25 & 281474976710656L) != 0) {
                        if (z7) {
                            j29 = 2199023255552L;
                        } else {
                            j29 = FileUtils.ONE_TB;
                        }
                        j25 |= j29;
                    }
                    if ((j25 & 788480) != 0) {
                        if (z7) {
                            j28 = 36037593111986176L;
                        } else {
                            j28 = 18018796555993088L;
                        }
                        j25 |= j28;
                    }
                    if ((j25 & 34359738368L) != 0) {
                        if (z7) {
                            j27 = 9007199254740992L;
                        } else {
                            j27 = 4503599627370496L;
                        }
                        j25 |= j27;
                    }
                    if ((j25 & 17179869184L) != 0) {
                        if (z7) {
                            j26 = 576460752303423488L;
                        } else {
                            j26 = 288230376151711744L;
                        }
                        j25 |= j26;
                    }
                    if (list2 != null) {
                        zIsEmpty = list2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j25 & 788480) != 0) {
                        if (zIsEmpty) {
                            j25 |= 562984313159680L;
                        } else {
                            j25 |= 281492156579840L;
                        }
                    }
                    if ((j25 & 786432) != 0) {
                        if (zIsEmpty) {
                            j25 |= 144256475320025088L;
                        } else {
                            j25 |= j6;
                        }
                    }
                    z3 = z7;
                    frameLayout = this.R;
                    if (z3) {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                    } else {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension6 = resources.getDimension(i19);
                    if (z3) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    if ((j25 & 786432) != 0) {
                        f4 = dimension6;
                        dlsTextView = this.N;
                        if (zIsEmpty != 0) {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.q.dimen_0dp;
                        } else {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                        }
                        dimension = resources2.getDimension(i20);
                        view = this.Y;
                        if (zIsEmpty != 0) {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                        } else {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                        }
                        if (zIsEmpty != 0) {
                            i21 = 8;
                        } else {
                            i21 = 0;
                        }
                        List list18 = list2;
                        f2 = dimension7;
                        long j31111115 = j25;
                        i15 = i21;
                        list = list18;
                        j20 = j31111115;
                    } else {
                        f4 = dimension6;
                        i9 = i9;
                        dimension = 0.0f;
                        j20 = j25;
                        i15 = 0;
                        list = list2;
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                    f4 = 0.0f;
                    dimension = 0.0f;
                    i15 = 0;
                    list = null;
                    z3 = false;
                    zIsEmpty = false;
                    i9 = 0;
                }
                j21 = j20 & j5;
                j22 = j20;
                if (j21 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j21 != 0) {
                        if (z6) {
                            j24 = 2149580800L;
                        } else {
                            j24 = 1074790400;
                        }
                        j23 = j22 | j24;
                    } else {
                        j23 = j22;
                    }
                    if (z6) {
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    if (z6) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    long j31111116 = j23;
                    i16 = i18;
                    i2 = i17;
                    j20 = j31111116;
                } else {
                    i16 = 0;
                    i2 = 0;
                }
                if ((j20 & j4) != 0) {
                    j7 = j20;
                    if (bVar != null) {
                        observableField2 = bVar.G;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j7 = j20;
                }
                if ((j7 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    str2 = str14;
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str2 = str14;
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                j3 = 819200;
                drawable = null;
            }
            if ((j2 & 786433) == 0) {
                str3 = null;
            } else {
                if (bVar != null) {
                    observableField9 = bVar.J;
                } else {
                    observableField9 = null;
                }
                R(0, observableField9);
                if (observableField9 != null) {
                    str3 = (String) observableField9.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 786434) == 0) {
                i14 = 0;
            } else {
                if (bVar != null) {
                    observableInt2 = bVar.R;
                } else {
                    observableInt2 = null;
                }
                R(1, observableInt2);
                if (observableInt2 != null) {
                    i14 = observableInt2.b;
                } else {
                    i14 = 0;
                }
            }
            if ((j2 & 786440) != 0) {
                if (bVar != null) {
                    observableField8 = bVar.L;
                } else {
                    observableField8 = null;
                }
                j4 = 802816;
                R(3, observableField8);
                if (observableField8 != null) {
                }
                if ((j2 & 786448) == 0) {
                    str11 = null;
                } else {
                    if (bVar != null) {
                        observableField7 = bVar.H;
                    } else {
                        observableField7 = null;
                    }
                    R(4, observableField7);
                    if (observableField7 != null) {
                        str11 = (String) observableField7.e();
                    } else {
                        str11 = null;
                    }
                }
                if ((j2 & 786464) != 0) {
                    if (bVar != null) {
                        observableField6 = bVar.y;
                    } else {
                        observableField6 = null;
                    }
                    j5 = 790528;
                    R(5, observableField6);
                    if (observableField6 != null) {
                    }
                    if ((j2 & 786432) != 0) {
                        j6 = 72128237660012544L;
                        arrayList = null;
                        lVar = null;
                        eVar = null;
                        arrayList2 = null;
                        h1Var = null;
                        nVarA = null;
                    } else {
                        j6 = 72128237660012544L;
                        arrayList = null;
                        lVar = null;
                        eVar = null;
                        arrayList2 = null;
                        h1Var = null;
                        nVarA = null;
                    }
                    if ((j2 & 786496) != 0) {
                        j15 = j2;
                        if (bVar != null) {
                            observableField5 = bVar.K;
                        } else {
                            observableField5 = null;
                        }
                        R(6, observableField5);
                        if (observableField5 != null) {
                        }
                        if ((j15 & 786560) != 0) {
                            if (bVar != null) {
                                observableField4 = bVar.f55302m;
                            } else {
                                observableField4 = null;
                            }
                            str = str12;
                            R(7, observableField4);
                            if (observableField4 != null) {
                            }
                            j16 = j15 & 786688;
                            dVar = dVar2;
                            if (j16 != 0) {
                                if (bVar != null) {
                                    observableBoolean4 = bVar.M;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(8, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z = observableBoolean4.b;
                                } else {
                                    z = false;
                                }
                                if (j16 != 0) {
                                    if (z) {
                                        j32 = 2251945850961920L;
                                    } else {
                                        j32 = 1125972925480960L;
                                    }
                                    j31 = j15 | j32;
                                } else {
                                    j31 = j15;
                                }
                                if (z) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                if (z) {
                                    i5 = 0;
                                } else {
                                    i5 = 8;
                                }
                                if (z) {
                                    dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                                } else {
                                    dimension8 = 0.0f;
                                }
                                long j31111117 = j31;
                                f3 = dimension8;
                                j17 = j31111117;
                            } else {
                                f3 = 0.0f;
                                j17 = j15;
                                i4 = 0;
                                i5 = 0;
                                z = false;
                            }
                            j18 = j17;
                            if ((j17 & 786944) == 0) {
                                str13 = null;
                            } else {
                                if (bVar != null) {
                                    observableField3 = bVar.x;
                                } else {
                                    observableField3 = null;
                                }
                                R(9, observableField3);
                                if (observableField3 != null) {
                                    str13 = (String) observableField3.e();
                                } else {
                                    str13 = null;
                                }
                            }
                            j19 = j18 & 787460;
                            str8 = str13;
                            if (j19 != 0) {
                                if (bVar != null) {
                                    observableBoolean3 = bVar.D;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(10, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z8 = observableBoolean3.b;
                                } else {
                                    z8 = false;
                                }
                                if (j19 != 0) {
                                    if (z8) {
                                        j18 |= 536870912;
                                    } else {
                                        j18 |= 268435456;
                                    }
                                }
                                long j31111118 = j18;
                                z2 = z8;
                                j20 = j31111118;
                            } else {
                                j20 = j18;
                                z2 = false;
                            }
                            if ((j20 & 788480) != 0) {
                                j25 = j20;
                                if (bVar != null) {
                                    observableBoolean2 = bVar.I;
                                    list2 = bVar.N;
                                } else {
                                    observableBoolean2 = null;
                                    list2 = null;
                                }
                                R(11, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z7 = observableBoolean2.b;
                                } else {
                                    z7 = false;
                                }
                                if ((j25 & 562949953421312L) != 0) {
                                    if (z7) {
                                        j30 = 33554432;
                                    } else {
                                        j30 = 16777216;
                                    }
                                    j25 |= j30;
                                }
                                if ((j25 & 281474976710656L) != 0) {
                                    if (z7) {
                                        j29 = 2199023255552L;
                                    } else {
                                        j29 = FileUtils.ONE_TB;
                                    }
                                    j25 |= j29;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (z7) {
                                        j28 = 36037593111986176L;
                                    } else {
                                        j28 = 18018796555993088L;
                                    }
                                    j25 |= j28;
                                }
                                if ((j25 & 34359738368L) != 0) {
                                    if (z7) {
                                        j27 = 9007199254740992L;
                                    } else {
                                        j27 = 4503599627370496L;
                                    }
                                    j25 |= j27;
                                }
                                if ((j25 & 17179869184L) != 0) {
                                    if (z7) {
                                        j26 = 576460752303423488L;
                                    } else {
                                        j26 = 288230376151711744L;
                                    }
                                    j25 |= j26;
                                }
                                if (list2 != null) {
                                    zIsEmpty = list2.isEmpty();
                                } else {
                                    zIsEmpty = false;
                                }
                                if ((j25 & 788480) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 562984313159680L;
                                    } else {
                                        j25 |= 281492156579840L;
                                    }
                                }
                                if ((j25 & 786432) != 0) {
                                    if (zIsEmpty) {
                                        j25 |= 144256475320025088L;
                                    } else {
                                        j25 |= j6;
                                    }
                                }
                                z3 = z7;
                                frameLayout = this.R;
                                if (z3) {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                                }
                                dimension6 = resources.getDimension(i19);
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = 8;
                                }
                                if ((j25 & 786432) != 0) {
                                    f4 = dimension6;
                                    dlsTextView = this.N;
                                    if (zIsEmpty != 0) {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.q.dimen_0dp;
                                    } else {
                                        resources2 = dlsTextView.getResources();
                                        i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                    }
                                    dimension = resources2.getDimension(i20);
                                    view = this.Y;
                                    if (zIsEmpty != 0) {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                    } else {
                                        dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                    }
                                    if (zIsEmpty != 0) {
                                        i21 = 8;
                                    } else {
                                        i21 = 0;
                                    }
                                    List list19 = list2;
                                    f2 = dimension7;
                                    long j31111119 = j25;
                                    i15 = i21;
                                    list = list19;
                                    j20 = j31111119;
                                } else {
                                    f4 = dimension6;
                                    i9 = i9;
                                    dimension = 0.0f;
                                    j20 = j25;
                                    i15 = 0;
                                    list = list2;
                                    f2 = 0.0f;
                                }
                            } else {
                                f2 = 0.0f;
                                f4 = 0.0f;
                                dimension = 0.0f;
                                i15 = 0;
                                list = null;
                                z3 = false;
                                zIsEmpty = false;
                                i9 = 0;
                            }
                            j21 = j20 & j5;
                            j22 = j20;
                            if (j21 != 0) {
                                if (bVar != null) {
                                    observableBoolean = bVar.F;
                                } else {
                                    observableBoolean = null;
                                }
                                R(12, observableBoolean);
                                if (observableBoolean != null) {
                                    z6 = observableBoolean.b;
                                } else {
                                    z6 = false;
                                }
                                if (j21 != 0) {
                                    if (z6) {
                                        j24 = 2149580800L;
                                    } else {
                                        j24 = 1074790400;
                                    }
                                    j23 = j22 | j24;
                                } else {
                                    j23 = j22;
                                }
                                if (z6) {
                                    i17 = 8;
                                } else {
                                    i17 = 0;
                                }
                                if (z6) {
                                    i18 = 0;
                                } else {
                                    i18 = 8;
                                }
                                long j311111110 = j23;
                                i16 = i18;
                                i2 = i17;
                                j20 = j311111110;
                            } else {
                                i16 = 0;
                                i2 = 0;
                            }
                            if ((j20 & j4) != 0) {
                                j7 = j20;
                                if (bVar != null) {
                                    observableField2 = bVar.G;
                                } else {
                                    observableField2 = null;
                                }
                                R(14, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j7 & j3) != 0) {
                                    if (bVar != null) {
                                        observableField = bVar.s;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str14;
                                    R(15, observableField);
                                    if (observableField != null) {
                                    }
                                    if ((j7 & 917504) != 0) {
                                        if (bVar != null) {
                                            observableInt = bVar.T;
                                        } else {
                                            observableInt = null;
                                        }
                                        str16 = str15;
                                        R(17, observableInt);
                                        if (observableInt != null) {
                                            i6 = i14;
                                            str4 = str11;
                                            i3 = i15;
                                            i7 = observableInt.b;
                                        }
                                        i8 = i16;
                                        str9 = str16;
                                    } else {
                                        str16 = str15;
                                    }
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = 0;
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str2 = str14;
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                j7 = j20;
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str = str12;
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j311111111 = j31;
                            f3 = dimension8;
                            j17 = j311111111;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j311111112 = j18;
                            z2 = z8;
                            j20 = j311111112;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list110 = list2;
                                f2 = dimension7;
                                long j311111113 = j25;
                                i15 = i21;
                                list = list110;
                                j20 = j311111113;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j311111114 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j311111114;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j15 = j2;
                    }
                    if ((j15 & 786560) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.f55302m;
                        } else {
                            observableField4 = null;
                        }
                        str = str12;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j311111115 = j31;
                            f3 = dimension8;
                            j17 = j311111115;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j311111116 = j18;
                            z2 = z8;
                            j20 = j311111116;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list111 = list2;
                                f2 = dimension7;
                                long j311111117 = j25;
                                i15 = i21;
                                list = list111;
                                j20 = j311111117;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j311111118 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j311111118;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str = str12;
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j311111119 = j31;
                        f3 = dimension8;
                        j17 = j311111119;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j3111111110 = j18;
                        z2 = z8;
                        j20 = j3111111110;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list112 = list2;
                            f2 = dimension7;
                            long j3111111111 = j25;
                            i15 = i21;
                            list = list112;
                            j20 = j3111111111;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j3111111112 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j3111111112;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j5 = 790528;
                }
                if ((j2 & 786432) != 0) {
                    j6 = 72128237660012544L;
                    arrayList = null;
                    lVar = null;
                    eVar = null;
                    arrayList2 = null;
                    h1Var = null;
                    nVarA = null;
                } else {
                    j6 = 72128237660012544L;
                    arrayList = null;
                    lVar = null;
                    eVar = null;
                    arrayList2 = null;
                    h1Var = null;
                    nVarA = null;
                }
                if ((j2 & 786496) != 0) {
                    j15 = j2;
                    if (bVar != null) {
                        observableField5 = bVar.K;
                    } else {
                        observableField5 = null;
                    }
                    R(6, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j15 & 786560) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.f55302m;
                        } else {
                            observableField4 = null;
                        }
                        str = str12;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j3111111113 = j31;
                            f3 = dimension8;
                            j17 = j3111111113;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j3111111114 = j18;
                            z2 = z8;
                            j20 = j3111111114;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list113 = list2;
                                f2 = dimension7;
                                long j3111111115 = j25;
                                i15 = i21;
                                list = list113;
                                j20 = j3111111115;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j3111111116 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j3111111116;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str = str12;
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j3111111117 = j31;
                        f3 = dimension8;
                        j17 = j3111111117;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j3111111118 = j18;
                        z2 = z8;
                        j20 = j3111111118;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list114 = list2;
                            f2 = dimension7;
                            long j3111111119 = j25;
                            i15 = i21;
                            list = list114;
                            j20 = j3111111119;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j31111111110 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j31111111110;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j15 = j2;
                }
                if ((j15 & 786560) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.f55302m;
                    } else {
                        observableField4 = null;
                    }
                    str = str12;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j31111111111 = j31;
                        f3 = dimension8;
                        j17 = j31111111111;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j31111111112 = j18;
                        z2 = z8;
                        j20 = j31111111112;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list115 = list2;
                            f2 = dimension7;
                            long j31111111113 = j25;
                            i15 = i21;
                            list = list115;
                            j20 = j31111111113;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j31111111114 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j31111111114;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str = str12;
                }
                j16 = j15 & 786688;
                dVar = dVar2;
                if (j16 != 0) {
                    if (bVar != null) {
                        observableBoolean4 = bVar.M;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z = observableBoolean4.b;
                    } else {
                        z = false;
                    }
                    if (j16 != 0) {
                        if (z) {
                            j32 = 2251945850961920L;
                        } else {
                            j32 = 1125972925480960L;
                        }
                        j31 = j15 | j32;
                    } else {
                        j31 = j15;
                    }
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    if (z) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    if (z) {
                        dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                    } else {
                        dimension8 = 0.0f;
                    }
                    long j31111111115 = j31;
                    f3 = dimension8;
                    j17 = j31111111115;
                } else {
                    f3 = 0.0f;
                    j17 = j15;
                    i4 = 0;
                    i5 = 0;
                    z = false;
                }
                j18 = j17;
                if ((j17 & 786944) == 0) {
                    str13 = null;
                } else {
                    if (bVar != null) {
                        observableField3 = bVar.x;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                }
                j19 = j18 & 787460;
                str8 = str13;
                if (j19 != 0) {
                    if (bVar != null) {
                        observableBoolean3 = bVar.D;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z8 = observableBoolean3.b;
                    } else {
                        z8 = false;
                    }
                    if (j19 != 0) {
                        if (z8) {
                            j18 |= 536870912;
                        } else {
                            j18 |= 268435456;
                        }
                    }
                    long j31111111116 = j18;
                    z2 = z8;
                    j20 = j31111111116;
                } else {
                    j20 = j18;
                    z2 = false;
                }
                if ((j20 & 788480) != 0) {
                    j25 = j20;
                    if (bVar != null) {
                        observableBoolean2 = bVar.I;
                        list2 = bVar.N;
                    } else {
                        observableBoolean2 = null;
                        list2 = null;
                    }
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    } else {
                        z7 = false;
                    }
                    if ((j25 & 562949953421312L) != 0) {
                        if (z7) {
                            j30 = 33554432;
                        } else {
                            j30 = 16777216;
                        }
                        j25 |= j30;
                    }
                    if ((j25 & 281474976710656L) != 0) {
                        if (z7) {
                            j29 = 2199023255552L;
                        } else {
                            j29 = FileUtils.ONE_TB;
                        }
                        j25 |= j29;
                    }
                    if ((j25 & 788480) != 0) {
                        if (z7) {
                            j28 = 36037593111986176L;
                        } else {
                            j28 = 18018796555993088L;
                        }
                        j25 |= j28;
                    }
                    if ((j25 & 34359738368L) != 0) {
                        if (z7) {
                            j27 = 9007199254740992L;
                        } else {
                            j27 = 4503599627370496L;
                        }
                        j25 |= j27;
                    }
                    if ((j25 & 17179869184L) != 0) {
                        if (z7) {
                            j26 = 576460752303423488L;
                        } else {
                            j26 = 288230376151711744L;
                        }
                        j25 |= j26;
                    }
                    if (list2 != null) {
                        zIsEmpty = list2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j25 & 788480) != 0) {
                        if (zIsEmpty) {
                            j25 |= 562984313159680L;
                        } else {
                            j25 |= 281492156579840L;
                        }
                    }
                    if ((j25 & 786432) != 0) {
                        if (zIsEmpty) {
                            j25 |= 144256475320025088L;
                        } else {
                            j25 |= j6;
                        }
                    }
                    z3 = z7;
                    frameLayout = this.R;
                    if (z3) {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                    } else {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension6 = resources.getDimension(i19);
                    if (z3) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    if ((j25 & 786432) != 0) {
                        f4 = dimension6;
                        dlsTextView = this.N;
                        if (zIsEmpty != 0) {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.q.dimen_0dp;
                        } else {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                        }
                        dimension = resources2.getDimension(i20);
                        view = this.Y;
                        if (zIsEmpty != 0) {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                        } else {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                        }
                        if (zIsEmpty != 0) {
                            i21 = 8;
                        } else {
                            i21 = 0;
                        }
                        List list116 = list2;
                        f2 = dimension7;
                        long j31111111117 = j25;
                        i15 = i21;
                        list = list116;
                        j20 = j31111111117;
                    } else {
                        f4 = dimension6;
                        i9 = i9;
                        dimension = 0.0f;
                        j20 = j25;
                        i15 = 0;
                        list = list2;
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                    f4 = 0.0f;
                    dimension = 0.0f;
                    i15 = 0;
                    list = null;
                    z3 = false;
                    zIsEmpty = false;
                    i9 = 0;
                }
                j21 = j20 & j5;
                j22 = j20;
                if (j21 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j21 != 0) {
                        if (z6) {
                            j24 = 2149580800L;
                        } else {
                            j24 = 1074790400;
                        }
                        j23 = j22 | j24;
                    } else {
                        j23 = j22;
                    }
                    if (z6) {
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    if (z6) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    long j31111111118 = j23;
                    i16 = i18;
                    i2 = i17;
                    j20 = j31111111118;
                } else {
                    i16 = 0;
                    i2 = 0;
                }
                if ((j20 & j4) != 0) {
                    j7 = j20;
                    if (bVar != null) {
                        observableField2 = bVar.G;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j7 = j20;
                }
                if ((j7 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    str2 = str14;
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str2 = str14;
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                j4 = 802816;
            }
            if ((j2 & 786448) == 0) {
                str11 = null;
            } else {
                if (bVar != null) {
                    observableField7 = bVar.H;
                } else {
                    observableField7 = null;
                }
                R(4, observableField7);
                if (observableField7 != null) {
                    str11 = (String) observableField7.e();
                } else {
                    str11 = null;
                }
            }
            if ((j2 & 786464) != 0) {
                if (bVar != null) {
                    observableField6 = bVar.y;
                } else {
                    observableField6 = null;
                }
                j5 = 790528;
                R(5, observableField6);
                if (observableField6 != null) {
                }
                if ((j2 & 786432) != 0) {
                    j6 = 72128237660012544L;
                    arrayList = null;
                    lVar = null;
                    eVar = null;
                    arrayList2 = null;
                    h1Var = null;
                    nVarA = null;
                } else {
                    j6 = 72128237660012544L;
                    arrayList = null;
                    lVar = null;
                    eVar = null;
                    arrayList2 = null;
                    h1Var = null;
                    nVarA = null;
                }
                if ((j2 & 786496) != 0) {
                    j15 = j2;
                    if (bVar != null) {
                        observableField5 = bVar.K;
                    } else {
                        observableField5 = null;
                    }
                    R(6, observableField5);
                    if (observableField5 != null) {
                    }
                    if ((j15 & 786560) != 0) {
                        if (bVar != null) {
                            observableField4 = bVar.f55302m;
                        } else {
                            observableField4 = null;
                        }
                        str = str12;
                        R(7, observableField4);
                        if (observableField4 != null) {
                        }
                        j16 = j15 & 786688;
                        dVar = dVar2;
                        if (j16 != 0) {
                            if (bVar != null) {
                                observableBoolean4 = bVar.M;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(8, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z = observableBoolean4.b;
                            } else {
                                z = false;
                            }
                            if (j16 != 0) {
                                if (z) {
                                    j32 = 2251945850961920L;
                                } else {
                                    j32 = 1125972925480960L;
                                }
                                j31 = j15 | j32;
                            } else {
                                j31 = j15;
                            }
                            if (z) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            if (z) {
                                i5 = 0;
                            } else {
                                i5 = 8;
                            }
                            if (z) {
                                dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                            } else {
                                dimension8 = 0.0f;
                            }
                            long j31111111119 = j31;
                            f3 = dimension8;
                            j17 = j31111111119;
                        } else {
                            f3 = 0.0f;
                            j17 = j15;
                            i4 = 0;
                            i5 = 0;
                            z = false;
                        }
                        j18 = j17;
                        if ((j17 & 786944) == 0) {
                            str13 = null;
                        } else {
                            if (bVar != null) {
                                observableField3 = bVar.x;
                            } else {
                                observableField3 = null;
                            }
                            R(9, observableField3);
                            if (observableField3 != null) {
                                str13 = (String) observableField3.e();
                            } else {
                                str13 = null;
                            }
                        }
                        j19 = j18 & 787460;
                        str8 = str13;
                        if (j19 != 0) {
                            if (bVar != null) {
                                observableBoolean3 = bVar.D;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(10, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z8 = observableBoolean3.b;
                            } else {
                                z8 = false;
                            }
                            if (j19 != 0) {
                                if (z8) {
                                    j18 |= 536870912;
                                } else {
                                    j18 |= 268435456;
                                }
                            }
                            long j311111111110 = j18;
                            z2 = z8;
                            j20 = j311111111110;
                        } else {
                            j20 = j18;
                            z2 = false;
                        }
                        if ((j20 & 788480) != 0) {
                            j25 = j20;
                            if (bVar != null) {
                                observableBoolean2 = bVar.I;
                                list2 = bVar.N;
                            } else {
                                observableBoolean2 = null;
                                list2 = null;
                            }
                            R(11, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z7 = observableBoolean2.b;
                            } else {
                                z7 = false;
                            }
                            if ((j25 & 562949953421312L) != 0) {
                                if (z7) {
                                    j30 = 33554432;
                                } else {
                                    j30 = 16777216;
                                }
                                j25 |= j30;
                            }
                            if ((j25 & 281474976710656L) != 0) {
                                if (z7) {
                                    j29 = 2199023255552L;
                                } else {
                                    j29 = FileUtils.ONE_TB;
                                }
                                j25 |= j29;
                            }
                            if ((j25 & 788480) != 0) {
                                if (z7) {
                                    j28 = 36037593111986176L;
                                } else {
                                    j28 = 18018796555993088L;
                                }
                                j25 |= j28;
                            }
                            if ((j25 & 34359738368L) != 0) {
                                if (z7) {
                                    j27 = 9007199254740992L;
                                } else {
                                    j27 = 4503599627370496L;
                                }
                                j25 |= j27;
                            }
                            if ((j25 & 17179869184L) != 0) {
                                if (z7) {
                                    j26 = 576460752303423488L;
                                } else {
                                    j26 = 288230376151711744L;
                                }
                                j25 |= j26;
                            }
                            if (list2 != null) {
                                zIsEmpty = list2.isEmpty();
                            } else {
                                zIsEmpty = false;
                            }
                            if ((j25 & 788480) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 562984313159680L;
                                } else {
                                    j25 |= 281492156579840L;
                                }
                            }
                            if ((j25 & 786432) != 0) {
                                if (zIsEmpty) {
                                    j25 |= 144256475320025088L;
                                } else {
                                    j25 |= j6;
                                }
                            }
                            z3 = z7;
                            frameLayout = this.R;
                            if (z3) {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                            } else {
                                resources = frameLayout.getResources();
                                i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                            }
                            dimension6 = resources.getDimension(i19);
                            if (z3) {
                                i9 = 0;
                            } else {
                                i9 = 8;
                            }
                            if ((j25 & 786432) != 0) {
                                f4 = dimension6;
                                dlsTextView = this.N;
                                if (zIsEmpty != 0) {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.q.dimen_0dp;
                                } else {
                                    resources2 = dlsTextView.getResources();
                                    i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                                }
                                dimension = resources2.getDimension(i20);
                                view = this.Y;
                                if (zIsEmpty != 0) {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                                } else {
                                    dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                                }
                                if (zIsEmpty != 0) {
                                    i21 = 8;
                                } else {
                                    i21 = 0;
                                }
                                List list117 = list2;
                                f2 = dimension7;
                                long j311111111111 = j25;
                                i15 = i21;
                                list = list117;
                                j20 = j311111111111;
                            } else {
                                f4 = dimension6;
                                i9 = i9;
                                dimension = 0.0f;
                                j20 = j25;
                                i15 = 0;
                                list = list2;
                                f2 = 0.0f;
                            }
                        } else {
                            f2 = 0.0f;
                            f4 = 0.0f;
                            dimension = 0.0f;
                            i15 = 0;
                            list = null;
                            z3 = false;
                            zIsEmpty = false;
                            i9 = 0;
                        }
                        j21 = j20 & j5;
                        j22 = j20;
                        if (j21 != 0) {
                            if (bVar != null) {
                                observableBoolean = bVar.F;
                            } else {
                                observableBoolean = null;
                            }
                            R(12, observableBoolean);
                            if (observableBoolean != null) {
                                z6 = observableBoolean.b;
                            } else {
                                z6 = false;
                            }
                            if (j21 != 0) {
                                if (z6) {
                                    j24 = 2149580800L;
                                } else {
                                    j24 = 1074790400;
                                }
                                j23 = j22 | j24;
                            } else {
                                j23 = j22;
                            }
                            if (z6) {
                                i17 = 8;
                            } else {
                                i17 = 0;
                            }
                            if (z6) {
                                i18 = 0;
                            } else {
                                i18 = 8;
                            }
                            long j311111111112 = j23;
                            i16 = i18;
                            i2 = i17;
                            j20 = j311111111112;
                        } else {
                            i16 = 0;
                            i2 = 0;
                        }
                        if ((j20 & j4) != 0) {
                            j7 = j20;
                            if (bVar != null) {
                                observableField2 = bVar.G;
                            } else {
                                observableField2 = null;
                            }
                            R(14, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j7 & j3) != 0) {
                                if (bVar != null) {
                                    observableField = bVar.s;
                                } else {
                                    observableField = null;
                                }
                                str2 = str14;
                                R(15, observableField);
                                if (observableField != null) {
                                }
                                if ((j7 & 917504) != 0) {
                                    if (bVar != null) {
                                        observableInt = bVar.T;
                                    } else {
                                        observableInt = null;
                                    }
                                    str16 = str15;
                                    R(17, observableInt);
                                    if (observableInt != null) {
                                        i6 = i14;
                                        str4 = str11;
                                        i3 = i15;
                                        i7 = observableInt.b;
                                    }
                                    i8 = i16;
                                    str9 = str16;
                                } else {
                                    str16 = str15;
                                }
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = 0;
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str2 = str14;
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            j7 = j20;
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str = str12;
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j311111111113 = j31;
                        f3 = dimension8;
                        j17 = j311111111113;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j311111111114 = j18;
                        z2 = z8;
                        j20 = j311111111114;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list118 = list2;
                            f2 = dimension7;
                            long j311111111115 = j25;
                            i15 = i21;
                            list = list118;
                            j20 = j311111111115;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j311111111116 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j311111111116;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j15 = j2;
                }
                if ((j15 & 786560) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.f55302m;
                    } else {
                        observableField4 = null;
                    }
                    str = str12;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j311111111117 = j31;
                        f3 = dimension8;
                        j17 = j311111111117;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j311111111118 = j18;
                        z2 = z8;
                        j20 = j311111111118;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list119 = list2;
                            f2 = dimension7;
                            long j311111111119 = j25;
                            i15 = i21;
                            list = list119;
                            j20 = j311111111119;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j3111111111110 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j3111111111110;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str = str12;
                }
                j16 = j15 & 786688;
                dVar = dVar2;
                if (j16 != 0) {
                    if (bVar != null) {
                        observableBoolean4 = bVar.M;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z = observableBoolean4.b;
                    } else {
                        z = false;
                    }
                    if (j16 != 0) {
                        if (z) {
                            j32 = 2251945850961920L;
                        } else {
                            j32 = 1125972925480960L;
                        }
                        j31 = j15 | j32;
                    } else {
                        j31 = j15;
                    }
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    if (z) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    if (z) {
                        dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                    } else {
                        dimension8 = 0.0f;
                    }
                    long j3111111111111 = j31;
                    f3 = dimension8;
                    j17 = j3111111111111;
                } else {
                    f3 = 0.0f;
                    j17 = j15;
                    i4 = 0;
                    i5 = 0;
                    z = false;
                }
                j18 = j17;
                if ((j17 & 786944) == 0) {
                    str13 = null;
                } else {
                    if (bVar != null) {
                        observableField3 = bVar.x;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                }
                j19 = j18 & 787460;
                str8 = str13;
                if (j19 != 0) {
                    if (bVar != null) {
                        observableBoolean3 = bVar.D;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z8 = observableBoolean3.b;
                    } else {
                        z8 = false;
                    }
                    if (j19 != 0) {
                        if (z8) {
                            j18 |= 536870912;
                        } else {
                            j18 |= 268435456;
                        }
                    }
                    long j3111111111112 = j18;
                    z2 = z8;
                    j20 = j3111111111112;
                } else {
                    j20 = j18;
                    z2 = false;
                }
                if ((j20 & 788480) != 0) {
                    j25 = j20;
                    if (bVar != null) {
                        observableBoolean2 = bVar.I;
                        list2 = bVar.N;
                    } else {
                        observableBoolean2 = null;
                        list2 = null;
                    }
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    } else {
                        z7 = false;
                    }
                    if ((j25 & 562949953421312L) != 0) {
                        if (z7) {
                            j30 = 33554432;
                        } else {
                            j30 = 16777216;
                        }
                        j25 |= j30;
                    }
                    if ((j25 & 281474976710656L) != 0) {
                        if (z7) {
                            j29 = 2199023255552L;
                        } else {
                            j29 = FileUtils.ONE_TB;
                        }
                        j25 |= j29;
                    }
                    if ((j25 & 788480) != 0) {
                        if (z7) {
                            j28 = 36037593111986176L;
                        } else {
                            j28 = 18018796555993088L;
                        }
                        j25 |= j28;
                    }
                    if ((j25 & 34359738368L) != 0) {
                        if (z7) {
                            j27 = 9007199254740992L;
                        } else {
                            j27 = 4503599627370496L;
                        }
                        j25 |= j27;
                    }
                    if ((j25 & 17179869184L) != 0) {
                        if (z7) {
                            j26 = 576460752303423488L;
                        } else {
                            j26 = 288230376151711744L;
                        }
                        j25 |= j26;
                    }
                    if (list2 != null) {
                        zIsEmpty = list2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j25 & 788480) != 0) {
                        if (zIsEmpty) {
                            j25 |= 562984313159680L;
                        } else {
                            j25 |= 281492156579840L;
                        }
                    }
                    if ((j25 & 786432) != 0) {
                        if (zIsEmpty) {
                            j25 |= 144256475320025088L;
                        } else {
                            j25 |= j6;
                        }
                    }
                    z3 = z7;
                    frameLayout = this.R;
                    if (z3) {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                    } else {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension6 = resources.getDimension(i19);
                    if (z3) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    if ((j25 & 786432) != 0) {
                        f4 = dimension6;
                        dlsTextView = this.N;
                        if (zIsEmpty != 0) {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.q.dimen_0dp;
                        } else {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                        }
                        dimension = resources2.getDimension(i20);
                        view = this.Y;
                        if (zIsEmpty != 0) {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                        } else {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                        }
                        if (zIsEmpty != 0) {
                            i21 = 8;
                        } else {
                            i21 = 0;
                        }
                        List list1110 = list2;
                        f2 = dimension7;
                        long j3111111111113 = j25;
                        i15 = i21;
                        list = list1110;
                        j20 = j3111111111113;
                    } else {
                        f4 = dimension6;
                        i9 = i9;
                        dimension = 0.0f;
                        j20 = j25;
                        i15 = 0;
                        list = list2;
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                    f4 = 0.0f;
                    dimension = 0.0f;
                    i15 = 0;
                    list = null;
                    z3 = false;
                    zIsEmpty = false;
                    i9 = 0;
                }
                j21 = j20 & j5;
                j22 = j20;
                if (j21 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j21 != 0) {
                        if (z6) {
                            j24 = 2149580800L;
                        } else {
                            j24 = 1074790400;
                        }
                        j23 = j22 | j24;
                    } else {
                        j23 = j22;
                    }
                    if (z6) {
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    if (z6) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    long j3111111111114 = j23;
                    i16 = i18;
                    i2 = i17;
                    j20 = j3111111111114;
                } else {
                    i16 = 0;
                    i2 = 0;
                }
                if ((j20 & j4) != 0) {
                    j7 = j20;
                    if (bVar != null) {
                        observableField2 = bVar.G;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j7 = j20;
                }
                if ((j7 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    str2 = str14;
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str2 = str14;
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                j5 = 790528;
            }
            if ((j2 & 786432) != 0) {
                j6 = 72128237660012544L;
                arrayList = null;
                lVar = null;
                eVar = null;
                arrayList2 = null;
                h1Var = null;
                nVarA = null;
            } else {
                j6 = 72128237660012544L;
                arrayList = null;
                lVar = null;
                eVar = null;
                arrayList2 = null;
                h1Var = null;
                nVarA = null;
            }
            if ((j2 & 786496) != 0) {
                j15 = j2;
                if (bVar != null) {
                    observableField5 = bVar.K;
                } else {
                    observableField5 = null;
                }
                R(6, observableField5);
                if (observableField5 != null) {
                }
                if ((j15 & 786560) != 0) {
                    if (bVar != null) {
                        observableField4 = bVar.f55302m;
                    } else {
                        observableField4 = null;
                    }
                    str = str12;
                    R(7, observableField4);
                    if (observableField4 != null) {
                    }
                    j16 = j15 & 786688;
                    dVar = dVar2;
                    if (j16 != 0) {
                        if (bVar != null) {
                            observableBoolean4 = bVar.M;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(8, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z = observableBoolean4.b;
                        } else {
                            z = false;
                        }
                        if (j16 != 0) {
                            if (z) {
                                j32 = 2251945850961920L;
                            } else {
                                j32 = 1125972925480960L;
                            }
                            j31 = j15 | j32;
                        } else {
                            j31 = j15;
                        }
                        if (z) {
                            i4 = 8;
                        } else {
                            i4 = 0;
                        }
                        if (z) {
                            i5 = 0;
                        } else {
                            i5 = 8;
                        }
                        if (z) {
                            dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                        } else {
                            dimension8 = 0.0f;
                        }
                        long j3111111111115 = j31;
                        f3 = dimension8;
                        j17 = j3111111111115;
                    } else {
                        f3 = 0.0f;
                        j17 = j15;
                        i4 = 0;
                        i5 = 0;
                        z = false;
                    }
                    j18 = j17;
                    if ((j17 & 786944) == 0) {
                        str13 = null;
                    } else {
                        if (bVar != null) {
                            observableField3 = bVar.x;
                        } else {
                            observableField3 = null;
                        }
                        R(9, observableField3);
                        if (observableField3 != null) {
                            str13 = (String) observableField3.e();
                        } else {
                            str13 = null;
                        }
                    }
                    j19 = j18 & 787460;
                    str8 = str13;
                    if (j19 != 0) {
                        if (bVar != null) {
                            observableBoolean3 = bVar.D;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(10, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z8 = observableBoolean3.b;
                        } else {
                            z8 = false;
                        }
                        if (j19 != 0) {
                            if (z8) {
                                j18 |= 536870912;
                            } else {
                                j18 |= 268435456;
                            }
                        }
                        long j3111111111116 = j18;
                        z2 = z8;
                        j20 = j3111111111116;
                    } else {
                        j20 = j18;
                        z2 = false;
                    }
                    if ((j20 & 788480) != 0) {
                        j25 = j20;
                        if (bVar != null) {
                            observableBoolean2 = bVar.I;
                            list2 = bVar.N;
                        } else {
                            observableBoolean2 = null;
                            list2 = null;
                        }
                        R(11, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z7 = observableBoolean2.b;
                        } else {
                            z7 = false;
                        }
                        if ((j25 & 562949953421312L) != 0) {
                            if (z7) {
                                j30 = 33554432;
                            } else {
                                j30 = 16777216;
                            }
                            j25 |= j30;
                        }
                        if ((j25 & 281474976710656L) != 0) {
                            if (z7) {
                                j29 = 2199023255552L;
                            } else {
                                j29 = FileUtils.ONE_TB;
                            }
                            j25 |= j29;
                        }
                        if ((j25 & 788480) != 0) {
                            if (z7) {
                                j28 = 36037593111986176L;
                            } else {
                                j28 = 18018796555993088L;
                            }
                            j25 |= j28;
                        }
                        if ((j25 & 34359738368L) != 0) {
                            if (z7) {
                                j27 = 9007199254740992L;
                            } else {
                                j27 = 4503599627370496L;
                            }
                            j25 |= j27;
                        }
                        if ((j25 & 17179869184L) != 0) {
                            if (z7) {
                                j26 = 576460752303423488L;
                            } else {
                                j26 = 288230376151711744L;
                            }
                            j25 |= j26;
                        }
                        if (list2 != null) {
                            zIsEmpty = list2.isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if ((j25 & 788480) != 0) {
                            if (zIsEmpty) {
                                j25 |= 562984313159680L;
                            } else {
                                j25 |= 281492156579840L;
                            }
                        }
                        if ((j25 & 786432) != 0) {
                            if (zIsEmpty) {
                                j25 |= 144256475320025088L;
                            } else {
                                j25 |= j6;
                            }
                        }
                        z3 = z7;
                        frameLayout = this.R;
                        if (z3) {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                        } else {
                            resources = frameLayout.getResources();
                            i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                        }
                        dimension6 = resources.getDimension(i19);
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        if ((j25 & 786432) != 0) {
                            f4 = dimension6;
                            dlsTextView = this.N;
                            if (zIsEmpty != 0) {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.q.dimen_0dp;
                            } else {
                                resources2 = dlsTextView.getResources();
                                i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                            }
                            dimension = resources2.getDimension(i20);
                            view = this.Y;
                            if (zIsEmpty != 0) {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                            } else {
                                dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                            }
                            if (zIsEmpty != 0) {
                                i21 = 8;
                            } else {
                                i21 = 0;
                            }
                            List list1111 = list2;
                            f2 = dimension7;
                            long j3111111111117 = j25;
                            i15 = i21;
                            list = list1111;
                            j20 = j3111111111117;
                        } else {
                            f4 = dimension6;
                            i9 = i9;
                            dimension = 0.0f;
                            j20 = j25;
                            i15 = 0;
                            list = list2;
                            f2 = 0.0f;
                        }
                    } else {
                        f2 = 0.0f;
                        f4 = 0.0f;
                        dimension = 0.0f;
                        i15 = 0;
                        list = null;
                        z3 = false;
                        zIsEmpty = false;
                        i9 = 0;
                    }
                    j21 = j20 & j5;
                    j22 = j20;
                    if (j21 != 0) {
                        if (bVar != null) {
                            observableBoolean = bVar.F;
                        } else {
                            observableBoolean = null;
                        }
                        R(12, observableBoolean);
                        if (observableBoolean != null) {
                            z6 = observableBoolean.b;
                        } else {
                            z6 = false;
                        }
                        if (j21 != 0) {
                            if (z6) {
                                j24 = 2149580800L;
                            } else {
                                j24 = 1074790400;
                            }
                            j23 = j22 | j24;
                        } else {
                            j23 = j22;
                        }
                        if (z6) {
                            i17 = 8;
                        } else {
                            i17 = 0;
                        }
                        if (z6) {
                            i18 = 0;
                        } else {
                            i18 = 8;
                        }
                        long j3111111111118 = j23;
                        i16 = i18;
                        i2 = i17;
                        j20 = j3111111111118;
                    } else {
                        i16 = 0;
                        i2 = 0;
                    }
                    if ((j20 & j4) != 0) {
                        j7 = j20;
                        if (bVar != null) {
                            observableField2 = bVar.G;
                        } else {
                            observableField2 = null;
                        }
                        R(14, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j7 & j3) != 0) {
                            if (bVar != null) {
                                observableField = bVar.s;
                            } else {
                                observableField = null;
                            }
                            str2 = str14;
                            R(15, observableField);
                            if (observableField != null) {
                            }
                            if ((j7 & 917504) != 0) {
                                if (bVar != null) {
                                    observableInt = bVar.T;
                                } else {
                                    observableInt = null;
                                }
                                str16 = str15;
                                R(17, observableInt);
                                if (observableInt != null) {
                                    i6 = i14;
                                    str4 = str11;
                                    i3 = i15;
                                    i7 = observableInt.b;
                                }
                                i8 = i16;
                                str9 = str16;
                            } else {
                                str16 = str15;
                            }
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = 0;
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str2 = str14;
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        j7 = j20;
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str = str12;
                }
                j16 = j15 & 786688;
                dVar = dVar2;
                if (j16 != 0) {
                    if (bVar != null) {
                        observableBoolean4 = bVar.M;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z = observableBoolean4.b;
                    } else {
                        z = false;
                    }
                    if (j16 != 0) {
                        if (z) {
                            j32 = 2251945850961920L;
                        } else {
                            j32 = 1125972925480960L;
                        }
                        j31 = j15 | j32;
                    } else {
                        j31 = j15;
                    }
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    if (z) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    if (z) {
                        dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                    } else {
                        dimension8 = 0.0f;
                    }
                    long j3111111111119 = j31;
                    f3 = dimension8;
                    j17 = j3111111111119;
                } else {
                    f3 = 0.0f;
                    j17 = j15;
                    i4 = 0;
                    i5 = 0;
                    z = false;
                }
                j18 = j17;
                if ((j17 & 786944) == 0) {
                    str13 = null;
                } else {
                    if (bVar != null) {
                        observableField3 = bVar.x;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                }
                j19 = j18 & 787460;
                str8 = str13;
                if (j19 != 0) {
                    if (bVar != null) {
                        observableBoolean3 = bVar.D;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z8 = observableBoolean3.b;
                    } else {
                        z8 = false;
                    }
                    if (j19 != 0) {
                        if (z8) {
                            j18 |= 536870912;
                        } else {
                            j18 |= 268435456;
                        }
                    }
                    long j31111111111110 = j18;
                    z2 = z8;
                    j20 = j31111111111110;
                } else {
                    j20 = j18;
                    z2 = false;
                }
                if ((j20 & 788480) != 0) {
                    j25 = j20;
                    if (bVar != null) {
                        observableBoolean2 = bVar.I;
                        list2 = bVar.N;
                    } else {
                        observableBoolean2 = null;
                        list2 = null;
                    }
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    } else {
                        z7 = false;
                    }
                    if ((j25 & 562949953421312L) != 0) {
                        if (z7) {
                            j30 = 33554432;
                        } else {
                            j30 = 16777216;
                        }
                        j25 |= j30;
                    }
                    if ((j25 & 281474976710656L) != 0) {
                        if (z7) {
                            j29 = 2199023255552L;
                        } else {
                            j29 = FileUtils.ONE_TB;
                        }
                        j25 |= j29;
                    }
                    if ((j25 & 788480) != 0) {
                        if (z7) {
                            j28 = 36037593111986176L;
                        } else {
                            j28 = 18018796555993088L;
                        }
                        j25 |= j28;
                    }
                    if ((j25 & 34359738368L) != 0) {
                        if (z7) {
                            j27 = 9007199254740992L;
                        } else {
                            j27 = 4503599627370496L;
                        }
                        j25 |= j27;
                    }
                    if ((j25 & 17179869184L) != 0) {
                        if (z7) {
                            j26 = 576460752303423488L;
                        } else {
                            j26 = 288230376151711744L;
                        }
                        j25 |= j26;
                    }
                    if (list2 != null) {
                        zIsEmpty = list2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j25 & 788480) != 0) {
                        if (zIsEmpty) {
                            j25 |= 562984313159680L;
                        } else {
                            j25 |= 281492156579840L;
                        }
                    }
                    if ((j25 & 786432) != 0) {
                        if (zIsEmpty) {
                            j25 |= 144256475320025088L;
                        } else {
                            j25 |= j6;
                        }
                    }
                    z3 = z7;
                    frameLayout = this.R;
                    if (z3) {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                    } else {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension6 = resources.getDimension(i19);
                    if (z3) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    if ((j25 & 786432) != 0) {
                        f4 = dimension6;
                        dlsTextView = this.N;
                        if (zIsEmpty != 0) {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.q.dimen_0dp;
                        } else {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                        }
                        dimension = resources2.getDimension(i20);
                        view = this.Y;
                        if (zIsEmpty != 0) {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                        } else {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                        }
                        if (zIsEmpty != 0) {
                            i21 = 8;
                        } else {
                            i21 = 0;
                        }
                        List list1112 = list2;
                        f2 = dimension7;
                        long j31111111111111 = j25;
                        i15 = i21;
                        list = list1112;
                        j20 = j31111111111111;
                    } else {
                        f4 = dimension6;
                        i9 = i9;
                        dimension = 0.0f;
                        j20 = j25;
                        i15 = 0;
                        list = list2;
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                    f4 = 0.0f;
                    dimension = 0.0f;
                    i15 = 0;
                    list = null;
                    z3 = false;
                    zIsEmpty = false;
                    i9 = 0;
                }
                j21 = j20 & j5;
                j22 = j20;
                if (j21 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j21 != 0) {
                        if (z6) {
                            j24 = 2149580800L;
                        } else {
                            j24 = 1074790400;
                        }
                        j23 = j22 | j24;
                    } else {
                        j23 = j22;
                    }
                    if (z6) {
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    if (z6) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    long j31111111111112 = j23;
                    i16 = i18;
                    i2 = i17;
                    j20 = j31111111111112;
                } else {
                    i16 = 0;
                    i2 = 0;
                }
                if ((j20 & j4) != 0) {
                    j7 = j20;
                    if (bVar != null) {
                        observableField2 = bVar.G;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j7 = j20;
                }
                if ((j7 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    str2 = str14;
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str2 = str14;
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                j15 = j2;
            }
            if ((j15 & 786560) != 0) {
                if (bVar != null) {
                    observableField4 = bVar.f55302m;
                } else {
                    observableField4 = null;
                }
                str = str12;
                R(7, observableField4);
                if (observableField4 != null) {
                }
                j16 = j15 & 786688;
                dVar = dVar2;
                if (j16 != 0) {
                    if (bVar != null) {
                        observableBoolean4 = bVar.M;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(8, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z = observableBoolean4.b;
                    } else {
                        z = false;
                    }
                    if (j16 != 0) {
                        if (z) {
                            j32 = 2251945850961920L;
                        } else {
                            j32 = 1125972925480960L;
                        }
                        j31 = j15 | j32;
                    } else {
                        j31 = j15;
                    }
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    if (z) {
                        i5 = 0;
                    } else {
                        i5 = 8;
                    }
                    if (z) {
                        dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                    } else {
                        dimension8 = 0.0f;
                    }
                    long j31111111111113 = j31;
                    f3 = dimension8;
                    j17 = j31111111111113;
                } else {
                    f3 = 0.0f;
                    j17 = j15;
                    i4 = 0;
                    i5 = 0;
                    z = false;
                }
                j18 = j17;
                if ((j17 & 786944) == 0) {
                    str13 = null;
                } else {
                    if (bVar != null) {
                        observableField3 = bVar.x;
                    } else {
                        observableField3 = null;
                    }
                    R(9, observableField3);
                    if (observableField3 != null) {
                        str13 = (String) observableField3.e();
                    } else {
                        str13 = null;
                    }
                }
                j19 = j18 & 787460;
                str8 = str13;
                if (j19 != 0) {
                    if (bVar != null) {
                        observableBoolean3 = bVar.D;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(10, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z8 = observableBoolean3.b;
                    } else {
                        z8 = false;
                    }
                    if (j19 != 0) {
                        if (z8) {
                            j18 |= 536870912;
                        } else {
                            j18 |= 268435456;
                        }
                    }
                    long j31111111111114 = j18;
                    z2 = z8;
                    j20 = j31111111111114;
                } else {
                    j20 = j18;
                    z2 = false;
                }
                if ((j20 & 788480) != 0) {
                    j25 = j20;
                    if (bVar != null) {
                        observableBoolean2 = bVar.I;
                        list2 = bVar.N;
                    } else {
                        observableBoolean2 = null;
                        list2 = null;
                    }
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z7 = observableBoolean2.b;
                    } else {
                        z7 = false;
                    }
                    if ((j25 & 562949953421312L) != 0) {
                        if (z7) {
                            j30 = 33554432;
                        } else {
                            j30 = 16777216;
                        }
                        j25 |= j30;
                    }
                    if ((j25 & 281474976710656L) != 0) {
                        if (z7) {
                            j29 = 2199023255552L;
                        } else {
                            j29 = FileUtils.ONE_TB;
                        }
                        j25 |= j29;
                    }
                    if ((j25 & 788480) != 0) {
                        if (z7) {
                            j28 = 36037593111986176L;
                        } else {
                            j28 = 18018796555993088L;
                        }
                        j25 |= j28;
                    }
                    if ((j25 & 34359738368L) != 0) {
                        if (z7) {
                            j27 = 9007199254740992L;
                        } else {
                            j27 = 4503599627370496L;
                        }
                        j25 |= j27;
                    }
                    if ((j25 & 17179869184L) != 0) {
                        if (z7) {
                            j26 = 576460752303423488L;
                        } else {
                            j26 = 288230376151711744L;
                        }
                        j25 |= j26;
                    }
                    if (list2 != null) {
                        zIsEmpty = list2.isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if ((j25 & 788480) != 0) {
                        if (zIsEmpty) {
                            j25 |= 562984313159680L;
                        } else {
                            j25 |= 281492156579840L;
                        }
                    }
                    if ((j25 & 786432) != 0) {
                        if (zIsEmpty) {
                            j25 |= 144256475320025088L;
                        } else {
                            j25 |= j6;
                        }
                    }
                    z3 = z7;
                    frameLayout = this.R;
                    if (z3) {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                    } else {
                        resources = frameLayout.getResources();
                        i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                    }
                    dimension6 = resources.getDimension(i19);
                    if (z3) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    if ((j25 & 786432) != 0) {
                        f4 = dimension6;
                        dlsTextView = this.N;
                        if (zIsEmpty != 0) {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.q.dimen_0dp;
                        } else {
                            resources2 = dlsTextView.getResources();
                            i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                        }
                        dimension = resources2.getDimension(i20);
                        view = this.Y;
                        if (zIsEmpty != 0) {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                        } else {
                            dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                        }
                        if (zIsEmpty != 0) {
                            i21 = 8;
                        } else {
                            i21 = 0;
                        }
                        List list1113 = list2;
                        f2 = dimension7;
                        long j31111111111115 = j25;
                        i15 = i21;
                        list = list1113;
                        j20 = j31111111111115;
                    } else {
                        f4 = dimension6;
                        i9 = i9;
                        dimension = 0.0f;
                        j20 = j25;
                        i15 = 0;
                        list = list2;
                        f2 = 0.0f;
                    }
                } else {
                    f2 = 0.0f;
                    f4 = 0.0f;
                    dimension = 0.0f;
                    i15 = 0;
                    list = null;
                    z3 = false;
                    zIsEmpty = false;
                    i9 = 0;
                }
                j21 = j20 & j5;
                j22 = j20;
                if (j21 != 0) {
                    if (bVar != null) {
                        observableBoolean = bVar.F;
                    } else {
                        observableBoolean = null;
                    }
                    R(12, observableBoolean);
                    if (observableBoolean != null) {
                        z6 = observableBoolean.b;
                    } else {
                        z6 = false;
                    }
                    if (j21 != 0) {
                        if (z6) {
                            j24 = 2149580800L;
                        } else {
                            j24 = 1074790400;
                        }
                        j23 = j22 | j24;
                    } else {
                        j23 = j22;
                    }
                    if (z6) {
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    if (z6) {
                        i18 = 0;
                    } else {
                        i18 = 8;
                    }
                    long j31111111111116 = j23;
                    i16 = i18;
                    i2 = i17;
                    j20 = j31111111111116;
                } else {
                    i16 = 0;
                    i2 = 0;
                }
                if ((j20 & j4) != 0) {
                    j7 = j20;
                    if (bVar != null) {
                        observableField2 = bVar.G;
                    } else {
                        observableField2 = null;
                    }
                    R(14, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j7 & j3) != 0) {
                        if (bVar != null) {
                            observableField = bVar.s;
                        } else {
                            observableField = null;
                        }
                        str2 = str14;
                        R(15, observableField);
                        if (observableField != null) {
                        }
                        if ((j7 & 917504) != 0) {
                            if (bVar != null) {
                                observableInt = bVar.T;
                            } else {
                                observableInt = null;
                            }
                            str16 = str15;
                            R(17, observableInt);
                            if (observableInt != null) {
                                i6 = i14;
                                str4 = str11;
                                i3 = i15;
                                i7 = observableInt.b;
                            }
                            i8 = i16;
                            str9 = str16;
                        } else {
                            str16 = str15;
                        }
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = 0;
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str2 = str14;
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    j7 = j20;
                }
                if ((j7 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    str2 = str14;
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str2 = str14;
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                str = str12;
            }
            j16 = j15 & 786688;
            dVar = dVar2;
            if (j16 != 0) {
                if (bVar != null) {
                    observableBoolean4 = bVar.M;
                } else {
                    observableBoolean4 = null;
                }
                R(8, observableBoolean4);
                if (observableBoolean4 != null) {
                    z = observableBoolean4.b;
                } else {
                    z = false;
                }
                if (j16 != 0) {
                    if (z) {
                        j32 = 2251945850961920L;
                    } else {
                        j32 = 1125972925480960L;
                    }
                    j31 = j15 | j32;
                } else {
                    j31 = j15;
                }
                if (z) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                if (z) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                if (z) {
                    dimension8 = this.C.getResources().getDimension(in.swiggy.android.q.irctc_v2_header_shimmer_height);
                } else {
                    dimension8 = 0.0f;
                }
                long j31111111111117 = j31;
                f3 = dimension8;
                j17 = j31111111111117;
            } else {
                f3 = 0.0f;
                j17 = j15;
                i4 = 0;
                i5 = 0;
                z = false;
            }
            j18 = j17;
            if ((j17 & 786944) == 0) {
                str13 = null;
            } else {
                if (bVar != null) {
                    observableField3 = bVar.x;
                } else {
                    observableField3 = null;
                }
                R(9, observableField3);
                if (observableField3 != null) {
                    str13 = (String) observableField3.e();
                } else {
                    str13 = null;
                }
            }
            j19 = j18 & 787460;
            str8 = str13;
            if (j19 != 0) {
                if (bVar != null) {
                    observableBoolean3 = bVar.D;
                } else {
                    observableBoolean3 = null;
                }
                R(10, observableBoolean3);
                if (observableBoolean3 != null) {
                    z8 = observableBoolean3.b;
                } else {
                    z8 = false;
                }
                if (j19 != 0) {
                    if (z8) {
                        j18 |= 536870912;
                    } else {
                        j18 |= 268435456;
                    }
                }
                long j31111111111118 = j18;
                z2 = z8;
                j20 = j31111111111118;
            } else {
                j20 = j18;
                z2 = false;
            }
            if ((j20 & 788480) != 0) {
                j25 = j20;
                if (bVar != null) {
                    observableBoolean2 = bVar.I;
                    list2 = bVar.N;
                } else {
                    observableBoolean2 = null;
                    list2 = null;
                }
                R(11, observableBoolean2);
                if (observableBoolean2 != null) {
                    z7 = observableBoolean2.b;
                } else {
                    z7 = false;
                }
                if ((j25 & 562949953421312L) != 0) {
                    if (z7) {
                        j30 = 33554432;
                    } else {
                        j30 = 16777216;
                    }
                    j25 |= j30;
                }
                if ((j25 & 281474976710656L) != 0) {
                    if (z7) {
                        j29 = 2199023255552L;
                    } else {
                        j29 = FileUtils.ONE_TB;
                    }
                    j25 |= j29;
                }
                if ((j25 & 788480) != 0) {
                    if (z7) {
                        j28 = 36037593111986176L;
                    } else {
                        j28 = 18018796555993088L;
                    }
                    j25 |= j28;
                }
                if ((j25 & 34359738368L) != 0) {
                    if (z7) {
                        j27 = 9007199254740992L;
                    } else {
                        j27 = 4503599627370496L;
                    }
                    j25 |= j27;
                }
                if ((j25 & 17179869184L) != 0) {
                    if (z7) {
                        j26 = 576460752303423488L;
                    } else {
                        j26 = 288230376151711744L;
                    }
                    j25 |= j26;
                }
                if (list2 != null) {
                    zIsEmpty = list2.isEmpty();
                } else {
                    zIsEmpty = false;
                }
                if ((j25 & 788480) != 0) {
                    if (zIsEmpty) {
                        j25 |= 562984313159680L;
                    } else {
                        j25 |= 281492156579840L;
                    }
                }
                if ((j25 & 786432) != 0) {
                    if (zIsEmpty) {
                        j25 |= 144256475320025088L;
                    } else {
                        j25 |= j6;
                    }
                }
                z3 = z7;
                frameLayout = this.R;
                if (z3) {
                    resources = frameLayout.getResources();
                    i19 = in.swiggy.android.commonsui.ui.g.dimen_13dp;
                } else {
                    resources = frameLayout.getResources();
                    i19 = in.swiggy.android.commonapp.f.dimen_24dp;
                }
                dimension6 = resources.getDimension(i19);
                if (z3) {
                    i9 = 0;
                } else {
                    i9 = 8;
                }
                if ((j25 & 786432) != 0) {
                    f4 = dimension6;
                    dlsTextView = this.N;
                    if (zIsEmpty != 0) {
                        resources2 = dlsTextView.getResources();
                        i20 = in.swiggy.android.q.dimen_0dp;
                    } else {
                        resources2 = dlsTextView.getResources();
                        i20 = in.swiggy.android.docamerapaybill.b.dimen_18dp;
                    }
                    dimension = resources2.getDimension(i20);
                    view = this.Y;
                    if (zIsEmpty != 0) {
                        dimension7 = view.getResources().getDimension(in.swiggy.android.q.dimen_0dp);
                    } else {
                        dimension7 = view.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_18dp);
                    }
                    if (zIsEmpty != 0) {
                        i21 = 8;
                    } else {
                        i21 = 0;
                    }
                    List list1114 = list2;
                    f2 = dimension7;
                    long j31111111111119 = j25;
                    i15 = i21;
                    list = list1114;
                    j20 = j31111111111119;
                } else {
                    f4 = dimension6;
                    i9 = i9;
                    dimension = 0.0f;
                    j20 = j25;
                    i15 = 0;
                    list = list2;
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
                f4 = 0.0f;
                dimension = 0.0f;
                i15 = 0;
                list = null;
                z3 = false;
                zIsEmpty = false;
                i9 = 0;
            }
            j21 = j20 & j5;
            j22 = j20;
            if (j21 != 0) {
                if (bVar != null) {
                    observableBoolean = bVar.F;
                } else {
                    observableBoolean = null;
                }
                R(12, observableBoolean);
                if (observableBoolean != null) {
                    z6 = observableBoolean.b;
                } else {
                    z6 = false;
                }
                if (j21 != 0) {
                    if (z6) {
                        j24 = 2149580800L;
                    } else {
                        j24 = 1074790400;
                    }
                    j23 = j22 | j24;
                } else {
                    j23 = j22;
                }
                if (z6) {
                    i17 = 8;
                } else {
                    i17 = 0;
                }
                if (z6) {
                    i18 = 0;
                } else {
                    i18 = 8;
                }
                long j311111111111110 = j23;
                i16 = i18;
                i2 = i17;
                j20 = j311111111111110;
            } else {
                i16 = 0;
                i2 = 0;
            }
            if ((j20 & j4) != 0) {
                j7 = j20;
                if (bVar != null) {
                    observableField2 = bVar.G;
                } else {
                    observableField2 = null;
                }
                R(14, observableField2);
                if (observableField2 != null) {
                }
                if ((j7 & j3) != 0) {
                    if (bVar != null) {
                        observableField = bVar.s;
                    } else {
                        observableField = null;
                    }
                    str2 = str14;
                    R(15, observableField);
                    if (observableField != null) {
                    }
                    if ((j7 & 917504) != 0) {
                        if (bVar != null) {
                            observableInt = bVar.T;
                        } else {
                            observableInt = null;
                        }
                        str16 = str15;
                        R(17, observableInt);
                        if (observableInt != null) {
                            i6 = i14;
                            str4 = str11;
                            i3 = i15;
                            i7 = observableInt.b;
                        }
                        i8 = i16;
                        str9 = str16;
                    } else {
                        str16 = str15;
                    }
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = 0;
                    i8 = i16;
                    str9 = str16;
                } else {
                    str2 = str14;
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                j7 = j20;
            }
            if ((j7 & j3) != 0) {
                if (bVar != null) {
                    observableField = bVar.s;
                } else {
                    observableField = null;
                }
                str2 = str14;
                R(15, observableField);
                if (observableField != null) {
                }
                if ((j7 & 917504) != 0) {
                    if (bVar != null) {
                        observableInt = bVar.T;
                    } else {
                        observableInt = null;
                    }
                    str16 = str15;
                    R(17, observableInt);
                    if (observableInt != null) {
                        i6 = i14;
                        str4 = str11;
                        i3 = i15;
                        i7 = observableInt.b;
                    }
                    i8 = i16;
                    str9 = str16;
                } else {
                    str16 = str15;
                }
                i6 = i14;
                str4 = str11;
                i3 = i15;
                i7 = 0;
                i8 = i16;
                str9 = str16;
            } else {
                str2 = str14;
            }
            if ((j7 & 917504) != 0) {
                if (bVar != null) {
                    observableInt = bVar.T;
                } else {
                    observableInt = null;
                }
                str16 = str15;
                R(17, observableInt);
                if (observableInt != null) {
                    i6 = i14;
                    str4 = str11;
                    i3 = i15;
                    i7 = observableInt.b;
                }
                i8 = i16;
                str9 = str16;
            } else {
                str16 = str15;
            }
            i6 = i14;
            str4 = str11;
            i3 = i15;
            i7 = 0;
            i8 = i16;
            str9 = str16;
        } else {
            j3 = 819200;
            j4 = 802816;
            j5 = 790528;
            j6 = 72128237660012544L;
            dimension = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            j7 = j2;
            eVar = null;
            h1Var = null;
            dVar = null;
            str = null;
            i2 = 0;
            i3 = 0;
            arrayList = null;
            lVar = null;
            i4 = 0;
            nVarA = null;
            i5 = 0;
            arrayList2 = null;
            str2 = null;
            i6 = 0;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            drawable = null;
            str7 = null;
            z = false;
            z2 = false;
            str8 = null;
            list = null;
            z3 = false;
            zIsEmpty = false;
            str9 = null;
            i7 = 0;
            i8 = 0;
            i9 = 0;
        }
        if ((j7 & 524288) != 0) {
            HashMap map3 = (HashMap) in.swiggy.android.mvvm.q.f57889g.getF87262a();
            map = (HashMap) in.swiggy.android.mvvm.q.f57890h.getF87262a();
            map2 = map3;
        } else {
            map = null;
            map2 = null;
        }
        if ((j7 & 536870912) != 0) {
            i10 = i2;
            ObservableBoolean observableBoolean5 = bVar != null ? bVar.E : null;
            str10 = str;
            R(2, observableBoolean5);
            z4 = observableBoolean5 != null ? observableBoolean5.b : false;
            if ((j7 & 2251799813685248L) != 0) {
                if (bVar != null) {
                    list = bVar.N;
                }
                if (list != null) {
                    zIsEmpty = list.isEmpty();
                }
                if ((j7 & 788480) != 0) {
                    j14 = j7;
                } else if (zIsEmpty) {
                    j14 = j7 | 562984313159680L;
                } else {
                    j14 = j7 | 281492156579840L;
                }
                if ((j14 & 786432) != 0) {
                    j8 = j14;
                } else if (zIsEmpty) {
                    j8 = j14 | 144256475320025088L;
                } else {
                    j8 = j14 | j6;
                }
                z5 = !zIsEmpty;
            } else {
                j8 = j7;
                z5 = false;
            }
            j9 = j8 & 787460;
            if (j9 == 0) {
                i11 = 0;
            } else {
                if (!z2) {
                    z4 = false;
                }
                if (j9 != 0) {
                    if (z4) {
                        j13 = 134217728;
                    } else {
                        j13 = 67108864;
                    }
                    j8 |= j13;
                }
                if (z4) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
            }
            j10 = j8 & 786688;
            if (j10 != 0) {
                if (!z) {
                    z5 = false;
                }
                if (j10 != 0) {
                    if (z5) {
                        j12 = 35184372088832L;
                    } else {
                        j12 = 17592186044416L;
                    }
                    j8 |= j12;
                }
                if (z5) {
                    i13 = 0;
                } else {
                    i13 = 8;
                }
                i12 = i13;
            } else {
                i12 = 0;
            }
            if ((j8 & 562949953421312L) != 0) {
                linearLayout2 = this.W;
                if (z3) {
                    dimension2 = linearLayout2.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_20dp);
                } else {
                    dimension2 = linearLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_30dp);
                }
            } else {
                dimension2 = 0.0f;
            }
            if ((j8 & 281474976710656L) != 0) {
                linearLayout = this.W;
                if (z3) {
                    dimension3 = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_13dp);
                } else {
                    dimension3 = linearLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp);
                }
            } else {
                dimension3 = 0.0f;
            }
            if ((j8 & 34359738368L) != 0) {
                recyclerView2 = this.O;
                if (z3) {
                    dimension4 = recyclerView2.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_20dp);
                } else {
                    dimension4 = recyclerView2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_30dp);
                }
            } else {
                dimension4 = 0.0f;
            }
            if ((j8 & 17179869184L) != 0) {
                recyclerView = this.O;
                if (z3) {
                    dimension5 = recyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_13dp);
                } else {
                    dimension5 = recyclerView.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp);
                }
            } else {
                dimension5 = 0.0f;
            }
            j11 = j8 & 788480;
            if (j11 != 0) {
                if (zIsEmpty) {
                    dimension5 = dimension4;
                }
                if (!zIsEmpty) {
                    dimension2 = dimension3;
                }
                f5 = dimension2;
            } else {
                dimension5 = 0.0f;
                f5 = 0.0f;
            }
            if ((j8 & 786432) != 0) {
                com.facebook.appevents.c.o0(this.w, h1Var);
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, arrayList2);
                this.z.a0(nVarA);
                in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.D, eVar);
                kotlin.jvm.internal.m.d(this.X, i3);
                kotlin.jvm.internal.m.j0(this.Y, f2);
                com.facebook.appevents.c.o0(this.I, h1Var);
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.J, arrayList2);
                kotlin.jvm.internal.m.j0(this.N, dimension);
                in.swiggy.android.commonsui.bindingadapters.g.m0(this.O, lVar);
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.O, arrayList);
            }
            if ((j8 & 524288) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map2, true, false, null, null, 0, 0, null, false, null);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.J, map2, true, false, null, null, 0, 0, null, false, null);
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.L, true, -0.32f);
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.N, true, -0.4f);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.O, map, false, false, null, null, 0, 0, null, false, null);
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.P, true, -0.4f);
            }
            if ((j8 & 786688) != 0) {
                kotlin.jvm.internal.m.d(this.z.f10142e, i4);
                constraintLayout = this.C;
                constraintLayout.getClass();
                ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    height = constraintLayout.getHeight();
                    numValueOf = Integer.valueOf(height);
                    if (height > 0) {
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        iB = num.intValue();
                    } else {
                        iB = kotlin.math.c.b(f3);
                    }
                } else {
                    iB = -2;
                }
                layoutParams.height = iB;
                constraintLayout.setLayoutParams(layoutParams);
                kotlin.jvm.internal.m.d(this.R, i12);
                shimmerFrameLayout = this.S;
                shimmerFrameLayout.getClass();
                shimmerFrameLayout.stopShimmer();
                if (z) {
                    shimmerFrameLayout.startShimmer();
                }
                kotlin.jvm.internal.m.d(this.U, i5);
                kotlin.jvm.internal.m.d(this.V, i5);
                shimmerFrameLayout2 = this.V;
                shimmerFrameLayout2.getClass();
                shimmerFrameLayout2.stopShimmer();
                if (z) {
                    shimmerFrameLayout2.startShimmer();
                }
                kotlin.jvm.internal.m.d(this.J, i4);
                kotlin.jvm.internal.m.d(this.M, i4);
                kotlin.jvm.internal.m.d(this.N, i4);
                kotlin.jvm.internal.m.d(this.O, i4);
            }
            if ((j8 & 786560) != 0) {
                this.z.Z(dVar);
            }
            if ((j8 & 786496) != 0) {
                ImageView imageView = this.A;
                com.google.android.play.core.splitinstall.l.J(imageView, str10, com.bumptech.glide.e.q(imageView.getContext(), AbstractC0233r.bg_irctc_v2_header), BucketKey$BucketKeyValue.PASSIVE);
            }
            if ((j8 & j5) != 0) {
                kotlin.jvm.internal.m.d(this.B, i10);
                kotlin.jvm.internal.m.d(this.C, i8);
            }
            if ((j8 & 917504) != 0) {
                ConstraintLayout constraintLayout2 = this.B;
                _COROUTINE.a.D(constraintLayout2, constraintLayout2.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_32dp), i7);
            }
            if ((j8 & j3) != 0) {
                this.E.setText(str9);
            }
            if (j11 != 0) {
                kotlin.jvm.internal.m.j0(this.R, f4);
                in.swiggy.android.network.interceptors.v.F(this.W, f5);
                kotlin.jvm.internal.m.d(this.L, i9);
                kotlin.jvm.internal.m.j0(this.O, dimension5);
            }
            if ((j8 & 787460) != 0) {
                kotlin.jvm.internal.m.d(this.T, i11);
            }
            if ((j8 & 786944) != 0) {
                this.F.setText(str8);
            }
            if ((j8 & 851968) != 0) {
                com.google.android.play.core.splitinstall.l.J(this.G, str7, drawable, BucketKey$BucketKeyValue.PASSIVE);
            }
            if ((j8 & 786464) != 0) {
                this.H.setText(str6);
            }
            if ((j8 & 786440) != 0) {
                ImageView imageView2 = this.K;
                com.google.android.play.core.splitinstall.l.J(imageView2, str5, com.bumptech.glide.e.q(imageView2.getContext(), AbstractC0233r.bg_irctc_v2_header), BucketKey$BucketKeyValue.PASSIVE);
            }
            if ((j8 & 786448) != 0) {
                com.bumptech.glide.d.y0(this.L, str4);
            }
            if ((j8 & 786433) != 0) {
                com.bumptech.glide.d.y0(this.N, str3);
            }
            if ((j8 & 786434) != 0) {
                androidx.compose.foundation.text.contextmenu.internal.z.L(this.O, i6);
            }
            if ((j8 & j4) != 0) {
                com.bumptech.glide.d.y0(this.P, str2);
            }
            this.z.h();
        }
        str10 = str;
        i10 = i2;
        if ((j7 & 2251799813685248L) != 0) {
            if (bVar != null) {
                list = bVar.N;
            }
            if (list != null) {
                zIsEmpty = list.isEmpty();
            }
            if ((j7 & 788480) != 0) {
                j14 = j7;
            } else if (zIsEmpty) {
                j14 = j7 | 562984313159680L;
            } else {
                j14 = j7 | 281492156579840L;
            }
            if ((j14 & 786432) != 0) {
                j8 = j14;
            } else if (zIsEmpty) {
                j8 = j14 | 144256475320025088L;
            } else {
                j8 = j14 | j6;
            }
            z5 = !zIsEmpty;
        } else {
            j8 = j7;
            z5 = false;
        }
        j9 = j8 & 787460;
        if (j9 == 0) {
            i11 = 0;
        } else {
            if (!z2) {
                z4 = false;
            }
            if (j9 != 0) {
                if (z4) {
                    j13 = 134217728;
                } else {
                    j13 = 67108864;
                }
                j8 |= j13;
            }
            if (z4) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        j10 = j8 & 786688;
        if (j10 != 0) {
            if (!z) {
                z5 = false;
            }
            if (j10 != 0) {
                if (z5) {
                    j12 = 35184372088832L;
                } else {
                    j12 = 17592186044416L;
                }
                j8 |= j12;
            }
            if (z5) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            i12 = i13;
        } else {
            i12 = 0;
        }
        if ((j8 & 562949953421312L) != 0) {
            linearLayout2 = this.W;
            if (z3) {
                dimension2 = linearLayout2.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_20dp);
            } else {
                dimension2 = linearLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_30dp);
            }
        } else {
            dimension2 = 0.0f;
        }
        if ((j8 & 281474976710656L) != 0) {
            linearLayout = this.W;
            if (z3) {
                dimension3 = linearLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            } else {
                dimension3 = linearLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp);
            }
        } else {
            dimension3 = 0.0f;
        }
        if ((j8 & 34359738368L) != 0) {
            recyclerView2 = this.O;
            if (z3) {
                dimension4 = recyclerView2.getResources().getDimension(in.swiggy.android.docamerapaybill.b.dimen_20dp);
            } else {
                dimension4 = recyclerView2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_30dp);
            }
        } else {
            dimension4 = 0.0f;
        }
        if ((j8 & 17179869184L) != 0) {
            recyclerView = this.O;
            if (z3) {
                dimension5 = recyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            } else {
                dimension5 = recyclerView.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_24dp);
            }
        } else {
            dimension5 = 0.0f;
        }
        j11 = j8 & 788480;
        if (j11 != 0) {
            if (zIsEmpty) {
                dimension5 = dimension4;
            }
            if (!zIsEmpty) {
                dimension2 = dimension3;
            }
            f5 = dimension2;
        } else {
            dimension5 = 0.0f;
            f5 = 0.0f;
        }
        if ((j8 & 786432) != 0) {
            com.facebook.appevents.c.o0(this.w, h1Var);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, arrayList2);
            this.z.a0(nVarA);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.D, eVar);
            kotlin.jvm.internal.m.d(this.X, i3);
            kotlin.jvm.internal.m.j0(this.Y, f2);
            com.facebook.appevents.c.o0(this.I, h1Var);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.J, arrayList2);
            kotlin.jvm.internal.m.j0(this.N, dimension);
            in.swiggy.android.commonsui.bindingadapters.g.m0(this.O, lVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.O, arrayList);
        }
        if ((j8 & 524288) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map2, true, false, null, null, 0, 0, null, false, null);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.J, map2, true, false, null, null, 0, 0, null, false, null);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.L, true, -0.32f);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.N, true, -0.4f);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.O, map, false, false, null, null, 0, 0, null, false, null);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.j(this.P, true, -0.4f);
        }
        if ((j8 & 786688) != 0) {
            kotlin.jvm.internal.m.d(this.z.f10142e, i4);
            constraintLayout = this.C;
            constraintLayout.getClass();
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                height = constraintLayout.getHeight();
                numValueOf = Integer.valueOf(height);
                if (height > 0) {
                    num = numValueOf;
                } else {
                    num = null;
                }
                if (num != null) {
                    iB = num.intValue();
                } else {
                    iB = kotlin.math.c.b(f3);
                }
            } else {
                iB = -2;
            }
            layoutParams2.height = iB;
            constraintLayout.setLayoutParams(layoutParams2);
            kotlin.jvm.internal.m.d(this.R, i12);
            shimmerFrameLayout = this.S;
            shimmerFrameLayout.getClass();
            shimmerFrameLayout.stopShimmer();
            if (z) {
                shimmerFrameLayout.startShimmer();
            }
            kotlin.jvm.internal.m.d(this.U, i5);
            kotlin.jvm.internal.m.d(this.V, i5);
            shimmerFrameLayout2 = this.V;
            shimmerFrameLayout2.getClass();
            shimmerFrameLayout2.stopShimmer();
            if (z) {
                shimmerFrameLayout2.startShimmer();
            }
            kotlin.jvm.internal.m.d(this.J, i4);
            kotlin.jvm.internal.m.d(this.M, i4);
            kotlin.jvm.internal.m.d(this.N, i4);
            kotlin.jvm.internal.m.d(this.O, i4);
        }
        if ((j8 & 786560) != 0) {
            this.z.Z(dVar);
        }
        if ((j8 & 786496) != 0) {
            ImageView imageView3 = this.A;
            com.google.android.play.core.splitinstall.l.J(imageView3, str10, com.bumptech.glide.e.q(imageView3.getContext(), AbstractC0233r.bg_irctc_v2_header), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j8 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.B, i10);
            kotlin.jvm.internal.m.d(this.C, i8);
        }
        if ((j8 & 917504) != 0) {
            ConstraintLayout constraintLayout3 = this.B;
            _COROUTINE.a.D(constraintLayout3, constraintLayout3.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_32dp), i7);
        }
        if ((j8 & j3) != 0) {
            this.E.setText(str9);
        }
        if (j11 != 0) {
            kotlin.jvm.internal.m.j0(this.R, f4);
            in.swiggy.android.network.interceptors.v.F(this.W, f5);
            kotlin.jvm.internal.m.d(this.L, i9);
            kotlin.jvm.internal.m.j0(this.O, dimension5);
        }
        if ((j8 & 787460) != 0) {
            kotlin.jvm.internal.m.d(this.T, i11);
        }
        if ((j8 & 786944) != 0) {
            this.F.setText(str8);
        }
        if ((j8 & 851968) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.G, str7, drawable, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j8 & 786464) != 0) {
            this.H.setText(str6);
        }
        if ((j8 & 786440) != 0) {
            ImageView imageView4 = this.K;
            com.google.android.play.core.splitinstall.l.J(imageView4, str5, com.bumptech.glide.e.q(imageView4.getContext(), AbstractC0233r.bg_irctc_v2_header), BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((j8 & 786448) != 0) {
            com.bumptech.glide.d.y0(this.L, str4);
        }
        if ((j8 & 786433) != 0) {
            com.bumptech.glide.d.y0(this.N, str3);
        }
        if ((j8 & 786434) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.O, i6);
        }
        if ((j8 & j4) != 0) {
            com.bumptech.glide.d.y0(this.P, str2);
        }
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.c0 != 0) {
                    return true;
                }
                return this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.c0 = 524288L;
        }
        this.z.t();
        C();
    }
}
