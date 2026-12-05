package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.ui.view.NonScrollableRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z N;
    public static final SparseIntArray O;
    public final ConstraintLayout A;
    public final FrameLayout B;
    public final View C;
    public final i0 D;
    public final DlsTextView E;
    public final l0 F;
    public in.swiggy.android.dash.timeline.list.viewModel.w G;
    public final ConstraintLayout H;
    public final DlsTextView I;
    public final ConstraintLayout J;
    public final ImageView K;
    public final g0 L;
    public long M;
    public final ConstraintLayout w;
    public final DlsTextView x;
    public final NonScrollableRecyclerView y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(16);
        N = zVar;
        zVar.Q(0, new String[]{"layout_icon_and_text", "layout_timeline_top_view"}, new int[]{11, 12}, new int[]{in.swiggy.android.dash.i.layout_icon_and_text, in.swiggy.android.dash.i.layout_timeline_top_view});
        zVar.Q(8, new String[]{"layout_confirm_cart_payment"}, new int[]{13}, new int[]{in.swiggy.android.dash.i.layout_confirm_cart_payment});
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.sentinal, 14);
        sparseIntArray.put(in.swiggy.android.dash.h.barrier, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(androidx.databinding.g gVar, View view) {
        super(30, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, N, O);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[9];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        NonScrollableRecyclerView nonScrollableRecyclerView = (NonScrollableRecyclerView) objArrX[7];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[3];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[8];
        View view2 = (View) objArrX[14];
        i0 i0Var = (i0) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        l0 l0Var = (l0) objArrX[12];
        this.w = constraintLayout;
        this.x = dlsTextView;
        this.y = nonScrollableRecyclerView;
        this.z = frameLayout;
        this.A = constraintLayout2;
        this.B = frameLayout2;
        this.C = view2;
        this.D = i0Var;
        this.E = dlsTextView2;
        this.F = l0Var;
        this.M = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        nonScrollableRecyclerView.setTag(null);
        frameLayout.setTag(null);
        constraintLayout2.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        this.H = constraintLayout3;
        constraintLayout3.setTag(null);
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[10];
        this.I = dlsTextView3;
        dlsTextView3.setTag(null);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[2];
        this.J = constraintLayout4;
        constraintLayout4.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.K = imageView;
        imageView.setTag(null);
        g0 g0Var = (g0) objArrX[13];
        this.L = g0Var;
        if (g0Var != null) {
            g0Var.f10148k = this;
        }
        frameLayout2.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
        }
        dlsTextView2.setTag(null);
        if (l0Var != null) {
            l0Var.f10148k = this;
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
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 536870912;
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
        this.D.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
        this.L.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.dash.timeline.list.viewModel.w) obj;
        synchronized (this) {
            this.M |= FileUtils.ONE_GB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:155:0x0242 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0244  */
    /* JADX WARN: Code duplicated, block: B:158:0x0249  */
    /* JADX WARN: Code duplicated, block: B:160:0x0251  */
    /* JADX WARN: Code duplicated, block: B:163:0x025a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x025c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0263  */
    /* JADX WARN: Code duplicated, block: B:169:0x026a  */
    /* JADX WARN: Code duplicated, block: B:16:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:170:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0276 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0278  */
    /* JADX WARN: Code duplicated, block: B:177:0x027d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0286  */
    /* JADX WARN: Code duplicated, block: B:181:0x028d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0298  */
    /* JADX WARN: Code duplicated, block: B:188:0x029d  */
    /* JADX WARN: Code duplicated, block: B:191:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:196:0x02b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:199:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:202:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:203:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:207:0x02d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:210:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:213:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:214:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:218:0x02f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:221:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:224:0x0306  */
    /* JADX WARN: Code duplicated, block: B:225:0x030d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0316 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x0318  */
    /* JADX WARN: Code duplicated, block: B:232:0x031d  */
    /* JADX WARN: Code duplicated, block: B:235:0x0326  */
    /* JADX WARN: Code duplicated, block: B:236:0x0329  */
    /* JADX WARN: Code duplicated, block: B:240:0x0332 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x0334  */
    /* JADX WARN: Code duplicated, block: B:243:0x0339  */
    /* JADX WARN: Code duplicated, block: B:246:0x0342  */
    /* JADX WARN: Code duplicated, block: B:247:0x0345  */
    /* JADX WARN: Code duplicated, block: B:251:0x034e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0350  */
    /* JADX WARN: Code duplicated, block: B:254:0x0355  */
    /* JADX WARN: Code duplicated, block: B:257:0x035e  */
    /* JADX WARN: Code duplicated, block: B:258:0x0365  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:262:0x036e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x0370  */
    /* JADX WARN: Code duplicated, block: B:265:0x0375  */
    /* JADX WARN: Code duplicated, block: B:268:0x037e  */
    /* JADX WARN: Code duplicated, block: B:269:0x0385  */
    /* JADX WARN: Code duplicated, block: B:273:0x038e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x0390  */
    /* JADX WARN: Code duplicated, block: B:276:0x0395  */
    /* JADX WARN: Code duplicated, block: B:279:0x039e  */
    /* JADX WARN: Code duplicated, block: B:280:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:284:0x03aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:287:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:290:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:291:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:295:0x03c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:296:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:297:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:300:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:301:0x040c  */
    /* JADX WARN: Code duplicated, block: B:50:0x011e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:90:0x018d  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a8  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:297:0x03cb
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dash.databinding.e0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.M != 0) {
                    return true;
                }
                return this.D.p() || this.F.p() || this.L.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 2147483648L;
        }
        this.D.t();
        this.F.t();
        this.L.t();
        C();
    }
}
