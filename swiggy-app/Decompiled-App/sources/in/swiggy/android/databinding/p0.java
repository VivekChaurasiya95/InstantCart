package in.swiggy.android.databinding;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.commonapp.databinding.d5;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z J;
    public static final SparseIntArray K;
    public final j0 A;
    public final View B;
    public final in.swiggy.android.food.databinding.p C;
    public final d5 D;
    public final LinearLayout E;
    public final in.swiggy.android.splash_revamped.databinding.f F;
    public in.swiggy.android.discovery.pageviewmodels.c0 G;
    public final FrameLayout H;
    public long I;
    public final View w;
    public final FrameLayout x;
    public final LinearLayout y;
    public final AppBarLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(13);
        J = zVar;
        zVar.Q(0, new String[]{"home_shimmer_discovery_without_address_bar_and_search"}, new int[]{10}, new int[]{in.swiggy.android.splash_revamped.d.home_shimmer_discovery_without_address_bar_and_search});
        zVar.Q(2, new String[]{"item_address_selector"}, new int[]{7}, new int[]{in.swiggy.android.food.e.item_address_selector});
        zVar.Q(3, new String[]{"layout_search_bar_item"}, new int[]{8}, new int[]{in.swiggy.android.commonapp.i.layout_search_bar_item});
        zVar.Q(4, new String[]{"fragment_listing_container"}, new int[]{9}, new int[]{in.swiggy.android.t.fragment_listing_container});
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.home_disc_collapsing_toolbar, 11);
        sparseIntArray.put(in.swiggy.android.s.address_tool_tip_anchor, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(androidx.databinding.g gVar, View view) {
        super(20, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, J, K);
        View view2 = (View) objArrX[12];
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        AppBarLayout appBarLayout = (AppBarLayout) objArrX[1];
        j0 j0Var = (j0) objArrX[9];
        View view3 = (View) objArrX[6];
        in.swiggy.android.food.databinding.p pVar = (in.swiggy.android.food.databinding.p) objArrX[7];
        d5 d5Var = (d5) objArrX[8];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[3];
        in.swiggy.android.splash_revamped.databinding.f fVar = (in.swiggy.android.splash_revamped.databinding.f) objArrX[10];
        this.w = view2;
        this.x = frameLayout;
        this.y = linearLayout;
        this.z = appBarLayout;
        this.A = j0Var;
        this.B = view3;
        this.C = pVar;
        this.D = d5Var;
        this.E = linearLayout2;
        this.F = fVar;
        this.I = -1L;
        frameLayout.setTag(null);
        linearLayout.setTag(null);
        appBarLayout.setTag(null);
        if (j0Var != null) {
            j0Var.f10148k = this;
        }
        view3.setTag(null);
        if (pVar != null) {
            pVar.f10148k = this;
        }
        if (d5Var != null) {
            d5Var.f10148k = this;
        }
        linearLayout2.setTag(null);
        ((CoordinatorLayout) objArrX[0]).setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        this.H = frameLayout2;
        frameLayout2.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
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
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 524288;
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
        this.C.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
        this.F.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.G = (in.swiggy.android.discovery.pageviewmodels.c0) obj;
        synchronized (this) {
            this.I |= FileUtils.ONE_MB;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0168  */
    /* JADX WARN: Code duplicated, block: B:103:0x0171  */
    /* JADX WARN: Code duplicated, block: B:104:0x0174  */
    /* JADX WARN: Code duplicated, block: B:106:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x017a  */
    /* JADX WARN: Code duplicated, block: B:108:0x017f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0182  */
    /* JADX WARN: Code duplicated, block: B:112:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x018c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0191  */
    /* JADX WARN: Code duplicated, block: B:116:0x0195  */
    /* JADX WARN: Code duplicated, block: B:117:0x0198  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:152:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0202  */
    /* JADX WARN: Code duplicated, block: B:154:0x0207  */
    /* JADX WARN: Code duplicated, block: B:157:0x020d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0212  */
    /* JADX WARN: Code duplicated, block: B:162:0x021c  */
    /* JADX WARN: Code duplicated, block: B:163:0x021f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x0225  */
    /* JADX WARN: Code duplicated, block: B:168:0x023b  */
    /* JADX WARN: Code duplicated, block: B:169:0x023e  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:203:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:206:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:207:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:209:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:210:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:212:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:213:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:217:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0307  */
    /* JADX WARN: Code duplicated, block: B:219:0x030c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0314  */
    /* JADX WARN: Code duplicated, block: B:224:0x0318  */
    /* JADX WARN: Code duplicated, block: B:226:0x031d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0327  */
    /* JADX WARN: Code duplicated, block: B:230:0x032a  */
    /* JADX WARN: Code duplicated, block: B:234:0x0336 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x0338  */
    /* JADX WARN: Code duplicated, block: B:236:0x033b  */
    /* JADX WARN: Code duplicated, block: B:239:0x0344  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:240:0x0347  */
    /* JADX WARN: Code duplicated, block: B:241:0x034a  */
    /* JADX WARN: Code duplicated, block: B:244:0x0357 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:245:0x0359  */
    /* JADX WARN: Code duplicated, block: B:247:0x035e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0366 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x0368  */
    /* JADX WARN: Code duplicated, block: B:252:0x036a  */
    /* JADX WARN: Code duplicated, block: B:255:0x0372 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:257:0x0375  */
    /* JADX WARN: Code duplicated, block: B:259:0x037c  */
    /* JADX WARN: Code duplicated, block: B:262:0x0386 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0392  */
    /* JADX WARN: Code duplicated, block: B:267:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:270:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:273:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:276:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:278:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:283:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:286:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:288:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:28:0x0081  */
    /* JADX WARN: Code duplicated, block: B:291:0x0400  */
    /* JADX WARN: Code duplicated, block: B:293:0x0416  */
    /* JADX WARN: Code duplicated, block: B:295:0x041d  */
    /* JADX WARN: Code duplicated, block: B:298:0x042f  */
    /* JADX WARN: Code duplicated, block: B:300:0x0439  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0106  */
    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0114  */
    /* JADX WARN: Code duplicated, block: B:79:0x0120  */
    /* JADX WARN: Code duplicated, block: B:81:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0139  */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0148  */
    /* JADX WARN: Code duplicated, block: B:93:0x014f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0165  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        int i4;
        int i5;
        in.swiggy.android.discovery.viewmodels.i iVar;
        in.swiggy.android.discovery.pageviewmodels.u uVar;
        in.swiggy.android.discovery.viewmodels.n nVar;
        float f2;
        in.swiggy.android.clusterwidget.masthead.i iVar2;
        boolean zG;
        boolean z7;
        int i6;
        int i7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i8;
        long j9;
        int i9;
        long j10;
        long j11;
        boolean z12;
        long j12;
        boolean z13;
        AppBarLayout appBarLayout;
        in.swiggy.android.clusterwidget.masthead.i iVarR4;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableField observableField;
        String str;
        int length;
        boolean z14;
        in.swiggy.android.discovery.viewmodels.i iVarE4;
        in.swiggy.android.discovery.pageviewmodels.u uVar2;
        long j13;
        boolean z15;
        int iF;
        int i10;
        long j14;
        int iF2;
        in.swiggy.android.discovery.viewmodels.n nVarF4;
        long j15;
        boolean z16;
        int i11;
        long j16;
        boolean z17;
        boolean z18;
        long j17;
        in.swiggy.android.clusterwidget.masthead.i iVarR5;
        ObservableBoolean observableBoolean2;
        boolean z19;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        long j18;
        boolean z20;
        long j19;
        in.swiggy.android.clusterwidget.usecase.a aVarD4;
        ObservableInt observableInt2;
        ObservableBoolean observableBoolean5;
        ObservableField observableField2;
        Integer num;
        ObservableField observableField3;
        Integer num2;
        boolean z21;
        int i12;
        long j20;
        ObservableInt observableInt3;
        ObservableField observableField4;
        Integer num3;
        ObservableBoolean observableBoolean6;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.c0 c0Var = this.G;
        long j21 = 4193742 & j2;
        boolean z22 = false;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j21 != 0) {
            if ((j2 & 3145732) != 0) {
                ObservableBoolean observableBoolean7 = c0Var != null ? c0Var.V2 : null;
                j3 = 16777216;
                R(2, observableBoolean7);
                if (observableBoolean7 != null) {
                    z14 = observableBoolean7.b;
                }
                if ((j2 & 3145728) != 0 || c0Var == null) {
                    iVarE4 = null;
                    uVar2 = null;
                } else {
                    iVarE4 = c0Var.e4();
                    uVar2 = c0Var.s4;
                }
                j13 = j2 & 3153928;
                j4 = 33554432;
                if (j13 != 0) {
                    if (c0Var != null) {
                        observableBoolean6 = c0Var.l4;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(3, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z15 = observableBoolean6.b;
                    } else {
                        z15 = false;
                    }
                    if (j13 != 0) {
                        if (z15) {
                            j2 |= 2147483648L;
                        } else {
                            j2 |= FileUtils.ONE_GB;
                        }
                    }
                } else {
                    z15 = false;
                }
                if ((j2 & 3145856) != 0) {
                    if (c0Var != null) {
                        observableField4 = c0Var.V3;
                    } else {
                        observableField4 = null;
                    }
                    j5 = 3428352;
                    R(7, observableField4);
                    if (observableField4 != null) {
                        num3 = (Integer) observableField4.e();
                    } else {
                        num3 = null;
                    }
                    iF = androidx.databinding.z.F(num3);
                } else {
                    j5 = 3428352;
                    iF = 0;
                }
                if ((j2 & 3145984) == 0) {
                    i10 = 0;
                } else {
                    if (c0Var != null) {
                        observableInt3 = c0Var.Z2;
                    } else {
                        observableInt3 = null;
                    }
                    R(8, observableInt3);
                    if (observableInt3 != null) {
                        i10 = observableInt3.b;
                    } else {
                        i10 = 0;
                    }
                }
                j14 = j2 & 3146752;
                j6 = 3276800;
                if (j14 != 0) {
                    if (c0Var != null) {
                        observableField3 = c0Var.X3;
                    } else {
                        observableField3 = null;
                    }
                    R(10, observableField3);
                    if (observableField3 != null) {
                        num2 = (Integer) observableField3.e();
                    } else {
                        num2 = null;
                    }
                    if (androidx.databinding.z.F(num2) == 0) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    if (j14 != 0) {
                        if (z21) {
                            j20 = 8388608;
                        } else {
                            j20 = 4194304;
                        }
                        j2 |= j20;
                    }
                    Resources resources = this.x.getResources();
                    if (z21) {
                        i12 = in.swiggy.android.q.dimen_56dp;
                    } else {
                        i12 = in.swiggy.android.q.dimen_0dp;
                    }
                    dimension = resources.getDimension(i12);
                }
                if ((j2 & 3145792) != 0) {
                    if (c0Var != null) {
                        nVarF4 = c0Var.f4();
                    } else {
                        nVarF4 = null;
                    }
                    if (nVarF4 != null) {
                        observableField2 = nVarF4.I;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    iF2 = androidx.databinding.z.F(num);
                } else {
                    iF2 = 0;
                    nVarF4 = null;
                }
                j15 = j2 & 3672064;
                j7 = 536870912;
                if (j15 != 0) {
                    if (c0Var != null) {
                        observableBoolean5 = c0Var.R2;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(11, observableBoolean5);
                    if (observableBoolean5 != null) {
                        z16 = observableBoolean5.b;
                    } else {
                        z16 = false;
                    }
                    if (j15 != 0) {
                        if (z16) {
                            j2 |= 134217728;
                        } else {
                            j2 |= 67108864;
                        }
                    }
                } else {
                    z16 = false;
                }
                if ((j2 & 3178496) == 0) {
                    i11 = 0;
                } else {
                    if (c0Var != null) {
                        aVarD4 = c0Var.d4();
                    } else {
                        aVarD4 = null;
                    }
                    if (aVarD4 != null) {
                        observableInt2 = aVarD4.f31292c;
                    } else {
                        observableInt2 = null;
                    }
                    R(15, observableInt2);
                    if (observableInt2 != null) {
                        i11 = observableInt2.b;
                    } else {
                        i11 = 0;
                    }
                }
                j16 = j2 & 3211266;
                if (j16 != 0) {
                    if (c0Var != null) {
                        observableBoolean4 = c0Var.W2;
                    } else {
                        observableBoolean4 = null;
                    }
                    j18 = j2;
                    R(16, observableBoolean4);
                    if (observableBoolean4 != null) {
                        z20 = observableBoolean4.b;
                    } else {
                        z20 = false;
                    }
                    if (j16 != 0) {
                        if (z20) {
                            j19 = j18 | 536870912;
                        } else {
                            j19 = j18 | 268435456;
                        }
                        z17 = z20;
                        j2 = j19;
                    } else {
                        z17 = z20;
                        j2 = j18;
                    }
                } else {
                    z17 = false;
                }
                if ((j2 & 3276800) != 0) {
                    if (c0Var != null) {
                        observableBoolean3 = c0Var.T2;
                    } else {
                        observableBoolean3 = null;
                    }
                    j8 = j2;
                    R(17, observableBoolean3);
                    if (observableBoolean3 != null) {
                        z18 = observableBoolean3.b;
                    }
                    j17 = j8 & j5;
                    if (j17 != 0) {
                        if (c0Var != null) {
                            iVarR5 = c0Var.r4();
                        } else {
                            iVarR5 = null;
                        }
                        boolean z23 = z18;
                        if (iVarR5 != null) {
                            observableBoolean2 = iVarR5.w;
                        } else {
                            observableBoolean2 = null;
                        }
                        R(14, observableBoolean2);
                        if (observableBoolean2 != null) {
                            z19 = observableBoolean2.b;
                        } else {
                            z19 = false;
                        }
                        if (j17 != 0) {
                            if (z19) {
                                j8 |= 33554432;
                            } else {
                                j8 |= j3;
                            }
                        }
                        boolean z24 = z17;
                        z = z19;
                        i2 = i11;
                        nVar = nVarF4;
                        i3 = iF;
                        uVar = uVar2;
                        z5 = z14;
                        z3 = z24;
                        f2 = dimension;
                        iVar2 = iVarR5;
                        i5 = iF2;
                        i4 = i10;
                        z6 = z15;
                        iVar = iVarE4;
                        z4 = z16;
                        z2 = z23;
                    } else {
                        boolean z25 = z18;
                        i5 = iF2;
                        i2 = i11;
                        f2 = dimension;
                        i4 = i10;
                        nVar = nVarF4;
                        iVar2 = null;
                        z6 = z15;
                        i3 = iF;
                        iVar = iVarE4;
                        uVar = uVar2;
                        z4 = z16;
                        z5 = z14;
                        z2 = z25;
                        z3 = z17;
                        z = false;
                    }
                } else {
                    j8 = j2;
                }
                z18 = false;
                j17 = j8 & j5;
                if (j17 != 0) {
                    if (c0Var != null) {
                        iVarR5 = c0Var.r4();
                    } else {
                        iVarR5 = null;
                    }
                    boolean z26 = z18;
                    if (iVarR5 != null) {
                        observableBoolean2 = iVarR5.w;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z19 = observableBoolean2.b;
                    } else {
                        z19 = false;
                    }
                    if (j17 != 0) {
                        if (z19) {
                            j8 |= 33554432;
                        } else {
                            j8 |= j3;
                        }
                    }
                    boolean z27 = z17;
                    z = z19;
                    i2 = i11;
                    nVar = nVarF4;
                    i3 = iF;
                    uVar = uVar2;
                    z5 = z14;
                    z3 = z27;
                    f2 = dimension;
                    iVar2 = iVarR5;
                    i5 = iF2;
                    i4 = i10;
                    z6 = z15;
                    iVar = iVarE4;
                    z4 = z16;
                    z2 = z26;
                } else {
                    boolean z28 = z18;
                    i5 = iF2;
                    i2 = i11;
                    f2 = dimension;
                    i4 = i10;
                    nVar = nVarF4;
                    iVar2 = null;
                    z6 = z15;
                    i3 = iF;
                    iVar = iVarE4;
                    uVar = uVar2;
                    z4 = z16;
                    z5 = z14;
                    z2 = z28;
                    z3 = z17;
                    z = false;
                }
            } else {
                j3 = 16777216;
            }
            z14 = false;
            if ((j2 & 3145728) != 0) {
                iVarE4 = null;
                uVar2 = null;
            } else {
                iVarE4 = null;
                uVar2 = null;
            }
            j13 = j2 & 3153928;
            j4 = 33554432;
            if (j13 != 0) {
                if (c0Var != null) {
                    observableBoolean6 = c0Var.l4;
                } else {
                    observableBoolean6 = null;
                }
                R(3, observableBoolean6);
                if (observableBoolean6 != null) {
                    z15 = observableBoolean6.b;
                } else {
                    z15 = false;
                }
                if (j13 != 0) {
                    if (z15) {
                        j2 |= 2147483648L;
                    } else {
                        j2 |= FileUtils.ONE_GB;
                    }
                }
            } else {
                z15 = false;
            }
            if ((j2 & 3145856) != 0) {
                if (c0Var != null) {
                    observableField4 = c0Var.V3;
                } else {
                    observableField4 = null;
                }
                j5 = 3428352;
                R(7, observableField4);
                if (observableField4 != null) {
                    num3 = (Integer) observableField4.e();
                } else {
                    num3 = null;
                }
                iF = androidx.databinding.z.F(num3);
            } else {
                j5 = 3428352;
                iF = 0;
            }
            if ((j2 & 3145984) == 0) {
                i10 = 0;
            } else {
                if (c0Var != null) {
                    observableInt3 = c0Var.Z2;
                } else {
                    observableInt3 = null;
                }
                R(8, observableInt3);
                if (observableInt3 != null) {
                    i10 = observableInt3.b;
                } else {
                    i10 = 0;
                }
            }
            j14 = j2 & 3146752;
            j6 = 3276800;
            if (j14 != 0) {
                if (c0Var != null) {
                    observableField3 = c0Var.X3;
                } else {
                    observableField3 = null;
                }
                R(10, observableField3);
                if (observableField3 != null) {
                    num2 = (Integer) observableField3.e();
                } else {
                    num2 = null;
                }
                if (androidx.databinding.z.F(num2) == 0) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                if (j14 != 0) {
                    if (z21) {
                        j20 = 8388608;
                    } else {
                        j20 = 4194304;
                    }
                    j2 |= j20;
                }
                Resources resources2 = this.x.getResources();
                if (z21) {
                    i12 = in.swiggy.android.q.dimen_56dp;
                } else {
                    i12 = in.swiggy.android.q.dimen_0dp;
                }
                dimension = resources2.getDimension(i12);
            }
            if ((j2 & 3145792) != 0) {
                if (c0Var != null) {
                    nVarF4 = c0Var.f4();
                } else {
                    nVarF4 = null;
                }
                if (nVarF4 != null) {
                    observableField2 = nVarF4.I;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    num = (Integer) observableField2.e();
                } else {
                    num = null;
                }
                iF2 = androidx.databinding.z.F(num);
            } else {
                iF2 = 0;
                nVarF4 = null;
            }
            j15 = j2 & 3672064;
            j7 = 536870912;
            if (j15 != 0) {
                if (c0Var != null) {
                    observableBoolean5 = c0Var.R2;
                } else {
                    observableBoolean5 = null;
                }
                R(11, observableBoolean5);
                if (observableBoolean5 != null) {
                    z16 = observableBoolean5.b;
                } else {
                    z16 = false;
                }
                if (j15 != 0) {
                    if (z16) {
                        j2 |= 134217728;
                    } else {
                        j2 |= 67108864;
                    }
                }
            } else {
                z16 = false;
            }
            if ((j2 & 3178496) == 0) {
                i11 = 0;
            } else {
                if (c0Var != null) {
                    aVarD4 = c0Var.d4();
                } else {
                    aVarD4 = null;
                }
                if (aVarD4 != null) {
                    observableInt2 = aVarD4.f31292c;
                } else {
                    observableInt2 = null;
                }
                R(15, observableInt2);
                if (observableInt2 != null) {
                    i11 = observableInt2.b;
                } else {
                    i11 = 0;
                }
            }
            j16 = j2 & 3211266;
            if (j16 != 0) {
                if (c0Var != null) {
                    observableBoolean4 = c0Var.W2;
                } else {
                    observableBoolean4 = null;
                }
                j18 = j2;
                R(16, observableBoolean4);
                if (observableBoolean4 != null) {
                    z20 = observableBoolean4.b;
                } else {
                    z20 = false;
                }
                if (j16 != 0) {
                    if (z20) {
                        j19 = j18 | 536870912;
                    } else {
                        j19 = j18 | 268435456;
                    }
                    z17 = z20;
                    j2 = j19;
                } else {
                    z17 = z20;
                    j2 = j18;
                }
            } else {
                z17 = false;
            }
            if ((j2 & 3276800) != 0) {
                if (c0Var != null) {
                    observableBoolean3 = c0Var.T2;
                } else {
                    observableBoolean3 = null;
                }
                j8 = j2;
                R(17, observableBoolean3);
                if (observableBoolean3 != null) {
                    z18 = observableBoolean3.b;
                }
                j17 = j8 & j5;
                if (j17 != 0) {
                    if (c0Var != null) {
                        iVarR5 = c0Var.r4();
                    } else {
                        iVarR5 = null;
                    }
                    boolean z29 = z18;
                    if (iVarR5 != null) {
                        observableBoolean2 = iVarR5.w;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(14, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z19 = observableBoolean2.b;
                    } else {
                        z19 = false;
                    }
                    if (j17 != 0) {
                        if (z19) {
                            j8 |= 33554432;
                        } else {
                            j8 |= j3;
                        }
                    }
                    boolean z210 = z17;
                    z = z19;
                    i2 = i11;
                    nVar = nVarF4;
                    i3 = iF;
                    uVar = uVar2;
                    z5 = z14;
                    z3 = z210;
                    f2 = dimension;
                    iVar2 = iVarR5;
                    i5 = iF2;
                    i4 = i10;
                    z6 = z15;
                    iVar = iVarE4;
                    z4 = z16;
                    z2 = z29;
                } else {
                    boolean z211 = z18;
                    i5 = iF2;
                    i2 = i11;
                    f2 = dimension;
                    i4 = i10;
                    nVar = nVarF4;
                    iVar2 = null;
                    z6 = z15;
                    i3 = iF;
                    iVar = iVarE4;
                    uVar = uVar2;
                    z4 = z16;
                    z5 = z14;
                    z2 = z211;
                    z3 = z17;
                    z = false;
                }
            } else {
                j8 = j2;
            }
            z18 = false;
            j17 = j8 & j5;
            if (j17 != 0) {
                if (c0Var != null) {
                    iVarR5 = c0Var.r4();
                } else {
                    iVarR5 = null;
                }
                boolean z212 = z18;
                if (iVarR5 != null) {
                    observableBoolean2 = iVarR5.w;
                } else {
                    observableBoolean2 = null;
                }
                R(14, observableBoolean2);
                if (observableBoolean2 != null) {
                    z19 = observableBoolean2.b;
                } else {
                    z19 = false;
                }
                if (j17 != 0) {
                    if (z19) {
                        j8 |= 33554432;
                    } else {
                        j8 |= j3;
                    }
                }
                boolean z213 = z17;
                z = z19;
                i2 = i11;
                nVar = nVarF4;
                i3 = iF;
                uVar = uVar2;
                z5 = z14;
                z3 = z213;
                f2 = dimension;
                iVar2 = iVarR5;
                i5 = iF2;
                i4 = i10;
                z6 = z15;
                iVar = iVarE4;
                z4 = z16;
                z2 = z212;
            } else {
                boolean z214 = z18;
                i5 = iF2;
                i2 = i11;
                f2 = dimension;
                i4 = i10;
                nVar = nVarF4;
                iVar2 = null;
                z6 = z15;
                i3 = iF;
                iVar = iVarE4;
                uVar = uVar2;
                z4 = z16;
                z5 = z14;
                z2 = z214;
                z3 = z17;
                z = false;
            }
        } else {
            j3 = 16777216;
            j4 = 33554432;
            j5 = 3428352;
            j6 = 3276800;
            j7 = 536870912;
            j8 = j2;
            i2 = 0;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            iVar = null;
            uVar = null;
            nVar = null;
            f2 = 0.0f;
            iVar2 = null;
        }
        if ((j8 & j7) != 0) {
            ObservableField observableField5 = c0Var != null ? c0Var.X2 : null;
            R(1, observableField5);
            zG = androidx.databinding.z.G(observableField5 != null ? (Boolean) observableField5.e() : null);
        } else {
            zG = false;
        }
        if ((j8 & j3) != 0) {
            in.swiggy.android.clusterwidget.themedrop.c cVarA4 = c0Var != null ? c0Var.A4() : null;
            ObservableInt observableInt4 = cVarA4 != null ? cVarA4.s : null;
            z7 = zG;
            R(12, observableInt4);
            if (observableInt4 != null) {
                i6 = observableInt4.b;
            }
            if ((j8 & 2147483648L) != 0) {
                if (c0Var != null) {
                    observableField = c0Var.G3;
                } else {
                    observableField = null;
                }
                i7 = i6;
                R(13, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                if (length > 0) {
                    z8 = true;
                }
                if ((j8 & 100663296) != 0) {
                    if (c0Var != null) {
                        iVarR4 = c0Var.r4();
                    } else {
                        iVarR4 = iVar2;
                    }
                    if ((j8 & j4) != 0) {
                        z9 = z8;
                        if (iVarR4 != null) {
                            observableInt = iVarR4.K;
                        } else {
                            observableInt = null;
                        }
                        z10 = z4;
                        R(18, observableInt);
                        if (observableInt != null) {
                            i8 = observableInt.b;
                        }
                        if ((j8 & 67108864) == 0) {
                            z11 = false;
                        } else {
                            if (iVarR4 != null) {
                                observableBoolean = iVarR4.x;
                            } else {
                                observableBoolean = null;
                            }
                            R(19, observableBoolean);
                            if (observableBoolean != null) {
                                z11 = observableBoolean.b;
                            } else {
                                z11 = false;
                            }
                        }
                    } else {
                        z9 = z8;
                        z10 = z4;
                    }
                    i8 = 0;
                    if ((j8 & 67108864) == 0) {
                        z11 = false;
                    } else {
                        if (iVarR4 != null) {
                            observableBoolean = iVarR4.x;
                        } else {
                            observableBoolean = null;
                        }
                        R(19, observableBoolean);
                        if (observableBoolean != null) {
                            z11 = observableBoolean.b;
                        } else {
                            z11 = false;
                        }
                    }
                } else {
                    z9 = z8;
                    z10 = z4;
                    z11 = false;
                    i8 = 0;
                }
                j9 = j8 & j5;
                if (j9 != 0) {
                    if (z) {
                        i7 = i8;
                    }
                    i9 = i7;
                } else {
                    i9 = 0;
                }
                j10 = j8 & 3672064;
                if (j10 != 0) {
                    z11 = false;
                } else if (z10) {
                    z11 = true;
                }
                j11 = j8 & 3211266;
                if (j11 != 0) {
                    if (!z3) {
                        z7 = false;
                    }
                    z12 = z7;
                } else {
                    z12 = false;
                }
                j12 = j8 & 3153928;
                if (j12 != 0 && z6) {
                    z22 = z9;
                }
                z13 = z22;
                if ((j8 & 3178496) != 0) {
                    float f3 = i2;
                    kotlin.jvm.internal.m.j0(this.x, f3);
                    kotlin.jvm.internal.m.j0(this.F.f10142e, f3);
                }
                if ((j8 & j6) != 0) {
                    com.facebook.appevents.c.z0(this.x, z2);
                    com.facebook.appevents.c.z0(this.H, z2);
                }
                if ((j8 & 3146752) != 0) {
                    kotlin.jvm.internal.m.e0(this.x, f2);
                }
                if ((j8 & 3145856) != 0) {
                    kotlin.jvm.internal.m.e0(this.y, i3);
                }
                if (j9 != 0 && androidx.databinding.z.p >= 16) {
                    this.z.setBackground(new ColorDrawable(i9));
                }
                if ((j8 & 3145984) != 0) {
                    in.swiggy.android.network.interceptors.v.F(this.z, i4);
                }
                if ((j8 & 3145732) != 0) {
                    appBarLayout = this.z;
                    appBarLayout.getClass();
                    if (z5) {
                        appBarLayout.setExpanded(true);
                    }
                }
                if ((j8 & 3145728) != 0) {
                    this.z.a(uVar);
                    this.A.Z(c0Var);
                    this.C.Z(iVar);
                    this.D.Z(nVar);
                }
                if (j10 != 0) {
                    com.facebook.appevents.c.z0(this.B, z11);
                }
                if (j12 != 0) {
                    com.facebook.appevents.c.z0(this.D.f10142e, z13);
                    com.facebook.appevents.c.z0(this.E, z13);
                }
                if ((j8 & 3145792) != 0) {
                    kotlin.jvm.internal.m.e0(this.D.f10142e, i5);
                }
                if (j11 != 0) {
                    com.facebook.appevents.c.z0(this.F.f10142e, z12);
                }
                this.C.h();
                this.D.h();
                this.A.h();
                this.F.h();
            }
            i7 = i6;
            z8 = false;
            if ((j8 & 100663296) != 0) {
                if (c0Var != null) {
                    iVarR4 = c0Var.r4();
                } else {
                    iVarR4 = iVar2;
                }
                if ((j8 & j4) != 0) {
                    z9 = z8;
                    if (iVarR4 != null) {
                        observableInt = iVarR4.K;
                    } else {
                        observableInt = null;
                    }
                    z10 = z4;
                    R(18, observableInt);
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    }
                    if ((j8 & 67108864) == 0) {
                        z11 = false;
                    } else {
                        if (iVarR4 != null) {
                            observableBoolean = iVarR4.x;
                        } else {
                            observableBoolean = null;
                        }
                        R(19, observableBoolean);
                        if (observableBoolean != null) {
                            z11 = observableBoolean.b;
                        } else {
                            z11 = false;
                        }
                    }
                } else {
                    z9 = z8;
                    z10 = z4;
                }
                i8 = 0;
                if ((j8 & 67108864) == 0) {
                    z11 = false;
                } else {
                    if (iVarR4 != null) {
                        observableBoolean = iVarR4.x;
                    } else {
                        observableBoolean = null;
                    }
                    R(19, observableBoolean);
                    if (observableBoolean != null) {
                        z11 = observableBoolean.b;
                    } else {
                        z11 = false;
                    }
                }
            } else {
                z9 = z8;
                z10 = z4;
                z11 = false;
                i8 = 0;
            }
            j9 = j8 & j5;
            if (j9 != 0) {
                if (z) {
                    i7 = i8;
                }
                i9 = i7;
            } else {
                i9 = 0;
            }
            j10 = j8 & 3672064;
            if (j10 != 0) {
                z11 = false;
            } else if (z10) {
                z11 = true;
            }
            j11 = j8 & 3211266;
            if (j11 != 0) {
                if (!z3) {
                    z7 = false;
                }
                z12 = z7;
            } else {
                z12 = false;
            }
            j12 = j8 & 3153928;
            if (j12 != 0) {
                z22 = z9;
            }
            z13 = z22;
            if ((j8 & 3178496) != 0) {
                float f4 = i2;
                kotlin.jvm.internal.m.j0(this.x, f4);
                kotlin.jvm.internal.m.j0(this.F.f10142e, f4);
            }
            if ((j8 & j6) != 0) {
                com.facebook.appevents.c.z0(this.x, z2);
                com.facebook.appevents.c.z0(this.H, z2);
            }
            if ((j8 & 3146752) != 0) {
                kotlin.jvm.internal.m.e0(this.x, f2);
            }
            if ((j8 & 3145856) != 0) {
                kotlin.jvm.internal.m.e0(this.y, i3);
            }
            if (j9 != 0) {
                this.z.setBackground(new ColorDrawable(i9));
            }
            if ((j8 & 3145984) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.z, i4);
            }
            if ((j8 & 3145732) != 0) {
                appBarLayout = this.z;
                appBarLayout.getClass();
                if (z5) {
                    appBarLayout.setExpanded(true);
                }
            }
            if ((j8 & 3145728) != 0) {
                this.z.a(uVar);
                this.A.Z(c0Var);
                this.C.Z(iVar);
                this.D.Z(nVar);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.B, z11);
            }
            if (j12 != 0) {
                com.facebook.appevents.c.z0(this.D.f10142e, z13);
                com.facebook.appevents.c.z0(this.E, z13);
            }
            if ((j8 & 3145792) != 0) {
                kotlin.jvm.internal.m.e0(this.D.f10142e, i5);
            }
            if (j11 != 0) {
                com.facebook.appevents.c.z0(this.F.f10142e, z12);
            }
            this.C.h();
            this.D.h();
            this.A.h();
            this.F.h();
        }
        z7 = zG;
        i6 = 0;
        if ((j8 & 2147483648L) != 0) {
            if (c0Var != null) {
                observableField = c0Var.G3;
            } else {
                observableField = null;
            }
            i7 = i6;
            R(13, observableField);
            if (observableField != null) {
                str = (String) observableField.e();
            } else {
                str = null;
            }
            if (str != null) {
                length = str.length();
            } else {
                length = 0;
            }
            if (length > 0) {
                z8 = true;
            }
            if ((j8 & 100663296) != 0) {
                if (c0Var != null) {
                    iVarR4 = c0Var.r4();
                } else {
                    iVarR4 = iVar2;
                }
                if ((j8 & j4) != 0) {
                    z9 = z8;
                    if (iVarR4 != null) {
                        observableInt = iVarR4.K;
                    } else {
                        observableInt = null;
                    }
                    z10 = z4;
                    R(18, observableInt);
                    if (observableInt != null) {
                        i8 = observableInt.b;
                    }
                    if ((j8 & 67108864) == 0) {
                        z11 = false;
                    } else {
                        if (iVarR4 != null) {
                            observableBoolean = iVarR4.x;
                        } else {
                            observableBoolean = null;
                        }
                        R(19, observableBoolean);
                        if (observableBoolean != null) {
                            z11 = observableBoolean.b;
                        } else {
                            z11 = false;
                        }
                    }
                } else {
                    z9 = z8;
                    z10 = z4;
                }
                i8 = 0;
                if ((j8 & 67108864) == 0) {
                    z11 = false;
                } else {
                    if (iVarR4 != null) {
                        observableBoolean = iVarR4.x;
                    } else {
                        observableBoolean = null;
                    }
                    R(19, observableBoolean);
                    if (observableBoolean != null) {
                        z11 = observableBoolean.b;
                    } else {
                        z11 = false;
                    }
                }
            } else {
                z9 = z8;
                z10 = z4;
                z11 = false;
                i8 = 0;
            }
            j9 = j8 & j5;
            if (j9 != 0) {
                if (z) {
                    i7 = i8;
                }
                i9 = i7;
            } else {
                i9 = 0;
            }
            j10 = j8 & 3672064;
            if (j10 != 0) {
                z11 = false;
            } else if (z10) {
                z11 = true;
            }
            j11 = j8 & 3211266;
            if (j11 != 0) {
                if (!z3) {
                    z7 = false;
                }
                z12 = z7;
            } else {
                z12 = false;
            }
            j12 = j8 & 3153928;
            if (j12 != 0) {
                z22 = z9;
            }
            z13 = z22;
            if ((j8 & 3178496) != 0) {
                float f5 = i2;
                kotlin.jvm.internal.m.j0(this.x, f5);
                kotlin.jvm.internal.m.j0(this.F.f10142e, f5);
            }
            if ((j8 & j6) != 0) {
                com.facebook.appevents.c.z0(this.x, z2);
                com.facebook.appevents.c.z0(this.H, z2);
            }
            if ((j8 & 3146752) != 0) {
                kotlin.jvm.internal.m.e0(this.x, f2);
            }
            if ((j8 & 3145856) != 0) {
                kotlin.jvm.internal.m.e0(this.y, i3);
            }
            if (j9 != 0) {
                this.z.setBackground(new ColorDrawable(i9));
            }
            if ((j8 & 3145984) != 0) {
                in.swiggy.android.network.interceptors.v.F(this.z, i4);
            }
            if ((j8 & 3145732) != 0) {
                appBarLayout = this.z;
                appBarLayout.getClass();
                if (z5) {
                    appBarLayout.setExpanded(true);
                }
            }
            if ((j8 & 3145728) != 0) {
                this.z.a(uVar);
                this.A.Z(c0Var);
                this.C.Z(iVar);
                this.D.Z(nVar);
            }
            if (j10 != 0) {
                com.facebook.appevents.c.z0(this.B, z11);
            }
            if (j12 != 0) {
                com.facebook.appevents.c.z0(this.D.f10142e, z13);
                com.facebook.appevents.c.z0(this.E, z13);
            }
            if ((j8 & 3145792) != 0) {
                kotlin.jvm.internal.m.e0(this.D.f10142e, i5);
            }
            if (j11 != 0) {
                com.facebook.appevents.c.z0(this.F.f10142e, z12);
            }
            this.C.h();
            this.D.h();
            this.A.h();
            this.F.h();
        }
        i7 = i6;
        z8 = false;
        if ((j8 & 100663296) != 0) {
            if (c0Var != null) {
                iVarR4 = c0Var.r4();
            } else {
                iVarR4 = iVar2;
            }
            if ((j8 & j4) != 0) {
                z9 = z8;
                if (iVarR4 != null) {
                    observableInt = iVarR4.K;
                } else {
                    observableInt = null;
                }
                z10 = z4;
                R(18, observableInt);
                if (observableInt != null) {
                    i8 = observableInt.b;
                }
                if ((j8 & 67108864) == 0) {
                    z11 = false;
                } else {
                    if (iVarR4 != null) {
                        observableBoolean = iVarR4.x;
                    } else {
                        observableBoolean = null;
                    }
                    R(19, observableBoolean);
                    if (observableBoolean != null) {
                        z11 = observableBoolean.b;
                    } else {
                        z11 = false;
                    }
                }
            } else {
                z9 = z8;
                z10 = z4;
            }
            i8 = 0;
            if ((j8 & 67108864) == 0) {
                z11 = false;
            } else {
                if (iVarR4 != null) {
                    observableBoolean = iVarR4.x;
                } else {
                    observableBoolean = null;
                }
                R(19, observableBoolean);
                if (observableBoolean != null) {
                    z11 = observableBoolean.b;
                } else {
                    z11 = false;
                }
            }
        } else {
            z9 = z8;
            z10 = z4;
            z11 = false;
            i8 = 0;
        }
        j9 = j8 & j5;
        if (j9 != 0) {
            if (z) {
                i7 = i8;
            }
            i9 = i7;
        } else {
            i9 = 0;
        }
        j10 = j8 & 3672064;
        if (j10 != 0) {
            z11 = false;
        } else if (z10) {
            z11 = true;
        }
        j11 = j8 & 3211266;
        if (j11 != 0) {
            if (!z3) {
                z7 = false;
            }
            z12 = z7;
        } else {
            z12 = false;
        }
        j12 = j8 & 3153928;
        if (j12 != 0) {
            z22 = z9;
        }
        z13 = z22;
        if ((j8 & 3178496) != 0) {
            float f6 = i2;
            kotlin.jvm.internal.m.j0(this.x, f6);
            kotlin.jvm.internal.m.j0(this.F.f10142e, f6);
        }
        if ((j8 & j6) != 0) {
            com.facebook.appevents.c.z0(this.x, z2);
            com.facebook.appevents.c.z0(this.H, z2);
        }
        if ((j8 & 3146752) != 0) {
            kotlin.jvm.internal.m.e0(this.x, f2);
        }
        if ((j8 & 3145856) != 0) {
            kotlin.jvm.internal.m.e0(this.y, i3);
        }
        if (j9 != 0) {
            this.z.setBackground(new ColorDrawable(i9));
        }
        if ((j8 & 3145984) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.z, i4);
        }
        if ((j8 & 3145732) != 0) {
            appBarLayout = this.z;
            appBarLayout.getClass();
            if (z5) {
                appBarLayout.setExpanded(true);
            }
        }
        if ((j8 & 3145728) != 0) {
            this.z.a(uVar);
            this.A.Z(c0Var);
            this.C.Z(iVar);
            this.D.Z(nVar);
        }
        if (j10 != 0) {
            com.facebook.appevents.c.z0(this.B, z11);
        }
        if (j12 != 0) {
            com.facebook.appevents.c.z0(this.D.f10142e, z13);
            com.facebook.appevents.c.z0(this.E, z13);
        }
        if ((j8 & 3145792) != 0) {
            kotlin.jvm.internal.m.e0(this.D.f10142e, i5);
        }
        if (j11 != 0) {
            com.facebook.appevents.c.z0(this.F.f10142e, z12);
        }
        this.C.h();
        this.D.h();
        this.A.h();
        this.F.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.I != 0) {
                    return true;
                }
                return this.C.p() || this.D.p() || this.A.p() || this.F.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 2097152L;
        }
        this.C.t();
        this.D.t();
        this.A.t();
        this.F.t();
        C();
    }
}
