package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonsui.ui.view.NonScrollableRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends androidx.databinding.z {
    public static final androidx.work.impl.model.z Q;
    public static final SparseIntArray R;
    public final DlsTextView A;
    public final RecyclerView B;
    public final DlsTextView C;
    public final DlsTextView D;
    public final DlsTextView E;
    public final DlsTextView F;
    public final View G;
    public final View H;
    public final i0 I;
    public final l0 J;
    public final TextView K;
    public in.swiggy.android.dash.timeline.list.viewModel.j L;
    public final ConstraintLayout M;
    public final ConstraintLayout N;
    public final g0 O;
    public long P;
    public final ConstraintLayout w;
    public final ImageView x;
    public final ConstraintLayout y;
    public final NonScrollableRecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(20);
        Q = zVar;
        zVar.Q(0, new String[]{"layout_icon_and_text", "layout_timeline_top_view"}, new int[]{14, 15}, new int[]{in.swiggy.android.dash.i.layout_icon_and_text, in.swiggy.android.dash.i.layout_timeline_top_view});
        zVar.Q(13, new String[]{"layout_confirm_cart_payment"}, new int[]{16}, new int[]{in.swiggy.android.dash.i.layout_confirm_cart_payment});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.sentinal, 17);
        sparseIntArray.put(in.swiggy.android.dash.h.frameLayout, 18);
        sparseIntArray.put(in.swiggy.android.dash.h.separator, 19);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(34, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 20, Q, R);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        ImageView imageView = (ImageView) objArrX[9];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[7];
        NonScrollableRecyclerView nonScrollableRecyclerView = (NonScrollableRecyclerView) objArrX[11];
        DlsTextView dlsTextView = (DlsTextView) objArrX[12];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[8];
        DlsTextView dlsTextView4 = (DlsTextView) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[13];
        DlsTextView dlsTextView5 = (DlsTextView) objArrX[6];
        View view2 = (View) objArrX[17];
        View view3 = (View) objArrX[19];
        i0 i0Var = (i0) objArrX[14];
        l0 l0Var = (l0) objArrX[15];
        TextView textView = (TextView) objArrX[10];
        this.w = constraintLayout;
        this.x = imageView;
        this.y = constraintLayout2;
        this.z = nonScrollableRecyclerView;
        this.A = dlsTextView;
        this.B = recyclerView;
        this.C = dlsTextView2;
        this.D = dlsTextView3;
        this.E = dlsTextView4;
        this.F = dlsTextView5;
        this.G = view2;
        this.H = view3;
        this.I = i0Var;
        this.J = l0Var;
        this.K = textView;
        this.P = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        constraintLayout2.setTag(null);
        nonScrollableRecyclerView.setTag(null);
        dlsTextView.setTag(null);
        recyclerView.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[0];
        this.M = constraintLayout3;
        constraintLayout3.setTag(null);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[1];
        this.N = constraintLayout4;
        constraintLayout4.setTag(null);
        g0 g0Var = (g0) objArrX[16];
        this.O = g0Var;
        if (g0Var != null) {
            g0Var.f10148k = this;
        }
        dlsTextView4.setTag(null);
        frameLayout.setTag(null);
        dlsTextView5.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
        }
        if (l0Var != null) {
            l0Var.f10148k = this;
        }
        textView.setTag(null);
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
                    this.P |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 8589934592L;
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
        this.J.J(lifecycleOwner);
        this.O.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.L = (in.swiggy.android.dash.timeline.list.viewModel.j) obj;
        synchronized (this) {
            this.P |= 17179869184L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:196:0x02e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:199:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:202:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:207:0x0300 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0302  */
    /* JADX WARN: Code duplicated, block: B:210:0x0307  */
    /* JADX WARN: Code duplicated, block: B:213:0x0311  */
    /* JADX WARN: Code duplicated, block: B:214:0x0314  */
    /* JADX WARN: Code duplicated, block: B:218:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x031f  */
    /* JADX WARN: Code duplicated, block: B:221:0x0324  */
    /* JADX WARN: Code duplicated, block: B:224:0x032e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0335  */
    /* JADX WARN: Code duplicated, block: B:229:0x033f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:230:0x0341  */
    /* JADX WARN: Code duplicated, block: B:232:0x0346  */
    /* JADX WARN: Code duplicated, block: B:235:0x0350  */
    /* JADX WARN: Code duplicated, block: B:236:0x0357  */
    /* JADX WARN: Code duplicated, block: B:240:0x0361 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:241:0x0363  */
    /* JADX WARN: Code duplicated, block: B:243:0x0368  */
    /* JADX WARN: Code duplicated, block: B:246:0x0372  */
    /* JADX WARN: Code duplicated, block: B:247:0x0379  */
    /* JADX WARN: Code duplicated, block: B:251:0x0383 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0385  */
    /* JADX WARN: Code duplicated, block: B:254:0x038a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0394  */
    /* JADX WARN: Code duplicated, block: B:258:0x039b  */
    /* JADX WARN: Code duplicated, block: B:262:0x03a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:265:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:268:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:269:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:273:0x03c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:274:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:276:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:279:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:280:0x03df  */
    /* JADX WARN: Code duplicated, block: B:284:0x03e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:285:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:287:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:290:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:291:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:295:0x0406 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:296:0x0408  */
    /* JADX WARN: Code duplicated, block: B:298:0x040d  */
    /* JADX WARN: Code duplicated, block: B:301:0x0417  */
    /* JADX WARN: Code duplicated, block: B:302:0x041a  */
    /* JADX WARN: Code duplicated, block: B:306:0x0423 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:307:0x0425  */
    /* JADX WARN: Code duplicated, block: B:309:0x042a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0101  */
    /* JADX WARN: Code duplicated, block: B:312:0x0434  */
    /* JADX WARN: Code duplicated, block: B:313:0x043b  */
    /* JADX WARN: Code duplicated, block: B:317:0x0445 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x0447  */
    /* JADX WARN: Code duplicated, block: B:320:0x044c  */
    /* JADX WARN: Code duplicated, block: B:323:0x0456  */
    /* JADX WARN: Code duplicated, block: B:324:0x045d  */
    /* JADX WARN: Code duplicated, block: B:328:0x0467 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:329:0x0469  */
    /* JADX WARN: Code duplicated, block: B:331:0x046e  */
    /* JADX WARN: Code duplicated, block: B:334:0x0478  */
    /* JADX WARN: Code duplicated, block: B:335:0x047b  */
    /* JADX WARN: Code duplicated, block: B:339:0x0484 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:340:0x0486  */
    /* JADX WARN: Code duplicated, block: B:341:0x0489  */
    /* JADX WARN: Code duplicated, block: B:344:0x0492  */
    /* JADX WARN: Code duplicated, block: B:346:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x015b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b0  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:317:0x0445
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dash.databinding.x.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.I.p() || this.J.p() || this.O.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = 34359738368L;
        }
        this.I.t();
        this.J.t();
        this.O.t();
        C();
    }
}
