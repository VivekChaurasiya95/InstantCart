package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public final l0 A;
    public in.swiggy.android.dash.timeline.list.viewModel.o B;
    public final ConstraintLayout C;
    public final ConstraintLayout D;
    public final View E;
    public final ImageView F;
    public long G;
    public final FrameLayout w;
    public final View x;
    public final i0 y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        H = zVar;
        zVar.Q(0, new String[]{"layout_icon_and_text", "layout_timeline_top_view"}, new int[]{6, 7}, new int[]{in.swiggy.android.dash.i.layout_icon_and_text, in.swiggy.android.dash.i.layout_timeline_top_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.sentinal, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(23, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, H, I);
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        View view2 = (View) objArrX[8];
        i0 i0Var = (i0) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        l0 l0Var = (l0) objArrX[7];
        this.w = frameLayout;
        this.x = view2;
        this.y = i0Var;
        this.z = dlsTextView;
        this.A = l0Var;
        this.G = -1L;
        frameLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[2];
        this.D = constraintLayout2;
        constraintLayout2.setTag(null);
        View view3 = (View) objArrX[3];
        this.E = view3;
        view3.setTag(null);
        ImageView imageView = (ImageView) objArrX[4];
        this.F = imageView;
        imageView.setTag(null);
        if (i0Var != null) {
            i0Var.f10148k = this;
        }
        dlsTextView.setTag(null);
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dash.timeline.list.viewModel.o) obj;
        synchronized (this) {
            this.G |= 8388608;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0155  */
    /* JADX WARN: Code duplicated, block: B:102:0x015c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0169  */
    /* JADX WARN: Code duplicated, block: B:108:0x016c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0175  */
    /* JADX WARN: Code duplicated, block: B:112:0x0178  */
    /* JADX WARN: Code duplicated, block: B:115:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0181  */
    /* JADX WARN: Code duplicated, block: B:118:0x0186  */
    /* JADX WARN: Code duplicated, block: B:121:0x0190  */
    /* JADX WARN: Code duplicated, block: B:122:0x0193  */
    /* JADX WARN: Code duplicated, block: B:126:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x019e  */
    /* JADX WARN: Code duplicated, block: B:128:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:157:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0206  */
    /* JADX WARN: Code duplicated, block: B:163:0x020e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0215  */
    /* JADX WARN: Code duplicated, block: B:168:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0221  */
    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX WARN: Code duplicated, block: B:171:0x0226  */
    /* JADX WARN: Code duplicated, block: B:174:0x0230  */
    /* JADX WARN: Code duplicated, block: B:175:0x0237  */
    /* JADX WARN: Code duplicated, block: B:179:0x0241 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x0243  */
    /* JADX WARN: Code duplicated, block: B:182:0x0248  */
    /* JADX WARN: Code duplicated, block: B:185:0x0252  */
    /* JADX WARN: Code duplicated, block: B:186:0x0255  */
    /* JADX WARN: Code duplicated, block: B:190:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x0260  */
    /* JADX WARN: Code duplicated, block: B:193:0x0265  */
    /* JADX WARN: Code duplicated, block: B:196:0x026f  */
    /* JADX WARN: Code duplicated, block: B:197:0x0276  */
    /* JADX WARN: Code duplicated, block: B:201:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x0282  */
    /* JADX WARN: Code duplicated, block: B:204:0x0287  */
    /* JADX WARN: Code duplicated, block: B:207:0x0291  */
    /* JADX WARN: Code duplicated, block: B:208:0x0298  */
    /* JADX WARN: Code duplicated, block: B:212:0x02a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:215:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:223:0x02bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:225:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:228:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:230:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:72:0x0101  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x010a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0119  */
    /* JADX WARN: Code duplicated, block: B:82:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x0139  */
    /* JADX WARN: Code duplicated, block: B:92:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:98:0x014b  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:225:0x02c4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 1134
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.dash.databinding.b0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
                    return true;
                }
                return this.y.p() || this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 16777216L;
        }
        this.y.t();
        this.A.t();
        C();
    }
}
