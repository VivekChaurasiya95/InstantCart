package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.filters_kit.FilterUiType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class a7 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final View A;
    public final View B;
    public final View C;
    public final RecyclerView D;
    public final View E;
    public in.swiggy.android.discovery.splitpage.s F;
    public final u6 G;
    public final v6 H;
    public long I;
    public final x0 w;
    public final LinearLayout x;
    public final in.swiggy.android.viewmodelfactoryutils.databinding.a y;
    public final RecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(12);
        J = zVar;
        zVar.Q(0, new String[]{"home_error_instamart_layout", "split_card_item_collection_shimmer_layout", "split_card_item_collection_shimmer_layout_compact"}, new int[]{7, 9, 10}, new int[]{in.swiggy.android.viewmodelfactoryutils.j.home_error_instamart_layout, in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout, in.swiggy.android.commonapp.i.split_card_item_collection_shimmer_layout_compact});
        zVar.Q(4, new String[]{"discovery_facet_bar"}, new int[]{8}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.top_divider, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(androidx.databinding.g gVar, View view) {
        super(19, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, J, K);
        x0 x0Var = (x0) objArrX[8];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        in.swiggy.android.viewmodelfactoryutils.databinding.a aVar = (in.swiggy.android.viewmodelfactoryutils.databinding.a) objArrX[7];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[6];
        View view4 = (View) objArrX[5];
        RecyclerView recyclerView2 = (RecyclerView) objArrX[1];
        View view5 = (View) objArrX[11];
        this.w = x0Var;
        this.x = linearLayout;
        this.y = aVar;
        this.z = recyclerView;
        this.A = view2;
        this.B = view3;
        this.C = view4;
        this.D = recyclerView2;
        this.E = view5;
        this.I = -1L;
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        linearLayout.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        recyclerView.setTag(null);
        view2.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        u6 u6Var = (u6) objArrX[9];
        this.G = u6Var;
        if (u6Var != null) {
            u6Var.f10148k = this;
        }
        v6 v6Var = (v6) objArrX[10];
        this.H = v6Var;
        if (v6Var != null) {
            v6Var.f10148k = this;
        }
        view3.setTag(null);
        view4.setTag(null);
        recyclerView2.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 262144;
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
        this.w.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.F = (in.swiggy.android.discovery.splitpage.s) obj;
        synchronized (this) {
            this.I |= 524288;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:111:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01da  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:127:0x0205 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0207  */
    /* JADX WARN: Code duplicated, block: B:129:0x020a  */
    /* JADX WARN: Code duplicated, block: B:131:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x0210  */
    /* JADX WARN: Code duplicated, block: B:135:0x021a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0220  */
    /* JADX WARN: Code duplicated, block: B:137:0x0224  */
    /* JADX WARN: Code duplicated, block: B:140:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0239  */
    /* JADX WARN: Code duplicated, block: B:142:0x023c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0245  */
    /* JADX WARN: Code duplicated, block: B:146:0x0248  */
    /* JADX WARN: Code duplicated, block: B:149:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0253  */
    /* JADX WARN: Code duplicated, block: B:152:0x0258  */
    /* JADX WARN: Code duplicated, block: B:155:0x0262  */
    /* JADX WARN: Code duplicated, block: B:156:0x0265  */
    /* JADX WARN: Code duplicated, block: B:158:0x0268 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x026a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0273  */
    /* JADX WARN: Code duplicated, block: B:162:0x0279  */
    /* JADX WARN: Code duplicated, block: B:165:0x0283  */
    /* JADX WARN: Code duplicated, block: B:167:0x0287  */
    /* JADX WARN: Code duplicated, block: B:168:0x028a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0293  */
    /* JADX WARN: Code duplicated, block: B:172:0x029a  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:194:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:216:0x03a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:220:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:225:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:228:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:232:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:234:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:235:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:237:0x03db  */
    /* JADX WARN: Code duplicated, block: B:240:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:245:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:249:0x03f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:251:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0401  */
    /* JADX WARN: Code duplicated, block: B:256:0x0407  */
    /* JADX WARN: Code duplicated, block: B:257:0x040b  */
    /* JADX WARN: Code duplicated, block: B:259:0x040f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0412  */
    /* JADX WARN: Code duplicated, block: B:262:0x0417  */
    /* JADX WARN: Code duplicated, block: B:265:0x0420 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:267:0x0423  */
    /* JADX WARN: Code duplicated, block: B:270:0x042b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0433  */
    /* JADX WARN: Code duplicated, block: B:274:0x043b  */
    /* JADX WARN: Code duplicated, block: B:277:0x044b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0463  */
    /* JADX WARN: Code duplicated, block: B:283:0x0479  */
    /* JADX WARN: Code duplicated, block: B:286:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:289:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:292:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:295:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:298:0x0500  */
    /* JADX WARN: Code duplicated, block: B:301:0x050e  */
    /* JADX WARN: Code duplicated, block: B:303:0x051a  */
    /* JADX WARN: Code duplicated, block: B:304:0x0537  */
    /* JADX WARN: Code duplicated, block: B:307:0x0541  */
    /* JADX WARN: Code duplicated, block: B:310:0x0559  */
    /* JADX WARN: Code duplicated, block: B:313:0x0564  */
    /* JADX WARN: Code duplicated, block: B:316:0x0572  */
    /* JADX WARN: Code duplicated, block: B:319:0x0582  */
    /* JADX WARN: Code duplicated, block: B:322:0x058e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:61:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0133  */
    /* JADX WARN: Code duplicated, block: B:65:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:71:0x014b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0152  */
    /* JADX WARN: Code duplicated, block: B:76:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x015e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0164  */
    /* JADX WARN: Code duplicated, block: B:82:0x016c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0180  */
    /* JADX WARN: Code duplicated, block: B:90:0x0186  */
    /* JADX WARN: Code duplicated, block: B:93:0x018e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0191  */
    /* JADX WARN: Code duplicated, block: B:96:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0196  */
    /* JADX WARN: Code duplicated, block: B:99:0x019f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        androidx.databinding.q qVar;
        in.swiggy.android.viewmodelfactoryutils.d dVar;
        in.swiggy.android.discovery.viewmodels.e eVar;
        Pair pair;
        in.swiggy.android.dinersone.viewmodel.scenes.h hVar;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        androidx.recyclerview.widget.u uVar;
        ObservableBoolean observableBoolean;
        androidx.databinding.q qVar2;
        HashMap map;
        HashMap map2;
        BusinessLine businessLine;
        Pair pair2;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i6;
        boolean z9;
        int i7;
        boolean z10;
        boolean z11;
        in.swiggy.android.discovery.splitpage.s sVar;
        boolean z12;
        boolean z13;
        long j8;
        long j9;
        int i8;
        long j10;
        in.swiggy.android.discovery.splitpage.s sVar2;
        int i9;
        boolean z14;
        int i10;
        long j11;
        FilterUiType filterUiType;
        boolean z15;
        androidx.databinding.q qVar3;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        androidx.recyclerview.widget.u uVar2;
        BusinessLine businessLine2;
        HashMap map3;
        HashMap map4;
        in.swiggy.android.dinersone.viewmodel.scenes.h hVar2;
        boolean z16;
        int i11;
        int i12;
        int i13;
        androidx.databinding.q qVar4;
        Pair pair3;
        Pair pair4;
        Pair pair5;
        Pair pair6;
        long j12;
        long j13;
        boolean z17;
        long j14;
        in.swiggy.android.mxn.grid.helpers.f fVar2;
        boolean z18;
        long j15;
        int i14;
        boolean z19;
        long j16;
        boolean z20;
        long j17;
        boolean z21;
        long j18;
        long j19;
        in.swiggy.android.discovery.viewmodels.e eVar2;
        in.swiggy.android.discovery.viewmodels.e eVar3;
        int i15;
        int i16;
        ObservableBoolean observableBoolean2;
        ObservableInt observableInt;
        ObservableField observableField;
        ObservableBoolean observableBoolean3;
        boolean z22;
        ObservableBoolean observableBoolean4;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean5;
        boolean z23;
        long j20;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        boolean z24;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableInt observableInt3;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        in.swiggy.android.viewmodelfactoryutils.error.j jVar;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.discovery.splitpage.s sVar3 = this.F;
        if ((2063359 & j2) != 0) {
            if ((j2 & 1572865) != 0) {
                qVar3 = sVar3 != null ? sVar3.A1 : null;
                T(0, qVar3);
            } else {
                qVar3 = null;
            }
            j4 = 1638400;
            int i17 = 7;
            if ((j2 & 1572864) != 0) {
                if (sVar3 != null) {
                    jVar = (in.swiggy.android.viewmodelfactoryutils.error.j) sVar3.p0.getF87262a();
                    j5 = 1589248;
                    uVar2 = new androidx.recyclerview.widget.u(sVar3, i17);
                    businessLine2 = sVar3.f42593g;
                    j6 = 16777216;
                    map3 = (HashMap) sVar3.C0.getF87262a();
                    map4 = (HashMap) sVar3.c1.getF87262a();
                    j7 = 1574912;
                    hVar2 = sVar3.A0;
                    z16 = sVar3.g1;
                } else {
                    j5 = 1589248;
                    j6 = 16777216;
                    j7 = 1574912;
                    jVar = null;
                    uVar2 = null;
                    businessLine2 = null;
                    map3 = null;
                    map4 = null;
                    hVar2 = null;
                    z16 = false;
                }
                dVarC = jVar != null ? jVar.c() : null;
            } else {
                j5 = 1589248;
                j6 = 16777216;
                j7 = 1574912;
                dVarC = null;
                uVar2 = null;
                businessLine2 = null;
                map3 = null;
                map4 = null;
                hVar2 = null;
                z16 = false;
            }
            if ((j2 & 1581058) != 0) {
                if (sVar3 != null) {
                    observableInt4 = sVar3.y2;
                    observableInt5 = sVar3.z2;
                } else {
                    observableInt4 = null;
                    observableInt5 = null;
                }
                R(1, observableInt4);
                R(13, observableInt5);
                i11 = observableInt4 != null ? observableInt4.b : 0;
                i12 = observableInt5 != null ? observableInt5.b : 0;
                if ((j2 & 1572868) == 0) {
                    i13 = 0;
                } else {
                    if (sVar3 != null) {
                        observableInt3 = sVar3.U2;
                    } else {
                        observableInt3 = null;
                    }
                    R(2, observableInt3);
                    if (observableInt3 != null) {
                        i13 = observableInt3.b;
                    } else {
                        i13 = 0;
                    }
                }
                if ((j2 & 1572872) != 0) {
                    if (sVar3 != null) {
                        qVar4 = sVar3.y1;
                    } else {
                        qVar4 = null;
                    }
                    T(3, qVar4);
                } else {
                    qVar4 = null;
                }
                if ((j2 & 1572880) == 0) {
                    pair3 = null;
                } else {
                    if (sVar3 != null) {
                        observableField3 = sVar3.W1;
                    } else {
                        observableField3 = null;
                    }
                    R(4, observableField3);
                    if (observableField3 != null) {
                        pair3 = (Pair) observableField3.e();
                    } else {
                        pair3 = null;
                    }
                }
                if ((j2 & 1572896) != 0) {
                    if (sVar3 != null) {
                        observableField2 = sVar3.v2;
                    } else {
                        observableField2 = null;
                    }
                    pair4 = pair3;
                    R(5, observableField2);
                    if (observableField2 != null) {
                        pair5 = (Pair) observableField2.e();
                    }
                    if ((j2 & 1572928) != 0) {
                        if (sVar3 != null) {
                            observableBoolean = sVar3.Y1;
                        } else {
                            observableBoolean = null;
                        }
                        pair6 = pair5;
                        R(6, observableBoolean);
                        boolean z25 = observableBoolean != null ? observableBoolean.b : false;
                        j12 = j2 & 1572992;
                        z5 = z25;
                        if (j12 != 0) {
                            if (sVar3 != null) {
                                observableBoolean7 = sVar3.e1;
                            } else {
                                observableBoolean7 = null;
                            }
                            R(7, observableBoolean7);
                            if (observableBoolean7 != null) {
                                z24 = observableBoolean7.b;
                            } else {
                                z24 = false;
                            }
                            if (j12 != 0) {
                                if (z24) {
                                    j2 |= 1077936128;
                                } else {
                                    j2 |= 538968064;
                                }
                            }
                            long j21 = j2;
                            z17 = z24;
                            j13 = j21;
                        } else {
                            j13 = j2;
                            z17 = false;
                        }
                        j14 = j13;
                        if ((j13 & 1573120) != 0) {
                            if (sVar3 != null) {
                                observableBoolean6 = sVar3.x2;
                                fVar2 = sVar3.w2;
                            } else {
                                observableBoolean6 = null;
                                fVar2 = null;
                            }
                            R(8, observableBoolean6);
                            z18 = observableBoolean6 != null ? observableBoolean6.b : false;
                            if ((j14 & 1835520) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean5 = sVar3.U1;
                                    observableInt2 = sVar3.T1;
                                } else {
                                    observableInt2 = null;
                                    observableBoolean5 = null;
                                }
                                R(9, observableBoolean5);
                                R(18, observableInt2);
                                if (observableBoolean5 != null) {
                                    z23 = observableBoolean5.b;
                                } else {
                                    z23 = false;
                                }
                                if (observableInt2 != null) {
                                    i14 = observableInt2.b;
                                } else {
                                    i14 = 0;
                                }
                                j20 = j14 & 1835008;
                                if (j20 != 0) {
                                    if (i14 >= 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (j20 != 0) {
                                        if (z7) {
                                            j14 |= 67108864;
                                        } else {
                                            j14 |= 33554432;
                                        }
                                    }
                                } else {
                                    z7 = false;
                                }
                                long j22 = j14;
                                z19 = z23;
                                j15 = j22;
                            } else {
                                z18 = z18;
                                j15 = j14;
                                i14 = 0;
                                z19 = false;
                                z7 = false;
                            }
                            j16 = j15;
                            if ((j15 & j7) == 0) {
                                z20 = false;
                            } else {
                                if (sVar3 != null) {
                                    observableBoolean4 = sVar3.P;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(11, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z20 = observableBoolean4.b;
                                } else {
                                    z20 = false;
                                }
                            }
                            j17 = j16 & 1577024;
                            z21 = z20;
                            if (j17 != 0) {
                                if (sVar3 != null) {
                                    observableBoolean3 = sVar3.X1;
                                } else {
                                    observableBoolean3 = null;
                                }
                                R(12, observableBoolean3);
                                if (observableBoolean3 != null) {
                                    z22 = observableBoolean3.b;
                                } else {
                                    z22 = false;
                                }
                                if (j17 != 0) {
                                    if (z22) {
                                        j16 |= j6;
                                    } else {
                                        j16 |= 8388608;
                                    }
                                }
                                long j23 = j16;
                                z8 = z22;
                                j18 = j23;
                            } else {
                                j18 = j16;
                                z8 = false;
                            }
                            if ((j18 & j5) != 0) {
                                j19 = j18;
                                if (sVar3 != null) {
                                    observableField = sVar3.h2;
                                } else {
                                    observableField = null;
                                }
                                R(14, observableField);
                                if (observableField != null) {
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                }
                                if ((j19 & 1638400) != 0) {
                                    if (sVar3 != null) {
                                        observableInt = sVar3.p1;
                                    } else {
                                        observableInt = null;
                                    }
                                    eVar3 = eVar2;
                                    R(16, observableInt);
                                    i15 = observableInt != null ? observableInt.b : 0;
                                    if ((j19 & 1703936) != 0) {
                                        if (sVar3 != null) {
                                            observableBoolean2 = sVar3.i2;
                                        } else {
                                            observableBoolean2 = null;
                                        }
                                        i16 = i15;
                                        R(17, observableBoolean2);
                                        if (observableBoolean2 != null) {
                                            boolean z26 = observableBoolean2.b;
                                            i6 = i14;
                                            dVar = dVarC;
                                            hVar = hVar2;
                                            pair2 = pair4;
                                            z9 = z19;
                                            i2 = i16;
                                            qVar2 = qVar3;
                                            i5 = i12;
                                            businessLine = businessLine2;
                                            fVar = fVar2;
                                            z6 = z17;
                                            z2 = z21;
                                            eVar = eVar3;
                                            z4 = z16;
                                            map2 = map3;
                                            pair = pair6;
                                            i4 = i13;
                                            map = map4;
                                            z = z26;
                                            qVar = qVar4;
                                            uVar = uVar2;
                                            z3 = z18;
                                            i3 = i11;
                                            j3 = j19;
                                        }
                                    } else {
                                        i16 = i15;
                                    }
                                    i6 = i14;
                                    qVar = qVar4;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    z3 = z18;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    j3 = j19;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = false;
                                    uVar = uVar2;
                                    i3 = i11;
                                } else {
                                    eVar3 = eVar2;
                                }
                                if ((j19 & 1703936) != 0) {
                                    if (sVar3 != null) {
                                        observableBoolean2 = sVar3.i2;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i16 = i15;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        boolean z27 = observableBoolean2.b;
                                        i6 = i14;
                                        dVar = dVarC;
                                        hVar = hVar2;
                                        pair2 = pair4;
                                        z9 = z19;
                                        i2 = i16;
                                        qVar2 = qVar3;
                                        i5 = i12;
                                        businessLine = businessLine2;
                                        fVar = fVar2;
                                        z6 = z17;
                                        z2 = z21;
                                        eVar = eVar3;
                                        z4 = z16;
                                        map2 = map3;
                                        pair = pair6;
                                        i4 = i13;
                                        map = map4;
                                        z = z27;
                                        qVar = qVar4;
                                        uVar = uVar2;
                                        z3 = z18;
                                        i3 = i11;
                                        j3 = j19;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                i6 = i14;
                                qVar = qVar4;
                                dVar = dVarC;
                                hVar = hVar2;
                                z3 = z18;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                j3 = j19;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = false;
                                uVar = uVar2;
                                i3 = i11;
                            } else {
                                j19 = j18;
                            }
                            eVar2 = null;
                            if ((j19 & 1638400) != 0) {
                                if (sVar3 != null) {
                                    observableInt = sVar3.p1;
                                } else {
                                    observableInt = null;
                                }
                                eVar3 = eVar2;
                                R(16, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j19 & 1703936) != 0) {
                                    if (sVar3 != null) {
                                        observableBoolean2 = sVar3.i2;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i16 = i15;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        boolean z28 = observableBoolean2.b;
                                        i6 = i14;
                                        dVar = dVarC;
                                        hVar = hVar2;
                                        pair2 = pair4;
                                        z9 = z19;
                                        i2 = i16;
                                        qVar2 = qVar3;
                                        i5 = i12;
                                        businessLine = businessLine2;
                                        fVar = fVar2;
                                        z6 = z17;
                                        z2 = z21;
                                        eVar = eVar3;
                                        z4 = z16;
                                        map2 = map3;
                                        pair = pair6;
                                        i4 = i13;
                                        map = map4;
                                        z = z28;
                                        qVar = qVar4;
                                        uVar = uVar2;
                                        z3 = z18;
                                        i3 = i11;
                                        j3 = j19;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                i6 = i14;
                                qVar = qVar4;
                                dVar = dVarC;
                                hVar = hVar2;
                                z3 = z18;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                j3 = j19;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = false;
                                uVar = uVar2;
                                i3 = i11;
                            } else {
                                eVar3 = eVar2;
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z29 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z29;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            fVar2 = null;
                        }
                        if ((j14 & 1835520) != 0) {
                            if (sVar3 != null) {
                                observableBoolean5 = sVar3.U1;
                                observableInt2 = sVar3.T1;
                            } else {
                                observableInt2 = null;
                                observableBoolean5 = null;
                            }
                            R(9, observableBoolean5);
                            R(18, observableInt2);
                            if (observableBoolean5 != null) {
                                z23 = observableBoolean5.b;
                            } else {
                                z23 = false;
                            }
                            if (observableInt2 != null) {
                                i14 = observableInt2.b;
                            } else {
                                i14 = 0;
                            }
                            j20 = j14 & 1835008;
                            if (j20 != 0) {
                                if (i14 >= 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (j20 != 0) {
                                    if (z7) {
                                        j14 |= 67108864;
                                    } else {
                                        j14 |= 33554432;
                                    }
                                }
                            } else {
                                z7 = false;
                            }
                            long j24 = j14;
                            z19 = z23;
                            j15 = j24;
                        } else {
                            z18 = z18;
                            j15 = j14;
                            i14 = 0;
                            z19 = false;
                            z7 = false;
                        }
                        j16 = j15;
                        if ((j15 & j7) == 0) {
                            z20 = false;
                        } else {
                            if (sVar3 != null) {
                                observableBoolean4 = sVar3.P;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z20 = observableBoolean4.b;
                            } else {
                                z20 = false;
                            }
                        }
                        j17 = j16 & 1577024;
                        z21 = z20;
                        if (j17 != 0) {
                            if (sVar3 != null) {
                                observableBoolean3 = sVar3.X1;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            if (j17 != 0) {
                                if (z22) {
                                    j16 |= j6;
                                } else {
                                    j16 |= 8388608;
                                }
                            }
                            long j25 = j16;
                            z8 = z22;
                            j18 = j25;
                        } else {
                            j18 = j16;
                            z8 = false;
                        }
                        if ((j18 & j5) != 0) {
                            j19 = j18;
                            if (sVar3 != null) {
                                observableField = sVar3.h2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                            }
                            if ((j19 & 1638400) != 0) {
                                if (sVar3 != null) {
                                    observableInt = sVar3.p1;
                                } else {
                                    observableInt = null;
                                }
                                eVar3 = eVar2;
                                R(16, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j19 & 1703936) != 0) {
                                    if (sVar3 != null) {
                                        observableBoolean2 = sVar3.i2;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i16 = i15;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        boolean z210 = observableBoolean2.b;
                                        i6 = i14;
                                        dVar = dVarC;
                                        hVar = hVar2;
                                        pair2 = pair4;
                                        z9 = z19;
                                        i2 = i16;
                                        qVar2 = qVar3;
                                        i5 = i12;
                                        businessLine = businessLine2;
                                        fVar = fVar2;
                                        z6 = z17;
                                        z2 = z21;
                                        eVar = eVar3;
                                        z4 = z16;
                                        map2 = map3;
                                        pair = pair6;
                                        i4 = i13;
                                        map = map4;
                                        z = z210;
                                        qVar = qVar4;
                                        uVar = uVar2;
                                        z3 = z18;
                                        i3 = i11;
                                        j3 = j19;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                i6 = i14;
                                qVar = qVar4;
                                dVar = dVarC;
                                hVar = hVar2;
                                z3 = z18;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                j3 = j19;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = false;
                                uVar = uVar2;
                                i3 = i11;
                            } else {
                                eVar3 = eVar2;
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z211 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z211;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            j19 = j18;
                        }
                        eVar2 = null;
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z212 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z212;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z213 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z213;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        pair6 = pair5;
                        observableBoolean = null;
                    }
                    j12 = j2 & 1572992;
                    z5 = z25;
                    if (j12 != 0) {
                        if (sVar3 != null) {
                            observableBoolean7 = sVar3.e1;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z24 = observableBoolean7.b;
                        } else {
                            z24 = false;
                        }
                        if (j12 != 0) {
                            if (z24) {
                                j2 |= 1077936128;
                            } else {
                                j2 |= 538968064;
                            }
                        }
                        long j26 = j2;
                        z17 = z24;
                        j13 = j26;
                    } else {
                        j13 = j2;
                        z17 = false;
                    }
                    j14 = j13;
                    if ((j13 & 1573120) != 0) {
                        if (sVar3 != null) {
                            observableBoolean6 = sVar3.x2;
                            fVar2 = sVar3.w2;
                        } else {
                            observableBoolean6 = null;
                            fVar2 = null;
                        }
                        R(8, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j14 & 1835520) != 0) {
                            if (sVar3 != null) {
                                observableBoolean5 = sVar3.U1;
                                observableInt2 = sVar3.T1;
                            } else {
                                observableInt2 = null;
                                observableBoolean5 = null;
                            }
                            R(9, observableBoolean5);
                            R(18, observableInt2);
                            if (observableBoolean5 != null) {
                                z23 = observableBoolean5.b;
                            } else {
                                z23 = false;
                            }
                            if (observableInt2 != null) {
                                i14 = observableInt2.b;
                            } else {
                                i14 = 0;
                            }
                            j20 = j14 & 1835008;
                            if (j20 != 0) {
                                if (i14 >= 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (j20 != 0) {
                                    if (z7) {
                                        j14 |= 67108864;
                                    } else {
                                        j14 |= 33554432;
                                    }
                                }
                            } else {
                                z7 = false;
                            }
                            long j27 = j14;
                            z19 = z23;
                            j15 = j27;
                        } else {
                            z18 = z18;
                            j15 = j14;
                            i14 = 0;
                            z19 = false;
                            z7 = false;
                        }
                        j16 = j15;
                        if ((j15 & j7) == 0) {
                            z20 = false;
                        } else {
                            if (sVar3 != null) {
                                observableBoolean4 = sVar3.P;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z20 = observableBoolean4.b;
                            } else {
                                z20 = false;
                            }
                        }
                        j17 = j16 & 1577024;
                        z21 = z20;
                        if (j17 != 0) {
                            if (sVar3 != null) {
                                observableBoolean3 = sVar3.X1;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            if (j17 != 0) {
                                if (z22) {
                                    j16 |= j6;
                                } else {
                                    j16 |= 8388608;
                                }
                            }
                            long j28 = j16;
                            z8 = z22;
                            j18 = j28;
                        } else {
                            j18 = j16;
                            z8 = false;
                        }
                        if ((j18 & j5) != 0) {
                            j19 = j18;
                            if (sVar3 != null) {
                                observableField = sVar3.h2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                            }
                            if ((j19 & 1638400) != 0) {
                                if (sVar3 != null) {
                                    observableInt = sVar3.p1;
                                } else {
                                    observableInt = null;
                                }
                                eVar3 = eVar2;
                                R(16, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j19 & 1703936) != 0) {
                                    if (sVar3 != null) {
                                        observableBoolean2 = sVar3.i2;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i16 = i15;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        boolean z214 = observableBoolean2.b;
                                        i6 = i14;
                                        dVar = dVarC;
                                        hVar = hVar2;
                                        pair2 = pair4;
                                        z9 = z19;
                                        i2 = i16;
                                        qVar2 = qVar3;
                                        i5 = i12;
                                        businessLine = businessLine2;
                                        fVar = fVar2;
                                        z6 = z17;
                                        z2 = z21;
                                        eVar = eVar3;
                                        z4 = z16;
                                        map2 = map3;
                                        pair = pair6;
                                        i4 = i13;
                                        map = map4;
                                        z = z214;
                                        qVar = qVar4;
                                        uVar = uVar2;
                                        z3 = z18;
                                        i3 = i11;
                                        j3 = j19;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                i6 = i14;
                                qVar = qVar4;
                                dVar = dVarC;
                                hVar = hVar2;
                                z3 = z18;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                j3 = j19;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = false;
                                uVar = uVar2;
                                i3 = i11;
                            } else {
                                eVar3 = eVar2;
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z215 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z215;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            j19 = j18;
                        }
                        eVar2 = null;
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z216 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z216;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z217 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z217;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        fVar2 = null;
                    }
                    if ((j14 & 1835520) != 0) {
                        if (sVar3 != null) {
                            observableBoolean5 = sVar3.U1;
                            observableInt2 = sVar3.T1;
                        } else {
                            observableInt2 = null;
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        R(18, observableInt2);
                        if (observableBoolean5 != null) {
                            z23 = observableBoolean5.b;
                        } else {
                            z23 = false;
                        }
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        j20 = j14 & 1835008;
                        if (j20 != 0) {
                            if (i14 >= 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (j20 != 0) {
                                if (z7) {
                                    j14 |= 67108864;
                                } else {
                                    j14 |= 33554432;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        long j29 = j14;
                        z19 = z23;
                        j15 = j29;
                    } else {
                        z18 = z18;
                        j15 = j14;
                        i14 = 0;
                        z19 = false;
                        z7 = false;
                    }
                    j16 = j15;
                    if ((j15 & j7) == 0) {
                        z20 = false;
                    } else {
                        if (sVar3 != null) {
                            observableBoolean4 = sVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z20 = observableBoolean4.b;
                        } else {
                            z20 = false;
                        }
                    }
                    j17 = j16 & 1577024;
                    z21 = z20;
                    if (j17 != 0) {
                        if (sVar3 != null) {
                            observableBoolean3 = sVar3.X1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        if (j17 != 0) {
                            if (z22) {
                                j16 |= j6;
                            } else {
                                j16 |= 8388608;
                            }
                        }
                        long j210 = j16;
                        z8 = z22;
                        j18 = j210;
                    } else {
                        j18 = j16;
                        z8 = false;
                    }
                    if ((j18 & j5) != 0) {
                        j19 = j18;
                        if (sVar3 != null) {
                            observableField = sVar3.h2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                        }
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z218 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z218;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z219 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z219;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        j19 = j18;
                    }
                    eVar2 = null;
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2110 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2110;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z2111 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z2111;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    pair4 = pair3;
                }
                pair5 = null;
                if ((j2 & 1572928) != 0) {
                    if (sVar3 != null) {
                        observableBoolean = sVar3.Y1;
                    } else {
                        observableBoolean = null;
                    }
                    pair6 = pair5;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    j12 = j2 & 1572992;
                    z5 = z25;
                    if (j12 != 0) {
                        if (sVar3 != null) {
                            observableBoolean7 = sVar3.e1;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z24 = observableBoolean7.b;
                        } else {
                            z24 = false;
                        }
                        if (j12 != 0) {
                            if (z24) {
                                j2 |= 1077936128;
                            } else {
                                j2 |= 538968064;
                            }
                        }
                        long j211 = j2;
                        z17 = z24;
                        j13 = j211;
                    } else {
                        j13 = j2;
                        z17 = false;
                    }
                    j14 = j13;
                    if ((j13 & 1573120) != 0) {
                        if (sVar3 != null) {
                            observableBoolean6 = sVar3.x2;
                            fVar2 = sVar3.w2;
                        } else {
                            observableBoolean6 = null;
                            fVar2 = null;
                        }
                        R(8, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j14 & 1835520) != 0) {
                            if (sVar3 != null) {
                                observableBoolean5 = sVar3.U1;
                                observableInt2 = sVar3.T1;
                            } else {
                                observableInt2 = null;
                                observableBoolean5 = null;
                            }
                            R(9, observableBoolean5);
                            R(18, observableInt2);
                            if (observableBoolean5 != null) {
                                z23 = observableBoolean5.b;
                            } else {
                                z23 = false;
                            }
                            if (observableInt2 != null) {
                                i14 = observableInt2.b;
                            } else {
                                i14 = 0;
                            }
                            j20 = j14 & 1835008;
                            if (j20 != 0) {
                                if (i14 >= 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (j20 != 0) {
                                    if (z7) {
                                        j14 |= 67108864;
                                    } else {
                                        j14 |= 33554432;
                                    }
                                }
                            } else {
                                z7 = false;
                            }
                            long j212 = j14;
                            z19 = z23;
                            j15 = j212;
                        } else {
                            z18 = z18;
                            j15 = j14;
                            i14 = 0;
                            z19 = false;
                            z7 = false;
                        }
                        j16 = j15;
                        if ((j15 & j7) == 0) {
                            z20 = false;
                        } else {
                            if (sVar3 != null) {
                                observableBoolean4 = sVar3.P;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z20 = observableBoolean4.b;
                            } else {
                                z20 = false;
                            }
                        }
                        j17 = j16 & 1577024;
                        z21 = z20;
                        if (j17 != 0) {
                            if (sVar3 != null) {
                                observableBoolean3 = sVar3.X1;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            if (j17 != 0) {
                                if (z22) {
                                    j16 |= j6;
                                } else {
                                    j16 |= 8388608;
                                }
                            }
                            long j213 = j16;
                            z8 = z22;
                            j18 = j213;
                        } else {
                            j18 = j16;
                            z8 = false;
                        }
                        if ((j18 & j5) != 0) {
                            j19 = j18;
                            if (sVar3 != null) {
                                observableField = sVar3.h2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                            }
                            if ((j19 & 1638400) != 0) {
                                if (sVar3 != null) {
                                    observableInt = sVar3.p1;
                                } else {
                                    observableInt = null;
                                }
                                eVar3 = eVar2;
                                R(16, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j19 & 1703936) != 0) {
                                    if (sVar3 != null) {
                                        observableBoolean2 = sVar3.i2;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i16 = i15;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        boolean z2112 = observableBoolean2.b;
                                        i6 = i14;
                                        dVar = dVarC;
                                        hVar = hVar2;
                                        pair2 = pair4;
                                        z9 = z19;
                                        i2 = i16;
                                        qVar2 = qVar3;
                                        i5 = i12;
                                        businessLine = businessLine2;
                                        fVar = fVar2;
                                        z6 = z17;
                                        z2 = z21;
                                        eVar = eVar3;
                                        z4 = z16;
                                        map2 = map3;
                                        pair = pair6;
                                        i4 = i13;
                                        map = map4;
                                        z = z2112;
                                        qVar = qVar4;
                                        uVar = uVar2;
                                        z3 = z18;
                                        i3 = i11;
                                        j3 = j19;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                i6 = i14;
                                qVar = qVar4;
                                dVar = dVarC;
                                hVar = hVar2;
                                z3 = z18;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                j3 = j19;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = false;
                                uVar = uVar2;
                                i3 = i11;
                            } else {
                                eVar3 = eVar2;
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z2113 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z2113;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            j19 = j18;
                        }
                        eVar2 = null;
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z2114 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z2114;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2115 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2115;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        fVar2 = null;
                    }
                    if ((j14 & 1835520) != 0) {
                        if (sVar3 != null) {
                            observableBoolean5 = sVar3.U1;
                            observableInt2 = sVar3.T1;
                        } else {
                            observableInt2 = null;
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        R(18, observableInt2);
                        if (observableBoolean5 != null) {
                            z23 = observableBoolean5.b;
                        } else {
                            z23 = false;
                        }
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        j20 = j14 & 1835008;
                        if (j20 != 0) {
                            if (i14 >= 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (j20 != 0) {
                                if (z7) {
                                    j14 |= 67108864;
                                } else {
                                    j14 |= 33554432;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        long j214 = j14;
                        z19 = z23;
                        j15 = j214;
                    } else {
                        z18 = z18;
                        j15 = j14;
                        i14 = 0;
                        z19 = false;
                        z7 = false;
                    }
                    j16 = j15;
                    if ((j15 & j7) == 0) {
                        z20 = false;
                    } else {
                        if (sVar3 != null) {
                            observableBoolean4 = sVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z20 = observableBoolean4.b;
                        } else {
                            z20 = false;
                        }
                    }
                    j17 = j16 & 1577024;
                    z21 = z20;
                    if (j17 != 0) {
                        if (sVar3 != null) {
                            observableBoolean3 = sVar3.X1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        if (j17 != 0) {
                            if (z22) {
                                j16 |= j6;
                            } else {
                                j16 |= 8388608;
                            }
                        }
                        long j215 = j16;
                        z8 = z22;
                        j18 = j215;
                    } else {
                        j18 = j16;
                        z8 = false;
                    }
                    if ((j18 & j5) != 0) {
                        j19 = j18;
                        if (sVar3 != null) {
                            observableField = sVar3.h2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                        }
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z2116 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z2116;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2117 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2117;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        j19 = j18;
                    }
                    eVar2 = null;
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2118 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2118;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z2119 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z2119;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    pair6 = pair5;
                    observableBoolean = null;
                }
                j12 = j2 & 1572992;
                z5 = z25;
                if (j12 != 0) {
                    if (sVar3 != null) {
                        observableBoolean7 = sVar3.e1;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z24 = observableBoolean7.b;
                    } else {
                        z24 = false;
                    }
                    if (j12 != 0) {
                        if (z24) {
                            j2 |= 1077936128;
                        } else {
                            j2 |= 538968064;
                        }
                    }
                    long j216 = j2;
                    z17 = z24;
                    j13 = j216;
                } else {
                    j13 = j2;
                    z17 = false;
                }
                j14 = j13;
                if ((j13 & 1573120) != 0) {
                    if (sVar3 != null) {
                        observableBoolean6 = sVar3.x2;
                        fVar2 = sVar3.w2;
                    } else {
                        observableBoolean6 = null;
                        fVar2 = null;
                    }
                    R(8, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j14 & 1835520) != 0) {
                        if (sVar3 != null) {
                            observableBoolean5 = sVar3.U1;
                            observableInt2 = sVar3.T1;
                        } else {
                            observableInt2 = null;
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        R(18, observableInt2);
                        if (observableBoolean5 != null) {
                            z23 = observableBoolean5.b;
                        } else {
                            z23 = false;
                        }
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        j20 = j14 & 1835008;
                        if (j20 != 0) {
                            if (i14 >= 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (j20 != 0) {
                                if (z7) {
                                    j14 |= 67108864;
                                } else {
                                    j14 |= 33554432;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        long j217 = j14;
                        z19 = z23;
                        j15 = j217;
                    } else {
                        z18 = z18;
                        j15 = j14;
                        i14 = 0;
                        z19 = false;
                        z7 = false;
                    }
                    j16 = j15;
                    if ((j15 & j7) == 0) {
                        z20 = false;
                    } else {
                        if (sVar3 != null) {
                            observableBoolean4 = sVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z20 = observableBoolean4.b;
                        } else {
                            z20 = false;
                        }
                    }
                    j17 = j16 & 1577024;
                    z21 = z20;
                    if (j17 != 0) {
                        if (sVar3 != null) {
                            observableBoolean3 = sVar3.X1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        if (j17 != 0) {
                            if (z22) {
                                j16 |= j6;
                            } else {
                                j16 |= 8388608;
                            }
                        }
                        long j218 = j16;
                        z8 = z22;
                        j18 = j218;
                    } else {
                        j18 = j16;
                        z8 = false;
                    }
                    if ((j18 & j5) != 0) {
                        j19 = j18;
                        if (sVar3 != null) {
                            observableField = sVar3.h2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                        }
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z21110 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z21110;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z21111 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z21111;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        j19 = j18;
                    }
                    eVar2 = null;
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z21112 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z21112;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21113 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21113;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    fVar2 = null;
                }
                if ((j14 & 1835520) != 0) {
                    if (sVar3 != null) {
                        observableBoolean5 = sVar3.U1;
                        observableInt2 = sVar3.T1;
                    } else {
                        observableInt2 = null;
                        observableBoolean5 = null;
                    }
                    R(9, observableBoolean5);
                    R(18, observableInt2);
                    if (observableBoolean5 != null) {
                        z23 = observableBoolean5.b;
                    } else {
                        z23 = false;
                    }
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    j20 = j14 & 1835008;
                    if (j20 != 0) {
                        if (i14 >= 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (j20 != 0) {
                            if (z7) {
                                j14 |= 67108864;
                            } else {
                                j14 |= 33554432;
                            }
                        }
                    } else {
                        z7 = false;
                    }
                    long j219 = j14;
                    z19 = z23;
                    j15 = j219;
                } else {
                    z18 = z18;
                    j15 = j14;
                    i14 = 0;
                    z19 = false;
                    z7 = false;
                }
                j16 = j15;
                if ((j15 & j7) == 0) {
                    z20 = false;
                } else {
                    if (sVar3 != null) {
                        observableBoolean4 = sVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z20 = observableBoolean4.b;
                    } else {
                        z20 = false;
                    }
                }
                j17 = j16 & 1577024;
                z21 = z20;
                if (j17 != 0) {
                    if (sVar3 != null) {
                        observableBoolean3 = sVar3.X1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    if (j17 != 0) {
                        if (z22) {
                            j16 |= j6;
                        } else {
                            j16 |= 8388608;
                        }
                    }
                    long j2110 = j16;
                    z8 = z22;
                    j18 = j2110;
                } else {
                    j18 = j16;
                    z8 = false;
                }
                if ((j18 & j5) != 0) {
                    j19 = j18;
                    if (sVar3 != null) {
                        observableField = sVar3.h2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                    }
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z21114 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z21114;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21115 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21115;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    j19 = j18;
                }
                eVar2 = null;
                if ((j19 & 1638400) != 0) {
                    if (sVar3 != null) {
                        observableInt = sVar3.p1;
                    } else {
                        observableInt = null;
                    }
                    eVar3 = eVar2;
                    R(16, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21116 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21116;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    eVar3 = eVar2;
                }
                if ((j19 & 1703936) != 0) {
                    if (sVar3 != null) {
                        observableBoolean2 = sVar3.i2;
                    } else {
                        observableBoolean2 = null;
                    }
                    i16 = i15;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                        boolean z21117 = observableBoolean2.b;
                        i6 = i14;
                        dVar = dVarC;
                        hVar = hVar2;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = z21117;
                        qVar = qVar4;
                        uVar = uVar2;
                        z3 = z18;
                        i3 = i11;
                        j3 = j19;
                    }
                } else {
                    i16 = i15;
                }
                i6 = i14;
                qVar = qVar4;
                dVar = dVarC;
                hVar = hVar2;
                z3 = z18;
                pair2 = pair4;
                z9 = z19;
                i2 = i16;
                qVar2 = qVar3;
                i5 = i12;
                businessLine = businessLine2;
                fVar = fVar2;
                z6 = z17;
                z2 = z21;
                j3 = j19;
                eVar = eVar3;
                z4 = z16;
                map2 = map3;
                pair = pair6;
                i4 = i13;
                map = map4;
                z = false;
                uVar = uVar2;
                i3 = i11;
            } else {
                i11 = 0;
            }
            if ((j2 & 1572868) == 0) {
                i13 = 0;
            } else {
                if (sVar3 != null) {
                    observableInt3 = sVar3.U2;
                } else {
                    observableInt3 = null;
                }
                R(2, observableInt3);
                if (observableInt3 != null) {
                    i13 = observableInt3.b;
                } else {
                    i13 = 0;
                }
            }
            if ((j2 & 1572872) != 0) {
                if (sVar3 != null) {
                    qVar4 = sVar3.y1;
                } else {
                    qVar4 = null;
                }
                T(3, qVar4);
            } else {
                qVar4 = null;
            }
            if ((j2 & 1572880) == 0) {
                pair3 = null;
            } else {
                if (sVar3 != null) {
                    observableField3 = sVar3.W1;
                } else {
                    observableField3 = null;
                }
                R(4, observableField3);
                if (observableField3 != null) {
                    pair3 = (Pair) observableField3.e();
                } else {
                    pair3 = null;
                }
            }
            if ((j2 & 1572896) != 0) {
                if (sVar3 != null) {
                    observableField2 = sVar3.v2;
                } else {
                    observableField2 = null;
                }
                pair4 = pair3;
                R(5, observableField2);
                if (observableField2 != null) {
                    pair5 = (Pair) observableField2.e();
                }
                if ((j2 & 1572928) != 0) {
                    if (sVar3 != null) {
                        observableBoolean = sVar3.Y1;
                    } else {
                        observableBoolean = null;
                    }
                    pair6 = pair5;
                    R(6, observableBoolean);
                    if (observableBoolean != null) {
                    }
                    j12 = j2 & 1572992;
                    z5 = z25;
                    if (j12 != 0) {
                        if (sVar3 != null) {
                            observableBoolean7 = sVar3.e1;
                        } else {
                            observableBoolean7 = null;
                        }
                        R(7, observableBoolean7);
                        if (observableBoolean7 != null) {
                            z24 = observableBoolean7.b;
                        } else {
                            z24 = false;
                        }
                        if (j12 != 0) {
                            if (z24) {
                                j2 |= 1077936128;
                            } else {
                                j2 |= 538968064;
                            }
                        }
                        long j2111 = j2;
                        z17 = z24;
                        j13 = j2111;
                    } else {
                        j13 = j2;
                        z17 = false;
                    }
                    j14 = j13;
                    if ((j13 & 1573120) != 0) {
                        if (sVar3 != null) {
                            observableBoolean6 = sVar3.x2;
                            fVar2 = sVar3.w2;
                        } else {
                            observableBoolean6 = null;
                            fVar2 = null;
                        }
                        R(8, observableBoolean6);
                        if (observableBoolean6 != null) {
                        }
                        if ((j14 & 1835520) != 0) {
                            if (sVar3 != null) {
                                observableBoolean5 = sVar3.U1;
                                observableInt2 = sVar3.T1;
                            } else {
                                observableInt2 = null;
                                observableBoolean5 = null;
                            }
                            R(9, observableBoolean5);
                            R(18, observableInt2);
                            if (observableBoolean5 != null) {
                                z23 = observableBoolean5.b;
                            } else {
                                z23 = false;
                            }
                            if (observableInt2 != null) {
                                i14 = observableInt2.b;
                            } else {
                                i14 = 0;
                            }
                            j20 = j14 & 1835008;
                            if (j20 != 0) {
                                if (i14 >= 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (j20 != 0) {
                                    if (z7) {
                                        j14 |= 67108864;
                                    } else {
                                        j14 |= 33554432;
                                    }
                                }
                            } else {
                                z7 = false;
                            }
                            long j2112 = j14;
                            z19 = z23;
                            j15 = j2112;
                        } else {
                            z18 = z18;
                            j15 = j14;
                            i14 = 0;
                            z19 = false;
                            z7 = false;
                        }
                        j16 = j15;
                        if ((j15 & j7) == 0) {
                            z20 = false;
                        } else {
                            if (sVar3 != null) {
                                observableBoolean4 = sVar3.P;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(11, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z20 = observableBoolean4.b;
                            } else {
                                z20 = false;
                            }
                        }
                        j17 = j16 & 1577024;
                        z21 = z20;
                        if (j17 != 0) {
                            if (sVar3 != null) {
                                observableBoolean3 = sVar3.X1;
                            } else {
                                observableBoolean3 = null;
                            }
                            R(12, observableBoolean3);
                            if (observableBoolean3 != null) {
                                z22 = observableBoolean3.b;
                            } else {
                                z22 = false;
                            }
                            if (j17 != 0) {
                                if (z22) {
                                    j16 |= j6;
                                } else {
                                    j16 |= 8388608;
                                }
                            }
                            long j2113 = j16;
                            z8 = z22;
                            j18 = j2113;
                        } else {
                            j18 = j16;
                            z8 = false;
                        }
                        if ((j18 & j5) != 0) {
                            j19 = j18;
                            if (sVar3 != null) {
                                observableField = sVar3.h2;
                            } else {
                                observableField = null;
                            }
                            R(14, observableField);
                            if (observableField != null) {
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                            }
                            if ((j19 & 1638400) != 0) {
                                if (sVar3 != null) {
                                    observableInt = sVar3.p1;
                                } else {
                                    observableInt = null;
                                }
                                eVar3 = eVar2;
                                R(16, observableInt);
                                if (observableInt != null) {
                                }
                                if ((j19 & 1703936) != 0) {
                                    if (sVar3 != null) {
                                        observableBoolean2 = sVar3.i2;
                                    } else {
                                        observableBoolean2 = null;
                                    }
                                    i16 = i15;
                                    R(17, observableBoolean2);
                                    if (observableBoolean2 != null) {
                                        boolean z21118 = observableBoolean2.b;
                                        i6 = i14;
                                        dVar = dVarC;
                                        hVar = hVar2;
                                        pair2 = pair4;
                                        z9 = z19;
                                        i2 = i16;
                                        qVar2 = qVar3;
                                        i5 = i12;
                                        businessLine = businessLine2;
                                        fVar = fVar2;
                                        z6 = z17;
                                        z2 = z21;
                                        eVar = eVar3;
                                        z4 = z16;
                                        map2 = map3;
                                        pair = pair6;
                                        i4 = i13;
                                        map = map4;
                                        z = z21118;
                                        qVar = qVar4;
                                        uVar = uVar2;
                                        z3 = z18;
                                        i3 = i11;
                                        j3 = j19;
                                    }
                                } else {
                                    i16 = i15;
                                }
                                i6 = i14;
                                qVar = qVar4;
                                dVar = dVarC;
                                hVar = hVar2;
                                z3 = z18;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                j3 = j19;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = false;
                                uVar = uVar2;
                                i3 = i11;
                            } else {
                                eVar3 = eVar2;
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z21119 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z21119;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            j19 = j18;
                        }
                        eVar2 = null;
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z211110 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z211110;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z211111 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z211111;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        fVar2 = null;
                    }
                    if ((j14 & 1835520) != 0) {
                        if (sVar3 != null) {
                            observableBoolean5 = sVar3.U1;
                            observableInt2 = sVar3.T1;
                        } else {
                            observableInt2 = null;
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        R(18, observableInt2);
                        if (observableBoolean5 != null) {
                            z23 = observableBoolean5.b;
                        } else {
                            z23 = false;
                        }
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        j20 = j14 & 1835008;
                        if (j20 != 0) {
                            if (i14 >= 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (j20 != 0) {
                                if (z7) {
                                    j14 |= 67108864;
                                } else {
                                    j14 |= 33554432;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        long j2114 = j14;
                        z19 = z23;
                        j15 = j2114;
                    } else {
                        z18 = z18;
                        j15 = j14;
                        i14 = 0;
                        z19 = false;
                        z7 = false;
                    }
                    j16 = j15;
                    if ((j15 & j7) == 0) {
                        z20 = false;
                    } else {
                        if (sVar3 != null) {
                            observableBoolean4 = sVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z20 = observableBoolean4.b;
                        } else {
                            z20 = false;
                        }
                    }
                    j17 = j16 & 1577024;
                    z21 = z20;
                    if (j17 != 0) {
                        if (sVar3 != null) {
                            observableBoolean3 = sVar3.X1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        if (j17 != 0) {
                            if (z22) {
                                j16 |= j6;
                            } else {
                                j16 |= 8388608;
                            }
                        }
                        long j2115 = j16;
                        z8 = z22;
                        j18 = j2115;
                    } else {
                        j18 = j16;
                        z8 = false;
                    }
                    if ((j18 & j5) != 0) {
                        j19 = j18;
                        if (sVar3 != null) {
                            observableField = sVar3.h2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                        }
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z211112 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z211112;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z211113 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z211113;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        j19 = j18;
                    }
                    eVar2 = null;
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z211114 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z211114;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z211115 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z211115;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    pair6 = pair5;
                    observableBoolean = null;
                }
                j12 = j2 & 1572992;
                z5 = z25;
                if (j12 != 0) {
                    if (sVar3 != null) {
                        observableBoolean7 = sVar3.e1;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z24 = observableBoolean7.b;
                    } else {
                        z24 = false;
                    }
                    if (j12 != 0) {
                        if (z24) {
                            j2 |= 1077936128;
                        } else {
                            j2 |= 538968064;
                        }
                    }
                    long j2116 = j2;
                    z17 = z24;
                    j13 = j2116;
                } else {
                    j13 = j2;
                    z17 = false;
                }
                j14 = j13;
                if ((j13 & 1573120) != 0) {
                    if (sVar3 != null) {
                        observableBoolean6 = sVar3.x2;
                        fVar2 = sVar3.w2;
                    } else {
                        observableBoolean6 = null;
                        fVar2 = null;
                    }
                    R(8, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j14 & 1835520) != 0) {
                        if (sVar3 != null) {
                            observableBoolean5 = sVar3.U1;
                            observableInt2 = sVar3.T1;
                        } else {
                            observableInt2 = null;
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        R(18, observableInt2);
                        if (observableBoolean5 != null) {
                            z23 = observableBoolean5.b;
                        } else {
                            z23 = false;
                        }
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        j20 = j14 & 1835008;
                        if (j20 != 0) {
                            if (i14 >= 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (j20 != 0) {
                                if (z7) {
                                    j14 |= 67108864;
                                } else {
                                    j14 |= 33554432;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        long j2117 = j14;
                        z19 = z23;
                        j15 = j2117;
                    } else {
                        z18 = z18;
                        j15 = j14;
                        i14 = 0;
                        z19 = false;
                        z7 = false;
                    }
                    j16 = j15;
                    if ((j15 & j7) == 0) {
                        z20 = false;
                    } else {
                        if (sVar3 != null) {
                            observableBoolean4 = sVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z20 = observableBoolean4.b;
                        } else {
                            z20 = false;
                        }
                    }
                    j17 = j16 & 1577024;
                    z21 = z20;
                    if (j17 != 0) {
                        if (sVar3 != null) {
                            observableBoolean3 = sVar3.X1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        if (j17 != 0) {
                            if (z22) {
                                j16 |= j6;
                            } else {
                                j16 |= 8388608;
                            }
                        }
                        long j2118 = j16;
                        z8 = z22;
                        j18 = j2118;
                    } else {
                        j18 = j16;
                        z8 = false;
                    }
                    if ((j18 & j5) != 0) {
                        j19 = j18;
                        if (sVar3 != null) {
                            observableField = sVar3.h2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                        }
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z211116 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z211116;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z211117 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z211117;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        j19 = j18;
                    }
                    eVar2 = null;
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z211118 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z211118;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z211119 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z211119;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    fVar2 = null;
                }
                if ((j14 & 1835520) != 0) {
                    if (sVar3 != null) {
                        observableBoolean5 = sVar3.U1;
                        observableInt2 = sVar3.T1;
                    } else {
                        observableInt2 = null;
                        observableBoolean5 = null;
                    }
                    R(9, observableBoolean5);
                    R(18, observableInt2);
                    if (observableBoolean5 != null) {
                        z23 = observableBoolean5.b;
                    } else {
                        z23 = false;
                    }
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    j20 = j14 & 1835008;
                    if (j20 != 0) {
                        if (i14 >= 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (j20 != 0) {
                            if (z7) {
                                j14 |= 67108864;
                            } else {
                                j14 |= 33554432;
                            }
                        }
                    } else {
                        z7 = false;
                    }
                    long j2119 = j14;
                    z19 = z23;
                    j15 = j2119;
                } else {
                    z18 = z18;
                    j15 = j14;
                    i14 = 0;
                    z19 = false;
                    z7 = false;
                }
                j16 = j15;
                if ((j15 & j7) == 0) {
                    z20 = false;
                } else {
                    if (sVar3 != null) {
                        observableBoolean4 = sVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z20 = observableBoolean4.b;
                    } else {
                        z20 = false;
                    }
                }
                j17 = j16 & 1577024;
                z21 = z20;
                if (j17 != 0) {
                    if (sVar3 != null) {
                        observableBoolean3 = sVar3.X1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    if (j17 != 0) {
                        if (z22) {
                            j16 |= j6;
                        } else {
                            j16 |= 8388608;
                        }
                    }
                    long j21110 = j16;
                    z8 = z22;
                    j18 = j21110;
                } else {
                    j18 = j16;
                    z8 = false;
                }
                if ((j18 & j5) != 0) {
                    j19 = j18;
                    if (sVar3 != null) {
                        observableField = sVar3.h2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                    }
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2111110 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2111110;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z2111111 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z2111111;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    j19 = j18;
                }
                eVar2 = null;
                if ((j19 & 1638400) != 0) {
                    if (sVar3 != null) {
                        observableInt = sVar3.p1;
                    } else {
                        observableInt = null;
                    }
                    eVar3 = eVar2;
                    R(16, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z2111112 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z2111112;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    eVar3 = eVar2;
                }
                if ((j19 & 1703936) != 0) {
                    if (sVar3 != null) {
                        observableBoolean2 = sVar3.i2;
                    } else {
                        observableBoolean2 = null;
                    }
                    i16 = i15;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                        boolean z2111113 = observableBoolean2.b;
                        i6 = i14;
                        dVar = dVarC;
                        hVar = hVar2;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = z2111113;
                        qVar = qVar4;
                        uVar = uVar2;
                        z3 = z18;
                        i3 = i11;
                        j3 = j19;
                    }
                } else {
                    i16 = i15;
                }
                i6 = i14;
                qVar = qVar4;
                dVar = dVarC;
                hVar = hVar2;
                z3 = z18;
                pair2 = pair4;
                z9 = z19;
                i2 = i16;
                qVar2 = qVar3;
                i5 = i12;
                businessLine = businessLine2;
                fVar = fVar2;
                z6 = z17;
                z2 = z21;
                j3 = j19;
                eVar = eVar3;
                z4 = z16;
                map2 = map3;
                pair = pair6;
                i4 = i13;
                map = map4;
                z = false;
                uVar = uVar2;
                i3 = i11;
            } else {
                pair4 = pair3;
            }
            pair5 = null;
            if ((j2 & 1572928) != 0) {
                if (sVar3 != null) {
                    observableBoolean = sVar3.Y1;
                } else {
                    observableBoolean = null;
                }
                pair6 = pair5;
                R(6, observableBoolean);
                if (observableBoolean != null) {
                }
                j12 = j2 & 1572992;
                z5 = z25;
                if (j12 != 0) {
                    if (sVar3 != null) {
                        observableBoolean7 = sVar3.e1;
                    } else {
                        observableBoolean7 = null;
                    }
                    R(7, observableBoolean7);
                    if (observableBoolean7 != null) {
                        z24 = observableBoolean7.b;
                    } else {
                        z24 = false;
                    }
                    if (j12 != 0) {
                        if (z24) {
                            j2 |= 1077936128;
                        } else {
                            j2 |= 538968064;
                        }
                    }
                    long j21111 = j2;
                    z17 = z24;
                    j13 = j21111;
                } else {
                    j13 = j2;
                    z17 = false;
                }
                j14 = j13;
                if ((j13 & 1573120) != 0) {
                    if (sVar3 != null) {
                        observableBoolean6 = sVar3.x2;
                        fVar2 = sVar3.w2;
                    } else {
                        observableBoolean6 = null;
                        fVar2 = null;
                    }
                    R(8, observableBoolean6);
                    if (observableBoolean6 != null) {
                    }
                    if ((j14 & 1835520) != 0) {
                        if (sVar3 != null) {
                            observableBoolean5 = sVar3.U1;
                            observableInt2 = sVar3.T1;
                        } else {
                            observableInt2 = null;
                            observableBoolean5 = null;
                        }
                        R(9, observableBoolean5);
                        R(18, observableInt2);
                        if (observableBoolean5 != null) {
                            z23 = observableBoolean5.b;
                        } else {
                            z23 = false;
                        }
                        if (observableInt2 != null) {
                            i14 = observableInt2.b;
                        } else {
                            i14 = 0;
                        }
                        j20 = j14 & 1835008;
                        if (j20 != 0) {
                            if (i14 >= 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (j20 != 0) {
                                if (z7) {
                                    j14 |= 67108864;
                                } else {
                                    j14 |= 33554432;
                                }
                            }
                        } else {
                            z7 = false;
                        }
                        long j21112 = j14;
                        z19 = z23;
                        j15 = j21112;
                    } else {
                        z18 = z18;
                        j15 = j14;
                        i14 = 0;
                        z19 = false;
                        z7 = false;
                    }
                    j16 = j15;
                    if ((j15 & j7) == 0) {
                        z20 = false;
                    } else {
                        if (sVar3 != null) {
                            observableBoolean4 = sVar3.P;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(11, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z20 = observableBoolean4.b;
                        } else {
                            z20 = false;
                        }
                    }
                    j17 = j16 & 1577024;
                    z21 = z20;
                    if (j17 != 0) {
                        if (sVar3 != null) {
                            observableBoolean3 = sVar3.X1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            z22 = observableBoolean3.b;
                        } else {
                            z22 = false;
                        }
                        if (j17 != 0) {
                            if (z22) {
                                j16 |= j6;
                            } else {
                                j16 |= 8388608;
                            }
                        }
                        long j21113 = j16;
                        z8 = z22;
                        j18 = j21113;
                    } else {
                        j18 = j16;
                        z8 = false;
                    }
                    if ((j18 & j5) != 0) {
                        j19 = j18;
                        if (sVar3 != null) {
                            observableField = sVar3.h2;
                        } else {
                            observableField = null;
                        }
                        R(14, observableField);
                        if (observableField != null) {
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                        }
                        if ((j19 & 1638400) != 0) {
                            if (sVar3 != null) {
                                observableInt = sVar3.p1;
                            } else {
                                observableInt = null;
                            }
                            eVar3 = eVar2;
                            R(16, observableInt);
                            if (observableInt != null) {
                            }
                            if ((j19 & 1703936) != 0) {
                                if (sVar3 != null) {
                                    observableBoolean2 = sVar3.i2;
                                } else {
                                    observableBoolean2 = null;
                                }
                                i16 = i15;
                                R(17, observableBoolean2);
                                if (observableBoolean2 != null) {
                                    boolean z2111114 = observableBoolean2.b;
                                    i6 = i14;
                                    dVar = dVarC;
                                    hVar = hVar2;
                                    pair2 = pair4;
                                    z9 = z19;
                                    i2 = i16;
                                    qVar2 = qVar3;
                                    i5 = i12;
                                    businessLine = businessLine2;
                                    fVar = fVar2;
                                    z6 = z17;
                                    z2 = z21;
                                    eVar = eVar3;
                                    z4 = z16;
                                    map2 = map3;
                                    pair = pair6;
                                    i4 = i13;
                                    map = map4;
                                    z = z2111114;
                                    qVar = qVar4;
                                    uVar = uVar2;
                                    z3 = z18;
                                    i3 = i11;
                                    j3 = j19;
                                }
                            } else {
                                i16 = i15;
                            }
                            i6 = i14;
                            qVar = qVar4;
                            dVar = dVarC;
                            hVar = hVar2;
                            z3 = z18;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            j3 = j19;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = false;
                            uVar = uVar2;
                            i3 = i11;
                        } else {
                            eVar3 = eVar2;
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2111115 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2111115;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        j19 = j18;
                    }
                    eVar2 = null;
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2111116 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2111116;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z2111117 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z2111117;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    fVar2 = null;
                }
                if ((j14 & 1835520) != 0) {
                    if (sVar3 != null) {
                        observableBoolean5 = sVar3.U1;
                        observableInt2 = sVar3.T1;
                    } else {
                        observableInt2 = null;
                        observableBoolean5 = null;
                    }
                    R(9, observableBoolean5);
                    R(18, observableInt2);
                    if (observableBoolean5 != null) {
                        z23 = observableBoolean5.b;
                    } else {
                        z23 = false;
                    }
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    j20 = j14 & 1835008;
                    if (j20 != 0) {
                        if (i14 >= 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (j20 != 0) {
                            if (z7) {
                                j14 |= 67108864;
                            } else {
                                j14 |= 33554432;
                            }
                        }
                    } else {
                        z7 = false;
                    }
                    long j21114 = j14;
                    z19 = z23;
                    j15 = j21114;
                } else {
                    z18 = z18;
                    j15 = j14;
                    i14 = 0;
                    z19 = false;
                    z7 = false;
                }
                j16 = j15;
                if ((j15 & j7) == 0) {
                    z20 = false;
                } else {
                    if (sVar3 != null) {
                        observableBoolean4 = sVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z20 = observableBoolean4.b;
                    } else {
                        z20 = false;
                    }
                }
                j17 = j16 & 1577024;
                z21 = z20;
                if (j17 != 0) {
                    if (sVar3 != null) {
                        observableBoolean3 = sVar3.X1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    if (j17 != 0) {
                        if (z22) {
                            j16 |= j6;
                        } else {
                            j16 |= 8388608;
                        }
                    }
                    long j21115 = j16;
                    z8 = z22;
                    j18 = j21115;
                } else {
                    j18 = j16;
                    z8 = false;
                }
                if ((j18 & j5) != 0) {
                    j19 = j18;
                    if (sVar3 != null) {
                        observableField = sVar3.h2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                    }
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z2111118 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z2111118;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z2111119 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z2111119;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    j19 = j18;
                }
                eVar2 = null;
                if ((j19 & 1638400) != 0) {
                    if (sVar3 != null) {
                        observableInt = sVar3.p1;
                    } else {
                        observableInt = null;
                    }
                    eVar3 = eVar2;
                    R(16, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21111110 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21111110;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    eVar3 = eVar2;
                }
                if ((j19 & 1703936) != 0) {
                    if (sVar3 != null) {
                        observableBoolean2 = sVar3.i2;
                    } else {
                        observableBoolean2 = null;
                    }
                    i16 = i15;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                        boolean z21111111 = observableBoolean2.b;
                        i6 = i14;
                        dVar = dVarC;
                        hVar = hVar2;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = z21111111;
                        qVar = qVar4;
                        uVar = uVar2;
                        z3 = z18;
                        i3 = i11;
                        j3 = j19;
                    }
                } else {
                    i16 = i15;
                }
                i6 = i14;
                qVar = qVar4;
                dVar = dVarC;
                hVar = hVar2;
                z3 = z18;
                pair2 = pair4;
                z9 = z19;
                i2 = i16;
                qVar2 = qVar3;
                i5 = i12;
                businessLine = businessLine2;
                fVar = fVar2;
                z6 = z17;
                z2 = z21;
                j3 = j19;
                eVar = eVar3;
                z4 = z16;
                map2 = map3;
                pair = pair6;
                i4 = i13;
                map = map4;
                z = false;
                uVar = uVar2;
                i3 = i11;
            } else {
                pair6 = pair5;
                observableBoolean = null;
            }
            j12 = j2 & 1572992;
            z5 = z25;
            if (j12 != 0) {
                if (sVar3 != null) {
                    observableBoolean7 = sVar3.e1;
                } else {
                    observableBoolean7 = null;
                }
                R(7, observableBoolean7);
                if (observableBoolean7 != null) {
                    z24 = observableBoolean7.b;
                } else {
                    z24 = false;
                }
                if (j12 != 0) {
                    if (z24) {
                        j2 |= 1077936128;
                    } else {
                        j2 |= 538968064;
                    }
                }
                long j21116 = j2;
                z17 = z24;
                j13 = j21116;
            } else {
                j13 = j2;
                z17 = false;
            }
            j14 = j13;
            if ((j13 & 1573120) != 0) {
                if (sVar3 != null) {
                    observableBoolean6 = sVar3.x2;
                    fVar2 = sVar3.w2;
                } else {
                    observableBoolean6 = null;
                    fVar2 = null;
                }
                R(8, observableBoolean6);
                if (observableBoolean6 != null) {
                }
                if ((j14 & 1835520) != 0) {
                    if (sVar3 != null) {
                        observableBoolean5 = sVar3.U1;
                        observableInt2 = sVar3.T1;
                    } else {
                        observableInt2 = null;
                        observableBoolean5 = null;
                    }
                    R(9, observableBoolean5);
                    R(18, observableInt2);
                    if (observableBoolean5 != null) {
                        z23 = observableBoolean5.b;
                    } else {
                        z23 = false;
                    }
                    if (observableInt2 != null) {
                        i14 = observableInt2.b;
                    } else {
                        i14 = 0;
                    }
                    j20 = j14 & 1835008;
                    if (j20 != 0) {
                        if (i14 >= 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (j20 != 0) {
                            if (z7) {
                                j14 |= 67108864;
                            } else {
                                j14 |= 33554432;
                            }
                        }
                    } else {
                        z7 = false;
                    }
                    long j21117 = j14;
                    z19 = z23;
                    j15 = j21117;
                } else {
                    z18 = z18;
                    j15 = j14;
                    i14 = 0;
                    z19 = false;
                    z7 = false;
                }
                j16 = j15;
                if ((j15 & j7) == 0) {
                    z20 = false;
                } else {
                    if (sVar3 != null) {
                        observableBoolean4 = sVar3.P;
                    } else {
                        observableBoolean4 = null;
                    }
                    R(11, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z20 = observableBoolean4.b;
                    } else {
                        z20 = false;
                    }
                }
                j17 = j16 & 1577024;
                z21 = z20;
                if (j17 != 0) {
                    if (sVar3 != null) {
                        observableBoolean3 = sVar3.X1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z22 = observableBoolean3.b;
                    } else {
                        z22 = false;
                    }
                    if (j17 != 0) {
                        if (z22) {
                            j16 |= j6;
                        } else {
                            j16 |= 8388608;
                        }
                    }
                    long j21118 = j16;
                    z8 = z22;
                    j18 = j21118;
                } else {
                    j18 = j16;
                    z8 = false;
                }
                if ((j18 & j5) != 0) {
                    j19 = j18;
                    if (sVar3 != null) {
                        observableField = sVar3.h2;
                    } else {
                        observableField = null;
                    }
                    R(14, observableField);
                    if (observableField != null) {
                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                    }
                    if ((j19 & 1638400) != 0) {
                        if (sVar3 != null) {
                            observableInt = sVar3.p1;
                        } else {
                            observableInt = null;
                        }
                        eVar3 = eVar2;
                        R(16, observableInt);
                        if (observableInt != null) {
                        }
                        if ((j19 & 1703936) != 0) {
                            if (sVar3 != null) {
                                observableBoolean2 = sVar3.i2;
                            } else {
                                observableBoolean2 = null;
                            }
                            i16 = i15;
                            R(17, observableBoolean2);
                            if (observableBoolean2 != null) {
                                boolean z21111112 = observableBoolean2.b;
                                i6 = i14;
                                dVar = dVarC;
                                hVar = hVar2;
                                pair2 = pair4;
                                z9 = z19;
                                i2 = i16;
                                qVar2 = qVar3;
                                i5 = i12;
                                businessLine = businessLine2;
                                fVar = fVar2;
                                z6 = z17;
                                z2 = z21;
                                eVar = eVar3;
                                z4 = z16;
                                map2 = map3;
                                pair = pair6;
                                i4 = i13;
                                map = map4;
                                z = z21111112;
                                qVar = qVar4;
                                uVar = uVar2;
                                z3 = z18;
                                i3 = i11;
                                j3 = j19;
                            }
                        } else {
                            i16 = i15;
                        }
                        i6 = i14;
                        qVar = qVar4;
                        dVar = dVarC;
                        hVar = hVar2;
                        z3 = z18;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        j3 = j19;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = false;
                        uVar = uVar2;
                        i3 = i11;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21111113 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21111113;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    j19 = j18;
                }
                eVar2 = null;
                if ((j19 & 1638400) != 0) {
                    if (sVar3 != null) {
                        observableInt = sVar3.p1;
                    } else {
                        observableInt = null;
                    }
                    eVar3 = eVar2;
                    R(16, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21111114 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21111114;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    eVar3 = eVar2;
                }
                if ((j19 & 1703936) != 0) {
                    if (sVar3 != null) {
                        observableBoolean2 = sVar3.i2;
                    } else {
                        observableBoolean2 = null;
                    }
                    i16 = i15;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                        boolean z21111115 = observableBoolean2.b;
                        i6 = i14;
                        dVar = dVarC;
                        hVar = hVar2;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = z21111115;
                        qVar = qVar4;
                        uVar = uVar2;
                        z3 = z18;
                        i3 = i11;
                        j3 = j19;
                    }
                } else {
                    i16 = i15;
                }
                i6 = i14;
                qVar = qVar4;
                dVar = dVarC;
                hVar = hVar2;
                z3 = z18;
                pair2 = pair4;
                z9 = z19;
                i2 = i16;
                qVar2 = qVar3;
                i5 = i12;
                businessLine = businessLine2;
                fVar = fVar2;
                z6 = z17;
                z2 = z21;
                j3 = j19;
                eVar = eVar3;
                z4 = z16;
                map2 = map3;
                pair = pair6;
                i4 = i13;
                map = map4;
                z = false;
                uVar = uVar2;
                i3 = i11;
            } else {
                fVar2 = null;
            }
            if ((j14 & 1835520) != 0) {
                if (sVar3 != null) {
                    observableBoolean5 = sVar3.U1;
                    observableInt2 = sVar3.T1;
                } else {
                    observableInt2 = null;
                    observableBoolean5 = null;
                }
                R(9, observableBoolean5);
                R(18, observableInt2);
                if (observableBoolean5 != null) {
                    z23 = observableBoolean5.b;
                } else {
                    z23 = false;
                }
                if (observableInt2 != null) {
                    i14 = observableInt2.b;
                } else {
                    i14 = 0;
                }
                j20 = j14 & 1835008;
                if (j20 != 0) {
                    if (i14 >= 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (j20 != 0) {
                        if (z7) {
                            j14 |= 67108864;
                        } else {
                            j14 |= 33554432;
                        }
                    }
                } else {
                    z7 = false;
                }
                long j21119 = j14;
                z19 = z23;
                j15 = j21119;
            } else {
                z18 = z18;
                j15 = j14;
                i14 = 0;
                z19 = false;
                z7 = false;
            }
            j16 = j15;
            if ((j15 & j7) == 0) {
                z20 = false;
            } else {
                if (sVar3 != null) {
                    observableBoolean4 = sVar3.P;
                } else {
                    observableBoolean4 = null;
                }
                R(11, observableBoolean4);
                if (observableBoolean4 != null) {
                    z20 = observableBoolean4.b;
                } else {
                    z20 = false;
                }
            }
            j17 = j16 & 1577024;
            z21 = z20;
            if (j17 != 0) {
                if (sVar3 != null) {
                    observableBoolean3 = sVar3.X1;
                } else {
                    observableBoolean3 = null;
                }
                R(12, observableBoolean3);
                if (observableBoolean3 != null) {
                    z22 = observableBoolean3.b;
                } else {
                    z22 = false;
                }
                if (j17 != 0) {
                    if (z22) {
                        j16 |= j6;
                    } else {
                        j16 |= 8388608;
                    }
                }
                long j211110 = j16;
                z8 = z22;
                j18 = j211110;
            } else {
                j18 = j16;
                z8 = false;
            }
            if ((j18 & j5) != 0) {
                j19 = j18;
                if (sVar3 != null) {
                    observableField = sVar3.h2;
                } else {
                    observableField = null;
                }
                R(14, observableField);
                if (observableField != null) {
                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                }
                if ((j19 & 1638400) != 0) {
                    if (sVar3 != null) {
                        observableInt = sVar3.p1;
                    } else {
                        observableInt = null;
                    }
                    eVar3 = eVar2;
                    R(16, observableInt);
                    if (observableInt != null) {
                    }
                    if ((j19 & 1703936) != 0) {
                        if (sVar3 != null) {
                            observableBoolean2 = sVar3.i2;
                        } else {
                            observableBoolean2 = null;
                        }
                        i16 = i15;
                        R(17, observableBoolean2);
                        if (observableBoolean2 != null) {
                            boolean z21111116 = observableBoolean2.b;
                            i6 = i14;
                            dVar = dVarC;
                            hVar = hVar2;
                            pair2 = pair4;
                            z9 = z19;
                            i2 = i16;
                            qVar2 = qVar3;
                            i5 = i12;
                            businessLine = businessLine2;
                            fVar = fVar2;
                            z6 = z17;
                            z2 = z21;
                            eVar = eVar3;
                            z4 = z16;
                            map2 = map3;
                            pair = pair6;
                            i4 = i13;
                            map = map4;
                            z = z21111116;
                            qVar = qVar4;
                            uVar = uVar2;
                            z3 = z18;
                            i3 = i11;
                            j3 = j19;
                        }
                    } else {
                        i16 = i15;
                    }
                    i6 = i14;
                    qVar = qVar4;
                    dVar = dVarC;
                    hVar = hVar2;
                    z3 = z18;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    j3 = j19;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = false;
                    uVar = uVar2;
                    i3 = i11;
                } else {
                    eVar3 = eVar2;
                }
                if ((j19 & 1703936) != 0) {
                    if (sVar3 != null) {
                        observableBoolean2 = sVar3.i2;
                    } else {
                        observableBoolean2 = null;
                    }
                    i16 = i15;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                        boolean z21111117 = observableBoolean2.b;
                        i6 = i14;
                        dVar = dVarC;
                        hVar = hVar2;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = z21111117;
                        qVar = qVar4;
                        uVar = uVar2;
                        z3 = z18;
                        i3 = i11;
                        j3 = j19;
                    }
                } else {
                    i16 = i15;
                }
                i6 = i14;
                qVar = qVar4;
                dVar = dVarC;
                hVar = hVar2;
                z3 = z18;
                pair2 = pair4;
                z9 = z19;
                i2 = i16;
                qVar2 = qVar3;
                i5 = i12;
                businessLine = businessLine2;
                fVar = fVar2;
                z6 = z17;
                z2 = z21;
                j3 = j19;
                eVar = eVar3;
                z4 = z16;
                map2 = map3;
                pair = pair6;
                i4 = i13;
                map = map4;
                z = false;
                uVar = uVar2;
                i3 = i11;
            } else {
                j19 = j18;
            }
            eVar2 = null;
            if ((j19 & 1638400) != 0) {
                if (sVar3 != null) {
                    observableInt = sVar3.p1;
                } else {
                    observableInt = null;
                }
                eVar3 = eVar2;
                R(16, observableInt);
                if (observableInt != null) {
                }
                if ((j19 & 1703936) != 0) {
                    if (sVar3 != null) {
                        observableBoolean2 = sVar3.i2;
                    } else {
                        observableBoolean2 = null;
                    }
                    i16 = i15;
                    R(17, observableBoolean2);
                    if (observableBoolean2 != null) {
                        boolean z21111118 = observableBoolean2.b;
                        i6 = i14;
                        dVar = dVarC;
                        hVar = hVar2;
                        pair2 = pair4;
                        z9 = z19;
                        i2 = i16;
                        qVar2 = qVar3;
                        i5 = i12;
                        businessLine = businessLine2;
                        fVar = fVar2;
                        z6 = z17;
                        z2 = z21;
                        eVar = eVar3;
                        z4 = z16;
                        map2 = map3;
                        pair = pair6;
                        i4 = i13;
                        map = map4;
                        z = z21111118;
                        qVar = qVar4;
                        uVar = uVar2;
                        z3 = z18;
                        i3 = i11;
                        j3 = j19;
                    }
                } else {
                    i16 = i15;
                }
                i6 = i14;
                qVar = qVar4;
                dVar = dVarC;
                hVar = hVar2;
                z3 = z18;
                pair2 = pair4;
                z9 = z19;
                i2 = i16;
                qVar2 = qVar3;
                i5 = i12;
                businessLine = businessLine2;
                fVar = fVar2;
                z6 = z17;
                z2 = z21;
                j3 = j19;
                eVar = eVar3;
                z4 = z16;
                map2 = map3;
                pair = pair6;
                i4 = i13;
                map = map4;
                z = false;
                uVar = uVar2;
                i3 = i11;
            } else {
                eVar3 = eVar2;
            }
            if ((j19 & 1703936) != 0) {
                if (sVar3 != null) {
                    observableBoolean2 = sVar3.i2;
                } else {
                    observableBoolean2 = null;
                }
                i16 = i15;
                R(17, observableBoolean2);
                if (observableBoolean2 != null) {
                    boolean z21111119 = observableBoolean2.b;
                    i6 = i14;
                    dVar = dVarC;
                    hVar = hVar2;
                    pair2 = pair4;
                    z9 = z19;
                    i2 = i16;
                    qVar2 = qVar3;
                    i5 = i12;
                    businessLine = businessLine2;
                    fVar = fVar2;
                    z6 = z17;
                    z2 = z21;
                    eVar = eVar3;
                    z4 = z16;
                    map2 = map3;
                    pair = pair6;
                    i4 = i13;
                    map = map4;
                    z = z21111119;
                    qVar = qVar4;
                    uVar = uVar2;
                    z3 = z18;
                    i3 = i11;
                    j3 = j19;
                }
            } else {
                i16 = i15;
            }
            i6 = i14;
            qVar = qVar4;
            dVar = dVarC;
            hVar = hVar2;
            z3 = z18;
            pair2 = pair4;
            z9 = z19;
            i2 = i16;
            qVar2 = qVar3;
            i5 = i12;
            businessLine = businessLine2;
            fVar = fVar2;
            z6 = z17;
            z2 = z21;
            j3 = j19;
            eVar = eVar3;
            z4 = z16;
            map2 = map3;
            pair = pair6;
            i4 = i13;
            map = map4;
            z = false;
            uVar = uVar2;
            i3 = i11;
        } else {
            j3 = j2;
            j4 = 1638400;
            j5 = 1589248;
            j6 = 16777216;
            j7 = 1574912;
            qVar = null;
            dVar = null;
            eVar = null;
            pair = null;
            hVar = null;
            fVar = null;
            uVar = null;
            observableBoolean = null;
            qVar2 = null;
            map = null;
            map2 = null;
            businessLine = null;
            pair2 = null;
            i2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
            z8 = false;
            i6 = 0;
            z9 = false;
        }
        boolean zBooleanValue = ((j3 & 67108864) == 0 || sVar3 == null) ? false : ((Boolean) sVar3.Z.getF87262a()).booleanValue();
        if ((j3 & j6) != 0) {
            z10 = zBooleanValue;
            ObservableBoolean observableBoolean8 = sVar3 != null ? sVar3.Y1 : observableBoolean;
            i7 = i3;
            R(6, observableBoolean8);
            if (observableBoolean8 != null) {
                z11 = observableBoolean8.b;
            }
            if ((j3 & 1077936128) != 0) {
                if (sVar3 != null) {
                    filterUiType = sVar3.s;
                    if (filterUiType == null) {
                        Intrinsics.l("filterUiType");
                        throw null;
                    }
                } else {
                    filterUiType = null;
                }
                if ((j3 & FileUtils.ONE_GB) != 0) {
                    sVar = sVar3;
                    z15 = filterUiType == FilterUiType.Old;
                    if ((j3 & 4194304) != 0) {
                        z13 = z15;
                        if (filterUiType == FilterUiType.New) {
                            z12 = true;
                        }
                    } else {
                        z13 = z15;
                    }
                    z12 = false;
                } else {
                    sVar = sVar3;
                }
                if ((j3 & 4194304) != 0) {
                    z13 = z15;
                    if (filterUiType == FilterUiType.New) {
                        z12 = true;
                    }
                } else {
                    z13 = z15;
                }
                z12 = false;
            } else {
                sVar = sVar3;
                z12 = false;
                z13 = false;
            }
            if ((j3 & 1572992) != 0) {
                if (!z6) {
                    z12 = false;
                }
                if (!z6) {
                }
                j8 = j3 & 1577024;
                if (j8 != 0) {
                    if (z8) {
                        z14 = z11;
                    } else {
                        z14 = false;
                    }
                    if (j8 != 0) {
                        if (z14) {
                            j11 = 268435456;
                        } else {
                            j11 = 134217728;
                        }
                        j9 = j3 | j11;
                    } else {
                        j9 = j3;
                    }
                    if (z14) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    i8 = i10;
                } else {
                    j9 = j3;
                    i8 = 0;
                }
                j10 = j9 & 1835008;
                if (j10 != 0 || !z7) {
                    z10 = false;
                }
                if ((j9 & j5) != 0) {
                    this.w.Z(eVar);
                }
                if ((j9 & 1703936) != 0) {
                    com.facebook.appevents.c.z0(this.x, z);
                    com.facebook.appevents.c.z0(this.C, z);
                }
                if ((j9 & j4) != 0) {
                    float f2 = i2;
                    in.swiggy.android.network.interceptors.v.A(this.y.f10142e, f2);
                    in.swiggy.android.network.interceptors.v.A(this.z, f2);
                    in.swiggy.android.network.interceptors.v.A(this.D, f2);
                }
                if ((j9 & j7) != 0) {
                    com.facebook.appevents.c.z0(this.y.f10142e, z2);
                    this.y.Z(Boolean.valueOf(z2));
                }
                if ((j9 & 1572864) != 0) {
                    this.y.a0(dVar);
                    in.swiggy.android.commonapp.bindingadapters.c.o0(this.z, hVar);
                    in.swiggy.android.mvvm.bindingadapters.b.C0(this.z, uVar);
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map2, true, false, null, null, 0, 0, businessLine, false, null);
                    this.G.Z(Boolean.valueOf(z4));
                    this.H.Z(Boolean.valueOf(z4));
                    in.swiggy.android.mvvm.bindingadapters.b.K0(this.D, map, true, false, null, null, 0, 0, null, false, null);
                }
                if ((j9 & 1572872) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
                }
                if ((j9 & 1572896) != 0) {
                    in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.z, pair);
                }
                if ((j9 & 1573120) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.u(this.z, fVar, z3);
                }
                if ((j9 & 1581058) != 0) {
                    in.swiggy.android.foodcartcommons.services.c.R(this.z, i7, i5);
                }
                if ((j9 & 1572868) != 0) {
                    in.swiggy.android.commonapp.bindingadapters.c.l0(this.z, i4, false);
                }
                if ((j9 & 1572928) != 0) {
                    com.facebook.appevents.c.z0(this.A, z11);
                    com.facebook.appevents.c.z0(this.D, z11);
                }
                if (j10 != 0) {
                    this.G.a0(Boolean.valueOf(z10));
                    this.H.a0(Boolean.valueOf(z10));
                    sVar2 = sVar;
                    i9 = i6;
                    in.swiggy.android.widget.list.expandable.cta.di.a.K(this.D, sVar2, i9, true);
                } else {
                    sVar2 = sVar;
                    i9 = i6;
                }
                if ((j9 & 1572992) != 0) {
                    this.G.c0(Boolean.valueOf(z13));
                    this.H.c0(Boolean.valueOf(z12));
                }
                if ((j9 & 1577024) != 0) {
                    kotlin.jvm.internal.m.d(this.B, i8);
                }
                if ((j9 & 1572880) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.B(this.B, sVar2, pair2, true);
                }
                if ((j9 & 1572865) != 0) {
                    in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, qVar2);
                }
                if ((j9 & FileUtils.ONE_MB) != 0) {
                    com.facebook.appevents.c.n0(this.D, true);
                }
                if ((j9 & 1835520) != 0) {
                    in.swiggy.android.mxn.bindingadapters.w.y(this.D, i9, z9);
                }
                this.y.h();
                this.w.h();
                this.G.h();
                this.H.h();
            }
            z12 = false;
            z13 = false;
            j8 = j3 & 1577024;
            if (j8 != 0) {
                if (z8) {
                    z14 = z11;
                } else {
                    z14 = false;
                }
                if (j8 != 0) {
                    if (z14) {
                        j11 = 268435456;
                    } else {
                        j11 = 134217728;
                    }
                    j9 = j3 | j11;
                } else {
                    j9 = j3;
                }
                if (z14) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                i8 = i10;
            } else {
                j9 = j3;
                i8 = 0;
            }
            j10 = j9 & 1835008;
            if (j10 != 0) {
                z10 = false;
            } else {
                z10 = false;
            }
            if ((j9 & j5) != 0) {
                this.w.Z(eVar);
            }
            if ((j9 & 1703936) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
                com.facebook.appevents.c.z0(this.C, z);
            }
            if ((j9 & j4) != 0) {
                float f3 = i2;
                in.swiggy.android.network.interceptors.v.A(this.y.f10142e, f3);
                in.swiggy.android.network.interceptors.v.A(this.z, f3);
                in.swiggy.android.network.interceptors.v.A(this.D, f3);
            }
            if ((j9 & j7) != 0) {
                com.facebook.appevents.c.z0(this.y.f10142e, z2);
                this.y.Z(Boolean.valueOf(z2));
            }
            if ((j9 & 1572864) != 0) {
                this.y.a0(dVar);
                in.swiggy.android.commonapp.bindingadapters.c.o0(this.z, hVar);
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.z, uVar);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map2, true, false, null, null, 0, 0, businessLine, false, null);
                this.G.Z(Boolean.valueOf(z4));
                this.H.Z(Boolean.valueOf(z4));
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.D, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j9 & 1572872) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
            }
            if ((j9 & 1572896) != 0) {
                in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.z, pair);
            }
            if ((j9 & 1573120) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.z, fVar, z3);
            }
            if ((j9 & 1581058) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.z, i7, i5);
            }
            if ((j9 & 1572868) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.z, i4, false);
            }
            if ((j9 & 1572928) != 0) {
                com.facebook.appevents.c.z0(this.A, z11);
                com.facebook.appevents.c.z0(this.D, z11);
            }
            if (j10 != 0) {
                this.G.a0(Boolean.valueOf(z10));
                this.H.a0(Boolean.valueOf(z10));
                sVar2 = sVar;
                i9 = i6;
                in.swiggy.android.widget.list.expandable.cta.di.a.K(this.D, sVar2, i9, true);
            } else {
                sVar2 = sVar;
                i9 = i6;
            }
            if ((j9 & 1572992) != 0) {
                this.G.c0(Boolean.valueOf(z13));
                this.H.c0(Boolean.valueOf(z12));
            }
            if ((j9 & 1577024) != 0) {
                kotlin.jvm.internal.m.d(this.B, i8);
            }
            if ((j9 & 1572880) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.B(this.B, sVar2, pair2, true);
            }
            if ((j9 & 1572865) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, qVar2);
            }
            if ((j9 & FileUtils.ONE_MB) != 0) {
                com.facebook.appevents.c.n0(this.D, true);
            }
            if ((j9 & 1835520) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.y(this.D, i9, z9);
            }
            this.y.h();
            this.w.h();
            this.G.h();
            this.H.h();
        }
        i7 = i3;
        z10 = zBooleanValue;
        z11 = z5;
        if ((j3 & 1077936128) != 0) {
            if (sVar3 != null) {
                filterUiType = sVar3.s;
                if (filterUiType == null) {
                    Intrinsics.l("filterUiType");
                    throw null;
                }
            } else {
                filterUiType = null;
            }
            if ((j3 & FileUtils.ONE_GB) != 0) {
                sVar = sVar3;
                if (filterUiType == FilterUiType.Old) {
                }
                if ((j3 & 4194304) != 0) {
                    z13 = z15;
                    if (filterUiType == FilterUiType.New) {
                        z12 = true;
                    }
                } else {
                    z13 = z15;
                }
                z12 = false;
            } else {
                sVar = sVar3;
            }
            if ((j3 & 4194304) != 0) {
                z13 = z15;
                if (filterUiType == FilterUiType.New) {
                    z12 = true;
                }
            } else {
                z13 = z15;
            }
            z12 = false;
        } else {
            sVar = sVar3;
            z12 = false;
            z13 = false;
        }
        if ((j3 & 1572992) != 0) {
            if (!z6) {
                z12 = false;
            }
            if (!z6) {
            }
            j8 = j3 & 1577024;
            if (j8 != 0) {
                if (z8) {
                    z14 = z11;
                } else {
                    z14 = false;
                }
                if (j8 != 0) {
                    if (z14) {
                        j11 = 268435456;
                    } else {
                        j11 = 134217728;
                    }
                    j9 = j3 | j11;
                } else {
                    j9 = j3;
                }
                if (z14) {
                    i10 = 0;
                } else {
                    i10 = 8;
                }
                i8 = i10;
            } else {
                j9 = j3;
                i8 = 0;
            }
            j10 = j9 & 1835008;
            if (j10 != 0) {
                z10 = false;
            } else {
                z10 = false;
            }
            if ((j9 & j5) != 0) {
                this.w.Z(eVar);
            }
            if ((j9 & 1703936) != 0) {
                com.facebook.appevents.c.z0(this.x, z);
                com.facebook.appevents.c.z0(this.C, z);
            }
            if ((j9 & j4) != 0) {
                float f4 = i2;
                in.swiggy.android.network.interceptors.v.A(this.y.f10142e, f4);
                in.swiggy.android.network.interceptors.v.A(this.z, f4);
                in.swiggy.android.network.interceptors.v.A(this.D, f4);
            }
            if ((j9 & j7) != 0) {
                com.facebook.appevents.c.z0(this.y.f10142e, z2);
                this.y.Z(Boolean.valueOf(z2));
            }
            if ((j9 & 1572864) != 0) {
                this.y.a0(dVar);
                in.swiggy.android.commonapp.bindingadapters.c.o0(this.z, hVar);
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.z, uVar);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map2, true, false, null, null, 0, 0, businessLine, false, null);
                this.G.Z(Boolean.valueOf(z4));
                this.H.Z(Boolean.valueOf(z4));
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.D, map, true, false, null, null, 0, 0, null, false, null);
            }
            if ((j9 & 1572872) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
            }
            if ((j9 & 1572896) != 0) {
                in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.z, pair);
            }
            if ((j9 & 1573120) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.z, fVar, z3);
            }
            if ((j9 & 1581058) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.z, i7, i5);
            }
            if ((j9 & 1572868) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.z, i4, false);
            }
            if ((j9 & 1572928) != 0) {
                com.facebook.appevents.c.z0(this.A, z11);
                com.facebook.appevents.c.z0(this.D, z11);
            }
            if (j10 != 0) {
                this.G.a0(Boolean.valueOf(z10));
                this.H.a0(Boolean.valueOf(z10));
                sVar2 = sVar;
                i9 = i6;
                in.swiggy.android.widget.list.expandable.cta.di.a.K(this.D, sVar2, i9, true);
            } else {
                sVar2 = sVar;
                i9 = i6;
            }
            if ((j9 & 1572992) != 0) {
                this.G.c0(Boolean.valueOf(z13));
                this.H.c0(Boolean.valueOf(z12));
            }
            if ((j9 & 1577024) != 0) {
                kotlin.jvm.internal.m.d(this.B, i8);
            }
            if ((j9 & 1572880) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.B(this.B, sVar2, pair2, true);
            }
            if ((j9 & 1572865) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, qVar2);
            }
            if ((j9 & FileUtils.ONE_MB) != 0) {
                com.facebook.appevents.c.n0(this.D, true);
            }
            if ((j9 & 1835520) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.y(this.D, i9, z9);
            }
            this.y.h();
            this.w.h();
            this.G.h();
            this.H.h();
        }
        z12 = false;
        z13 = false;
        j8 = j3 & 1577024;
        if (j8 != 0) {
            if (z8) {
                z14 = z11;
            } else {
                z14 = false;
            }
            if (j8 != 0) {
                if (z14) {
                    j11 = 268435456;
                } else {
                    j11 = 134217728;
                }
                j9 = j3 | j11;
            } else {
                j9 = j3;
            }
            if (z14) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            i8 = i10;
        } else {
            j9 = j3;
            i8 = 0;
        }
        j10 = j9 & 1835008;
        if (j10 != 0) {
            z10 = false;
        } else {
            z10 = false;
        }
        if ((j9 & j5) != 0) {
            this.w.Z(eVar);
        }
        if ((j9 & 1703936) != 0) {
            com.facebook.appevents.c.z0(this.x, z);
            com.facebook.appevents.c.z0(this.C, z);
        }
        if ((j9 & j4) != 0) {
            float f5 = i2;
            in.swiggy.android.network.interceptors.v.A(this.y.f10142e, f5);
            in.swiggy.android.network.interceptors.v.A(this.z, f5);
            in.swiggy.android.network.interceptors.v.A(this.D, f5);
        }
        if ((j9 & j7) != 0) {
            com.facebook.appevents.c.z0(this.y.f10142e, z2);
            this.y.Z(Boolean.valueOf(z2));
        }
        if ((j9 & 1572864) != 0) {
            this.y.a0(dVar);
            in.swiggy.android.commonapp.bindingadapters.c.o0(this.z, hVar);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.z, uVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map2, true, false, null, null, 0, 0, businessLine, false, null);
            this.G.Z(Boolean.valueOf(z4));
            this.H.Z(Boolean.valueOf(z4));
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.D, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j9 & 1572872) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
        if ((j9 & 1572896) != 0) {
            in.swiggy.android.instamart_widgets_kit.bindingadapters.f.b(this.z, pair);
        }
        if ((j9 & 1573120) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.z, fVar, z3);
        }
        if ((j9 & 1581058) != 0) {
            in.swiggy.android.foodcartcommons.services.c.R(this.z, i7, i5);
        }
        if ((j9 & 1572868) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.z, i4, false);
        }
        if ((j9 & 1572928) != 0) {
            com.facebook.appevents.c.z0(this.A, z11);
            com.facebook.appevents.c.z0(this.D, z11);
        }
        if (j10 != 0) {
            this.G.a0(Boolean.valueOf(z10));
            this.H.a0(Boolean.valueOf(z10));
            sVar2 = sVar;
            i9 = i6;
            in.swiggy.android.widget.list.expandable.cta.di.a.K(this.D, sVar2, i9, true);
        } else {
            sVar2 = sVar;
            i9 = i6;
        }
        if ((j9 & 1572992) != 0) {
            this.G.c0(Boolean.valueOf(z13));
            this.H.c0(Boolean.valueOf(z12));
        }
        if ((j9 & 1577024) != 0) {
            kotlin.jvm.internal.m.d(this.B, i8);
        }
        if ((j9 & 1572880) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.B(this.B, sVar2, pair2, true);
        }
        if ((j9 & 1572865) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.D, qVar2);
        }
        if ((j9 & FileUtils.ONE_MB) != 0) {
            com.facebook.appevents.c.n0(this.D, true);
        }
        if ((j9 & 1835520) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.y(this.D, i9, z9);
        }
        this.y.h();
        this.w.h();
        this.G.h();
        this.H.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.y.p() || this.w.p() || this.G.p() || this.H.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = FileUtils.ONE_MB;
        }
        this.y.t();
        this.w.t();
        this.G.t();
        this.H.t();
        C();
    }
}
