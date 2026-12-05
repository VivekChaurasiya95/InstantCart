package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.mxn.grid.nativemxn.GridScrollBarView;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicator;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends androidx.databinding.z {
    public static final androidx.work.impl.model.z L;
    public static final SparseIntArray M;
    public final DotIndicator A;
    public final FrameLayout B;
    public final PageNumberIndicator C;
    public final RecyclerView D;
    public final androidx.compose.runtime.internal.b E;
    public Integer F;
    public in.swiggy.android.mxn.grid.nativemxn.u G;
    public final FrameLayout H;
    public final d0 I;
    public final o0 J;
    public long K;
    public final androidx.compose.runtime.internal.b w;
    public final LinearLayout x;
    public final View y;
    public final GridScrollBarView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        L = zVar;
        zVar.Q(1, new String[]{"grid_footer_item"}, new int[]{9}, new int[]{in.swiggy.android.mxn.l.grid_footer_item});
        zVar.Q(2, new String[]{"grid_section_intro_card"}, new int[]{8}, new int[]{in.swiggy.android.mxn.l.grid_section_intro_card});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.background_stub, 10);
        sparseIntArray.put(in.swiggy.android.mxn.k.titleSubtitleStub, 11);
    }

    public u(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, L, M);
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[10]);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        View view2 = (View) objArrX[4];
        GridScrollBarView gridScrollBarView = (GridScrollBarView) objArrX[5];
        DotIndicator dotIndicator = (DotIndicator) objArrX[6];
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        PageNumberIndicator pageNumberIndicator = (PageNumberIndicator) objArrX[7];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[11]);
        super(21, view, gVar);
        this.w = bVar;
        this.x = linearLayout;
        this.y = view2;
        this.z = gridScrollBarView;
        this.A = dotIndicator;
        this.B = frameLayout;
        this.C = pageNumberIndicator;
        this.D = recyclerView;
        this.E = bVar2;
        this.K = -1L;
        bVar.f6555e = this;
        linearLayout.setTag(null);
        view2.setTag(null);
        gridScrollBarView.setTag(null);
        dotIndicator.setTag(null);
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[0];
        this.H = frameLayout2;
        frameLayout2.setTag(null);
        d0 d0Var = (d0) objArrX[9];
        this.I = d0Var;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        o0 o0Var = (o0) objArrX[8];
        this.J = o0Var;
        if (o0Var != null) {
            o0Var.f10148k = this;
        }
        pageNumberIndicator.setTag(null);
        recyclerView.setTag(null);
        bVar2.f6555e = this;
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
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= FileUtils.ONE_MB;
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
        this.J.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((in.swiggy.android.mxn.grid.nativemxn.u) obj);
            return true;
        }
        if (155 != i2) {
            return false;
        }
        Z((Integer) obj);
        return true;
    }

    public final void Z(Integer num) {
        this.F = num;
        synchronized (this) {
            this.K |= 4194304;
        }
        c(155);
        C();
    }

    public final void a0(in.swiggy.android.mxn.grid.nativemxn.u uVar) {
        this.G = uVar;
        synchronized (this) {
            this.K |= 2097152;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0288  */
    /* JADX WARN: Code duplicated, block: B:103:0x028b  */
    /* JADX WARN: Code duplicated, block: B:105:0x028e  */
    /* JADX WARN: Code duplicated, block: B:110:0x029f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:116:0x02af  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02da  */
    /* JADX WARN: Code duplicated, block: B:130:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:142:0x0301  */
    /* JADX WARN: Code duplicated, block: B:146:0x030a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x030c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0315  */
    /* JADX WARN: Code duplicated, block: B:152:0x0322  */
    /* JADX WARN: Code duplicated, block: B:153:0x0324  */
    /* JADX WARN: Code duplicated, block: B:157:0x0331 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0333  */
    /* JADX WARN: Code duplicated, block: B:160:0x0338  */
    /* JADX WARN: Code duplicated, block: B:163:0x0342  */
    /* JADX WARN: Code duplicated, block: B:164:0x0345  */
    /* JADX WARN: Code duplicated, block: B:168:0x034e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0350  */
    /* JADX WARN: Code duplicated, block: B:171:0x0355  */
    /* JADX WARN: Code duplicated, block: B:174:0x035f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0366  */
    /* JADX WARN: Code duplicated, block: B:179:0x0370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x0372  */
    /* JADX WARN: Code duplicated, block: B:182:0x037f  */
    /* JADX WARN: Code duplicated, block: B:185:0x038e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0391  */
    /* JADX WARN: Code duplicated, block: B:187:0x0393  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:196:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:197:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:201:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:207:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:208:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:212:0x03dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x03df  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:218:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:223:0x040a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x040c  */
    /* JADX WARN: Code duplicated, block: B:225:0x040f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0417 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:230:0x043a  */
    /* JADX WARN: Code duplicated, block: B:232:0x044d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0452  */
    /* JADX WARN: Code duplicated, block: B:237:0x045c  */
    /* JADX WARN: Code duplicated, block: B:238:0x045f  */
    /* JADX WARN: Code duplicated, block: B:239:0x0461  */
    /* JADX WARN: Code duplicated, block: B:242:0x047a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x047c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0483  */
    /* JADX WARN: Code duplicated, block: B:248:0x048b  */
    /* JADX WARN: Code duplicated, block: B:249:0x048e  */
    /* JADX WARN: Code duplicated, block: B:253:0x049a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x049c  */
    /* JADX WARN: Code duplicated, block: B:255:0x049f  */
    /* JADX WARN: Code duplicated, block: B:257:0x04a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:260:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:263:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:265:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:267:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:270:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:271:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:275:0x04d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:277:0x04de  */
    /* JADX WARN: Code duplicated, block: B:280:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:282:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:283:0x0501  */
    /* JADX WARN: Code duplicated, block: B:285:0x0511  */
    /* JADX WARN: Code duplicated, block: B:288:0x0522  */
    /* JADX WARN: Code duplicated, block: B:290:0x0529  */
    /* JADX WARN: Code duplicated, block: B:293:0x0535  */
    /* JADX WARN: Code duplicated, block: B:295:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:296:0x0611  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0210  */
    /* JADX WARN: Code duplicated, block: B:77:0x021f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0225  */
    /* JADX WARN: Code duplicated, block: B:82:0x022d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0230  */
    /* JADX WARN: Code duplicated, block: B:84:0x0232  */
    /* JADX WARN: Code duplicated, block: B:87:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x024c  */
    /* JADX WARN: Code duplicated, block: B:89:0x024f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0256  */
    /* JADX WARN: Code duplicated, block: B:93:0x025d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0265 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0267  */
    /* JADX WARN: Code duplicated, block: B:99:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [in.swiggy.dls.componentkit.view.pageIndicator.PageNumberIndicator] */
    /* JADX WARN: Type inference failed for: r0v117, types: [android.view.View, androidx.recyclerview.widget.RecyclerView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v54, types: [android.view.View, androidx.recyclerview.widget.RecyclerView] */
    /* JADX WARN: Type inference failed for: r0v76, types: [in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator] */
    /* JADX WARN: Type inference failed for: r101v0 */
    /* JADX WARN: Type inference failed for: r101v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r101v5 */
    /* JADX WARN: Type inference failed for: r101v6 */
    /* JADX WARN: Type inference failed for: r120v0 */
    /* JADX WARN: Type inference failed for: r120v1 */
    /* JADX WARN: Type inference failed for: r120v2 */
    /* JADX WARN: Type inference failed for: r120v3 */
    /* JADX WARN: Type inference failed for: r120v4 */
    /* JADX WARN: Type inference failed for: r120v5 */
    /* JADX WARN: Type inference failed for: r120v6 */
    /* JADX WARN: Type inference failed for: r120v7 */
    /* JADX WARN: Type inference failed for: r123v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r123v5 */
    /* JADX WARN: Type inference failed for: r123v6 */
    /* JADX WARN: Type inference failed for: r144v0, types: [androidx.databinding.z, in.swiggy.android.mxn.databinding.u] */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [in.swiggy.dls.common_component_kit.view.dotIndicator.model.f] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v131, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v141 */
    /* JADX WARN: Type inference failed for: r2v142, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v153, types: [androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v158, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v165, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v171 */
    /* JADX WARN: Type inference failed for: r2v174 */
    /* JADX WARN: Type inference failed for: r2v175, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v189 */
    /* JADX WARN: Type inference failed for: r2v190, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v2, types: [in.swiggy.dls.common_component_kit.model.DoTextInfoV2] */
    /* JADX WARN: Type inference failed for: r2v217 */
    /* JADX WARN: Type inference failed for: r2v218 */
    /* JADX WARN: Type inference failed for: r2v219 */
    /* JADX WARN: Type inference failed for: r2v220 */
    /* JADX WARN: Type inference failed for: r2v221 */
    /* JADX WARN: Type inference failed for: r2v222 */
    /* JADX WARN: Type inference failed for: r2v223 */
    /* JADX WARN: Type inference failed for: r2v224 */
    /* JADX WARN: Type inference failed for: r2v225 */
    /* JADX WARN: Type inference failed for: r2v227 */
    /* JADX WARN: Type inference failed for: r2v230 */
    /* JADX WARN: Type inference failed for: r2v231 */
    /* JADX WARN: Type inference failed for: r2v232 */
    /* JADX WARN: Type inference failed for: r2v233 */
    /* JADX WARN: Type inference failed for: r2v234 */
    /* JADX WARN: Type inference failed for: r2v235 */
    /* JADX WARN: Type inference failed for: r2v236 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35, types: [in.swiggy.dls.componentkit.view.pageIndicator.model.a] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v105, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v110, types: [in.swiggy.android.mxn.grid.viewmodels.a0] */
    /* JADX WARN: Type inference failed for: r3v116, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.databinding.ObservableFloat] */
    /* JADX WARN: Type inference failed for: r3v125 */
    /* JADX WARN: Type inference failed for: r3v126 */
    /* JADX WARN: Type inference failed for: r3v127 */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v130 */
    /* JADX WARN: Type inference failed for: r3v131 */
    /* JADX WARN: Type inference failed for: r3v132 */
    /* JADX WARN: Type inference failed for: r3v133 */
    /* JADX WARN: Type inference failed for: r3v134 */
    /* JADX WARN: Type inference failed for: r3v135 */
    /* JADX WARN: Type inference failed for: r3v136 */
    /* JADX WARN: Type inference failed for: r3v137 */
    /* JADX WARN: Type inference failed for: r3v23, types: [in.swiggy.android.commonsui.utils.h] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [in.swiggy.android.instamart_widgets_kit.usecase.a] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v74, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80, types: [in.swiggy.android.mxn.grid.viewmodels.y] */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v18, types: [in.swiggy.android.listingkit.interfaces.l] */
    /* JADX WARN: Type inference failed for: r4v23, types: [in.swiggy.android.commonsui.bindingadapters.h] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [in.swiggy.android.commonsui.bindingadapters.x] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r5v12, types: [in.swiggy.android.mxn.grid.viewmodels.a0] */
    /* JADX WARN: Type inference failed for: r65v0 */
    /* JADX WARN: Type inference failed for: r65v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r65v4 */
    /* JADX WARN: Type inference failed for: r6v33, types: [in.swiggy.android.mxn.grid.model.b] */
    /* JADX WARN: Type inference failed for: r6v44, types: [androidx.recyclerview.widget.RecyclerView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r87v0 */
    /* JADX WARN: Type inference failed for: r87v1 */
    /* JADX WARN: Type inference failed for: r87v5 */
    /* JADX WARN: Type inference failed for: r87v6 */
    /* JADX WARN: Type inference failed for: r88v3 */
    /* JADX WARN: Type inference failed for: r88v4 */
    /* JADX WARN: Type inference failed for: r88v7 */
    /* JADX WARN: Type inference failed for: r88v8 */
    /* JADX WARN: Type inference failed for: r88v9 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [androidx.recyclerview.widget.i1] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r91v16 */
    /* JADX WARN: Type inference failed for: r99v0 */
    /* JADX WARN: Type inference failed for: r99v1 */
    /* JADX WARN: Type inference failed for: r99v10 */
    /* JADX WARN: Type inference failed for: r99v11 */
    /* JADX WARN: Type inference failed for: r99v12 */
    /* JADX WARN: Type inference failed for: r99v13 */
    /* JADX WARN: Type inference failed for: r99v14 */
    /* JADX WARN: Type inference failed for: r99v3 */
    /* JADX WARN: Type inference failed for: r99v4 */
    /* JADX WARN: Type inference failed for: r99v5 */
    /* JADX WARN: Type inference failed for: r99v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:275:0x04d7
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 3330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.databinding.u.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.J.p() || this.I.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 8388608L;
        }
        this.J.t();
        this.I.t();
        C();
    }
}
