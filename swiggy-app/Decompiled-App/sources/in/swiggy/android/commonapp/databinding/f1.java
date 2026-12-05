package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.filters_kit.FilterUiType;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class f1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z Q;
    public static final SparseIntArray R;
    public final View A;
    public final in.swiggy.android.nux.databinding.d0 B;
    public final in.swiggy.android.viewmodelfactoryutils.databinding.a C;
    public final ConstraintLayout D;
    public final c1 E;
    public final FrameLayout F;
    public final FrameLayout G;
    public final in.swiggy.android.lottieloader.databinding.a H;
    public final FrameLayout I;
    public final androidx.compose.runtime.internal.b J;
    public final f7 K;
    public final g7 L;
    public final androidx.compose.runtime.internal.b M;
    public final androidx.compose.runtime.internal.b N;
    public in.swiggy.android.discovery.pageviewmodels.k O;
    public long P;
    public final x0 w;
    public final ConstraintLayout x;
    public final FrameLayout y;
    public final FrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(18);
        Q = zVar;
        zVar.Q(0, new String[]{"split_card_shimmer_layout", "split_card_shimmer_layout_ep", "lottie_loader_layout", "home_error_instamart_layout"}, new int[]{13, 14, 15, 16}, new int[]{in.swiggy.android.commonapp.i.split_card_shimmer_layout, in.swiggy.android.commonapp.i.split_card_shimmer_layout_ep, in.swiggy.android.lottieloader.n.lottie_loader_layout, in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout});
        zVar.Q(7, new String[]{"discovery_listing_container"}, new int[]{11}, new int[]{in.swiggy.android.commonapp.i.discovery_listing_container});
        zVar.Q(8, new String[]{"discovery_facet_bar"}, new int[]{12}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar});
        zVar.Q(9, new String[]{"v3_error_layout"}, new int[]{17}, new int[]{in.swiggy.android.nux.g.v3_error_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.non_scrollable_sticky_header_layout, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.split_card_listing_container, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.split_card_listing_container_ep, 6);
    }

    public f1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 18, Q, R);
        x0 x0Var = (x0) objArrX[12];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        FrameLayout frameLayout = (FrameLayout) objArrX[8];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[9];
        View view2 = (View) objArrX[10];
        in.swiggy.android.nux.databinding.d0 d0Var = (in.swiggy.android.nux.databinding.d0) objArrX[17];
        in.swiggy.android.viewmodelfactoryutils.databinding.a aVar = (in.swiggy.android.viewmodelfactoryutils.databinding.a) objArrX[16];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[7];
        c1 c1Var = (c1) objArrX[11];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[3];
        FrameLayout frameLayout4 = (FrameLayout) objArrX[5];
        in.swiggy.android.lottieloader.databinding.a aVar2 = (in.swiggy.android.lottieloader.databinding.a) objArrX[15];
        FrameLayout frameLayout5 = (FrameLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        f7 f7Var = (f7) objArrX[13];
        g7 g7Var = (g7) objArrX[14];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        super(23, view, gVar);
        this.w = x0Var;
        this.x = constraintLayout;
        this.y = frameLayout;
        this.z = frameLayout2;
        this.A = view2;
        this.B = d0Var;
        this.C = aVar;
        this.D = constraintLayout2;
        this.E = c1Var;
        this.F = frameLayout3;
        this.G = frameLayout4;
        this.H = aVar2;
        this.I = frameLayout5;
        this.J = bVar;
        this.K = f7Var;
        this.L = g7Var;
        this.M = bVar2;
        this.N = bVar3;
        this.P = -1L;
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        frameLayout.setTag(null);
        frameLayout2.setTag(null);
        view2.setTag(null);
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        if (aVar != null) {
            aVar.f10148k = this;
        }
        constraintLayout2.setTag(null);
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        frameLayout3.setTag(null);
        frameLayout4.setTag(null);
        if (aVar2 != null) {
            aVar2.f10148k = this;
        }
        frameLayout5.setTag(null);
        bVar.f6555e = this;
        if (f7Var != null) {
            f7Var.f10148k = this;
        }
        if (g7Var != null) {
            g7Var.f10148k = this;
        }
        bVar2.f6555e = this;
        bVar3.f6555e = this;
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
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.K.J(lifecycleOwner);
        this.L.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.O = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.P |= 8388608;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0181  */
    /* JADX WARN: Code duplicated, block: B:104:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0187  */
    /* JADX WARN: Code duplicated, block: B:106:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0191  */
    /* JADX WARN: Code duplicated, block: B:111:0x019b  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:129:0x01db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:144:0x0203  */
    /* JADX WARN: Code duplicated, block: B:145:0x020a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0212  */
    /* JADX WARN: Code duplicated, block: B:149:0x0215  */
    /* JADX WARN: Code duplicated, block: B:153:0x0221 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0223  */
    /* JADX WARN: Code duplicated, block: B:155:0x0226  */
    /* JADX WARN: Code duplicated, block: B:158:0x022f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0236  */
    /* JADX WARN: Code duplicated, block: B:160:0x0239  */
    /* JADX WARN: Code duplicated, block: B:163:0x0247 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0249  */
    /* JADX WARN: Code duplicated, block: B:166:0x024e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0258  */
    /* JADX WARN: Code duplicated, block: B:170:0x025b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0265 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0267  */
    /* JADX WARN: Code duplicated, block: B:177:0x026c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0276  */
    /* JADX WARN: Code duplicated, block: B:181:0x0279  */
    /* JADX WARN: Code duplicated, block: B:185:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x0285  */
    /* JADX WARN: Code duplicated, block: B:188:0x028c  */
    /* JADX WARN: Code duplicated, block: B:190:0x0295  */
    /* JADX WARN: Code duplicated, block: B:193:0x029f  */
    /* JADX WARN: Code duplicated, block: B:195:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:197:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:201:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:203:0x02b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02be  */
    /* JADX WARN: Code duplicated, block: B:206:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:209:0x02d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:212:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:215:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:219:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:220:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:222:0x02f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:225:0x0301  */
    /* JADX WARN: Code duplicated, block: B:228:0x030b  */
    /* JADX WARN: Code duplicated, block: B:230:0x0318  */
    /* JADX WARN: Code duplicated, block: B:232:0x032d  */
    /* JADX WARN: Code duplicated, block: B:235:0x035f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x0361  */
    /* JADX WARN: Code duplicated, block: B:237:0x036c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0381  */
    /* JADX WARN: Code duplicated, block: B:245:0x038d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x038f  */
    /* JADX WARN: Code duplicated, block: B:248:0x0394  */
    /* JADX WARN: Code duplicated, block: B:251:0x039e  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:256:0x03ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:259:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:262:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:263:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:265:0x03c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:266:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:269:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:270:0x0402  */
    /* JADX WARN: Code duplicated, block: B:271:0x041f  */
    /* JADX WARN: Code duplicated, block: B:272:0x044d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0112  */
    /* JADX WARN: Code duplicated, block: B:70:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x013c  */
    /* JADX WARN: Code duplicated, block: B:79:0x013f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:83:0x014a  */
    /* JADX WARN: Code duplicated, block: B:85:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0150  */
    /* JADX WARN: Code duplicated, block: B:88:0x0158  */
    /* JADX WARN: Code duplicated, block: B:91:0x0161  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164 A[PHI: r2
  0x0164: PHI (r2v31 long) = (r2v30 long), (r2v61 long) binds: [B:76:0x0138, B:89:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0170  */
    /* JADX WARN: Code duplicated, block: B:98:0x0176  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        in.swiggy.android.discovery.splitpage.s sVar;
        in.swiggy.android.lottieloader.l lVar;
        in.swiggy.android.viewmodelfactoryutils.f fVar;
        androidx.recyclerview.widget.i1 i1Var;
        FilterUiType filterUiType;
        in.swiggy.android.viewmodelfactoryutils.d dVar;
        in.swiggy.android.discovery.viewmodels.e eVar;
        ObservableBoolean observableBoolean;
        in.swiggy.android.discovery.usecases.o0 o0Var;
        in.swiggy.android.discovery.splitpage.i iVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean zV4;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        boolean z18;
        boolean z19;
        boolean z20;
        int i5;
        androidx.recyclerview.widget.i1 i1VarB5;
        FilterUiType filterUiType2;
        boolean z21;
        in.swiggy.android.discovery.splitpage.s sVar2;
        in.swiggy.android.viewmodelfactoryutils.f fVar2;
        ObservableBoolean observableBoolean2;
        int i6;
        int i7;
        in.swiggy.android.discovery.usecases.o oVarK4;
        in.swiggy.android.lottieloader.l lVar2;
        in.swiggy.android.lottieloader.l lVar3;
        boolean z22;
        long j8;
        ObservableBoolean observableBoolean3;
        long j9;
        ObservableBoolean observableBoolean4;
        in.swiggy.android.discovery.usecases.o0 o0VarT5;
        long j10;
        in.swiggy.android.discovery.splitpage.i iVar2;
        boolean z23;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        boolean z24;
        long j11;
        int i8;
        long j12;
        ObservableBoolean observableBoolean5;
        boolean z25;
        long j13;
        in.swiggy.android.discovery.splitpage.s sVar3;
        boolean z26;
        in.swiggy.android.discovery.splitpage.s sVar4;
        in.swiggy.android.discovery.viewmodels.e eVar2;
        boolean z27;
        boolean z28;
        in.swiggy.android.viewmodelfactoryutils.f fVarM4;
        long j14;
        boolean z29;
        long j15;
        ObservableField observableField;
        Integer num;
        boolean z30;
        FrameLayout frameLayout;
        Resources resources;
        int i9;
        long j16;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        in.swiggy.android.discovery.usecases.k1 k1VarO4;
        in.swiggy.android.discovery.usecases.y1 y1Var;
        ObservableField observableField2;
        ObservableField observableField3;
        Integer num2;
        ObservableField observableField4;
        long j17;
        boolean z31;
        int i10;
        ObservableBoolean observableBoolean9;
        boolean z32;
        long j18;
        in.swiggy.android.viewmodelfactoryutils.error.j jVarN4;
        ObservableField observableField5;
        ObservableBoolean observableBoolean10;
        synchronized (this) {
            j2 = this.P;
            this.P = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.O;
        long j19 = 32927702 & j2;
        boolean z33 = true;
        boolean z34 = false;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j19 != 0) {
            if ((j2 & 25174016) != 0) {
                in.swiggy.android.discovery.splitpage.b bVar = kVar != null ? (in.swiggy.android.discovery.splitpage.b) kVar.h2.getF87262a() : null;
                ObservableInt observableInt = bVar != null ? bVar.f42513f : null;
                j3 = 29360128;
                R(13, observableInt);
                if (observableInt != null) {
                    i5 = observableInt.b;
                }
                if ((j2 & 25165824) != 0 || kVar == null) {
                    i1VarB5 = null;
                    filterUiType2 = null;
                } else {
                    i1VarB5 = kVar.B5();
                    filterUiType2 = kVar.r;
                    if (filterUiType2 == null) {
                        Intrinsics.l("filterUiType");
                        throw null;
                    }
                }
                if ((j2 & 25165888) != 0) {
                    j4 = 27262976;
                    if (kVar != null) {
                        observableBoolean10 = kVar.h3;
                    } else {
                        observableBoolean10 = null;
                    }
                    R(6, observableBoolean10);
                    if (observableBoolean10 != null) {
                        z21 = observableBoolean10.b;
                    } else {
                        z21 = false;
                    }
                    z8 = !z21;
                } else {
                    j4 = 27262976;
                    z21 = false;
                    z8 = false;
                }
                if ((j2 & 26627990) != 0) {
                    if (kVar != null) {
                        o0VarT5 = kVar.t4();
                    } else {
                        o0VarT5 = null;
                    }
                    j5 = 26214400;
                    j10 = j2 & 25165954;
                    j6 = 335544320;
                    if (j10 != 0) {
                        if (o0VarT5 != null) {
                            observableField5 = o0VarT5.q2;
                        } else {
                            observableField5 = null;
                        }
                        R(1, observableField5);
                        if (observableField5 != null) {
                            iVar2 = (in.swiggy.android.discovery.splitpage.i) observableField5.e();
                        } else {
                            iVar2 = null;
                        }
                        if (iVar2 != null) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        if (j10 != 0) {
                            if (z23) {
                                j2 |= 4294967296L;
                            } else {
                                j2 |= 2147483648L;
                            }
                        }
                    } else {
                        iVar2 = null;
                        z23 = false;
                    }
                    if ((j2 & 25165824) != 0) {
                        if (o0VarT5 != null) {
                            jVarN4 = o0VarT5.n4();
                            z24 = o0VarT5.r2;
                        } else {
                            jVarN4 = null;
                            z24 = false;
                        }
                        if (jVarN4 != null) {
                            dVarC = jVarN4.c();
                        } else {
                            dVarC = null;
                        }
                    } else {
                        z33 = true;
                        dVarC = null;
                        z24 = false;
                    }
                    j11 = j2 & 25165840;
                    j7 = 25444352;
                    if (j11 == 0) {
                        i8 = 0;
                    } else {
                        if (o0VarT5 != null) {
                            observableBoolean9 = o0VarT5.a4;
                        } else {
                            observableBoolean9 = null;
                        }
                        R(4, observableBoolean9);
                        if (observableBoolean9 != null) {
                            z32 = observableBoolean9.b;
                        } else {
                            z32 = false;
                        }
                        if (j11 != 0) {
                            if (z32) {
                                j18 = 68719476736L;
                            } else {
                                j18 = 34359738368L;
                            }
                            j2 |= j18;
                        }
                        if (z32) {
                            i8 = 0;
                        } else {
                            i8 = 8;
                        }
                    }
                    j12 = j2 & 25165952;
                    if (j12 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean5 = o0VarT5.b4;
                        } else {
                            observableBoolean5 = null;
                        }
                        j17 = j2;
                        R(7, observableBoolean5);
                        if (observableBoolean5 != null) {
                            z31 = observableBoolean5.b;
                        } else {
                            z31 = false;
                        }
                        if (j12 != 0) {
                            if (z31) {
                                j17 |= FileUtils.ONE_TB;
                            } else {
                                j17 |= 549755813888L;
                            }
                        }
                        if (z31) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        z25 = z31;
                        long j20 = j17;
                        i7 = i10;
                        j2 = j20;
                    } else {
                        observableBoolean5 = null;
                        z25 = false;
                        i7 = 0;
                    }
                    if ((j2 & 25166080) != 0) {
                        observableBoolean2 = observableBoolean5;
                        if (o0VarT5 != null) {
                            observableField4 = o0VarT5.s2;
                        } else {
                            observableField4 = null;
                        }
                        j13 = j2;
                        R(8, observableField4);
                        if (observableField4 != null) {
                            sVar3 = (in.swiggy.android.discovery.splitpage.s) observableField4.e();
                        } else {
                            sVar3 = null;
                        }
                        if (sVar3 == null) {
                            z26 = z33;
                        }
                        if ((j13 & 25296900) != 0) {
                            if (o0VarT5 != null) {
                                k1VarO4 = o0VarT5.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var = k1VarO4.C;
                            } else {
                                y1Var = null;
                            }
                            if ((j13 & 25165828) != 0) {
                                sVar4 = sVar3;
                                if (y1Var != null) {
                                    observableField3 = y1Var.f43033m;
                                } else {
                                    observableField3 = null;
                                }
                                z2 = z26;
                                R(2, observableField3);
                                if (observableField3 != null) {
                                    num2 = (Integer) observableField3.e();
                                } else {
                                    num2 = null;
                                }
                                if (androidx.databinding.z.F(num2) == 0) {
                                    z27 = z33;
                                }
                                if ((j13 & 25296896) == 0) {
                                    eVar2 = null;
                                } else {
                                    if (y1Var != null) {
                                        observableField2 = y1Var.f43029i;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    if (observableField2 != null) {
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                                    } else {
                                        eVar2 = null;
                                    }
                                }
                            } else {
                                sVar4 = sVar3;
                                z2 = z26;
                            }
                            z27 = false;
                            if ((j13 & 25296896) == 0) {
                                eVar2 = null;
                            } else {
                                if (y1Var != null) {
                                    observableField2 = y1Var.f43029i;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                                } else {
                                    eVar2 = null;
                                }
                            }
                        } else {
                            sVar4 = sVar3;
                            z2 = z26;
                            eVar2 = null;
                            z27 = false;
                        }
                        if ((j13 & 25166336) != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean8 = o0VarT5.y4;
                            } else {
                                observableBoolean8 = null;
                            }
                            z3 = z27;
                            R(9, observableBoolean8);
                            if (observableBoolean8 != null) {
                                z28 = observableBoolean8.b;
                            }
                            if ((j13 & 25166848) != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean7 = o0VarT5.O3;
                                } else {
                                    observableBoolean7 = null;
                                }
                                z10 = z28;
                                R(10, observableBoolean7);
                                if (observableBoolean7 != null) {
                                    z4 = observableBoolean7.b;
                                }
                                if ((j13 & 25167872) != 0) {
                                    if (o0VarT5 != null) {
                                        fVarM4 = o0VarT5.m4();
                                    } else {
                                        fVarM4 = null;
                                    }
                                    R(11, fVarM4);
                                } else {
                                    fVarM4 = null;
                                }
                                j14 = j13 & 25444352;
                                if (j14 != 0) {
                                    if (o0VarT5 != null) {
                                        observableBoolean6 = o0VarT5.W2;
                                    } else {
                                        observableBoolean6 = null;
                                    }
                                    eVar = eVar2;
                                    R(14, observableBoolean6);
                                    if (observableBoolean6 != null) {
                                        z29 = observableBoolean6.b;
                                    } else {
                                        z29 = false;
                                    }
                                    if (j14 != 0) {
                                        if (z29) {
                                            j13 |= 335544320;
                                        } else {
                                            j13 |= 167772160;
                                        }
                                    }
                                } else {
                                    eVar = eVar2;
                                    z29 = false;
                                }
                                j15 = j13 & 26214400;
                                z11 = z29;
                                if (j15 != 0) {
                                    if (o0VarT5 != null) {
                                        observableField = o0VarT5.s4;
                                    } else {
                                        observableField = null;
                                    }
                                    R(20, observableField);
                                    if (observableField != null) {
                                        num = (Integer) observableField.e();
                                    } else {
                                        num = null;
                                    }
                                    if (androidx.databinding.z.F(num) == 0) {
                                        z30 = z33;
                                    } else {
                                        z30 = false;
                                    }
                                    if (j15 != 0) {
                                        if (z30) {
                                            j16 = 274877906944L;
                                        } else {
                                            j16 = 137438953472L;
                                        }
                                        j13 |= j16;
                                    }
                                    frameLayout = this.z;
                                    if (z30) {
                                        resources = frameLayout.getResources();
                                        i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                                    } else {
                                        resources = frameLayout.getResources();
                                        i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                                    }
                                    dimension = resources.getDimension(i9);
                                }
                                sVar2 = sVar4;
                                z12 = z25;
                                z5 = z23;
                                iVar = iVar2;
                                dVar = dVarC;
                                o0Var = o0VarT5;
                                z9 = z24;
                                i6 = i8;
                                fVar2 = fVarM4;
                                j2 = j13;
                            } else {
                                z10 = z28;
                            }
                            z4 = false;
                            if ((j13 & 25167872) != 0) {
                                if (o0VarT5 != null) {
                                    fVarM4 = o0VarT5.m4();
                                } else {
                                    fVarM4 = null;
                                }
                                R(11, fVarM4);
                            } else {
                                fVarM4 = null;
                            }
                            j14 = j13 & 25444352;
                            if (j14 != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean6 = o0VarT5.W2;
                                } else {
                                    observableBoolean6 = null;
                                }
                                eVar = eVar2;
                                R(14, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z29 = observableBoolean6.b;
                                } else {
                                    z29 = false;
                                }
                                if (j14 != 0) {
                                    if (z29) {
                                        j13 |= 335544320;
                                    } else {
                                        j13 |= 167772160;
                                    }
                                }
                            } else {
                                eVar = eVar2;
                                z29 = false;
                            }
                            j15 = j13 & 26214400;
                            z11 = z29;
                            if (j15 != 0) {
                                if (o0VarT5 != null) {
                                    observableField = o0VarT5.s4;
                                } else {
                                    observableField = null;
                                }
                                R(20, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                if (androidx.databinding.z.F(num) == 0) {
                                    z30 = z33;
                                } else {
                                    z30 = false;
                                }
                                if (j15 != 0) {
                                    if (z30) {
                                        j16 = 274877906944L;
                                    } else {
                                        j16 = 137438953472L;
                                    }
                                    j13 |= j16;
                                }
                                frameLayout = this.z;
                                if (z30) {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                                }
                                dimension = resources.getDimension(i9);
                            }
                            sVar2 = sVar4;
                            z12 = z25;
                            z5 = z23;
                            iVar = iVar2;
                            dVar = dVarC;
                            o0Var = o0VarT5;
                            z9 = z24;
                            i6 = i8;
                            fVar2 = fVarM4;
                            j2 = j13;
                        } else {
                            z3 = z27;
                        }
                        z28 = false;
                        if ((j13 & 25166848) != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean7 = o0VarT5.O3;
                            } else {
                                observableBoolean7 = null;
                            }
                            z10 = z28;
                            R(10, observableBoolean7);
                            if (observableBoolean7 != null) {
                                z4 = observableBoolean7.b;
                            }
                            if ((j13 & 25167872) != 0) {
                                if (o0VarT5 != null) {
                                    fVarM4 = o0VarT5.m4();
                                } else {
                                    fVarM4 = null;
                                }
                                R(11, fVarM4);
                            } else {
                                fVarM4 = null;
                            }
                            j14 = j13 & 25444352;
                            if (j14 != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean6 = o0VarT5.W2;
                                } else {
                                    observableBoolean6 = null;
                                }
                                eVar = eVar2;
                                R(14, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z29 = observableBoolean6.b;
                                } else {
                                    z29 = false;
                                }
                                if (j14 != 0) {
                                    if (z29) {
                                        j13 |= 335544320;
                                    } else {
                                        j13 |= 167772160;
                                    }
                                }
                            } else {
                                eVar = eVar2;
                                z29 = false;
                            }
                            j15 = j13 & 26214400;
                            z11 = z29;
                            if (j15 != 0) {
                                if (o0VarT5 != null) {
                                    observableField = o0VarT5.s4;
                                } else {
                                    observableField = null;
                                }
                                R(20, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                if (androidx.databinding.z.F(num) == 0) {
                                    z30 = z33;
                                } else {
                                    z30 = false;
                                }
                                if (j15 != 0) {
                                    if (z30) {
                                        j16 = 274877906944L;
                                    } else {
                                        j16 = 137438953472L;
                                    }
                                    j13 |= j16;
                                }
                                frameLayout = this.z;
                                if (z30) {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                                }
                                dimension = resources.getDimension(i9);
                            }
                            sVar2 = sVar4;
                            z12 = z25;
                            z5 = z23;
                            iVar = iVar2;
                            dVar = dVarC;
                            o0Var = o0VarT5;
                            z9 = z24;
                            i6 = i8;
                            fVar2 = fVarM4;
                            j2 = j13;
                        } else {
                            z10 = z28;
                        }
                        z4 = false;
                        if ((j13 & 25167872) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(11, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        j14 = j13 & 25444352;
                        if (j14 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean6 = o0VarT5.W2;
                            } else {
                                observableBoolean6 = null;
                            }
                            eVar = eVar2;
                            R(14, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z29 = observableBoolean6.b;
                            } else {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j13 |= 335544320;
                                } else {
                                    j13 |= 167772160;
                                }
                            }
                        } else {
                            eVar = eVar2;
                            z29 = false;
                        }
                        j15 = j13 & 26214400;
                        z11 = z29;
                        if (j15 != 0) {
                            if (o0VarT5 != null) {
                                observableField = o0VarT5.s4;
                            } else {
                                observableField = null;
                            }
                            R(20, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z30 = z33;
                            } else {
                                z30 = false;
                            }
                            if (j15 != 0) {
                                if (z30) {
                                    j16 = 274877906944L;
                                } else {
                                    j16 = 137438953472L;
                                }
                                j13 |= j16;
                            }
                            frameLayout = this.z;
                            if (z30) {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i9);
                        }
                        sVar2 = sVar4;
                        z12 = z25;
                        z5 = z23;
                        iVar = iVar2;
                        dVar = dVarC;
                        o0Var = o0VarT5;
                        z9 = z24;
                        i6 = i8;
                        fVar2 = fVarM4;
                        j2 = j13;
                    } else {
                        observableBoolean2 = observableBoolean5;
                        j13 = j2;
                        sVar3 = null;
                    }
                    z26 = false;
                    if ((j13 & 25296900) != 0) {
                        if (o0VarT5 != null) {
                            k1VarO4 = o0VarT5.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var = k1VarO4.C;
                        } else {
                            y1Var = null;
                        }
                        if ((j13 & 25165828) != 0) {
                            sVar4 = sVar3;
                            if (y1Var != null) {
                                observableField3 = y1Var.f43033m;
                            } else {
                                observableField3 = null;
                            }
                            z2 = z26;
                            R(2, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            if (androidx.databinding.z.F(num2) == 0) {
                                z27 = z33;
                            }
                            if ((j13 & 25296896) == 0) {
                                eVar2 = null;
                            } else {
                                if (y1Var != null) {
                                    observableField2 = y1Var.f43029i;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                                } else {
                                    eVar2 = null;
                                }
                            }
                        } else {
                            sVar4 = sVar3;
                            z2 = z26;
                        }
                        z27 = false;
                        if ((j13 & 25296896) == 0) {
                            eVar2 = null;
                        } else {
                            if (y1Var != null) {
                                observableField2 = y1Var.f43029i;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                            } else {
                                eVar2 = null;
                            }
                        }
                    } else {
                        sVar4 = sVar3;
                        z2 = z26;
                        eVar2 = null;
                        z27 = false;
                    }
                    if ((j13 & 25166336) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean8 = o0VarT5.y4;
                        } else {
                            observableBoolean8 = null;
                        }
                        z3 = z27;
                        R(9, observableBoolean8);
                        if (observableBoolean8 != null) {
                            z28 = observableBoolean8.b;
                        }
                        if ((j13 & 25166848) != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean7 = o0VarT5.O3;
                            } else {
                                observableBoolean7 = null;
                            }
                            z10 = z28;
                            R(10, observableBoolean7);
                            if (observableBoolean7 != null) {
                                z4 = observableBoolean7.b;
                            }
                            if ((j13 & 25167872) != 0) {
                                if (o0VarT5 != null) {
                                    fVarM4 = o0VarT5.m4();
                                } else {
                                    fVarM4 = null;
                                }
                                R(11, fVarM4);
                            } else {
                                fVarM4 = null;
                            }
                            j14 = j13 & 25444352;
                            if (j14 != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean6 = o0VarT5.W2;
                                } else {
                                    observableBoolean6 = null;
                                }
                                eVar = eVar2;
                                R(14, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z29 = observableBoolean6.b;
                                } else {
                                    z29 = false;
                                }
                                if (j14 != 0) {
                                    if (z29) {
                                        j13 |= 335544320;
                                    } else {
                                        j13 |= 167772160;
                                    }
                                }
                            } else {
                                eVar = eVar2;
                                z29 = false;
                            }
                            j15 = j13 & 26214400;
                            z11 = z29;
                            if (j15 != 0) {
                                if (o0VarT5 != null) {
                                    observableField = o0VarT5.s4;
                                } else {
                                    observableField = null;
                                }
                                R(20, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                if (androidx.databinding.z.F(num) == 0) {
                                    z30 = z33;
                                } else {
                                    z30 = false;
                                }
                                if (j15 != 0) {
                                    if (z30) {
                                        j16 = 274877906944L;
                                    } else {
                                        j16 = 137438953472L;
                                    }
                                    j13 |= j16;
                                }
                                frameLayout = this.z;
                                if (z30) {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                                }
                                dimension = resources.getDimension(i9);
                            }
                            sVar2 = sVar4;
                            z12 = z25;
                            z5 = z23;
                            iVar = iVar2;
                            dVar = dVarC;
                            o0Var = o0VarT5;
                            z9 = z24;
                            i6 = i8;
                            fVar2 = fVarM4;
                            j2 = j13;
                        } else {
                            z10 = z28;
                        }
                        z4 = false;
                        if ((j13 & 25167872) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(11, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        j14 = j13 & 25444352;
                        if (j14 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean6 = o0VarT5.W2;
                            } else {
                                observableBoolean6 = null;
                            }
                            eVar = eVar2;
                            R(14, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z29 = observableBoolean6.b;
                            } else {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j13 |= 335544320;
                                } else {
                                    j13 |= 167772160;
                                }
                            }
                        } else {
                            eVar = eVar2;
                            z29 = false;
                        }
                        j15 = j13 & 26214400;
                        z11 = z29;
                        if (j15 != 0) {
                            if (o0VarT5 != null) {
                                observableField = o0VarT5.s4;
                            } else {
                                observableField = null;
                            }
                            R(20, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z30 = z33;
                            } else {
                                z30 = false;
                            }
                            if (j15 != 0) {
                                if (z30) {
                                    j16 = 274877906944L;
                                } else {
                                    j16 = 137438953472L;
                                }
                                j13 |= j16;
                            }
                            frameLayout = this.z;
                            if (z30) {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i9);
                        }
                        sVar2 = sVar4;
                        z12 = z25;
                        z5 = z23;
                        iVar = iVar2;
                        dVar = dVarC;
                        o0Var = o0VarT5;
                        z9 = z24;
                        i6 = i8;
                        fVar2 = fVarM4;
                        j2 = j13;
                    } else {
                        z3 = z27;
                    }
                    z28 = false;
                    if ((j13 & 25166848) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean7 = o0VarT5.O3;
                        } else {
                            observableBoolean7 = null;
                        }
                        z10 = z28;
                        R(10, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z4 = observableBoolean7.b;
                        }
                        if ((j13 & 25167872) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(11, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        j14 = j13 & 25444352;
                        if (j14 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean6 = o0VarT5.W2;
                            } else {
                                observableBoolean6 = null;
                            }
                            eVar = eVar2;
                            R(14, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z29 = observableBoolean6.b;
                            } else {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j13 |= 335544320;
                                } else {
                                    j13 |= 167772160;
                                }
                            }
                        } else {
                            eVar = eVar2;
                            z29 = false;
                        }
                        j15 = j13 & 26214400;
                        z11 = z29;
                        if (j15 != 0) {
                            if (o0VarT5 != null) {
                                observableField = o0VarT5.s4;
                            } else {
                                observableField = null;
                            }
                            R(20, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z30 = z33;
                            } else {
                                z30 = false;
                            }
                            if (j15 != 0) {
                                if (z30) {
                                    j16 = 274877906944L;
                                } else {
                                    j16 = 137438953472L;
                                }
                                j13 |= j16;
                            }
                            frameLayout = this.z;
                            if (z30) {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i9);
                        }
                        sVar2 = sVar4;
                        z12 = z25;
                        z5 = z23;
                        iVar = iVar2;
                        dVar = dVarC;
                        o0Var = o0VarT5;
                        z9 = z24;
                        i6 = i8;
                        fVar2 = fVarM4;
                        j2 = j13;
                    } else {
                        z10 = z28;
                    }
                    z4 = false;
                    if ((j13 & 25167872) != 0) {
                        if (o0VarT5 != null) {
                            fVarM4 = o0VarT5.m4();
                        } else {
                            fVarM4 = null;
                        }
                        R(11, fVarM4);
                    } else {
                        fVarM4 = null;
                    }
                    j14 = j13 & 25444352;
                    if (j14 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean6 = o0VarT5.W2;
                        } else {
                            observableBoolean6 = null;
                        }
                        eVar = eVar2;
                        R(14, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z29 = observableBoolean6.b;
                        } else {
                            z29 = false;
                        }
                        if (j14 != 0) {
                            if (z29) {
                                j13 |= 335544320;
                            } else {
                                j13 |= 167772160;
                            }
                        }
                    } else {
                        eVar = eVar2;
                        z29 = false;
                    }
                    j15 = j13 & 26214400;
                    z11 = z29;
                    if (j15 != 0) {
                        if (o0VarT5 != null) {
                            observableField = o0VarT5.s4;
                        } else {
                            observableField = null;
                        }
                        R(20, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z30 = z33;
                        } else {
                            z30 = false;
                        }
                        if (j15 != 0) {
                            if (z30) {
                                j16 = 274877906944L;
                            } else {
                                j16 = 137438953472L;
                            }
                            j13 |= j16;
                        }
                        frameLayout = this.z;
                        if (z30) {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                        } else {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i9);
                    }
                    sVar2 = sVar4;
                    z12 = z25;
                    z5 = z23;
                    iVar = iVar2;
                    dVar = dVarC;
                    o0Var = o0VarT5;
                    z9 = z24;
                    i6 = i8;
                    fVar2 = fVarM4;
                    j2 = j13;
                } else {
                    j5 = 26214400;
                    j6 = 335544320;
                    j7 = 25444352;
                    sVar2 = null;
                    fVar2 = null;
                    o0Var = null;
                    dVar = null;
                    iVar = null;
                    observableBoolean2 = null;
                    eVar = null;
                    i6 = 0;
                    z9 = false;
                    z5 = false;
                    z12 = false;
                    i7 = 0;
                    z2 = false;
                    z3 = false;
                    z10 = false;
                    z4 = false;
                    z11 = false;
                }
                if ((j2 & 31457280) != 0) {
                    if (kVar != 0) {
                        oVarK4 = kVar.k4();
                    } else {
                        oVarK4 = null;
                    }
                    if ((j2 & 25165824) != 0 || oVarK4 == null) {
                        lVar2 = null;
                        zV4 = false;
                    } else {
                        zV4 = oVarK4.v4();
                        lVar2 = oVarK4.Y;
                    }
                    if ((j2 & j4) != 0) {
                        if (oVarK4 != null) {
                            observableBoolean4 = oVarK4.c0;
                        } else {
                            observableBoolean4 = null;
                        }
                        lVar3 = lVar2;
                        R(21, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z22 = observableBoolean4.b;
                        }
                        j8 = j2 & j3;
                        if (j8 != 0) {
                            if (oVarK4 != null) {
                                observableBoolean3 = oVarK4.Z;
                            } else {
                                observableBoolean3 = null;
                            }
                            boolean z35 = z22;
                            R(22, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z6 = observableBoolean3.b;
                            } else {
                                z6 = false;
                            }
                            if (j8 != 0) {
                                if (z6) {
                                    j9 = 18253611008L;
                                } else {
                                    j9 = 9126805504L;
                                }
                                i4 = i7;
                                j2 |= j9;
                            } else {
                                i4 = i7;
                            }
                            sVar = sVar2;
                            lVar = lVar3;
                            observableBoolean = observableBoolean2;
                            z7 = z21;
                            filterUiType = filterUiType2;
                            i1Var = i1VarB5;
                            i3 = i5;
                            i2 = i6;
                            fVar = fVar2;
                            z = z35;
                        } else {
                            boolean z36 = z22;
                            dimension = dimension;
                            sVar = sVar2;
                            lVar = lVar3;
                            z12 = z12;
                            observableBoolean = observableBoolean2;
                            z7 = z21;
                            z5 = z5;
                            eVar = eVar;
                            filterUiType = filterUiType2;
                            iVar = iVar;
                            i1Var = i1VarB5;
                            dVar = dVar;
                            z4 = z4;
                            i3 = i5;
                            o0Var = o0Var;
                            z3 = z3;
                            i2 = i6;
                            z9 = z9;
                            z2 = z2;
                            fVar = fVar2;
                            z8 = z8;
                            i4 = i7;
                            z = z36;
                            z6 = false;
                        }
                    } else {
                        lVar3 = lVar2;
                    }
                    z22 = false;
                    j8 = j2 & j3;
                    if (j8 != 0) {
                        if (oVarK4 != null) {
                            observableBoolean3 = oVarK4.Z;
                        } else {
                            observableBoolean3 = null;
                        }
                        boolean z37 = z22;
                        R(22, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z6 = observableBoolean3.b;
                        } else {
                            z6 = false;
                        }
                        if (j8 != 0) {
                            if (z6) {
                                j9 = 18253611008L;
                            } else {
                                j9 = 9126805504L;
                            }
                            i4 = i7;
                            j2 |= j9;
                        } else {
                            i4 = i7;
                        }
                        sVar = sVar2;
                        lVar = lVar3;
                        observableBoolean = observableBoolean2;
                        z7 = z21;
                        filterUiType = filterUiType2;
                        i1Var = i1VarB5;
                        i3 = i5;
                        i2 = i6;
                        fVar = fVar2;
                        z = z37;
                    } else {
                        boolean z38 = z22;
                        dimension = dimension;
                        sVar = sVar2;
                        lVar = lVar3;
                        z12 = z12;
                        observableBoolean = observableBoolean2;
                        z7 = z21;
                        z5 = z5;
                        eVar = eVar;
                        filterUiType = filterUiType2;
                        iVar = iVar;
                        i1Var = i1VarB5;
                        dVar = dVar;
                        z4 = z4;
                        i3 = i5;
                        o0Var = o0Var;
                        z3 = z3;
                        i2 = i6;
                        z9 = z9;
                        z2 = z2;
                        fVar = fVar2;
                        z8 = z8;
                        i4 = i7;
                        z = z38;
                        z6 = false;
                    }
                } else {
                    in.swiggy.android.discovery.splitpage.s sVar5 = sVar2;
                    j2 = j2;
                    lVar = null;
                    zV4 = false;
                    dimension = dimension;
                    sVar = sVar5;
                    z12 = z12;
                    observableBoolean = observableBoolean2;
                    z7 = z21;
                    z5 = z5;
                    eVar = eVar;
                    filterUiType = filterUiType2;
                    iVar = iVar;
                    i1Var = i1VarB5;
                    dVar = dVar;
                    z4 = z4;
                    i3 = i5;
                    o0Var = o0Var;
                    z3 = z3;
                    i2 = i6;
                    z9 = z9;
                    z2 = z2;
                    fVar = fVar2;
                    z8 = z8;
                    z = false;
                    i4 = i7;
                    z6 = false;
                }
            } else {
                j3 = 29360128;
            }
            i5 = 0;
            if ((j2 & 25165824) != 0) {
                i1VarB5 = null;
                filterUiType2 = null;
            } else {
                i1VarB5 = null;
                filterUiType2 = null;
            }
            if ((j2 & 25165888) != 0) {
                j4 = 27262976;
                if (kVar != null) {
                    observableBoolean10 = kVar.h3;
                } else {
                    observableBoolean10 = null;
                }
                R(6, observableBoolean10);
                if (observableBoolean10 != null) {
                    z21 = observableBoolean10.b;
                } else {
                    z21 = false;
                }
                z8 = !z21;
            } else {
                j4 = 27262976;
                z21 = false;
                z8 = false;
            }
            if ((j2 & 26627990) != 0) {
                if (kVar != null) {
                    o0VarT5 = kVar.t4();
                } else {
                    o0VarT5 = null;
                }
                j5 = 26214400;
                j10 = j2 & 25165954;
                j6 = 335544320;
                if (j10 != 0) {
                    if (o0VarT5 != null) {
                        observableField5 = o0VarT5.q2;
                    } else {
                        observableField5 = null;
                    }
                    R(1, observableField5);
                    if (observableField5 != null) {
                        iVar2 = (in.swiggy.android.discovery.splitpage.i) observableField5.e();
                    } else {
                        iVar2 = null;
                    }
                    if (iVar2 != null) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                    if (j10 != 0) {
                        if (z23) {
                            j2 |= 4294967296L;
                        } else {
                            j2 |= 2147483648L;
                        }
                    }
                } else {
                    iVar2 = null;
                    z23 = false;
                }
                if ((j2 & 25165824) != 0) {
                    if (o0VarT5 != null) {
                        jVarN4 = o0VarT5.n4();
                        z24 = o0VarT5.r2;
                    } else {
                        jVarN4 = null;
                        z24 = false;
                    }
                    if (jVarN4 != null) {
                        dVarC = jVarN4.c();
                    } else {
                        dVarC = null;
                    }
                } else {
                    z33 = true;
                    dVarC = null;
                    z24 = false;
                }
                j11 = j2 & 25165840;
                j7 = 25444352;
                if (j11 == 0) {
                    i8 = 0;
                } else {
                    if (o0VarT5 != null) {
                        observableBoolean9 = o0VarT5.a4;
                    } else {
                        observableBoolean9 = null;
                    }
                    R(4, observableBoolean9);
                    if (observableBoolean9 != null) {
                        z32 = observableBoolean9.b;
                    } else {
                        z32 = false;
                    }
                    if (j11 != 0) {
                        if (z32) {
                            j18 = 68719476736L;
                        } else {
                            j18 = 34359738368L;
                        }
                        j2 |= j18;
                    }
                    if (z32) {
                        i8 = 0;
                    } else {
                        i8 = 8;
                    }
                }
                j12 = j2 & 25165952;
                if (j12 != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean5 = o0VarT5.b4;
                    } else {
                        observableBoolean5 = null;
                    }
                    j17 = j2;
                    R(7, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z31 = observableBoolean5.b;
                    } else {
                        z31 = false;
                    }
                    if (j12 != 0) {
                        if (z31) {
                            j17 |= FileUtils.ONE_TB;
                        } else {
                            j17 |= 549755813888L;
                        }
                    }
                    if (z31) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    z25 = z31;
                    long j21 = j17;
                    i7 = i10;
                    j2 = j21;
                } else {
                    observableBoolean5 = null;
                    z25 = false;
                    i7 = 0;
                }
                if ((j2 & 25166080) != 0) {
                    observableBoolean2 = observableBoolean5;
                    if (o0VarT5 != null) {
                        observableField4 = o0VarT5.s2;
                    } else {
                        observableField4 = null;
                    }
                    j13 = j2;
                    R(8, observableField4);
                    if (observableField4 != null) {
                        sVar3 = (in.swiggy.android.discovery.splitpage.s) observableField4.e();
                    } else {
                        sVar3 = null;
                    }
                    if (sVar3 == null) {
                        z26 = z33;
                    }
                    if ((j13 & 25296900) != 0) {
                        if (o0VarT5 != null) {
                            k1VarO4 = o0VarT5.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var = k1VarO4.C;
                        } else {
                            y1Var = null;
                        }
                        if ((j13 & 25165828) != 0) {
                            sVar4 = sVar3;
                            if (y1Var != null) {
                                observableField3 = y1Var.f43033m;
                            } else {
                                observableField3 = null;
                            }
                            z2 = z26;
                            R(2, observableField3);
                            if (observableField3 != null) {
                                num2 = (Integer) observableField3.e();
                            } else {
                                num2 = null;
                            }
                            if (androidx.databinding.z.F(num2) == 0) {
                                z27 = z33;
                            }
                            if ((j13 & 25296896) == 0) {
                                eVar2 = null;
                            } else {
                                if (y1Var != null) {
                                    observableField2 = y1Var.f43029i;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                                } else {
                                    eVar2 = null;
                                }
                            }
                        } else {
                            sVar4 = sVar3;
                            z2 = z26;
                        }
                        z27 = false;
                        if ((j13 & 25296896) == 0) {
                            eVar2 = null;
                        } else {
                            if (y1Var != null) {
                                observableField2 = y1Var.f43029i;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                            } else {
                                eVar2 = null;
                            }
                        }
                    } else {
                        sVar4 = sVar3;
                        z2 = z26;
                        eVar2 = null;
                        z27 = false;
                    }
                    if ((j13 & 25166336) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean8 = o0VarT5.y4;
                        } else {
                            observableBoolean8 = null;
                        }
                        z3 = z27;
                        R(9, observableBoolean8);
                        if (observableBoolean8 != null) {
                            z28 = observableBoolean8.b;
                        }
                        if ((j13 & 25166848) != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean7 = o0VarT5.O3;
                            } else {
                                observableBoolean7 = null;
                            }
                            z10 = z28;
                            R(10, observableBoolean7);
                            if (observableBoolean7 != null) {
                                z4 = observableBoolean7.b;
                            }
                            if ((j13 & 25167872) != 0) {
                                if (o0VarT5 != null) {
                                    fVarM4 = o0VarT5.m4();
                                } else {
                                    fVarM4 = null;
                                }
                                R(11, fVarM4);
                            } else {
                                fVarM4 = null;
                            }
                            j14 = j13 & 25444352;
                            if (j14 != 0) {
                                if (o0VarT5 != null) {
                                    observableBoolean6 = o0VarT5.W2;
                                } else {
                                    observableBoolean6 = null;
                                }
                                eVar = eVar2;
                                R(14, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z29 = observableBoolean6.b;
                                } else {
                                    z29 = false;
                                }
                                if (j14 != 0) {
                                    if (z29) {
                                        j13 |= 335544320;
                                    } else {
                                        j13 |= 167772160;
                                    }
                                }
                            } else {
                                eVar = eVar2;
                                z29 = false;
                            }
                            j15 = j13 & 26214400;
                            z11 = z29;
                            if (j15 != 0) {
                                if (o0VarT5 != null) {
                                    observableField = o0VarT5.s4;
                                } else {
                                    observableField = null;
                                }
                                R(20, observableField);
                                if (observableField != null) {
                                    num = (Integer) observableField.e();
                                } else {
                                    num = null;
                                }
                                if (androidx.databinding.z.F(num) == 0) {
                                    z30 = z33;
                                } else {
                                    z30 = false;
                                }
                                if (j15 != 0) {
                                    if (z30) {
                                        j16 = 274877906944L;
                                    } else {
                                        j16 = 137438953472L;
                                    }
                                    j13 |= j16;
                                }
                                frameLayout = this.z;
                                if (z30) {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                                } else {
                                    resources = frameLayout.getResources();
                                    i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                                }
                                dimension = resources.getDimension(i9);
                            }
                            sVar2 = sVar4;
                            z12 = z25;
                            z5 = z23;
                            iVar = iVar2;
                            dVar = dVarC;
                            o0Var = o0VarT5;
                            z9 = z24;
                            i6 = i8;
                            fVar2 = fVarM4;
                            j2 = j13;
                        } else {
                            z10 = z28;
                        }
                        z4 = false;
                        if ((j13 & 25167872) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(11, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        j14 = j13 & 25444352;
                        if (j14 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean6 = o0VarT5.W2;
                            } else {
                                observableBoolean6 = null;
                            }
                            eVar = eVar2;
                            R(14, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z29 = observableBoolean6.b;
                            } else {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j13 |= 335544320;
                                } else {
                                    j13 |= 167772160;
                                }
                            }
                        } else {
                            eVar = eVar2;
                            z29 = false;
                        }
                        j15 = j13 & 26214400;
                        z11 = z29;
                        if (j15 != 0) {
                            if (o0VarT5 != null) {
                                observableField = o0VarT5.s4;
                            } else {
                                observableField = null;
                            }
                            R(20, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z30 = z33;
                            } else {
                                z30 = false;
                            }
                            if (j15 != 0) {
                                if (z30) {
                                    j16 = 274877906944L;
                                } else {
                                    j16 = 137438953472L;
                                }
                                j13 |= j16;
                            }
                            frameLayout = this.z;
                            if (z30) {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i9);
                        }
                        sVar2 = sVar4;
                        z12 = z25;
                        z5 = z23;
                        iVar = iVar2;
                        dVar = dVarC;
                        o0Var = o0VarT5;
                        z9 = z24;
                        i6 = i8;
                        fVar2 = fVarM4;
                        j2 = j13;
                    } else {
                        z3 = z27;
                    }
                    z28 = false;
                    if ((j13 & 25166848) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean7 = o0VarT5.O3;
                        } else {
                            observableBoolean7 = null;
                        }
                        z10 = z28;
                        R(10, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z4 = observableBoolean7.b;
                        }
                        if ((j13 & 25167872) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(11, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        j14 = j13 & 25444352;
                        if (j14 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean6 = o0VarT5.W2;
                            } else {
                                observableBoolean6 = null;
                            }
                            eVar = eVar2;
                            R(14, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z29 = observableBoolean6.b;
                            } else {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j13 |= 335544320;
                                } else {
                                    j13 |= 167772160;
                                }
                            }
                        } else {
                            eVar = eVar2;
                            z29 = false;
                        }
                        j15 = j13 & 26214400;
                        z11 = z29;
                        if (j15 != 0) {
                            if (o0VarT5 != null) {
                                observableField = o0VarT5.s4;
                            } else {
                                observableField = null;
                            }
                            R(20, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z30 = z33;
                            } else {
                                z30 = false;
                            }
                            if (j15 != 0) {
                                if (z30) {
                                    j16 = 274877906944L;
                                } else {
                                    j16 = 137438953472L;
                                }
                                j13 |= j16;
                            }
                            frameLayout = this.z;
                            if (z30) {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i9);
                        }
                        sVar2 = sVar4;
                        z12 = z25;
                        z5 = z23;
                        iVar = iVar2;
                        dVar = dVarC;
                        o0Var = o0VarT5;
                        z9 = z24;
                        i6 = i8;
                        fVar2 = fVarM4;
                        j2 = j13;
                    } else {
                        z10 = z28;
                    }
                    z4 = false;
                    if ((j13 & 25167872) != 0) {
                        if (o0VarT5 != null) {
                            fVarM4 = o0VarT5.m4();
                        } else {
                            fVarM4 = null;
                        }
                        R(11, fVarM4);
                    } else {
                        fVarM4 = null;
                    }
                    j14 = j13 & 25444352;
                    if (j14 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean6 = o0VarT5.W2;
                        } else {
                            observableBoolean6 = null;
                        }
                        eVar = eVar2;
                        R(14, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z29 = observableBoolean6.b;
                        } else {
                            z29 = false;
                        }
                        if (j14 != 0) {
                            if (z29) {
                                j13 |= 335544320;
                            } else {
                                j13 |= 167772160;
                            }
                        }
                    } else {
                        eVar = eVar2;
                        z29 = false;
                    }
                    j15 = j13 & 26214400;
                    z11 = z29;
                    if (j15 != 0) {
                        if (o0VarT5 != null) {
                            observableField = o0VarT5.s4;
                        } else {
                            observableField = null;
                        }
                        R(20, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z30 = z33;
                        } else {
                            z30 = false;
                        }
                        if (j15 != 0) {
                            if (z30) {
                                j16 = 274877906944L;
                            } else {
                                j16 = 137438953472L;
                            }
                            j13 |= j16;
                        }
                        frameLayout = this.z;
                        if (z30) {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                        } else {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i9);
                    }
                    sVar2 = sVar4;
                    z12 = z25;
                    z5 = z23;
                    iVar = iVar2;
                    dVar = dVarC;
                    o0Var = o0VarT5;
                    z9 = z24;
                    i6 = i8;
                    fVar2 = fVarM4;
                    j2 = j13;
                } else {
                    observableBoolean2 = observableBoolean5;
                    j13 = j2;
                    sVar3 = null;
                }
                z26 = false;
                if ((j13 & 25296900) != 0) {
                    if (o0VarT5 != null) {
                        k1VarO4 = o0VarT5.o4();
                    } else {
                        k1VarO4 = null;
                    }
                    if (k1VarO4 != null) {
                        y1Var = k1VarO4.C;
                    } else {
                        y1Var = null;
                    }
                    if ((j13 & 25165828) != 0) {
                        sVar4 = sVar3;
                        if (y1Var != null) {
                            observableField3 = y1Var.f43033m;
                        } else {
                            observableField3 = null;
                        }
                        z2 = z26;
                        R(2, observableField3);
                        if (observableField3 != null) {
                            num2 = (Integer) observableField3.e();
                        } else {
                            num2 = null;
                        }
                        if (androidx.databinding.z.F(num2) == 0) {
                            z27 = z33;
                        }
                        if ((j13 & 25296896) == 0) {
                            eVar2 = null;
                        } else {
                            if (y1Var != null) {
                                observableField2 = y1Var.f43029i;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                            } else {
                                eVar2 = null;
                            }
                        }
                    } else {
                        sVar4 = sVar3;
                        z2 = z26;
                    }
                    z27 = false;
                    if ((j13 & 25296896) == 0) {
                        eVar2 = null;
                    } else {
                        if (y1Var != null) {
                            observableField2 = y1Var.f43029i;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.e();
                        } else {
                            eVar2 = null;
                        }
                    }
                } else {
                    sVar4 = sVar3;
                    z2 = z26;
                    eVar2 = null;
                    z27 = false;
                }
                if ((j13 & 25166336) != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean8 = o0VarT5.y4;
                    } else {
                        observableBoolean8 = null;
                    }
                    z3 = z27;
                    R(9, observableBoolean8);
                    if (observableBoolean8 != null) {
                        z28 = observableBoolean8.b;
                    }
                    if ((j13 & 25166848) != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean7 = o0VarT5.O3;
                        } else {
                            observableBoolean7 = null;
                        }
                        z10 = z28;
                        R(10, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z4 = observableBoolean7.b;
                        }
                        if ((j13 & 25167872) != 0) {
                            if (o0VarT5 != null) {
                                fVarM4 = o0VarT5.m4();
                            } else {
                                fVarM4 = null;
                            }
                            R(11, fVarM4);
                        } else {
                            fVarM4 = null;
                        }
                        j14 = j13 & 25444352;
                        if (j14 != 0) {
                            if (o0VarT5 != null) {
                                observableBoolean6 = o0VarT5.W2;
                            } else {
                                observableBoolean6 = null;
                            }
                            eVar = eVar2;
                            R(14, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z29 = observableBoolean6.b;
                            } else {
                                z29 = false;
                            }
                            if (j14 != 0) {
                                if (z29) {
                                    j13 |= 335544320;
                                } else {
                                    j13 |= 167772160;
                                }
                            }
                        } else {
                            eVar = eVar2;
                            z29 = false;
                        }
                        j15 = j13 & 26214400;
                        z11 = z29;
                        if (j15 != 0) {
                            if (o0VarT5 != null) {
                                observableField = o0VarT5.s4;
                            } else {
                                observableField = null;
                            }
                            R(20, observableField);
                            if (observableField != null) {
                                num = (Integer) observableField.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z30 = z33;
                            } else {
                                z30 = false;
                            }
                            if (j15 != 0) {
                                if (z30) {
                                    j16 = 274877906944L;
                                } else {
                                    j16 = 137438953472L;
                                }
                                j13 |= j16;
                            }
                            frameLayout = this.z;
                            if (z30) {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                            } else {
                                resources = frameLayout.getResources();
                                i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                            }
                            dimension = resources.getDimension(i9);
                        }
                        sVar2 = sVar4;
                        z12 = z25;
                        z5 = z23;
                        iVar = iVar2;
                        dVar = dVarC;
                        o0Var = o0VarT5;
                        z9 = z24;
                        i6 = i8;
                        fVar2 = fVarM4;
                        j2 = j13;
                    } else {
                        z10 = z28;
                    }
                    z4 = false;
                    if ((j13 & 25167872) != 0) {
                        if (o0VarT5 != null) {
                            fVarM4 = o0VarT5.m4();
                        } else {
                            fVarM4 = null;
                        }
                        R(11, fVarM4);
                    } else {
                        fVarM4 = null;
                    }
                    j14 = j13 & 25444352;
                    if (j14 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean6 = o0VarT5.W2;
                        } else {
                            observableBoolean6 = null;
                        }
                        eVar = eVar2;
                        R(14, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z29 = observableBoolean6.b;
                        } else {
                            z29 = false;
                        }
                        if (j14 != 0) {
                            if (z29) {
                                j13 |= 335544320;
                            } else {
                                j13 |= 167772160;
                            }
                        }
                    } else {
                        eVar = eVar2;
                        z29 = false;
                    }
                    j15 = j13 & 26214400;
                    z11 = z29;
                    if (j15 != 0) {
                        if (o0VarT5 != null) {
                            observableField = o0VarT5.s4;
                        } else {
                            observableField = null;
                        }
                        R(20, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z30 = z33;
                        } else {
                            z30 = false;
                        }
                        if (j15 != 0) {
                            if (z30) {
                                j16 = 274877906944L;
                            } else {
                                j16 = 137438953472L;
                            }
                            j13 |= j16;
                        }
                        frameLayout = this.z;
                        if (z30) {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                        } else {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i9);
                    }
                    sVar2 = sVar4;
                    z12 = z25;
                    z5 = z23;
                    iVar = iVar2;
                    dVar = dVarC;
                    o0Var = o0VarT5;
                    z9 = z24;
                    i6 = i8;
                    fVar2 = fVarM4;
                    j2 = j13;
                } else {
                    z3 = z27;
                }
                z28 = false;
                if ((j13 & 25166848) != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean7 = o0VarT5.O3;
                    } else {
                        observableBoolean7 = null;
                    }
                    z10 = z28;
                    R(10, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z4 = observableBoolean7.b;
                    }
                    if ((j13 & 25167872) != 0) {
                        if (o0VarT5 != null) {
                            fVarM4 = o0VarT5.m4();
                        } else {
                            fVarM4 = null;
                        }
                        R(11, fVarM4);
                    } else {
                        fVarM4 = null;
                    }
                    j14 = j13 & 25444352;
                    if (j14 != 0) {
                        if (o0VarT5 != null) {
                            observableBoolean6 = o0VarT5.W2;
                        } else {
                            observableBoolean6 = null;
                        }
                        eVar = eVar2;
                        R(14, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z29 = observableBoolean6.b;
                        } else {
                            z29 = false;
                        }
                        if (j14 != 0) {
                            if (z29) {
                                j13 |= 335544320;
                            } else {
                                j13 |= 167772160;
                            }
                        }
                    } else {
                        eVar = eVar2;
                        z29 = false;
                    }
                    j15 = j13 & 26214400;
                    z11 = z29;
                    if (j15 != 0) {
                        if (o0VarT5 != null) {
                            observableField = o0VarT5.s4;
                        } else {
                            observableField = null;
                        }
                        R(20, observableField);
                        if (observableField != null) {
                            num = (Integer) observableField.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z30 = z33;
                        } else {
                            z30 = false;
                        }
                        if (j15 != 0) {
                            if (z30) {
                                j16 = 274877906944L;
                            } else {
                                j16 = 137438953472L;
                            }
                            j13 |= j16;
                        }
                        frameLayout = this.z;
                        if (z30) {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                        } else {
                            resources = frameLayout.getResources();
                            i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                        }
                        dimension = resources.getDimension(i9);
                    }
                    sVar2 = sVar4;
                    z12 = z25;
                    z5 = z23;
                    iVar = iVar2;
                    dVar = dVarC;
                    o0Var = o0VarT5;
                    z9 = z24;
                    i6 = i8;
                    fVar2 = fVarM4;
                    j2 = j13;
                } else {
                    z10 = z28;
                }
                z4 = false;
                if ((j13 & 25167872) != 0) {
                    if (o0VarT5 != null) {
                        fVarM4 = o0VarT5.m4();
                    } else {
                        fVarM4 = null;
                    }
                    R(11, fVarM4);
                } else {
                    fVarM4 = null;
                }
                j14 = j13 & 25444352;
                if (j14 != 0) {
                    if (o0VarT5 != null) {
                        observableBoolean6 = o0VarT5.W2;
                    } else {
                        observableBoolean6 = null;
                    }
                    eVar = eVar2;
                    R(14, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z29 = observableBoolean6.b;
                    } else {
                        z29 = false;
                    }
                    if (j14 != 0) {
                        if (z29) {
                            j13 |= 335544320;
                        } else {
                            j13 |= 167772160;
                        }
                    }
                } else {
                    eVar = eVar2;
                    z29 = false;
                }
                j15 = j13 & 26214400;
                z11 = z29;
                if (j15 != 0) {
                    if (o0VarT5 != null) {
                        observableField = o0VarT5.s4;
                    } else {
                        observableField = null;
                    }
                    R(20, observableField);
                    if (observableField != null) {
                        num = (Integer) observableField.e();
                    } else {
                        num = null;
                    }
                    if (androidx.databinding.z.F(num) == 0) {
                        z30 = z33;
                    } else {
                        z30 = false;
                    }
                    if (j15 != 0) {
                        if (z30) {
                            j16 = 274877906944L;
                        } else {
                            j16 = 137438953472L;
                        }
                        j13 |= j16;
                    }
                    frameLayout = this.z;
                    if (z30) {
                        resources = frameLayout.getResources();
                        i9 = in.swiggy.android.commonsui.ui.g.dimen_56dp;
                    } else {
                        resources = frameLayout.getResources();
                        i9 = in.swiggy.android.commonapp.f.dimen_0dp;
                    }
                    dimension = resources.getDimension(i9);
                }
                sVar2 = sVar4;
                z12 = z25;
                z5 = z23;
                iVar = iVar2;
                dVar = dVarC;
                o0Var = o0VarT5;
                z9 = z24;
                i6 = i8;
                fVar2 = fVarM4;
                j2 = j13;
            } else {
                j5 = 26214400;
                j6 = 335544320;
                j7 = 25444352;
                sVar2 = null;
                fVar2 = null;
                o0Var = null;
                dVar = null;
                iVar = null;
                observableBoolean2 = null;
                eVar = null;
                i6 = 0;
                z9 = false;
                z5 = false;
                z12 = false;
                i7 = 0;
                z2 = false;
                z3 = false;
                z10 = false;
                z4 = false;
                z11 = false;
            }
            if ((j2 & 31457280) != 0) {
                if (kVar != 0) {
                    oVarK4 = kVar.k4();
                } else {
                    oVarK4 = null;
                }
                if ((j2 & 25165824) != 0) {
                    lVar2 = null;
                    zV4 = false;
                } else {
                    lVar2 = null;
                    zV4 = false;
                }
                if ((j2 & j4) != 0) {
                    if (oVarK4 != null) {
                        observableBoolean4 = oVarK4.c0;
                    } else {
                        observableBoolean4 = null;
                    }
                    lVar3 = lVar2;
                    R(21, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z22 = observableBoolean4.b;
                    }
                    j8 = j2 & j3;
                    if (j8 != 0) {
                        if (oVarK4 != null) {
                            observableBoolean3 = oVarK4.Z;
                        } else {
                            observableBoolean3 = null;
                        }
                        boolean z39 = z22;
                        R(22, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z6 = observableBoolean3.b;
                        } else {
                            z6 = false;
                        }
                        if (j8 != 0) {
                            if (z6) {
                                j9 = 18253611008L;
                            } else {
                                j9 = 9126805504L;
                            }
                            i4 = i7;
                            j2 |= j9;
                        } else {
                            i4 = i7;
                        }
                        sVar = sVar2;
                        lVar = lVar3;
                        observableBoolean = observableBoolean2;
                        z7 = z21;
                        filterUiType = filterUiType2;
                        i1Var = i1VarB5;
                        i3 = i5;
                        i2 = i6;
                        fVar = fVar2;
                        z = z39;
                    } else {
                        boolean z310 = z22;
                        dimension = dimension;
                        sVar = sVar2;
                        lVar = lVar3;
                        z12 = z12;
                        observableBoolean = observableBoolean2;
                        z7 = z21;
                        z5 = z5;
                        eVar = eVar;
                        filterUiType = filterUiType2;
                        iVar = iVar;
                        i1Var = i1VarB5;
                        dVar = dVar;
                        z4 = z4;
                        i3 = i5;
                        o0Var = o0Var;
                        z3 = z3;
                        i2 = i6;
                        z9 = z9;
                        z2 = z2;
                        fVar = fVar2;
                        z8 = z8;
                        i4 = i7;
                        z = z310;
                        z6 = false;
                    }
                } else {
                    lVar3 = lVar2;
                }
                z22 = false;
                j8 = j2 & j3;
                if (j8 != 0) {
                    if (oVarK4 != null) {
                        observableBoolean3 = oVarK4.Z;
                    } else {
                        observableBoolean3 = null;
                    }
                    boolean z311 = z22;
                    R(22, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z6 = observableBoolean3.b;
                    } else {
                        z6 = false;
                    }
                    if (j8 != 0) {
                        if (z6) {
                            j9 = 18253611008L;
                        } else {
                            j9 = 9126805504L;
                        }
                        i4 = i7;
                        j2 |= j9;
                    } else {
                        i4 = i7;
                    }
                    sVar = sVar2;
                    lVar = lVar3;
                    observableBoolean = observableBoolean2;
                    z7 = z21;
                    filterUiType = filterUiType2;
                    i1Var = i1VarB5;
                    i3 = i5;
                    i2 = i6;
                    fVar = fVar2;
                    z = z311;
                } else {
                    boolean z312 = z22;
                    dimension = dimension;
                    sVar = sVar2;
                    lVar = lVar3;
                    z12 = z12;
                    observableBoolean = observableBoolean2;
                    z7 = z21;
                    z5 = z5;
                    eVar = eVar;
                    filterUiType = filterUiType2;
                    iVar = iVar;
                    i1Var = i1VarB5;
                    dVar = dVar;
                    z4 = z4;
                    i3 = i5;
                    o0Var = o0Var;
                    z3 = z3;
                    i2 = i6;
                    z9 = z9;
                    z2 = z2;
                    fVar = fVar2;
                    z8 = z8;
                    i4 = i7;
                    z = z312;
                    z6 = false;
                }
            } else {
                in.swiggy.android.discovery.splitpage.s sVar6 = sVar2;
                j2 = j2;
                lVar = null;
                zV4 = false;
                dimension = dimension;
                sVar = sVar6;
                z12 = z12;
                observableBoolean = observableBoolean2;
                z7 = z21;
                z5 = z5;
                eVar = eVar;
                filterUiType = filterUiType2;
                iVar = iVar;
                i1Var = i1VarB5;
                dVar = dVar;
                z4 = z4;
                i3 = i5;
                o0Var = o0Var;
                z3 = z3;
                i2 = i6;
                z9 = z9;
                z2 = z2;
                fVar = fVar2;
                z8 = z8;
                z = false;
                i4 = i7;
                z6 = false;
            }
        } else {
            kVar = kVar;
            j3 = 29360128;
            j4 = 27262976;
            j5 = 26214400;
            j6 = 335544320;
            j7 = 25444352;
            j2 = j2;
            sVar = null;
            lVar = null;
            fVar = null;
            i1Var = null;
            filterUiType = null;
            dVar = null;
            eVar = null;
            observableBoolean = null;
            o0Var = null;
            iVar = null;
            z = false;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            zV4 = false;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            dimension = 0.0f;
            z12 = false;
        }
        if ((j2 & 22884122624L) != 0) {
            o0VarT4 = kVar != null ? kVar.t4() : o0Var;
            boolean z40 = ((j2 & FileUtils.ONE_GB) == 0 || o0VarT4 == null) ? false : o0VarT4.u4.b;
            if ((j2 & 4294967296L) != 0) {
                ObservableBoolean observableBoolean11 = o0VarT4 != null ? o0VarT4.b4 : observableBoolean;
                R(7, observableBoolean11);
                if (observableBoolean11 != null) {
                    z12 = observableBoolean11.b;
                }
                if ((j2 & 25165952) != 0) {
                    j2 = z12 ? j2 | FileUtils.ONE_TB : j2 | 549755813888L;
                }
                z19 = !z12;
            } else {
                z19 = false;
            }
            if ((j2 & 17179869184L) != 0) {
                z20 = !(o0VarT4 != null ? o0VarT4.X4() : false);
            } else {
                z20 = false;
            }
            if ((j2 & j6) != 0) {
                z15 = z19;
                ObservableBoolean observableBoolean12 = o0VarT4 != null ? o0VarT4.x4 : null;
                in.swiggy.android.discovery.usecases.o0 o0Var2 = o0VarT4;
                R(18, observableBoolean12);
                boolean z41 = observableBoolean12 != null ? observableBoolean12.b : false;
                if ((j2 & 67108864) != 0) {
                    z13 = !z41;
                    z17 = z41;
                    o0VarT4 = o0Var2;
                } else {
                    z17 = z41;
                    o0VarT4 = o0Var2;
                    z13 = false;
                }
            } else {
                z15 = z19;
                z13 = false;
                z17 = false;
            }
            z16 = z20;
            z14 = z40;
        } else {
            z = z;
            i2 = i2;
            i4 = i4;
            z13 = false;
            z14 = false;
            z15 = false;
            z16 = false;
            z17 = false;
            o0VarT4 = o0Var;
        }
        long j22 = j2 & j7;
        if (j22 != 0) {
            if (!z11) {
                z13 = false;
            }
            if (!z11) {
                z17 = false;
            }
            z18 = z17;
        } else {
            z13 = false;
            z18 = false;
        }
        long j23 = j2 & j3;
        if (j23 != 0) {
            if (!z6) {
                z14 = false;
            }
            if (!z6) {
                z16 = false;
            }
        } else {
            z16 = false;
            z14 = false;
        }
        long j24 = j2 & 25165954;
        if (j24 != 0 && z5) {
            z34 = z15;
        }
        boolean z42 = z34;
        if ((j2 & 25296896) != 0) {
            this.w.Z(eVar);
        }
        if ((j2 & 25165828) != 0) {
            com.facebook.appevents.c.z0(this.y, z3);
        }
        if (j22 != 0) {
            com.facebook.appevents.c.z0(this.z, z13);
            this.B.Z(Boolean.valueOf(z13));
            com.facebook.appevents.c.z0(this.C.f10142e, z18);
            this.C.Z(Boolean.valueOf(z18));
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.e0(this.z, dimension);
        }
        if ((j2 & 25166848) != 0) {
            com.facebook.appevents.c.z0(this.A, z4);
        }
        if ((j2 & 25167872) != 0) {
            this.B.a0(fVar);
        }
        if ((j2 & 25165824) != 0) {
            this.C.a0(dVar);
            this.E.a0(o0VarT4);
            this.E.Z(i1Var);
            this.H.c0(lVar);
            this.K.Z(filterUiType);
            this.K.a0(Boolean.valueOf(z9));
            this.K.d0(Boolean.valueOf(zV4));
            this.L.Z(Boolean.valueOf(zV4));
        }
        if ((j2 & 25166080) != 0) {
            com.facebook.appevents.c.z0(this.D, z2);
            if (this.M.m()) {
                ((androidx.databinding.z) this.M.b).N(225, sVar);
            }
            if (this.N.m()) {
                ((androidx.databinding.z) this.N.b).N(225, sVar);
            }
        }
        if ((j2 & 25174016) != 0) {
            kotlin.jvm.internal.m.X(this.D, i3);
        }
        if ((j2 & 25165840) != 0) {
            int i11 = i2;
            kotlin.jvm.internal.m.d(this.F, i11);
            if (!this.M.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.M.f6552a, i11);
            }
        }
        if ((j2 & 25165952) != 0) {
            int i12 = i4;
            kotlin.jvm.internal.m.d(this.G, i12);
            if (!this.N.m()) {
                kotlin.jvm.internal.m.d((ViewStub) this.N.f6552a, i12);
            }
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.z0(this.H.f10142e, z);
        }
        if (j24 != 0) {
            com.facebook.appevents.c.z0(this.I, z42);
            if (!this.J.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.J.f6552a, z42);
            }
        }
        if ((j2 & 25165826) != 0 && this.J.m()) {
            ((androidx.databinding.z) this.J.b).N(225, iVar);
        }
        if ((j2 & 25165888) != 0) {
            this.K.c0(Boolean.valueOf(z7));
            this.K.e0(Boolean.valueOf(z8));
        }
        if (j23 != 0) {
            this.K.f0(Boolean.valueOf(z16));
            this.L.c0(Boolean.valueOf(z14));
        }
        if ((j2 & 25166336) != 0) {
            this.L.a0(Boolean.valueOf(z10));
        }
        this.E.h();
        this.w.h();
        this.K.h();
        this.L.h();
        this.H.h();
        this.C.h();
        this.B.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.J.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.M.b;
        if (zVar2 != null) {
            zVar2.h();
        }
        androidx.databinding.z zVar3 = (androidx.databinding.z) this.N.b;
        if (zVar3 != null) {
            zVar3.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.P != 0) {
                    return true;
                }
                return this.E.p() || this.w.p() || this.K.p() || this.L.p() || this.H.p() || this.C.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.P = 16777216L;
        }
        this.E.t();
        this.w.t();
        this.K.t();
        this.L.t();
        this.H.t();
        this.C.t();
        this.B.t();
        C();
    }
}
