package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class z extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final l0 A;
    public in.swiggy.android.dash.timeline.list.viewModel.m B;
    public final ConstraintLayout C;
    public final CardView D;
    public final RecyclerView E;
    public final ImageView F;
    public long G;
    public final FrameLayout w;
    public final k0 x;
    public final View y;
    public final i0 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        H = zVar;
        zVar.Q(0, new String[]{"layout_icon_and_text", "layout_timeline_top_view", "layout_timeline_header_only_title"}, new int[]{5, 6, 7}, new int[]{in.swiggy.android.dash.i.layout_icon_and_text, in.swiggy.android.dash.i.layout_timeline_top_view, in.swiggy.android.dash.i.layout_timeline_header_only_title});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.sentinal, 8);
        sparseIntArray.put(in.swiggy.android.dash.h.barrier, 9);
        sparseIntArray.put(in.swiggy.android.dash.h.side_barrier, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(androidx.databinding.g gVar, View view) {
        super(25, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, H, I);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        k0 k0Var = (k0) objArrX[7];
        View view2 = (View) objArrX[8];
        i0 i0Var = (i0) objArrX[5];
        l0 l0Var = (l0) objArrX[6];
        this.w = frameLayout;
        this.x = k0Var;
        this.y = view2;
        this.z = i0Var;
        this.A = l0Var;
        this.G = -1L;
        frameLayout.setTag(null);
        if (k0Var != null) {
            k0Var.f10148k = this;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        CardView cardView = (CardView) objArrX[2];
        this.D = cardView;
        cardView.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        this.E = recyclerView;
        recyclerView.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.F = imageView;
        imageView.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
        }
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
                    this.G |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 16777216;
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
        this.A.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dash.timeline.list.viewModel.m) obj;
        synchronized (this) {
            this.G |= 33554432;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014c  */
    /* JADX WARN: Code duplicated, block: B:102:0x014f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x015b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0160  */
    /* JADX WARN: Code duplicated, block: B:112:0x0169  */
    /* JADX WARN: Code duplicated, block: B:113:0x0170  */
    /* JADX WARN: Code duplicated, block: B:117:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x017b  */
    /* JADX WARN: Code duplicated, block: B:119:0x017e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0185  */
    /* JADX WARN: Code duplicated, block: B:124:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x018e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0193  */
    /* JADX WARN: Code duplicated, block: B:130:0x019c  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:152:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01df  */
    /* JADX WARN: Code duplicated, block: B:157:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x020a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Code duplicated, block: B:171:0x020f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0218  */
    /* JADX WARN: Code duplicated, block: B:175:0x021b  */
    /* JADX WARN: Code duplicated, block: B:177:0x021f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0229  */
    /* JADX WARN: Code duplicated, block: B:182:0x022d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0232  */
    /* JADX WARN: Code duplicated, block: B:187:0x023b  */
    /* JADX WARN: Code duplicated, block: B:188:0x023e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x024b  */
    /* JADX WARN: Code duplicated, block: B:195:0x0250  */
    /* JADX WARN: Code duplicated, block: B:198:0x0259  */
    /* JADX WARN: Code duplicated, block: B:199:0x0260  */
    /* JADX WARN: Code duplicated, block: B:201:0x0266  */
    /* JADX WARN: Code duplicated, block: B:204:0x026f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x0271  */
    /* JADX WARN: Code duplicated, block: B:207:0x0276  */
    /* JADX WARN: Code duplicated, block: B:210:0x027f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0286  */
    /* JADX WARN: Code duplicated, block: B:215:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x0291  */
    /* JADX WARN: Code duplicated, block: B:218:0x0296  */
    /* JADX WARN: Code duplicated, block: B:221:0x029f  */
    /* JADX WARN: Code duplicated, block: B:222:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:226:0x02af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:229:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:232:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:233:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:237:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:239:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:242:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:244:0x0305  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0105  */
    /* JADX WARN: Code duplicated, block: B:78:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:82:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0122  */
    /* JADX WARN: Code duplicated, block: B:88:0x0125  */
    /* JADX WARN: Code duplicated, block: B:91:0x012d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0134  */
    /* JADX WARN: Code duplicated, block: B:95:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x013d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0143  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:244:0x0305
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dash.databinding.z.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.z.p() || this.A.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 67108864L;
        }
        this.z.t();
        this.A.t();
        this.x.t();
        C();
    }
}
