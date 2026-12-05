package in.swiggy.android.imPdp.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.imPdp.viewmodels.i0;
import in.swiggy.android.imPdp.viewmodels.n0;
import java.util.HashMap;
import kotlin.Pair;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final androidx.work.impl.model.z R;
    public static final SparseIntArray S;
    public final CardView A;
    public final DlsTextView B;
    public final View C;
    public final View D;
    public final SwiggyCommonRecyclerView E;
    public final f F;
    public final FrameLayout G;
    public final in.swiggy.android.instamart_widgets_kit.databinding.a H;
    public final View I;
    public final in.swiggy.android.instamart_widgets.databinding.s J;
    public final m K;
    public final ConstraintLayout L;
    public final in.swiggy.android.instamart_widgets_kit.databinding.b M;
    public final n N;
    public final DlsTextView O;
    public in.swiggy.android.imPdp.viewmodels.w P;
    public long Q;
    public final u w;
    public final g x;
    public final View y;
    public final SwiggyCommonRecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(21);
        R = zVar;
        zVar.Q(0, new String[]{"im_pdp_image_header_container", "im_pdp_switch_callout_strip", "layout_pdp_action_header", "multivariant_layout", "im_pdp_item_price_container_v2", "layout_rx_desc", "layout_kyc_desc"}, new int[]{9, 11, 12, 13, 14, 15, 16}, new int[]{in.swiggy.android.imPdp.n.im_pdp_image_header_container, in.swiggy.android.imPdp.n.im_pdp_switch_callout_strip, in.swiggy.android.imPdp.n.layout_pdp_action_header, in.swiggy.android.instamart_widgets.f.multivariant_layout, in.swiggy.android.imPdp.n.im_pdp_item_price_container_v2, in.swiggy.android.instamart_widgets_kit.d.layout_rx_desc, in.swiggy.android.instamart_widgets_kit.d.layout_kyc_desc});
        zVar.Q(1, new String[]{"im_pdp_insta_anchor"}, new int[]{10}, new int[]{in.swiggy.android.imPdp.n.im_pdp_insta_anchor});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.bgGradient, 17);
        sparseIntArray.put(in.swiggy.android.imPdp.m.compliance_tag_barrier, 18);
        sparseIntArray.put(in.swiggy.android.imPdp.m.topCardDivider, 19);
        sparseIntArray.put(in.swiggy.android.imPdp.m.pdp_header_end, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(25, view, gVar);
        Object[] objArrX = z.x(gVar, view, 21, R, S);
        u uVar = (u) objArrX[12];
        g gVar2 = (g) objArrX[10];
        View view2 = (View) objArrX[17];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[7];
        CardView cardView = (CardView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        View view3 = (View) objArrX[2];
        View view4 = (View) objArrX[8];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = (SwiggyCommonRecyclerView) objArrX[5];
        f fVar = (f) objArrX[9];
        FrameLayout frameLayout = (FrameLayout) objArrX[1];
        in.swiggy.android.instamart_widgets_kit.databinding.a aVar = (in.swiggy.android.instamart_widgets_kit.databinding.a) objArrX[16];
        View view5 = (View) objArrX[20];
        in.swiggy.android.instamart_widgets.databinding.s sVar = (in.swiggy.android.instamart_widgets.databinding.s) objArrX[13];
        m mVar = (m) objArrX[14];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        in.swiggy.android.instamart_widgets_kit.databinding.b bVar = (in.swiggy.android.instamart_widgets_kit.databinding.b) objArrX[15];
        n nVar = (n) objArrX[11];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = uVar;
        this.x = gVar2;
        this.y = view2;
        this.z = swiggyCommonRecyclerView;
        this.A = cardView;
        this.B = dlsTextView;
        this.C = view3;
        this.D = view4;
        this.E = swiggyCommonRecyclerView2;
        this.F = fVar;
        this.G = frameLayout;
        this.H = aVar;
        this.I = view5;
        this.J = sVar;
        this.K = mVar;
        this.L = constraintLayout;
        this.M = bVar;
        this.N = nVar;
        this.O = dlsTextView2;
        this.Q = -1L;
        if (uVar != null) {
            uVar.f10148k = this;
        }
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        cardView.setTag(null);
        dlsTextView.setTag(null);
        view3.setTag(null);
        view4.setTag(null);
        swiggyCommonRecyclerView2.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
        frameLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        if (sVar != null) {
            sVar.f10148k = this;
        }
        if (mVar != null) {
            mVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        if (bVar != null) {
            bVar.f10148k = this;
        }
        if (nVar != null) {
            nVar.f10148k = this;
        }
        dlsTextView2.setTag(null);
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
                    this.Q |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 16777216;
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
        this.F.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.N.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.J.J(lifecycleOwner);
        this.K.J(lifecycleOwner);
        this.M.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.P = (in.swiggy.android.imPdp.viewmodels.w) obj;
        synchronized (this) {
            this.Q |= 33554432;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017b  */
    /* JADX WARN: Code duplicated, block: B:101:0x0182  */
    /* JADX WARN: Code duplicated, block: B:103:0x0186  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01be  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:143:0x0202  */
    /* JADX WARN: Code duplicated, block: B:144:0x0207  */
    /* JADX WARN: Code duplicated, block: B:148:0x0213  */
    /* JADX WARN: Code duplicated, block: B:150:0x0217  */
    /* JADX WARN: Code duplicated, block: B:152:0x021c  */
    /* JADX WARN: Code duplicated, block: B:155:0x0225  */
    /* JADX WARN: Code duplicated, block: B:156:0x022c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x023b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0240  */
    /* JADX WARN: Code duplicated, block: B:166:0x0249  */
    /* JADX WARN: Code duplicated, block: B:167:0x024c  */
    /* JADX WARN: Code duplicated, block: B:169:0x024f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0251  */
    /* JADX WARN: Code duplicated, block: B:172:0x0259  */
    /* JADX WARN: Code duplicated, block: B:175:0x0262  */
    /* JADX WARN: Code duplicated, block: B:177:0x0267 A[PHI: r55
  0x0267: PHI (r55v6 long) = (r2v22 long), (r55v17 long) binds: [B:159:0x0237, B:173:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:180:0x0270  */
    /* JADX WARN: Code duplicated, block: B:182:0x0274  */
    /* JADX WARN: Code duplicated, block: B:183:0x0277  */
    /* JADX WARN: Code duplicated, block: B:186:0x027f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0286  */
    /* JADX WARN: Code duplicated, block: B:191:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0291  */
    /* JADX WARN: Code duplicated, block: B:194:0x0296  */
    /* JADX WARN: Code duplicated, block: B:197:0x029f  */
    /* JADX WARN: Code duplicated, block: B:198:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:200:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:201:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:205:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:209:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:212:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:214:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:271:0x03f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:272:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:273:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:275:0x0401  */
    /* JADX WARN: Code duplicated, block: B:278:0x040a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:280:0x040d  */
    /* JADX WARN: Code duplicated, block: B:282:0x0416  */
    /* JADX WARN: Code duplicated, block: B:285:0x041f  */
    /* JADX WARN: Code duplicated, block: B:286:0x042e  */
    /* JADX WARN: Code duplicated, block: B:289:0x0436  */
    /* JADX WARN: Code duplicated, block: B:292:0x047d  */
    /* JADX WARN: Code duplicated, block: B:295:0x048d  */
    /* JADX WARN: Code duplicated, block: B:298:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:301:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:304:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:307:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:310:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:313:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:316:0x0509  */
    /* JADX WARN: Code duplicated, block: B:319:0x0516  */
    /* JADX WARN: Code duplicated, block: B:321:0x0526  */
    /* JADX WARN: Code duplicated, block: B:324:0x0533  */
    /* JADX WARN: Code duplicated, block: B:327:0x0540  */
    /* JADX WARN: Code duplicated, block: B:329:0x054b  */
    /* JADX WARN: Code duplicated, block: B:332:0x055a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:76:0x0100  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:80:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0117  */
    /* JADX WARN: Code duplicated, block: B:86:0x011d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0128  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0130  */
    /* JADX WARN: Code duplicated, block: B:96:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0139  */
    /* JADX WARN: Code duplicated, block: B:98:0x016c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        androidx.databinding.q qVar;
        boolean z;
        i0 i0Var;
        Pair pair;
        String str;
        boolean z2;
        in.swiggy.android.instamart_widgets.rxdescription.a aVar;
        in.swiggy.android.listingkit.f fVar;
        in.swiggy.android.instamart_widgets.kycdescription.b bVar;
        boolean z3;
        boolean z4;
        int i2;
        in.swiggy.android.listingkit.f fVar2;
        in.swiggy.android.imPdp.viewmodels.j jVar;
        boolean z5;
        String str2;
        boolean z6;
        boolean z7;
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar3;
        boolean z8;
        androidx.databinding.q qVar2;
        boolean z9;
        HashMap mapB;
        int i3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        long j9;
        boolean z14;
        long j10;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        long j11;
        boolean z19;
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar4;
        long j12;
        boolean z20;
        in.swiggy.android.listingkit.f fVar5;
        in.swiggy.android.imPdp.viewmodels.j jVar2;
        in.swiggy.android.listingkit.f fVar6;
        in.swiggy.android.instamart_widgets.rxdescription.a aVar2;
        androidx.databinding.q qVar3;
        androidx.databinding.q qVar4;
        Pair pair2;
        boolean z21;
        Pair pair3;
        boolean z22;
        boolean z23;
        int i4;
        int i5;
        long j13;
        long j14;
        String str3;
        i0 i0Var2;
        boolean z24;
        i0 i0Var3;
        boolean z25;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean2;
        boolean z26;
        long j15;
        ObservableField observableField3;
        ObservableField observableField4;
        n0 n0Var;
        ObservableField observableField5;
        in.swiggy.android.mvvm.base.a aVar3;
        dagger.a aVarO4;
        j0 j0Var;
        ObservableBoolean observableBoolean3;
        long j16;
        ObservableField observableField6;
        ObservableBoolean observableBoolean4;
        Resources resources;
        float dimension;
        long j17;
        ObservableBoolean observableBoolean5;
        synchronized (this) {
            j2 = this.Q;
            this.Q = 0L;
        }
        in.swiggy.android.imPdp.viewmodels.w wVar = this.P;
        long j18 = 102166525 & j2;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j18 != 0) {
            long j19 = j2 & 100663813;
            if (j19 != 0) {
                ObservableBoolean observableBoolean6 = wVar != null ? wVar.w2 : null;
                R(0, observableBoolean6);
                z17 = observableBoolean6 != null ? observableBoolean6.b : false;
                if (j19 != 0) {
                    j2 |= z17 ? 268435456L : 134217728L;
                }
            } else {
                z17 = false;
            }
            if ((j2 & 100663304) != 0) {
                ObservableBoolean observableBoolean7 = wVar != null ? wVar.X3 : null;
                j3 = 101711872;
                R(3, observableBoolean7);
                if (observableBoolean7 != null) {
                    z18 = observableBoolean7.b;
                }
                if ((j2 & 100663312) == 0) {
                    z = false;
                } else {
                    if (wVar != null) {
                        observableBoolean5 = wVar.D2;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(4, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z = observableBoolean5.b;
                    } else {
                        z = false;
                    }
                }
                j11 = j2 & 100663328;
                j4 = 100925440;
                if (j11 != 0) {
                    if (wVar != null) {
                        observableBoolean4 = wVar.i5;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(5, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z19 = observableBoolean4.b;
                    } else {
                        z19 = false;
                    }
                    if (j11 != 0) {
                        if (z19) {
                            j17 = 4294967296L;
                        } else {
                            j17 = 2147483648L;
                        }
                        j2 |= j17;
                    }
                    resources = this.L.getResources();
                    if (z19) {
                        dimension = -resources.getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    } else {
                        dimension = resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp);
                    }
                    f2 = dimension;
                } else {
                    z19 = false;
                }
                if ((j2 & 100663360) == 0) {
                    fVar4 = null;
                } else {
                    if (wVar != null) {
                        observableField6 = wVar.n;
                    } else {
                        observableField6 = null;
                    }
                    R(6, observableField6);
                    if (observableField6 != null) {
                        fVar4 = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.f) observableField6.e();
                    } else {
                        fVar4 = null;
                    }
                }
                j12 = j2 & 100663940;
                j5 = 100794368;
                if (j12 != 0) {
                    if (wVar != null) {
                        observableBoolean3 = wVar.v2;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(7, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z20 = observableBoolean3.b;
                    } else {
                        z20 = false;
                    }
                    if (j12 != 0) {
                        if (z20) {
                            j16 = 17179869184L;
                        } else {
                            j16 = 8589934592L;
                        }
                        j2 |= j16;
                    }
                } else {
                    z20 = false;
                }
                if ((j2 & 100663552) != 0) {
                    if (wVar != null) {
                        qVar = wVar.a5;
                    } else {
                        qVar = null;
                    }
                    T(8, qVar);
                } else {
                    qVar = null;
                }
                if ((j2 & 100663296) != 0) {
                    if (wVar != null) {
                        aVarO4 = wVar.o4();
                        jVar2 = (in.swiggy.android.imPdp.viewmodels.j) wVar.k5.getF87262a();
                        j6 = 100696064;
                        bVar = (in.swiggy.android.instamart_widgets.kycdescription.b) wVar.y4.getF87262a();
                        fVar6 = (in.swiggy.android.listingkit.f) wVar.w4.getF87262a();
                        j7 = 100679680;
                        aVar2 = (in.swiggy.android.instamart_widgets.rxdescription.a) wVar.x4.getF87262a();
                        fVar5 = (in.swiggy.android.listingkit.f) wVar.v4.getF87262a();
                    } else {
                        j6 = 100696064;
                        j7 = 100679680;
                        fVar5 = null;
                        jVar2 = null;
                        bVar = null;
                        fVar6 = null;
                        aVar2 = null;
                        aVarO4 = null;
                    }
                    if (aVarO4 != null) {
                        j0Var = (j0) aVarO4.get();
                    } else {
                        j0Var = null;
                    }
                    mapB = j0Var != null ? j0Var.b() : null;
                    if ((j2 & 100664320) != 0) {
                        if (wVar != null) {
                            qVar3 = wVar.A3;
                        } else {
                            qVar3 = null;
                        }
                        T(10, qVar3);
                    } else {
                        qVar3 = null;
                    }
                    if ((j2 & 100665344) != 0) {
                        if (wVar != null) {
                            observableField5 = wVar.o2;
                        } else {
                            observableField5 = null;
                        }
                        qVar4 = qVar3;
                        R(11, observableField5);
                        if (observableField5 != null) {
                            pair2 = (Pair) observableField5.e();
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            aVar3 = (in.swiggy.android.mvvm.base.a) pair2.f87263a;
                        } else {
                            aVar3 = null;
                        }
                        z21 = aVar3 != null;
                        if ((j2 & 100671488) != 0) {
                            pair3 = pair2;
                            if (wVar != null) {
                                observableField4 = wVar.B2;
                            } else {
                                observableField4 = null;
                            }
                            z22 = z21;
                            R(13, observableField4);
                            if (observableField4 != null) {
                                n0Var = (n0) observableField4.e();
                            } else {
                                n0Var = null;
                            }
                            if (n0Var != null) {
                                i4 = n0Var.b;
                                z23 = n0Var.f52921a;
                            }
                            if ((j2 & j7) != 0) {
                                z2 = z23;
                                if (wVar != null) {
                                    observableField3 = wVar.C2;
                                } else {
                                    observableField3 = null;
                                }
                                i5 = i4;
                                R(14, observableField3);
                                String str4 = observableField3 != null ? (String) observableField3.e() : null;
                                j13 = j2 & j6;
                                String str5 = str4;
                                if (j13 == 0) {
                                    i3 = 0;
                                } else {
                                    if (wVar != null) {
                                        observableBoolean2 = wVar.B3;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    R(15, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        z26 = observableBoolean2.b;
                                    } else {
                                        z26 = false;
                                    }
                                    if (j13 != 0) {
                                        if (z26) {
                                            j15 = 68719476736L;
                                        } else {
                                            j15 = 34359738368L;
                                        }
                                        j2 |= j15;
                                    }
                                    if (z26) {
                                        i3 = 0;
                                    } else {
                                        i3 = 8;
                                    }
                                }
                                j14 = j2;
                                if ((j14 & 100794368) != 0) {
                                    j8 = j14;
                                    if (wVar != null) {
                                        observableField2 = wVar.A2;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(17, observableField2);
                                    str3 = observableField2 != null ? (String) observableField2.e() : null;
                                    if ((j8 & 100925440) != 0) {
                                        if (wVar != null) {
                                            observableField = wVar.o4;
                                        } else {
                                            observableField = null;
                                        }
                                        str2 = str3;
                                        R(18, observableField);
                                        if (observableField != null) {
                                            i0Var2 = (i0) observableField.e();
                                        } else {
                                            i0Var2 = null;
                                        }
                                        z24 = i0Var2 != null;
                                        if ((j8 & j3) != 0) {
                                            i0Var3 = i0Var2;
                                            if (wVar != null) {
                                                observableBoolean = wVar.X4;
                                            } else {
                                                observableBoolean = null;
                                            }
                                            z25 = z24;
                                            R(20, observableBoolean);
                                            if (observableBoolean != null) {
                                                int i6 = i5;
                                                z9 = observableBoolean.b;
                                                i2 = i6;
                                            }
                                            z5 = z17;
                                            z6 = z18;
                                            qVar2 = qVar4;
                                            pair = pair3;
                                            str = str5;
                                            fVar3 = fVar4;
                                            z7 = z20;
                                            aVar = aVar2;
                                            z3 = z25;
                                            jVar = jVar2;
                                            z4 = z22;
                                            z8 = z19;
                                            fVar = fVar6;
                                            fVar2 = fVar5;
                                            i0Var = i0Var3;
                                        } else {
                                            i0Var3 = i0Var2;
                                            z25 = z24;
                                        }
                                        i2 = i5;
                                        z9 = false;
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str5;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        str2 = str3;
                                        i0Var2 = null;
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i7 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i7;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str5;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str5;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    j8 = j14;
                                }
                                if ((j8 & 100925440) != 0) {
                                    if (wVar != null) {
                                        observableField = wVar.o4;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str3;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        i0Var2 = (i0) observableField.e();
                                    } else {
                                        i0Var2 = null;
                                    }
                                    if (i0Var2 != null) {
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i8 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i8;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str5;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str5;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    str2 = str3;
                                    i0Var2 = null;
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i9 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i9;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str5;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str5;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                z2 = z23;
                                i5 = i4;
                            }
                            j13 = j2 & j6;
                            String str6 = str4;
                            if (j13 == 0) {
                                i3 = 0;
                            } else {
                                if (wVar != null) {
                                    observableBoolean2 = wVar.B3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z26 = observableBoolean2.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j15 = 68719476736L;
                                    } else {
                                        j15 = 34359738368L;
                                    }
                                    j2 |= j15;
                                }
                                if (z26) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                            }
                            j14 = j2;
                            if ((j14 & 100794368) != 0) {
                                j8 = j14;
                                if (wVar != null) {
                                    observableField2 = wVar.A2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j8 & 100925440) != 0) {
                                    if (wVar != null) {
                                        observableField = wVar.o4;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str3;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        i0Var2 = (i0) observableField.e();
                                    } else {
                                        i0Var2 = null;
                                    }
                                    if (i0Var2 != null) {
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i10 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i10;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str6;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str6;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    str2 = str3;
                                    i0Var2 = null;
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str6;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str6;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                j8 = j14;
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i12 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i12;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str6;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str6;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i13 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i13;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str6;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str6;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            pair3 = pair2;
                            z22 = z21;
                        }
                        z23 = false;
                        i4 = 0;
                        if ((j2 & j7) != 0) {
                            z2 = z23;
                            if (wVar != null) {
                                observableField3 = wVar.C2;
                            } else {
                                observableField3 = null;
                            }
                            i5 = i4;
                            R(14, observableField3);
                            if (observableField3 != null) {
                            }
                            j13 = j2 & j6;
                            String str7 = str4;
                            if (j13 == 0) {
                                i3 = 0;
                            } else {
                                if (wVar != null) {
                                    observableBoolean2 = wVar.B3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z26 = observableBoolean2.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j15 = 68719476736L;
                                    } else {
                                        j15 = 34359738368L;
                                    }
                                    j2 |= j15;
                                }
                                if (z26) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                            }
                            j14 = j2;
                            if ((j14 & 100794368) != 0) {
                                j8 = j14;
                                if (wVar != null) {
                                    observableField2 = wVar.A2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j8 & 100925440) != 0) {
                                    if (wVar != null) {
                                        observableField = wVar.o4;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str3;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        i0Var2 = (i0) observableField.e();
                                    } else {
                                        i0Var2 = null;
                                    }
                                    if (i0Var2 != null) {
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i14 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i14;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str7;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str7;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    str2 = str3;
                                    i0Var2 = null;
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i15 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i15;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str7;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str7;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                j8 = j14;
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i16 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i16;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str7;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str7;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i17 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i17;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str7;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str7;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            z2 = z23;
                            i5 = i4;
                        }
                        j13 = j2 & j6;
                        String str8 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i18 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i18;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str8;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str8;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i19 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i19;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str8;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str8;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i110 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i110;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str8;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str8;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str8;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str8;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        qVar4 = qVar3;
                        pair2 = null;
                    }
                    if ((j2 & 100671488) != 0) {
                        pair3 = pair2;
                        if (wVar != null) {
                            observableField4 = wVar.B2;
                        } else {
                            observableField4 = null;
                        }
                        z22 = z21;
                        R(13, observableField4);
                        if (observableField4 != null) {
                            n0Var = (n0) observableField4.e();
                        } else {
                            n0Var = null;
                        }
                        if (n0Var != null) {
                            i4 = n0Var.b;
                            z23 = n0Var.f52921a;
                        }
                        if ((j2 & j7) != 0) {
                            z2 = z23;
                            if (wVar != null) {
                                observableField3 = wVar.C2;
                            } else {
                                observableField3 = null;
                            }
                            i5 = i4;
                            R(14, observableField3);
                            if (observableField3 != null) {
                            }
                            j13 = j2 & j6;
                            String str9 = str4;
                            if (j13 == 0) {
                                i3 = 0;
                            } else {
                                if (wVar != null) {
                                    observableBoolean2 = wVar.B3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z26 = observableBoolean2.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j15 = 68719476736L;
                                    } else {
                                        j15 = 34359738368L;
                                    }
                                    j2 |= j15;
                                }
                                if (z26) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                            }
                            j14 = j2;
                            if ((j14 & 100794368) != 0) {
                                j8 = j14;
                                if (wVar != null) {
                                    observableField2 = wVar.A2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j8 & 100925440) != 0) {
                                    if (wVar != null) {
                                        observableField = wVar.o4;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str3;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        i0Var2 = (i0) observableField.e();
                                    } else {
                                        i0Var2 = null;
                                    }
                                    if (i0Var2 != null) {
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i112 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i112;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str9;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str9;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    str2 = str3;
                                    i0Var2 = null;
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i113 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i113;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str9;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str9;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                j8 = j14;
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i114 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i114;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str9;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str9;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i115 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i115;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str9;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str9;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            z2 = z23;
                            i5 = i4;
                        }
                        j13 = j2 & j6;
                        String str10 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i116 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i116;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str10;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str10;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i117 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i117;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str10;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str10;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i118 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i118;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str10;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str10;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i119 = i5;
                                z9 = observableBoolean.b;
                                i2 = i119;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str10;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str10;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        pair3 = pair2;
                        z22 = z21;
                    }
                    z23 = false;
                    i4 = 0;
                    if ((j2 & j7) != 0) {
                        z2 = z23;
                        if (wVar != null) {
                            observableField3 = wVar.C2;
                        } else {
                            observableField3 = null;
                        }
                        i5 = i4;
                        R(14, observableField3);
                        if (observableField3 != null) {
                        }
                        j13 = j2 & j6;
                        String str11 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i1110 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i1110;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str11;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str11;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i1111 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i1111;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str11;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str11;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i1112 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i1112;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str11;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str11;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1113 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1113;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str11;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str11;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        z2 = z23;
                        i5 = i4;
                    }
                    j13 = j2 & j6;
                    String str12 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i1114 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i1114;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str12;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str12;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1115 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1115;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str12;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str12;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1116 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1116;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str12;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str12;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1117 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1117;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str12;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str12;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    j6 = 100696064;
                    j7 = 100679680;
                    fVar5 = null;
                    jVar2 = null;
                    bVar = null;
                    fVar6 = null;
                    aVar2 = null;
                }
                if ((j2 & 100664320) != 0) {
                    if (wVar != null) {
                        qVar3 = wVar.A3;
                    } else {
                        qVar3 = null;
                    }
                    T(10, qVar3);
                } else {
                    qVar3 = null;
                }
                if ((j2 & 100665344) != 0) {
                    if (wVar != null) {
                        observableField5 = wVar.o2;
                    } else {
                        observableField5 = null;
                    }
                    qVar4 = qVar3;
                    R(11, observableField5);
                    if (observableField5 != null) {
                        pair2 = (Pair) observableField5.e();
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        aVar3 = (in.swiggy.android.mvvm.base.a) pair2.f87263a;
                    } else {
                        aVar3 = null;
                    }
                    if (aVar3 != null) {
                    }
                    if ((j2 & 100671488) != 0) {
                        pair3 = pair2;
                        if (wVar != null) {
                            observableField4 = wVar.B2;
                        } else {
                            observableField4 = null;
                        }
                        z22 = z21;
                        R(13, observableField4);
                        if (observableField4 != null) {
                            n0Var = (n0) observableField4.e();
                        } else {
                            n0Var = null;
                        }
                        if (n0Var != null) {
                            i4 = n0Var.b;
                            z23 = n0Var.f52921a;
                        }
                        if ((j2 & j7) != 0) {
                            z2 = z23;
                            if (wVar != null) {
                                observableField3 = wVar.C2;
                            } else {
                                observableField3 = null;
                            }
                            i5 = i4;
                            R(14, observableField3);
                            if (observableField3 != null) {
                            }
                            j13 = j2 & j6;
                            String str13 = str4;
                            if (j13 == 0) {
                                i3 = 0;
                            } else {
                                if (wVar != null) {
                                    observableBoolean2 = wVar.B3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z26 = observableBoolean2.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j15 = 68719476736L;
                                    } else {
                                        j15 = 34359738368L;
                                    }
                                    j2 |= j15;
                                }
                                if (z26) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                            }
                            j14 = j2;
                            if ((j14 & 100794368) != 0) {
                                j8 = j14;
                                if (wVar != null) {
                                    observableField2 = wVar.A2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j8 & 100925440) != 0) {
                                    if (wVar != null) {
                                        observableField = wVar.o4;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str3;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        i0Var2 = (i0) observableField.e();
                                    } else {
                                        i0Var2 = null;
                                    }
                                    if (i0Var2 != null) {
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i1118 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i1118;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str13;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str13;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    str2 = str3;
                                    i0Var2 = null;
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i1119 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i1119;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str13;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str13;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                j8 = j14;
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11110 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11110;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str13;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str13;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str13;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str13;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            z2 = z23;
                            i5 = i4;
                        }
                        j13 = j2 & j6;
                        String str14 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11112 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11112;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str14;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str14;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11113 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11113;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str14;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str14;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11114 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11114;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str14;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str14;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i11115 = i5;
                                z9 = observableBoolean.b;
                                i2 = i11115;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str14;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str14;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        pair3 = pair2;
                        z22 = z21;
                    }
                    z23 = false;
                    i4 = 0;
                    if ((j2 & j7) != 0) {
                        z2 = z23;
                        if (wVar != null) {
                            observableField3 = wVar.C2;
                        } else {
                            observableField3 = null;
                        }
                        i5 = i4;
                        R(14, observableField3);
                        if (observableField3 != null) {
                        }
                        j13 = j2 & j6;
                        String str15 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11116 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11116;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str15;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str15;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11117 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11117;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str15;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str15;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11118 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11118;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str15;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str15;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i11119 = i5;
                                z9 = observableBoolean.b;
                                i2 = i11119;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str15;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str15;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        z2 = z23;
                        i5 = i4;
                    }
                    j13 = j2 & j6;
                    String str16 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111110 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111110;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str16;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str16;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str16;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str16;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111112 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111112;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str16;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str16;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i111113 = i5;
                            z9 = observableBoolean.b;
                            i2 = i111113;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str16;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str16;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    qVar4 = qVar3;
                    pair2 = null;
                }
                if ((j2 & 100671488) != 0) {
                    pair3 = pair2;
                    if (wVar != null) {
                        observableField4 = wVar.B2;
                    } else {
                        observableField4 = null;
                    }
                    z22 = z21;
                    R(13, observableField4);
                    if (observableField4 != null) {
                        n0Var = (n0) observableField4.e();
                    } else {
                        n0Var = null;
                    }
                    if (n0Var != null) {
                        i4 = n0Var.b;
                        z23 = n0Var.f52921a;
                    }
                    if ((j2 & j7) != 0) {
                        z2 = z23;
                        if (wVar != null) {
                            observableField3 = wVar.C2;
                        } else {
                            observableField3 = null;
                        }
                        i5 = i4;
                        R(14, observableField3);
                        if (observableField3 != null) {
                        }
                        j13 = j2 & j6;
                        String str17 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i111114 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i111114;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str17;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str17;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111115 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111115;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str17;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str17;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111116 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111116;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str17;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str17;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111117 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111117;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str17;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str17;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        z2 = z23;
                        i5 = i4;
                    }
                    j13 = j2 & j6;
                    String str18 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111118 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111118;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str18;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str18;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111119 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111119;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str18;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str18;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111110 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111110;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str18;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str18;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str18;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str18;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    pair3 = pair2;
                    z22 = z21;
                }
                z23 = false;
                i4 = 0;
                if ((j2 & j7) != 0) {
                    z2 = z23;
                    if (wVar != null) {
                        observableField3 = wVar.C2;
                    } else {
                        observableField3 = null;
                    }
                    i5 = i4;
                    R(14, observableField3);
                    if (observableField3 != null) {
                    }
                    j13 = j2 & j6;
                    String str19 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i1111112 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i1111112;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str19;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str19;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111113 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111113;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str19;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str19;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111114 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111114;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str19;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str19;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111115 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111115;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str19;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str19;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    z2 = z23;
                    i5 = i4;
                }
                j13 = j2 & j6;
                String str110 = str4;
                if (j13 == 0) {
                    i3 = 0;
                } else {
                    if (wVar != null) {
                        observableBoolean2 = wVar.B3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z26 = observableBoolean2.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j15 = 68719476736L;
                        } else {
                            j15 = 34359738368L;
                        }
                        j2 |= j15;
                    }
                    if (z26) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                }
                j14 = j2;
                if ((j14 & 100794368) != 0) {
                    j8 = j14;
                    if (wVar != null) {
                        observableField2 = wVar.A2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111116 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111116;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str110;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str110;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111117 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111117;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str110;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str110;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    j8 = j14;
                }
                if ((j8 & 100925440) != 0) {
                    if (wVar != null) {
                        observableField = wVar.o4;
                    } else {
                        observableField = null;
                    }
                    str2 = str3;
                    R(18, observableField);
                    if (observableField != null) {
                        i0Var2 = (i0) observableField.e();
                    } else {
                        i0Var2 = null;
                    }
                    if (i0Var2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111118 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111118;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str110;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str110;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    str2 = str3;
                    i0Var2 = null;
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i1111119 = i5;
                        z9 = observableBoolean.b;
                        i2 = i1111119;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str110;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str110;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                j3 = 101711872;
            }
            z18 = false;
            if ((j2 & 100663312) == 0) {
                z = false;
            } else {
                if (wVar != null) {
                    observableBoolean5 = wVar.D2;
                } else {
                    observableBoolean5 = null;
                }
                R(4, observableBoolean5);
                if (observableBoolean5 != null) {
                    z = observableBoolean5.b;
                } else {
                    z = false;
                }
            }
            j11 = j2 & 100663328;
            j4 = 100925440;
            if (j11 != 0) {
                if (wVar != null) {
                    observableBoolean4 = wVar.i5;
                } else {
                    observableBoolean4 = null;
                }
                R(5, observableBoolean4);
                if (observableBoolean4 != null) {
                    z19 = observableBoolean4.b;
                } else {
                    z19 = false;
                }
                if (j11 != 0) {
                    if (z19) {
                        j17 = 4294967296L;
                    } else {
                        j17 = 2147483648L;
                    }
                    j2 |= j17;
                }
                resources = this.L.getResources();
                if (z19) {
                    dimension = -resources.getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp);
                } else {
                    dimension = resources.getDimension(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0dp);
                }
                f2 = dimension;
            } else {
                z19 = false;
            }
            if ((j2 & 100663360) == 0) {
                fVar4 = null;
            } else {
                if (wVar != null) {
                    observableField6 = wVar.n;
                } else {
                    observableField6 = null;
                }
                R(6, observableField6);
                if (observableField6 != null) {
                    fVar4 = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.f) observableField6.e();
                } else {
                    fVar4 = null;
                }
            }
            j12 = j2 & 100663940;
            j5 = 100794368;
            if (j12 != 0) {
                if (wVar != null) {
                    observableBoolean3 = wVar.v2;
                } else {
                    observableBoolean3 = null;
                }
                R(7, observableBoolean3);
                if (observableBoolean3 != null) {
                    z20 = observableBoolean3.b;
                } else {
                    z20 = false;
                }
                if (j12 != 0) {
                    if (z20) {
                        j16 = 17179869184L;
                    } else {
                        j16 = 8589934592L;
                    }
                    j2 |= j16;
                }
            } else {
                z20 = false;
            }
            if ((j2 & 100663552) != 0) {
                if (wVar != null) {
                    qVar = wVar.a5;
                } else {
                    qVar = null;
                }
                T(8, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 100663296) != 0) {
                if (wVar != null) {
                    aVarO4 = wVar.o4();
                    jVar2 = (in.swiggy.android.imPdp.viewmodels.j) wVar.k5.getF87262a();
                    j6 = 100696064;
                    bVar = (in.swiggy.android.instamart_widgets.kycdescription.b) wVar.y4.getF87262a();
                    fVar6 = (in.swiggy.android.listingkit.f) wVar.w4.getF87262a();
                    j7 = 100679680;
                    aVar2 = (in.swiggy.android.instamart_widgets.rxdescription.a) wVar.x4.getF87262a();
                    fVar5 = (in.swiggy.android.listingkit.f) wVar.v4.getF87262a();
                } else {
                    j6 = 100696064;
                    j7 = 100679680;
                    fVar5 = null;
                    jVar2 = null;
                    bVar = null;
                    fVar6 = null;
                    aVar2 = null;
                    aVarO4 = null;
                }
                if (aVarO4 != null) {
                    j0Var = (j0) aVarO4.get();
                } else {
                    j0Var = null;
                }
                if (j0Var != null) {
                }
                if ((j2 & 100664320) != 0) {
                    if (wVar != null) {
                        qVar3 = wVar.A3;
                    } else {
                        qVar3 = null;
                    }
                    T(10, qVar3);
                } else {
                    qVar3 = null;
                }
                if ((j2 & 100665344) != 0) {
                    if (wVar != null) {
                        observableField5 = wVar.o2;
                    } else {
                        observableField5 = null;
                    }
                    qVar4 = qVar3;
                    R(11, observableField5);
                    if (observableField5 != null) {
                        pair2 = (Pair) observableField5.e();
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        aVar3 = (in.swiggy.android.mvvm.base.a) pair2.f87263a;
                    } else {
                        aVar3 = null;
                    }
                    if (aVar3 != null) {
                    }
                    if ((j2 & 100671488) != 0) {
                        pair3 = pair2;
                        if (wVar != null) {
                            observableField4 = wVar.B2;
                        } else {
                            observableField4 = null;
                        }
                        z22 = z21;
                        R(13, observableField4);
                        if (observableField4 != null) {
                            n0Var = (n0) observableField4.e();
                        } else {
                            n0Var = null;
                        }
                        if (n0Var != null) {
                            i4 = n0Var.b;
                            z23 = n0Var.f52921a;
                        }
                        if ((j2 & j7) != 0) {
                            z2 = z23;
                            if (wVar != null) {
                                observableField3 = wVar.C2;
                            } else {
                                observableField3 = null;
                            }
                            i5 = i4;
                            R(14, observableField3);
                            if (observableField3 != null) {
                            }
                            j13 = j2 & j6;
                            String str111 = str4;
                            if (j13 == 0) {
                                i3 = 0;
                            } else {
                                if (wVar != null) {
                                    observableBoolean2 = wVar.B3;
                                } else {
                                    observableBoolean2 = null;
                                }
                                R(15, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    z26 = observableBoolean2.b;
                                } else {
                                    z26 = false;
                                }
                                if (j13 != 0) {
                                    if (z26) {
                                        j15 = 68719476736L;
                                    } else {
                                        j15 = 34359738368L;
                                    }
                                    j2 |= j15;
                                }
                                if (z26) {
                                    i3 = 0;
                                } else {
                                    i3 = 8;
                                }
                            }
                            j14 = j2;
                            if ((j14 & 100794368) != 0) {
                                j8 = j14;
                                if (wVar != null) {
                                    observableField2 = wVar.A2;
                                } else {
                                    observableField2 = null;
                                }
                                R(17, observableField2);
                                if (observableField2 != null) {
                                }
                                if ((j8 & 100925440) != 0) {
                                    if (wVar != null) {
                                        observableField = wVar.o4;
                                    } else {
                                        observableField = null;
                                    }
                                    str2 = str3;
                                    R(18, observableField);
                                    if (observableField != null) {
                                        i0Var2 = (i0) observableField.e();
                                    } else {
                                        i0Var2 = null;
                                    }
                                    if (i0Var2 != null) {
                                    }
                                    if ((j8 & j3) != 0) {
                                        i0Var3 = i0Var2;
                                        if (wVar != null) {
                                            observableBoolean = wVar.X4;
                                        } else {
                                            observableBoolean = null;
                                        }
                                        z25 = z24;
                                        R(20, observableBoolean);
                                        if (observableBoolean != null) {
                                            int i11111110 = i5;
                                            z9 = observableBoolean.b;
                                            i2 = i11111110;
                                        }
                                        z5 = z17;
                                        z6 = z18;
                                        qVar2 = qVar4;
                                        pair = pair3;
                                        str = str111;
                                        fVar3 = fVar4;
                                        z7 = z20;
                                        aVar = aVar2;
                                        z3 = z25;
                                        jVar = jVar2;
                                        z4 = z22;
                                        z8 = z19;
                                        fVar = fVar6;
                                        fVar2 = fVar5;
                                        i0Var = i0Var3;
                                    } else {
                                        i0Var3 = i0Var2;
                                        z25 = z24;
                                    }
                                    i2 = i5;
                                    z9 = false;
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str111;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    str2 = str3;
                                    i0Var2 = null;
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11111111 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11111111;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str111;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str111;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                j8 = j14;
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11111112 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11111112;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str111;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str111;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111113 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111113;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str111;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str111;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            z2 = z23;
                            i5 = i4;
                        }
                        j13 = j2 & j6;
                        String str112 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11111114 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11111114;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str112;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str112;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111115 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111115;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str112;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str112;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111116 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111116;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str112;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str112;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i11111117 = i5;
                                z9 = observableBoolean.b;
                                i2 = i11111117;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str112;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str112;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        pair3 = pair2;
                        z22 = z21;
                    }
                    z23 = false;
                    i4 = 0;
                    if ((j2 & j7) != 0) {
                        z2 = z23;
                        if (wVar != null) {
                            observableField3 = wVar.C2;
                        } else {
                            observableField3 = null;
                        }
                        i5 = i4;
                        R(14, observableField3);
                        if (observableField3 != null) {
                        }
                        j13 = j2 & j6;
                        String str113 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11111118 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11111118;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str113;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str113;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111119 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111119;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str113;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str113;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111111110 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111111110;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str113;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str113;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111111 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111111;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str113;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str113;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        z2 = z23;
                        i5 = i4;
                    }
                    j13 = j2 & j6;
                    String str114 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111111112 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111111112;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str114;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str114;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111113 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111113;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str114;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str114;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111114 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111114;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str114;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str114;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i111111115 = i5;
                            z9 = observableBoolean.b;
                            i2 = i111111115;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str114;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str114;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    qVar4 = qVar3;
                    pair2 = null;
                }
                if ((j2 & 100671488) != 0) {
                    pair3 = pair2;
                    if (wVar != null) {
                        observableField4 = wVar.B2;
                    } else {
                        observableField4 = null;
                    }
                    z22 = z21;
                    R(13, observableField4);
                    if (observableField4 != null) {
                        n0Var = (n0) observableField4.e();
                    } else {
                        n0Var = null;
                    }
                    if (n0Var != null) {
                        i4 = n0Var.b;
                        z23 = n0Var.f52921a;
                    }
                    if ((j2 & j7) != 0) {
                        z2 = z23;
                        if (wVar != null) {
                            observableField3 = wVar.C2;
                        } else {
                            observableField3 = null;
                        }
                        i5 = i4;
                        R(14, observableField3);
                        if (observableField3 != null) {
                        }
                        j13 = j2 & j6;
                        String str115 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i111111116 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i111111116;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str115;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str115;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111111117 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111111117;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str115;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str115;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111111118 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111111118;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str115;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str115;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111119 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111119;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str115;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str115;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        z2 = z23;
                        i5 = i4;
                    }
                    j13 = j2 & j6;
                    String str116 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i1111111110 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i1111111110;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str116;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str116;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111111 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111111;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str116;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str116;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111112 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111112;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str116;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str116;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111113 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111113;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str116;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str116;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    pair3 = pair2;
                    z22 = z21;
                }
                z23 = false;
                i4 = 0;
                if ((j2 & j7) != 0) {
                    z2 = z23;
                    if (wVar != null) {
                        observableField3 = wVar.C2;
                    } else {
                        observableField3 = null;
                    }
                    i5 = i4;
                    R(14, observableField3);
                    if (observableField3 != null) {
                    }
                    j13 = j2 & j6;
                    String str117 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i1111111114 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i1111111114;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str117;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str117;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111115 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111115;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str117;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str117;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111116 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111116;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str117;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str117;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111117 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111117;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str117;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str117;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    z2 = z23;
                    i5 = i4;
                }
                j13 = j2 & j6;
                String str118 = str4;
                if (j13 == 0) {
                    i3 = 0;
                } else {
                    if (wVar != null) {
                        observableBoolean2 = wVar.B3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z26 = observableBoolean2.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j15 = 68719476736L;
                        } else {
                            j15 = 34359738368L;
                        }
                        j2 |= j15;
                    }
                    if (z26) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                }
                j14 = j2;
                if ((j14 & 100794368) != 0) {
                    j8 = j14;
                    if (wVar != null) {
                        observableField2 = wVar.A2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111118 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111118;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str118;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str118;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111119 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111119;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str118;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str118;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    j8 = j14;
                }
                if ((j8 & 100925440) != 0) {
                    if (wVar != null) {
                        observableField = wVar.o4;
                    } else {
                        observableField = null;
                    }
                    str2 = str3;
                    R(18, observableField);
                    if (observableField != null) {
                        i0Var2 = (i0) observableField.e();
                    } else {
                        i0Var2 = null;
                    }
                    if (i0Var2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i11111111110 = i5;
                            z9 = observableBoolean.b;
                            i2 = i11111111110;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str118;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str118;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    str2 = str3;
                    i0Var2 = null;
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i11111111111 = i5;
                        z9 = observableBoolean.b;
                        i2 = i11111111111;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str118;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str118;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                j6 = 100696064;
                j7 = 100679680;
                fVar5 = null;
                jVar2 = null;
                bVar = null;
                fVar6 = null;
                aVar2 = null;
            }
            if ((j2 & 100664320) != 0) {
                if (wVar != null) {
                    qVar3 = wVar.A3;
                } else {
                    qVar3 = null;
                }
                T(10, qVar3);
            } else {
                qVar3 = null;
            }
            if ((j2 & 100665344) != 0) {
                if (wVar != null) {
                    observableField5 = wVar.o2;
                } else {
                    observableField5 = null;
                }
                qVar4 = qVar3;
                R(11, observableField5);
                if (observableField5 != null) {
                    pair2 = (Pair) observableField5.e();
                } else {
                    pair2 = null;
                }
                if (pair2 != null) {
                    aVar3 = (in.swiggy.android.mvvm.base.a) pair2.f87263a;
                } else {
                    aVar3 = null;
                }
                if (aVar3 != null) {
                }
                if ((j2 & 100671488) != 0) {
                    pair3 = pair2;
                    if (wVar != null) {
                        observableField4 = wVar.B2;
                    } else {
                        observableField4 = null;
                    }
                    z22 = z21;
                    R(13, observableField4);
                    if (observableField4 != null) {
                        n0Var = (n0) observableField4.e();
                    } else {
                        n0Var = null;
                    }
                    if (n0Var != null) {
                        i4 = n0Var.b;
                        z23 = n0Var.f52921a;
                    }
                    if ((j2 & j7) != 0) {
                        z2 = z23;
                        if (wVar != null) {
                            observableField3 = wVar.C2;
                        } else {
                            observableField3 = null;
                        }
                        i5 = i4;
                        R(14, observableField3);
                        if (observableField3 != null) {
                        }
                        j13 = j2 & j6;
                        String str119 = str4;
                        if (j13 == 0) {
                            i3 = 0;
                        } else {
                            if (wVar != null) {
                                observableBoolean2 = wVar.B3;
                            } else {
                                observableBoolean2 = null;
                            }
                            R(15, observableBoolean2);
                            if (observableBoolean2 != null) {
                                z26 = observableBoolean2.b;
                            } else {
                                z26 = false;
                            }
                            if (j13 != 0) {
                                if (z26) {
                                    j15 = 68719476736L;
                                } else {
                                    j15 = 34359738368L;
                                }
                                j2 |= j15;
                            }
                            if (z26) {
                                i3 = 0;
                            } else {
                                i3 = 8;
                            }
                        }
                        j14 = j2;
                        if ((j14 & 100794368) != 0) {
                            j8 = j14;
                            if (wVar != null) {
                                observableField2 = wVar.A2;
                            } else {
                                observableField2 = null;
                            }
                            R(17, observableField2);
                            if (observableField2 != null) {
                            }
                            if ((j8 & 100925440) != 0) {
                                if (wVar != null) {
                                    observableField = wVar.o4;
                                } else {
                                    observableField = null;
                                }
                                str2 = str3;
                                R(18, observableField);
                                if (observableField != null) {
                                    i0Var2 = (i0) observableField.e();
                                } else {
                                    i0Var2 = null;
                                }
                                if (i0Var2 != null) {
                                }
                                if ((j8 & j3) != 0) {
                                    i0Var3 = i0Var2;
                                    if (wVar != null) {
                                        observableBoolean = wVar.X4;
                                    } else {
                                        observableBoolean = null;
                                    }
                                    z25 = z24;
                                    R(20, observableBoolean);
                                    if (observableBoolean != null) {
                                        int i11111111112 = i5;
                                        z9 = observableBoolean.b;
                                        i2 = i11111111112;
                                    }
                                    z5 = z17;
                                    z6 = z18;
                                    qVar2 = qVar4;
                                    pair = pair3;
                                    str = str119;
                                    fVar3 = fVar4;
                                    z7 = z20;
                                    aVar = aVar2;
                                    z3 = z25;
                                    jVar = jVar2;
                                    z4 = z22;
                                    z8 = z19;
                                    fVar = fVar6;
                                    fVar2 = fVar5;
                                    i0Var = i0Var3;
                                } else {
                                    i0Var3 = i0Var2;
                                    z25 = z24;
                                }
                                i2 = i5;
                                z9 = false;
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str119;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                str2 = str3;
                                i0Var2 = null;
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111111113 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111111113;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str119;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str119;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            j8 = j14;
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111111114 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111111114;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str119;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str119;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i11111111115 = i5;
                                z9 = observableBoolean.b;
                                i2 = i11111111115;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str119;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str119;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        z2 = z23;
                        i5 = i4;
                    }
                    j13 = j2 & j6;
                    String str1110 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i11111111116 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i11111111116;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str1110;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1110;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i11111111117 = i5;
                                z9 = observableBoolean.b;
                                i2 = i11111111117;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1110;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1110;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i11111111118 = i5;
                                z9 = observableBoolean.b;
                                i2 = i11111111118;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1110;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1110;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i11111111119 = i5;
                            z9 = observableBoolean.b;
                            i2 = i11111111119;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1110;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1110;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    pair3 = pair2;
                    z22 = z21;
                }
                z23 = false;
                i4 = 0;
                if ((j2 & j7) != 0) {
                    z2 = z23;
                    if (wVar != null) {
                        observableField3 = wVar.C2;
                    } else {
                        observableField3 = null;
                    }
                    i5 = i4;
                    R(14, observableField3);
                    if (observableField3 != null) {
                    }
                    j13 = j2 & j6;
                    String str1111 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111111111110 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111111111110;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str1111;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1111;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111111111 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111111111;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1111;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1111;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111111112 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111111112;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1111;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1111;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i111111111113 = i5;
                            z9 = observableBoolean.b;
                            i2 = i111111111113;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1111;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1111;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    z2 = z23;
                    i5 = i4;
                }
                j13 = j2 & j6;
                String str1112 = str4;
                if (j13 == 0) {
                    i3 = 0;
                } else {
                    if (wVar != null) {
                        observableBoolean2 = wVar.B3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z26 = observableBoolean2.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j15 = 68719476736L;
                        } else {
                            j15 = 34359738368L;
                        }
                        j2 |= j15;
                    }
                    if (z26) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                }
                j14 = j2;
                if ((j14 & 100794368) != 0) {
                    j8 = j14;
                    if (wVar != null) {
                        observableField2 = wVar.A2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111111114 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111111114;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1112;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1112;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i111111111115 = i5;
                            z9 = observableBoolean.b;
                            i2 = i111111111115;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1112;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1112;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    j8 = j14;
                }
                if ((j8 & 100925440) != 0) {
                    if (wVar != null) {
                        observableField = wVar.o4;
                    } else {
                        observableField = null;
                    }
                    str2 = str3;
                    R(18, observableField);
                    if (observableField != null) {
                        i0Var2 = (i0) observableField.e();
                    } else {
                        i0Var2 = null;
                    }
                    if (i0Var2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i111111111116 = i5;
                            z9 = observableBoolean.b;
                            i2 = i111111111116;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1112;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1112;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    str2 = str3;
                    i0Var2 = null;
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i111111111117 = i5;
                        z9 = observableBoolean.b;
                        i2 = i111111111117;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1112;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str1112;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                qVar4 = qVar3;
                pair2 = null;
            }
            if ((j2 & 100671488) != 0) {
                pair3 = pair2;
                if (wVar != null) {
                    observableField4 = wVar.B2;
                } else {
                    observableField4 = null;
                }
                z22 = z21;
                R(13, observableField4);
                if (observableField4 != null) {
                    n0Var = (n0) observableField4.e();
                } else {
                    n0Var = null;
                }
                if (n0Var != null) {
                    i4 = n0Var.b;
                    z23 = n0Var.f52921a;
                }
                if ((j2 & j7) != 0) {
                    z2 = z23;
                    if (wVar != null) {
                        observableField3 = wVar.C2;
                    } else {
                        observableField3 = null;
                    }
                    i5 = i4;
                    R(14, observableField3);
                    if (observableField3 != null) {
                    }
                    j13 = j2 & j6;
                    String str1113 = str4;
                    if (j13 == 0) {
                        i3 = 0;
                    } else {
                        if (wVar != null) {
                            observableBoolean2 = wVar.B3;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(15, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z26 = observableBoolean2.b;
                        } else {
                            z26 = false;
                        }
                        if (j13 != 0) {
                            if (z26) {
                                j15 = 68719476736L;
                            } else {
                                j15 = 34359738368L;
                            }
                            j2 |= j15;
                        }
                        if (z26) {
                            i3 = 0;
                        } else {
                            i3 = 8;
                        }
                    }
                    j14 = j2;
                    if ((j14 & 100794368) != 0) {
                        j8 = j14;
                        if (wVar != null) {
                            observableField2 = wVar.A2;
                        } else {
                            observableField2 = null;
                        }
                        R(17, observableField2);
                        if (observableField2 != null) {
                        }
                        if ((j8 & 100925440) != 0) {
                            if (wVar != null) {
                                observableField = wVar.o4;
                            } else {
                                observableField = null;
                            }
                            str2 = str3;
                            R(18, observableField);
                            if (observableField != null) {
                                i0Var2 = (i0) observableField.e();
                            } else {
                                i0Var2 = null;
                            }
                            if (i0Var2 != null) {
                            }
                            if ((j8 & j3) != 0) {
                                i0Var3 = i0Var2;
                                if (wVar != null) {
                                    observableBoolean = wVar.X4;
                                } else {
                                    observableBoolean = null;
                                }
                                z25 = z24;
                                R(20, observableBoolean);
                                if (observableBoolean != null) {
                                    int i111111111118 = i5;
                                    z9 = observableBoolean.b;
                                    i2 = i111111111118;
                                }
                                z5 = z17;
                                z6 = z18;
                                qVar2 = qVar4;
                                pair = pair3;
                                str = str1113;
                                fVar3 = fVar4;
                                z7 = z20;
                                aVar = aVar2;
                                z3 = z25;
                                jVar = jVar2;
                                z4 = z22;
                                z8 = z19;
                                fVar = fVar6;
                                fVar2 = fVar5;
                                i0Var = i0Var3;
                            } else {
                                i0Var3 = i0Var2;
                                z25 = z24;
                            }
                            i2 = i5;
                            z9 = false;
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1113;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            str2 = str3;
                            i0Var2 = null;
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i111111111119 = i5;
                                z9 = observableBoolean.b;
                                i2 = i111111111119;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1113;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1113;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        j8 = j14;
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111111110 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111111110;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1113;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1113;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111111111 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111111111;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1113;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1113;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    z2 = z23;
                    i5 = i4;
                }
                j13 = j2 & j6;
                String str1114 = str4;
                if (j13 == 0) {
                    i3 = 0;
                } else {
                    if (wVar != null) {
                        observableBoolean2 = wVar.B3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z26 = observableBoolean2.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j15 = 68719476736L;
                        } else {
                            j15 = 34359738368L;
                        }
                        j2 |= j15;
                    }
                    if (z26) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                }
                j14 = j2;
                if ((j14 & 100794368) != 0) {
                    j8 = j14;
                    if (wVar != null) {
                        observableField2 = wVar.A2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111111112 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111111112;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1114;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1114;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111111113 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111111113;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1114;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1114;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    j8 = j14;
                }
                if ((j8 & 100925440) != 0) {
                    if (wVar != null) {
                        observableField = wVar.o4;
                    } else {
                        observableField = null;
                    }
                    str2 = str3;
                    R(18, observableField);
                    if (observableField != null) {
                        i0Var2 = (i0) observableField.e();
                    } else {
                        i0Var2 = null;
                    }
                    if (i0Var2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111111114 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111111114;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1114;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1114;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    str2 = str3;
                    i0Var2 = null;
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i1111111111115 = i5;
                        z9 = observableBoolean.b;
                        i2 = i1111111111115;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1114;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str1114;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                pair3 = pair2;
                z22 = z21;
            }
            z23 = false;
            i4 = 0;
            if ((j2 & j7) != 0) {
                z2 = z23;
                if (wVar != null) {
                    observableField3 = wVar.C2;
                } else {
                    observableField3 = null;
                }
                i5 = i4;
                R(14, observableField3);
                if (observableField3 != null) {
                }
                j13 = j2 & j6;
                String str1115 = str4;
                if (j13 == 0) {
                    i3 = 0;
                } else {
                    if (wVar != null) {
                        observableBoolean2 = wVar.B3;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(15, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z26 = observableBoolean2.b;
                    } else {
                        z26 = false;
                    }
                    if (j13 != 0) {
                        if (z26) {
                            j15 = 68719476736L;
                        } else {
                            j15 = 34359738368L;
                        }
                        j2 |= j15;
                    }
                    if (z26) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                }
                j14 = j2;
                if ((j14 & 100794368) != 0) {
                    j8 = j14;
                    if (wVar != null) {
                        observableField2 = wVar.A2;
                    } else {
                        observableField2 = null;
                    }
                    R(17, observableField2);
                    if (observableField2 != null) {
                    }
                    if ((j8 & 100925440) != 0) {
                        if (wVar != null) {
                            observableField = wVar.o4;
                        } else {
                            observableField = null;
                        }
                        str2 = str3;
                        R(18, observableField);
                        if (observableField != null) {
                            i0Var2 = (i0) observableField.e();
                        } else {
                            i0Var2 = null;
                        }
                        if (i0Var2 != null) {
                        }
                        if ((j8 & j3) != 0) {
                            i0Var3 = i0Var2;
                            if (wVar != null) {
                                observableBoolean = wVar.X4;
                            } else {
                                observableBoolean = null;
                            }
                            z25 = z24;
                            R(20, observableBoolean);
                            if (observableBoolean != null) {
                                int i1111111111116 = i5;
                                z9 = observableBoolean.b;
                                i2 = i1111111111116;
                            }
                            z5 = z17;
                            z6 = z18;
                            qVar2 = qVar4;
                            pair = pair3;
                            str = str1115;
                            fVar3 = fVar4;
                            z7 = z20;
                            aVar = aVar2;
                            z3 = z25;
                            jVar = jVar2;
                            z4 = z22;
                            z8 = z19;
                            fVar = fVar6;
                            fVar2 = fVar5;
                            i0Var = i0Var3;
                        } else {
                            i0Var3 = i0Var2;
                            z25 = z24;
                        }
                        i2 = i5;
                        z9 = false;
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1115;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        str2 = str3;
                        i0Var2 = null;
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111111117 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111111117;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1115;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1115;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    j8 = j14;
                }
                if ((j8 & 100925440) != 0) {
                    if (wVar != null) {
                        observableField = wVar.o4;
                    } else {
                        observableField = null;
                    }
                    str2 = str3;
                    R(18, observableField);
                    if (observableField != null) {
                        i0Var2 = (i0) observableField.e();
                    } else {
                        i0Var2 = null;
                    }
                    if (i0Var2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i1111111111118 = i5;
                            z9 = observableBoolean.b;
                            i2 = i1111111111118;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1115;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1115;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    str2 = str3;
                    i0Var2 = null;
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i1111111111119 = i5;
                        z9 = observableBoolean.b;
                        i2 = i1111111111119;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1115;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str1115;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                z2 = z23;
                i5 = i4;
            }
            j13 = j2 & j6;
            String str1116 = str4;
            if (j13 == 0) {
                i3 = 0;
            } else {
                if (wVar != null) {
                    observableBoolean2 = wVar.B3;
                } else {
                    observableBoolean2 = null;
                }
                R(15, observableBoolean2);
                if (observableBoolean2 != null) {
                    z26 = observableBoolean2.b;
                } else {
                    z26 = false;
                }
                if (j13 != 0) {
                    if (z26) {
                        j15 = 68719476736L;
                    } else {
                        j15 = 34359738368L;
                    }
                    j2 |= j15;
                }
                if (z26) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
            }
            j14 = j2;
            if ((j14 & 100794368) != 0) {
                j8 = j14;
                if (wVar != null) {
                    observableField2 = wVar.A2;
                } else {
                    observableField2 = null;
                }
                R(17, observableField2);
                if (observableField2 != null) {
                }
                if ((j8 & 100925440) != 0) {
                    if (wVar != null) {
                        observableField = wVar.o4;
                    } else {
                        observableField = null;
                    }
                    str2 = str3;
                    R(18, observableField);
                    if (observableField != null) {
                        i0Var2 = (i0) observableField.e();
                    } else {
                        i0Var2 = null;
                    }
                    if (i0Var2 != null) {
                    }
                    if ((j8 & j3) != 0) {
                        i0Var3 = i0Var2;
                        if (wVar != null) {
                            observableBoolean = wVar.X4;
                        } else {
                            observableBoolean = null;
                        }
                        z25 = z24;
                        R(20, observableBoolean);
                        if (observableBoolean != null) {
                            int i11111111111110 = i5;
                            z9 = observableBoolean.b;
                            i2 = i11111111111110;
                        }
                        z5 = z17;
                        z6 = z18;
                        qVar2 = qVar4;
                        pair = pair3;
                        str = str1116;
                        fVar3 = fVar4;
                        z7 = z20;
                        aVar = aVar2;
                        z3 = z25;
                        jVar = jVar2;
                        z4 = z22;
                        z8 = z19;
                        fVar = fVar6;
                        fVar2 = fVar5;
                        i0Var = i0Var3;
                    } else {
                        i0Var3 = i0Var2;
                        z25 = z24;
                    }
                    i2 = i5;
                    z9 = false;
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1116;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    str2 = str3;
                    i0Var2 = null;
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i11111111111111 = i5;
                        z9 = observableBoolean.b;
                        i2 = i11111111111111;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1116;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str1116;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                j8 = j14;
            }
            if ((j8 & 100925440) != 0) {
                if (wVar != null) {
                    observableField = wVar.o4;
                } else {
                    observableField = null;
                }
                str2 = str3;
                R(18, observableField);
                if (observableField != null) {
                    i0Var2 = (i0) observableField.e();
                } else {
                    i0Var2 = null;
                }
                if (i0Var2 != null) {
                }
                if ((j8 & j3) != 0) {
                    i0Var3 = i0Var2;
                    if (wVar != null) {
                        observableBoolean = wVar.X4;
                    } else {
                        observableBoolean = null;
                    }
                    z25 = z24;
                    R(20, observableBoolean);
                    if (observableBoolean != null) {
                        int i11111111111112 = i5;
                        z9 = observableBoolean.b;
                        i2 = i11111111111112;
                    }
                    z5 = z17;
                    z6 = z18;
                    qVar2 = qVar4;
                    pair = pair3;
                    str = str1116;
                    fVar3 = fVar4;
                    z7 = z20;
                    aVar = aVar2;
                    z3 = z25;
                    jVar = jVar2;
                    z4 = z22;
                    z8 = z19;
                    fVar = fVar6;
                    fVar2 = fVar5;
                    i0Var = i0Var3;
                } else {
                    i0Var3 = i0Var2;
                    z25 = z24;
                }
                i2 = i5;
                z9 = false;
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str1116;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                str2 = str3;
                i0Var2 = null;
            }
            if ((j8 & j3) != 0) {
                i0Var3 = i0Var2;
                if (wVar != null) {
                    observableBoolean = wVar.X4;
                } else {
                    observableBoolean = null;
                }
                z25 = z24;
                R(20, observableBoolean);
                if (observableBoolean != null) {
                    int i11111111111113 = i5;
                    z9 = observableBoolean.b;
                    i2 = i11111111111113;
                }
                z5 = z17;
                z6 = z18;
                qVar2 = qVar4;
                pair = pair3;
                str = str1116;
                fVar3 = fVar4;
                z7 = z20;
                aVar = aVar2;
                z3 = z25;
                jVar = jVar2;
                z4 = z22;
                z8 = z19;
                fVar = fVar6;
                fVar2 = fVar5;
                i0Var = i0Var3;
            } else {
                i0Var3 = i0Var2;
                z25 = z24;
            }
            i2 = i5;
            z9 = false;
            z5 = z17;
            z6 = z18;
            qVar2 = qVar4;
            pair = pair3;
            str = str1116;
            fVar3 = fVar4;
            z7 = z20;
            aVar = aVar2;
            z3 = z25;
            jVar = jVar2;
            z4 = z22;
            z8 = z19;
            fVar = fVar6;
            fVar2 = fVar5;
            i0Var = i0Var3;
        } else {
            j3 = 101711872;
            j4 = 100925440;
            j5 = 100794368;
            j6 = 100696064;
            j7 = 100679680;
            j8 = j2;
            f2 = 0.0f;
            qVar = null;
            z = false;
            i0Var = null;
            pair = null;
            str = null;
            z2 = false;
            aVar = null;
            fVar = null;
            bVar = null;
            z3 = false;
            z4 = false;
            i2 = 0;
            fVar2 = null;
            jVar = null;
            z5 = false;
            str2 = null;
            z6 = false;
            z7 = false;
            fVar3 = null;
            z8 = false;
            qVar2 = null;
            z9 = false;
            mapB = null;
            i3 = 0;
        }
        HashMap map = (j8 & 67108864) != 0 ? (HashMap) in.swiggy.android.imPdp.e.b.getF87262a() : null;
        if ((j8 & 17448304640L) != 0) {
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = wVar != null ? wVar.m4() : null;
            ObservableBoolean observableBoolean8 = aVarM4 != null ? aVarM4.f54832g : null;
            R(9, observableBoolean8);
            z10 = !(observableBoolean8 != null ? observableBoolean8.b : false);
        } else {
            z2 = z2;
            z10 = false;
        }
        long j20 = j8 & 100663813;
        if (j20 != 0) {
            z11 = z5 ? z10 : false;
            if (j20 != 0) {
                j8 |= z11 ? FileUtils.ONE_GB : 536870912L;
            }
        } else {
            z11 = false;
        }
        long j21 = j8 & 100663940;
        if (j21 != 0) {
            if (!z7) {
                z10 = false;
            }
            if (j21 != 0) {
                j8 |= z10 ? 274877906944L : 137438953472L;
            }
        } else {
            z10 = false;
        }
        if ((j8 & 275951648768L) != 0) {
            ObservableBoolean observableBoolean9 = wVar != null ? wVar.Z2 : null;
            z12 = z10;
            R(2, observableBoolean9);
            z13 = observableBoolean9 != null ? observableBoolean9.b : false;
            j9 = j8 & 100663813;
            if (j9 != 0) {
                if (z11) {
                    z16 = z13;
                } else {
                    z16 = false;
                }
                z14 = z16;
            } else {
                z14 = false;
            }
            j10 = j8 & 100663940;
            if (j10 != 0) {
                if (!z12) {
                    z13 = false;
                }
                z15 = z13;
            } else {
                z15 = false;
            }
            if ((j8 & j4) != 0) {
                com.facebook.appevents.c.z0(this.w.f10142e, z3);
                this.w.Z(i0Var);
            }
            if ((j8 & 100663296) != 0) {
                this.x.Z(jVar);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.z, fVar2);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, mapB, true, false, null, null, 0, 0, null, false, null);
                in.swiggy.android.commonsui.bindingadapters.g.o0(this.E, fVar);
                this.F.Z(wVar);
                this.H.Z(bVar);
                this.K.Z(wVar);
                this.M.Z(aVar);
                this.N.Z(wVar);
            }
            if ((j8 & 100665344) != 0) {
                in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.z, pair);
                com.facebook.appevents.c.z0(this.A, z4);
            }
            if ((j8 & 67108864) != 0) {
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.z, false);
                in.swiggy.android.commonsui.bindingadapters.g.u0(this.E, false);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.E, map, false, false, null, null, 0, 0, null, false, null);
            }
            if ((j8 & 100663552) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
            }
            if ((j8 & j7) != 0) {
                com.bumptech.glide.d.y0(this.B, str);
            }
            if ((j8 & 100663312) != 0) {
                com.facebook.appevents.c.z0(this.B, z);
            }
            if ((j8 & 100671488) != 0) {
                kotlin.jvm.internal.m.j0(this.C, i2);
                com.facebook.appevents.c.z0(this.N.f10142e, z2);
            }
            if ((j8 & j3) != 0) {
                com.facebook.appevents.c.z0(this.D, z9);
            }
            if ((j8 & j6) != 0) {
                kotlin.jvm.internal.m.d(this.E, i3);
            }
            if ((j8 & 100664320) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.E, qVar2);
            }
            if ((j8 & 100663328) != 0) {
                com.facebook.appevents.c.z0(this.G, z8);
                kotlin.jvm.internal.m.e0(this.L, f2);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.H.f10142e, z14);
            }
            if ((j8 & 100663360) != 0) {
                this.J.Z(fVar3);
            }
            if ((j8 & 100663304) != 0) {
                com.facebook.appevents.c.z0(this.K.f10142e, z6);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.M.f10142e, z15);
            }
            if ((j8 & j5) != 0) {
                com.bumptech.glide.d.y0(this.O, str2);
            }
            this.F.h();
            this.x.h();
            this.N.h();
            this.w.h();
            this.J.h();
            this.K.h();
            this.M.h();
            this.H.h();
        }
        z12 = z10;
        j9 = j8 & 100663813;
        if (j9 != 0) {
            if (z11) {
                z16 = z13;
            } else {
                z16 = false;
            }
            z14 = z16;
        } else {
            z14 = false;
        }
        j10 = j8 & 100663940;
        if (j10 != 0) {
            if (!z12) {
                z13 = false;
            }
            z15 = z13;
        } else {
            z15 = false;
        }
        if ((j8 & j4) != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z3);
            this.w.Z(i0Var);
        }
        if ((j8 & 100663296) != 0) {
            this.x.Z(jVar);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.z, fVar2);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, mapB, true, false, null, null, 0, 0, null, false, null);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.E, fVar);
            this.F.Z(wVar);
            this.H.Z(bVar);
            this.K.Z(wVar);
            this.M.Z(aVar);
            this.N.Z(wVar);
        }
        if ((j8 & 100665344) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.z, pair);
            com.facebook.appevents.c.z0(this.A, z4);
        }
        if ((j8 & 67108864) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.z, false);
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.E, false);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.E, map, false, false, null, null, 0, 0, null, false, null);
        }
        if ((j8 & 100663552) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
        if ((j8 & j7) != 0) {
            com.bumptech.glide.d.y0(this.B, str);
        }
        if ((j8 & 100663312) != 0) {
            com.facebook.appevents.c.z0(this.B, z);
        }
        if ((j8 & 100671488) != 0) {
            kotlin.jvm.internal.m.j0(this.C, i2);
            com.facebook.appevents.c.z0(this.N.f10142e, z2);
        }
        if ((j8 & j3) != 0) {
            com.facebook.appevents.c.z0(this.D, z9);
        }
        if ((j8 & j6) != 0) {
            kotlin.jvm.internal.m.d(this.E, i3);
        }
        if ((j8 & 100664320) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.E, qVar2);
        }
        if ((j8 & 100663328) != 0) {
            com.facebook.appevents.c.z0(this.G, z8);
            kotlin.jvm.internal.m.e0(this.L, f2);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.H.f10142e, z14);
        }
        if ((j8 & 100663360) != 0) {
            this.J.Z(fVar3);
        }
        if ((j8 & 100663304) != 0) {
            com.facebook.appevents.c.z0(this.K.f10142e, z6);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.M.f10142e, z15);
        }
        if ((j8 & j5) != 0) {
            com.bumptech.glide.d.y0(this.O, str2);
        }
        this.F.h();
        this.x.h();
        this.N.h();
        this.w.h();
        this.J.h();
        this.K.h();
        this.M.h();
        this.H.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.Q != 0) {
                    return true;
                }
                return this.F.p() || this.x.p() || this.N.p() || this.w.p() || this.J.p() || this.K.p() || this.M.p() || this.H.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Q = 67108864L;
        }
        this.F.t();
        this.x.t();
        this.N.t();
        this.w.t();
        this.J.t();
        this.K.t();
        this.M.t();
        this.H.t();
        C();
    }
}
